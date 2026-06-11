package me.andaragk.mrku_fix;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(MrkuFix.MODID)
public final class MrkuFix {
    public static final String MODID = "mrku_fix";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MrkuFix() {
        LOGGER.info("Loaded Modern Ragnarok Kuroutil Fix");
    }
}
