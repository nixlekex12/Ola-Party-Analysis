package com.yy.hiyo.gamelist.home.data;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.FlagType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    private final long a;

    @NotNull
    private final String b;
    private final int c;
    private final int d;

    public c(long r1) {
        this.a = r1;
        if (e(FlagType.FlagTypeGray) == false) goto L7;
        String r2 = x0.k(R.string.top_chart_game_beta_flag_tag);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.top_chart_game_beta_flag_tag)");
        this.b = r2;
        this.d = R.drawable.bg_top_chart_latest_beta_game;
        int r3 = R.drawable.icon_top_chart_beta;
    L5:
        this.c = r3;
        return;
    L7:
        if (e(FlagType.FlagTypeFull) == false) goto L10;
        String r4 = x0.k(R.string.top_chart_game_classic_flag_tag);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.top_c…rt_game_classic_flag_tag)");
        this.b = r4;
        this.d = R.drawable.bg_top_chart_latest_classic_game;
        r3 = R.drawable.icon_top_chart_classic;
        goto L5
    L10:
        if (e(FlagType.FlagTypeFix) == false) goto L13;
        String r5 = x0.k(R.string.top_chart_game_service_flag_tag);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.top_c…rt_game_service_flag_tag)");
        this.b = r5;
        this.d = R.drawable.bg_top_chart_latest_service_game;
        r3 = R.drawable.icon_top_chart_service;
        goto L5
    L13:
        if (e(FlagType.FlagTypeNew) == false) goto L16;
        String r6 = x0.k(R.string.top_chart_game_new_flag_tag);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.top_chart_game_new_flag_tag)");
        this.b = r6;
        this.d = R.drawable.bg_top_chart_latest_new_game;
        r3 = R.drawable.icon_top_chart_new;
        goto L5
    L16:
        if (e(FlagType.FlagTypeHot) == false) goto L19;
        String r7 = x0.k(R.string.top_chart_game_hot_flag_tag);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.top_chart_game_hot_flag_tag)");
        this.b = r7;
        this.d = R.drawable.bg_top_chart_latest_hot_game;
        r3 = R.drawable.icon_top_chart_hot;
        goto L5
    L19:
        if (e(FlagType.FlagTypeOffLine) == false) goto L21;
        String r8 = x0.k(R.string.top_chart_game_official_flag_tag);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.top_c…t_game_official_flag_tag)");
        this.b = r8;
        this.d = R.drawable.bg_top_chart_latest_official_game;
        r3 = R.drawable.icon_top_chart_official;
        goto L5
    L21:
        this.b = "";
        r3 = 0;
        this.d = 0;
        goto L5
    }

    private final boolean e(FlagType r7) {
        if (this.a > 0) goto L5;
    L7:
        return false;
    L5:
        if (((1 << r7.getValue()) & this.a) <= 0) goto L7;
        return true;
    }

    public final int a() {
        return this.d;
    }

    public final long b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d;
    }
}
