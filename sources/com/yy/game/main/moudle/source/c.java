package com.yy.game.main.moudle.source;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    public final void b(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "cancel_download_click").p("game_id", r4));
    }

    public final void c(@Nullable String r4, boolean r5) {
        if (r5 == false) goto L4;
        String r6 = "1";
    L5:
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "cancel_download_popup_click").p("game_id", r4).p("popup_button_type", r6));
        return;
    L4:
        r6 = "0";
        goto L5
    }

    public final void d(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "download_button_click").p("game_id", r4));
    }

    public final void e(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", "game_update_show").p("game_id", r4).p("update_status", r5).p("esource_anagement_sources", r6));
    }
}
