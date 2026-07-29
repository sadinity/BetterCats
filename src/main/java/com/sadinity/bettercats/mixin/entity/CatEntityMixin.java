package com.sadinity.bettercats.mixin.entity;

import com.sadinity.bettercats.appearance.AppearanceGenerator;
import com.sadinity.bettercats.appearance.AppearanceHolder;
import com.sadinity.bettercats.appearance.CatAppearanceData;
import com.sadinity.bettercats.appearance.asset.AppearanceAsset;
import com.sadinity.bettercats.appearance.asset.AssetType;
import com.sadinity.bettercats.appearance.registry.AssetRegistry;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;

@Mixin(CatEntity.class)
public abstract class CatEntityMixin implements AppearanceHolder {
    private static final TrackedData<String> BETTERCATS_COAT =
            DataTracker.registerData(
                    CatEntity.class,
                    TrackedDataHandlerRegistry.STRING
            );
    @Unique
    private CatAppearanceData bettercats$appearance = new CatAppearanceData();


    @Inject(method = "initDataTracker", at = @At("TAIL"))
    private void bettercats$initDataTracker(CallbackInfo ci) {
        ((CatEntity) (Object) this).getDataTracker().startTracking(
                BETTERCATS_COAT,
                ""
        );
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void bettercats$init(CallbackInfo ci) {

        if (bettercats$appearance.getCoat() != null) {
            return;
        }

        CatEntity cat = (CatEntity) (Object) this;
        bettercats$appearance = AppearanceGenerator.generate(cat.getRandom());

        bettercats$setTrackedCoat(bettercats$appearance.getCoat());
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void bettercats$writeNbt(NbtCompound nbt, CallbackInfo ci) {

        NbtCompound appearanceNbt = new NbtCompound();
        System.out.println("Writing coat: " + bettercats$appearance.getCoat());
        bettercats$appearance.writeNbt(appearanceNbt);
        nbt.put("BetterCatsAppearance", appearanceNbt);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void bettercats$readNbt(NbtCompound nbt, CallbackInfo ci) {

        if (nbt.contains("BetterCatsAppearance")) {
            bettercats$appearance.readNbt(
                    nbt.getCompound("BetterCatsAppearance")
            );
            bettercats$setTrackedCoat(bettercats$appearance.getCoat());
            System.out.println("Read coat: " + bettercats$appearance.getCoat());
        }
    }

    @Inject(method = "getTexture", at = @At("HEAD"), cancellable = true)
    private void bettercats$getTexture(CallbackInfoReturnable<Identifier> cir) {

        Identifier coatId = bettercats$getTrackedCoat();

        if (coatId == null) {
            return;
        }

        AppearanceAsset coat = AssetRegistry.getAsset(AssetType.COAT, coatId);

        if (coat == null) {
            System.out.println("Unknown coat '" + coatId + "', regenerating.");

            CatEntity cat = (CatEntity) (Object) this;

            bettercats$appearance = AppearanceGenerator.generate(cat.getRandom());
            bettercats$setTrackedCoat(bettercats$appearance.getCoat());

            coat = AssetRegistry.getAsset(
                    AssetType.COAT,
                    bettercats$appearance.getCoat()
            );

            if (coat == null) {
                return;
            }
        }

        cir.setReturnValue(coat.getTexture());

    }

    @Override
    public CatAppearanceData bettercats$getAppearance() {
        return bettercats$appearance;
    }

    @Override
    public void bettercats$setAppearance(CatAppearanceData appearance) {
        this.bettercats$appearance = appearance;
    }
    @Unique
    private void bettercats$setTrackedCoat(Identifier coat) {
        ((CatEntity) (Object) this).getDataTracker().set(
                BETTERCATS_COAT,
                coat == null ? "" : coat.toString()
        );
    }

    @Unique
    private Identifier bettercats$getTrackedCoat() {
        String value = ((CatEntity) (Object) this).getDataTracker().get(BETTERCATS_COAT);

        if (value.isEmpty()) {
            return null;
        }

        return new Identifier(value);
    }
}