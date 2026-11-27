package gravestone.renderer.entity;

import gravestone.core.Resources;
import gravestone.models.entity.ModelLostSoul;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderLostSoul extends RenderLiving {
    public RenderLostSoul() {
        super(new ModelLostSoul(), 0.0f);
    }



    @Override
    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return Resources.LOST_SOUL;
    }
}
