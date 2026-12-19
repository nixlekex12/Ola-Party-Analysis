package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.ConfigManager;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b1 {

    @JvmField
    @NotNull
    public static final b1 BANNER = null;

    @JvmField
    @NotNull
    public static final b1 BANNER_LEADERBOARD = null;

    @JvmField
    @NotNull
    public static final b1 BANNER_SHORT = null;

    @NotNull
    public static final a Companion = null;

    @JvmField
    @NotNull
    public static final b1 MREC = null;
    private final int height;
    private boolean isAdaptiveHeight;
    private boolean isAdaptiveWidth;
    private final int width;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final b1 getAdSizeWithWidth(@NotNull Context r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "context");
            int r5 = com.vungle.ads.internal.util.t.INSTANCE.getDeviceWidthAndHeightWithOrientation(r3, 0).component2().intValue();
            if (r4 >= 0) goto L5;
            r4 = 0;
        L5:
            b1 r0 = new b1(r4, r5);
            if (r0.getWidth() != 0) goto L8;
            r0.setAdaptiveWidth$vungle_ads_release(true);
        L8:
            r0.setAdaptiveHeight$vungle_ads_release(true);
            return r0;
        }

        @JvmStatic
        @NotNull
        public final b1 getAdSizeWithWidthAndHeight(int r2, int r3) {
            if (r2 >= 0) goto L5;
            r2 = 0;
        L5:
            if (r3 >= 0) goto L7;
            r3 = 0;
        L7:
            b1 r0 = new b1(r2, r3);
            if (r0.getWidth() != 0) goto L11;
            r0.setAdaptiveWidth$vungle_ads_release(true);
        L11:
            if (r0.getHeight() != 0) goto L13;
            r0.setAdaptiveHeight$vungle_ads_release(true);
        L13:
            return r0;
        }

        @JvmStatic
        @NotNull
        public final b1 getAdSizeWithWidthAndMaxHeight(int r2, int r3) {
            if (r2 >= 0) goto L5;
            r2 = 0;
        L5:
            if (r3 >= 0) goto L7;
            r3 = 0;
        L7:
            b1 r0 = new b1(r2, r3);
            if (r0.getWidth() != 0) goto L10;
            r0.setAdaptiveWidth$vungle_ads_release(true);
        L10:
            r0.setAdaptiveHeight$vungle_ads_release(true);
            return r0;
        }

        @JvmStatic
        @NotNull
        public final b1 getValidAdSizeFromSize(int r2, int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "placementId");
            com.vungle.ads.internal.model.i r5 = ConfigManager.INSTANCE.getPlacement(r4);
            if (r5 != null) goto L5;
        L11:
            b1 r6 = b1.MREC;
            if (r2 >= r6.getWidth()) goto L14;
        L16:
            b1 r7 = b1.BANNER_LEADERBOARD;
            if (r2 >= r7.getWidth()) goto L19;
        L21:
            b1 r8 = b1.BANNER;
            if (r2 >= r8.getWidth()) goto L24;
        L26:
            b1 r9 = b1.BANNER_SHORT;
            if (r2 < r9.getWidth()) goto L32;
            if (r3 < r9.getHeight()) goto L32;
            return r9;
        L32:
            return getAdSizeWithWidthAndHeight(r2, r3);
        L24:
            if (r3 < r8.getHeight()) goto L26;
            return r8;
        L19:
            if (r3 < r7.getHeight()) goto L21;
            return r7;
        L14:
            if (r3 < r6.getHeight()) goto L16;
            return r6;
        L5:
            if (r5.isInline() == true) goto L8;
            r5 = null;
        L8:
            if (r5 == null) goto L11;
            return b1.Companion.getAdSizeWithWidthAndHeight(r2, r3);
        }
    }

    static {
        Companion = new a(null);
        BANNER = new b1(320, 50);
        BANNER_SHORT = new b1(300, 50);
        BANNER_LEADERBOARD = new b1(728, 90);
        MREC = new b1(300, 250);
    }

    public b1(int r1, int r2) {
        this.width = r1;
        this.height = r2;
    }

    @JvmStatic
    @NotNull
    public static final b1 getAdSizeWithWidth(@NotNull Context r1, int r2) {
        return Companion.getAdSizeWithWidth(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final b1 getAdSizeWithWidthAndHeight(int r1, int r2) {
        return Companion.getAdSizeWithWidthAndHeight(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final b1 getAdSizeWithWidthAndMaxHeight(int r1, int r2) {
        return Companion.getAdSizeWithWidthAndMaxHeight(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final b1 getValidAdSizeFromSize(int r1, int r2, @NotNull String r3) {
        return Companion.getValidAdSizeFromSize(r1, r2, r3);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAdaptiveHeight$vungle_ads_release() {
        return this.isAdaptiveHeight;
    }

    public final boolean isAdaptiveWidth$vungle_ads_release() {
        return this.isAdaptiveWidth;
    }

    public final boolean isValidSize$vungle_ads_release() {
        if (this.width >= 0) goto L5;
    L7:
        return false;
    L5:
        if (this.height < 0) goto L7;
        return true;
    }

    public final void setAdaptiveHeight$vungle_ads_release(boolean r1) {
        this.isAdaptiveHeight = r1;
    }

    public final void setAdaptiveWidth$vungle_ads_release(boolean r1) {
        this.isAdaptiveWidth = r1;
    }

    @NotNull
    public String toString() {
        return "VungleAdSize(width=" + this.width + ", height=" + this.height + ')';
    }
}
