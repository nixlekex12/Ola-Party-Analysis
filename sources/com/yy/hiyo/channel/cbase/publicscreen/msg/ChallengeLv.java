package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.live.party.R;

/* JADX INFO: loaded from: classes6.dex */
public final enum ChallengeLv extends Enum<ChallengeLv> {
    private static final /* synthetic */ ChallengeLv[] $VALUES = null;
    public static final ChallengeLv HIGH = null;
    public static final ChallengeLv LOW = null;
    public static final ChallengeLv MIDDLE = null;
    private final int bannerIcon;
    private final int bannerTopIcon;
    private final int iconSize;
    private final int index;
    private final int resultBgIcon;
    private final int resultTextColor;
    private final int resultWinBottom;
    private final int resultWinIcon;
    private final int spanCount;
    private final int streakDefaultIcon;
    private final int streakIcon;

    private static final /* synthetic */ ChallengeLv[] $values() {
        return new ChallengeLv[]{LOW, MIDDLE, HIGH};
    }

    static {
        int r15 = com.yy.appbase.f.m;
        LOW = new ChallengeLv("LOW", 0, 1, R.drawable.icon_3_streak_default, R.drawable.icon_3_win_streak, r15, R.drawable.bg_three_streak, R.color.white, R.drawable.icon_ew2, R.drawable.icon_c_3_result_bottom, 3, R.drawable.icon_banner_bg3, R.drawable.icon_ew2);
        MIDDLE = new ChallengeLv("MIDDLE", 1, 2, R.drawable.icon_5_streak_default, R.drawable.icon_5_win_streak, com.yy.appbase.f.q, R.drawable.bg_five_streak, R.color.white, R.drawable.icon_ew3, R.drawable.icon_c_5_result_bottom, 7, R.drawable.icon_banner_bg2, R.drawable.icon_ew3);
        HIGH = new ChallengeLv("HIGH", 2, 3, R.drawable.icon_7_streak_default, R.drawable.icon_7_win_streak, r15, R.drawable.bg_seven_streak, R.color.white, R.drawable.icon_ew, R.drawable.icon_c_7_result_bottom, 5, R.drawable.icon_banner_bg1, R.drawable.icon_ew);
        $VALUES = $values();
    }

    private ChallengeLv(String r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        super(r1, r2);
        this.index = r3;
        this.streakDefaultIcon = r4;
        this.streakIcon = r5;
        this.iconSize = r6;
        this.resultBgIcon = r7;
        this.resultTextColor = r8;
        this.resultWinIcon = r9;
        this.resultWinBottom = r10;
        this.spanCount = r11;
        this.bannerTopIcon = r12;
        this.bannerIcon = r13;
    }

    public static ChallengeLv valueOf(String r1) {
        return (ChallengeLv) Enum.valueOf(ChallengeLv.class, r1);
    }

    public static ChallengeLv[] values() {
        return (ChallengeLv[]) $VALUES.clone();
    }

    public final int getBannerIcon() {
        return this.bannerIcon;
    }

    public final int getBannerTopIcon() {
        return this.bannerTopIcon;
    }

    public final int getIconSize() {
        return this.iconSize;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getResultBgIcon() {
        return this.resultBgIcon;
    }

    public final int getResultTextColor() {
        return this.resultTextColor;
    }

    public final int getResultWinBottom() {
        return this.resultWinBottom;
    }

    public final int getResultWinIcon() {
        return this.resultWinIcon;
    }

    public final int getSpanCount() {
        return this.spanCount;
    }

    public final int getStreakDefaultIcon() {
        return this.streakDefaultIcon;
    }

    public final int getStreakIcon() {
        return this.streakIcon;
    }
}
