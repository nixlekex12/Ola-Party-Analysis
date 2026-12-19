package com.vungle.ads;

import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
@Metadata
public final enum BannerAdSize extends Enum<BannerAdSize> {
    private static final /* synthetic */ BannerAdSize[] $VALUES = null;
    public static final BannerAdSize BANNER = null;
    public static final BannerAdSize BANNER_LEADERBOARD = null;
    public static final BannerAdSize BANNER_SHORT = null;
    public static final BannerAdSize VUNGLE_MREC = null;
    private final int height;

    @NotNull
    private final String sizeName;
    private final int width;

    private static final /* synthetic */ BannerAdSize[] $values() {
        return new BannerAdSize[]{VUNGLE_MREC, BANNER, BANNER_SHORT, BANNER_LEADERBOARD};
    }

    static {
        VUNGLE_MREC = new BannerAdSize("VUNGLE_MREC", 0, "mrec", 300, 250);
        BANNER = new BannerAdSize("BANNER", 1, "banner", 320, 50);
        BANNER_SHORT = new BannerAdSize("BANNER_SHORT", 2, "banner_short", 300, 50);
        BANNER_LEADERBOARD = new BannerAdSize("BANNER_LEADERBOARD", 3, "banner_leaderboard", 728, 90);
        $VALUES = $values();
    }

    private BannerAdSize(String r1, int r2, String r3, int r4, int r5) {
        super(r1, r2);
        this.sizeName = r3;
        this.width = r4;
        this.height = r5;
    }

    public static BannerAdSize valueOf(String r1) {
        return (BannerAdSize) Enum.valueOf(BannerAdSize.class, r1);
    }

    public static BannerAdSize[] values() {
        return (BannerAdSize[]) $VALUES.clone();
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getSizeName() {
        return this.sizeName;
    }

    public final int getWidth() {
        return this.width;
    }
}
