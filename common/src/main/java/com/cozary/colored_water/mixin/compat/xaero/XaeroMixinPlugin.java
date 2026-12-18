package com.cozary.colored_water.mixin.compat.xaero;

import org.objectweb.asm.tree.ClassNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Set;

/**
 * Conditionally enables optional Xaero compatibility mixins only when the
 * target Xaero classes are available on the runtime classpath.
 */
public class XaeroMixinPlugin implements IMixinConfigPlugin {

    private static final Logger LOGGER = LoggerFactory.getLogger("ColoredWater/XaeroCompat");
    private static final String XAERO_LIB_TEXTURE_UTILS_CLASS = "xaero/lib/client/level/block/BlockTextureColorUtils.class";

    private static boolean hasClassResource(String resourcePath) {
        try (InputStream stream = MixinService.getService().getResourceAsStream(resourcePath)) {
            return stream != null;
        } catch (IOException | RuntimeException exception) {
            LOGGER.warn("Failed to inspect Xaero compatibility class resource '{}': {}", resourcePath, exception.toString());
            return false;
        }
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (targetClassName == null || targetClassName.isEmpty()) {
            return false;
        }
        if (!hasClassResource(targetClassName.replace('.', '/') + ".class")) {
            return false;
        }
        if (mixinClassName != null && mixinClassName.endsWith(".MapPixelMixin")) {
            return hasClassResource(XAERO_LIB_TEXTURE_UTILS_CLASS);
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
