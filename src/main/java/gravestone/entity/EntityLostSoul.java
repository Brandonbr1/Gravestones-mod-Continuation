package gravestone.entity;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

/**
 * GraveStone mod
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class EntityLostSoul extends EntityGhost {


    private ChunkCoordinates destPos;

    public EntityLostSoul(World world) {
        super(world);
        setSize(0.5f,0.5f);
    }

    public int lastPosX;
    public int lastPosZ;
    public int stuckTicks;

    @Override
    public void onUpdate()
    {
        super.onUpdate();
        this.motionY *= 0.6000000238418579D;
    }


    @Override
    protected void updateEntityActionState()
    {
        super.updateEntityActionState();

            if (this.destPos == null)
            {
                this.destPos = new ChunkCoordinates((int) this.posX, (int) this.posY , (int) this.posZ);
            }

        if ((int) lastPosX == (int) posX || (int) lastPosZ == (int) posZ) {
            stuckTicks++;
        } else {
            lastPosZ = (int) posZ;
            lastPosX = (int) posX;
            stuckTicks = 0;
        }


        int airCount = 0;
        if (entityToAttack != null)
        {
            destPos.set((int)entityToAttack.posX, (int)entityToAttack.posY + 1, (int)entityToAttack.posZ);
        } else {
            for (int i = 0; i < 8; i++) {
                if (airCount < 0) break;
                if (worldObj.isAirBlock((int) posX, (int) posY - i, (int) posZ))
                {
                    airCount++;
                } else {
                    airCount--;
                }

            }
        }




        if (airCount >= 8)
        {
            destPos.set(destPos.posX, (int) (posY - 1), destPos.posZ);
        }


        if (airCount <= 8) {
            if (
                (!this.worldObj.isAirBlock(this.destPos.posX, this.destPos.posY, this.destPos.posZ)
                    ||
                    this.destPos.posY < 1)
                    ||
                    this.destPos.getDistanceSquared
                        ((int) this.posX,
                            (int) this.posY,
                            (int) this.posZ)
                        < 2.1F // 4.0F
                    ||
                    !isCourseTraversable(destPos.posX, destPos.posY, destPos.posZ, 1)
                    ||
                    stuckTicks > 50


            ) {
                destPos.set((int) this.posX + this.rand.nextInt(7) - this.rand.nextInt(7), (int) this.posY + this.rand.nextInt(6) - 2, (int) this.posZ + this.rand.nextInt(7) - this.rand.nextInt(7));
            }
        }

        if (airCount >= 8) {
            destPos.set(destPos.posX, (int) (posY - 1), destPos.posZ);
        }

            double d0 = (double)this.destPos.posX + 0.5D - this.posX;
            double d1 = (double)this.destPos.posY + 0.1D - this.posY;
            double d2 = (double)this.destPos.posZ + 0.5D - this.posZ;
            this.motionX += (Math.signum(d0) * 0.5D - this.motionX) * 0.10000000149011612D;
            this.motionY += (Math.signum(d1) * 0.699999988079071D - this.motionY) * 0.10000000149011612D;
            this.motionZ += (Math.signum(d2) * 0.5D - this.motionZ) * 0.10000000149011612D;
            float f = (float)(Math.atan2(this.motionZ, this.motionX) * 180.0D / Math.PI) - 90.0F;
            float f1 = MathHelper.wrapAngleTo180_float(f - this.rotationYaw);
           // this.moveForward = 0.5F;
            this.rotationYaw += f1;


    }


    private boolean isCourseTraversable(double x, double y, double z, double p_70790_7_)
    {
        double d4 = (x - this.posX) / p_70790_7_;
        double d5 = (y - this.posY) / p_70790_7_;
        double d6 = (z - this.posZ) / p_70790_7_;
        AxisAlignedBB axisalignedbb = this.boundingBox.copy();

        for (int i = 1; (double)i < p_70790_7_; ++i)
        {
            axisalignedbb.offset(d4, d5, d6);

            if (!this.worldObj.getCollidingBoundingBoxes(this, axisalignedbb).isEmpty())
            {
                return false;
            }
        }

        return true;
    }


    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(6);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.6); // movespeed
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(2); // movespeed
    }

    @Override
    public boolean isAIEnabled() {
        return false;
    }



    @Override
    public boolean attackEntityAsMob(Entity entity) {
      //  float f = (float) this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
      //  int i = 0;

        if (entity instanceof EntityLivingBase) {
          //  f += EnchantmentHelper.getEnchantmentModifierLiving(this, (EntityLivingBase) entity);
          //  i += EnchantmentHelper.getKnockbackModifier(this, (EntityLivingBase) entity);

            ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(getPotionId(entity.worldObj.rand), 120, 3));
        }
        //blindness
        //poison
        //wither

        return super.attackEntityAsMob(entity);
    }


    /**
     * Basic mob attack. Default to touch of death in EntityCreature. Overridden
     * by each mob to define their attack.
     */
    @Override
    protected void attackEntity(Entity par1Entity, float par2) {
        if (this.attackTime <= 0 && par2 < 2.0F && par1Entity.boundingBox.maxY > this.boundingBox.minY && par1Entity.boundingBox.minY < this.boundingBox.maxY) {
            this.attackTime = 20;
            this.attackEntityAsMob(par1Entity);
        }
    }

}
