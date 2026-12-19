package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.AdComponentFrameLayout;
import com.facebook.ads.internal.api.AdOptionsViewApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdOptionsView extends AdComponentFrameLayout {
    private final AdOptionsViewApi mAdOptionsViewApi;

    @Keep
    public static final enum Orientation extends Enum<Orientation> {
        private static final /* synthetic */ Orientation[] $VALUES = null;
        public static final Orientation HORIZONTAL = null;
        public static final Orientation VERTICAL = null;

        static {
            Orientation r0 = new Orientation("HORIZONTAL", 0);
            HORIZONTAL = r0;
            Orientation r1 = new Orientation("VERTICAL", 1);
            VERTICAL = r1;
            $VALUES = new Orientation[]{r0, r1};
        }

        private Orientation(String r1, int r2) {
            super(r1, r2);
        }

        public static Orientation valueOf(String r1) {
            return (Orientation) Enum.valueOf(Orientation.class, r1);
        }

        public static Orientation[] values() {
            return (Orientation[]) $VALUES.clone();
        }
    }

    public AdOptionsView(Context r2, NativeAdBase r3, @Nullable NativeAdLayout r4) {
        super(r2);
        AdOptionsViewApi r5 = DynamicLoaderFactory.makeLoader(r2).createAdOptionsView(r2, r3, r4, this);
        this.mAdOptionsViewApi = r5;
        attachAdComponentViewApi(r5);
    }

    public AdOptionsView(Context r8, NativeAdBase r9, @Nullable NativeAdLayout r10, Orientation r11, int r12) {
        super(r8);
        AdOptionsViewApi r13 = DynamicLoaderFactory.makeLoader(r8).createAdOptionsView(r8, r9, r10, r11, r12, this);
        this.mAdOptionsViewApi = r13;
        attachAdComponentViewApi(r13);
    }

    public void setIconColor(int r2) {
        this.mAdOptionsViewApi.setIconColor(r2);
    }

    public void setIconSizeDp(int r2) {
        this.mAdOptionsViewApi.setIconSizeDp(r2);
    }

    public void setSingleIcon(boolean r2) {
        this.mAdOptionsViewApi.setSingleIcon(r2);
    }
}
