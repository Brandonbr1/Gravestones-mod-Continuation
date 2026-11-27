package gravestone.core.compatibility;

import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import sophisticated_wolves.api.ISophisticatedWolf;
import sophisticated_wolves.api.SophisticatedWolvesAPI;

/**
 * GraveStone mod
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class GSCompatibilitySophisticatedWolves {
    protected static boolean isInstalled = false;

    private GSCompatibilitySophisticatedWolves() {
    }

    public static EntityWolf wolf(NBTTagCompound nbtTag, World world) {
      EntityWolf  wolf = SophisticatedWolvesAPI.getSophisticatedWolf(world);
        ((ISophisticatedWolf) wolf).updateSpecies(nbtTag.getInteger("Species"));
        return wolf;
    }

    public static void wolf2(EntityWolf dog, NBTTagCompound nbt) {
        nbt.setInteger("Species", ((ISophisticatedWolf) dog).getSpecies());
    }

    public static boolean wolfCheck(EntityWolf dog) {
       return GSCompatibilitySophisticatedWolves.isInstalled() && dog instanceof ISophisticatedWolf;
    }

    public static boolean isInstalled() {
        return isInstalled;
    }
}
