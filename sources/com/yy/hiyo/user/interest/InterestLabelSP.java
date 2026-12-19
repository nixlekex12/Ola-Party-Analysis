package com.yy.hiyo.user.interest;

import android.content.SharedPreferences;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class InterestLabelSP {

    @NotNull
    public static final InterestLabelSP a = null;

    @NotNull
    private static final j b = null;

    static {
        a = new InterestLabelSP();
        b = k.b(InterestLabelSP$mSP$2.INSTANCE);
    }

    private InterestLabelSP() {
    }

    private final SharedPreferences b() {
        return (SharedPreferences) b.getValue();
    }

    public final boolean a() {
        return b().getBoolean("key_has_chose_interest_label" + com.yy.appbase.account.b.n(), false);
    }

    public final boolean c() {
        return b().getBoolean("key_is_clicked_game_prefer_setting", false);
    }

    public final boolean d() {
        return b().getBoolean("key_is_clicked_mine_after_red_point", false);
    }

    public final boolean e() {
        return b().getBoolean("key_is_clicked_solo_show_setting", false);
    }

    public final boolean f() {
        return b().getBoolean("key_is_service_available" + com.yy.appbase.account.b.n(), false);
    }

    public final void g(boolean r3) {
        SharedPreferences.Editor r0 = b().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("key_is_clicked_game_prefer_setting", r3);
        r0.apply();
    }

    public final void h(boolean r3) {
        SharedPreferences.Editor r0 = b().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("key_is_clicked_solo_show_setting", r3);
        r0.apply();
    }

    public final void i(boolean r5) {
        SharedPreferences.Editor r0 = b().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("key_has_chose_interest_label" + com.yy.appbase.account.b.n(), r5);
        r0.apply();
    }

    public final void j(boolean r5) {
        SharedPreferences.Editor r0 = b().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("key_is_service_available" + com.yy.appbase.account.b.n(), r5);
        r0.apply();
    }
}
