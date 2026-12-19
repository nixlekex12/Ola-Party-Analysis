package com.yy.game.module.streakwin;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    @ColorRes
    public static int a(int r1) {
        if (r1 < 20) goto L7;
        return R.color.streak_win_4_color;
    L7:
        if (r1 < 10) goto L11;
        return R.color.streak_win_3_color;
    L11:
        if (r1 < 5) goto L15;
        return R.color.streak_win_2_color;
    L15:
        if (r1 < 3) goto L18;
        return R.color.streak_win_1_color;
    L18:
        return 0;
    }

    @DrawableRes
    public static int b(int r1) {
        if (r1 < 20) goto L7;
        return R.drawable.streak_win_4_banner_bk;
    L7:
        if (r1 < 10) goto L11;
        return R.drawable.streak_win_3_banner_bk;
    L11:
        if (r1 < 5) goto L15;
        return R.drawable.streak_win_2_banner_bk;
    L15:
        if (r1 < 3) goto L18;
        return R.drawable.streak_win_1_banner_bk;
    L18:
        return 0;
    }

    public static com.yy.hiyo.dyres.inner.d c(int r1) {
        if (r1 < 20) goto L7;
        return com.yy.game.a.i0;
    L7:
        if (r1 < 10) goto L11;
        return com.yy.game.a.h0;
    L11:
        if (r1 < 5) goto L15;
        return com.yy.game.a.g0;
    L15:
        if (r1 < 3) goto L19;
        return com.yy.game.a.f0;
    L19:
        return com.yy.game.a.f0;
    }

    @StringRes
    public static int d(int r1) {
        if (r1 < 20) goto L7;
        return R.string.play_level_outstanding;
    L7:
        if (r1 < 10) goto L11;
        return R.string.play_level_awesome;
    L11:
        if (r1 < 5) goto L15;
        return R.string.play_level_excellent;
    L15:
        if (r1 < 3) goto L18;
        return R.string.play_level_good;
    L18:
        return 0;
    }

    @DrawableRes
    public static int e(int r1) {
        if (r1 < 20) goto L7;
        return R.drawable.streak_win_4_share;
    L7:
        if (r1 < 10) goto L11;
        return R.drawable.streak_win_3_share;
    L11:
        if (r1 < 5) goto L15;
        return R.drawable.streak_win_2_share;
    L15:
        if (r1 < 3) goto L18;
        return R.drawable.streak_win_1_share;
    L18:
        return 0;
    }
}
