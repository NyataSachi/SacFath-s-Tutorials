package net.mcreator.yourrequestourproblem.client.renderer;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.model.EntityModel;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.minecraft.world.entity.EntityType;
import java.util.function.Function;

import net.mcreator.yourrequestourproblem.client.model.Modelserpent_head;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.texture.OverlayTexture;

@EventBusSubscriber(Dist.CLIENT)
public class AnAbnormalColoredRenderer<S extends LivingEntityRenderState, M extends EntityModel<S>> extends RenderLayer<S, M> {
	private final Function<S, Identifier> textureGetter;
	private final Modelserpent_head model; // Custom Model

	public AnAbnormalColoredRenderer(
            RenderLayerParent<S, M> parent,
            Function<S, Identifier> textureGetter) {
        super(parent);
        this.textureGetter = textureGetter;
    }
	/*
	Custom Model Rendering
    public AnAbnormalColoredRenderer(
            RenderLayerParent<S, M> parent,
            Function<S, Identifier> textureGetter,
            ModelPart root) {
        super(parent);
        this.textureGetter = textureGetter;
        this.model = new Modelserpent_head(root);
    }
    */

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector,
                       int lightCoords, S state, float yRot, float xRot) {
        collector.submitModel(
            this.getParentModel(),
            state,
            poseStack,
            RenderTypes.entityCutout(textureGetter.apply(state)),
            lightCoords,
            OverlayTexture.NO_OVERLAY,
            0xff00d5ff, // Color
            null,
            state.outlineColor,
            null
        );
        /*
        Custom Model Rendering
        collector.submitModel(
            model,
            state,
            poseStack,
            RenderTypes.entityCutout(Identifier.parse("your_request_our_problem:textures/entities/serpent_head.png")),
            lightCoords,
            0x000A0000,
            0xffffffff, // Color
            null,
            state.outlineColor,
            null
        );
        */
    }
    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (EntityType<?> entityType : event.getEntityTypes()) {
            EntityRenderer<?, ?> renderer = event.getRenderer(entityType); //You can restrict to only an entity

            if (renderer instanceof LivingEntityRenderer<?, ?, ?> livingRenderer) {
                addLayer(livingRenderer);
            }
        }
    }  
    /*
    Custom Model Rendering
    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (EntityType<?> entityType : event.getEntityTypes()) {
            EntityRenderer<?, ?> renderer = event.getRenderer(entityType); //You can restrict to only an entity

            if (renderer instanceof LivingEntityRenderer<?, ?, ?> livingRenderer) {
            	ModelPart root = event.getContext().bakeLayer(Modelserpent_head.LAYER_LOCATION);
                addLayer(livingRenderer, root);
            }
        }
    }
    */
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addLayer(LivingEntityRenderer renderer) {
        renderer.addLayer(new AnAbnormalColoredRenderer<>(renderer, renderer::getTextureLocation));
    }
    /*
    Custom Model Rendering
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addLayer(LivingEntityRenderer renderer, ModelPart root) {
        renderer.addLayer(new AnAbnormalColoredRenderer<>(renderer, renderer::getTextureLocation, root));
    }
    */
}
