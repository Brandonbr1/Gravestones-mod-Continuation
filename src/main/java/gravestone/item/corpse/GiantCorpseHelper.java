package gravestone.item.corpse;

import gravestone.ModGraveStone;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

/**
 * GraveStone mod
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class GiantCorpseHelper extends CorpseHelper {

    private GiantCorpseHelper() {
    }

    public static List<ItemStack> getDefaultCorpses(Item item, int corpseType) {
        List<ItemStack> list = new ArrayList<ItemStack>();
        list.add(getDefaultCatCorpse(item, corpseType, 0));
        return list;
    }

    private static ItemStack getDefaultCatCorpse(Item item, int corpseType, int type) {
        ItemStack corpse = new ItemStack(item, 1, corpseType);
        return corpse;
    }


    public static void spawnGiant(World world, int x, int y, int z, NBTTagCompound nbtTag) {
        EntityGiantZombie giantZombie = new EntityGiantZombie(world);
        giantZombie.setCurrentItemOrArmor(0, new ItemStack(Items.diamond_sword));
        giantZombie.setCurrentItemOrArmor(1, new ItemStack(Items.diamond_helmet));
        giantZombie.setCurrentItemOrArmor(2, new ItemStack(Items.diamond_chestplate));
        giantZombie.setCurrentItemOrArmor(3, new ItemStack(Items.diamond_leggings));
        giantZombie.setCurrentItemOrArmor(4, new ItemStack(Items.diamond_boots));
        spawnMob(giantZombie, world, x, y, z);

    }


}
