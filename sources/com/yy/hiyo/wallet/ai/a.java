package com.yy.hiyo.wallet.ai;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r4, "state");
        Intrinsics.checkNotNullParameter(r5, "targetId");
        Intrinsics.checkNotNullParameter(r6, "remainNum");
        Intrinsics.checkNotNullParameter(r7, "source");
        Intrinsics.checkNotNullParameter(r8, "bagId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "shop_panel_buy_click").p("upgrade_state", r4).p("message_remain", r6).p("ai_character", r5).p("into_panel_source", r7).p("bag_id", r8));
    }

    public final void b(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "state");
        Intrinsics.checkNotNullParameter(r5, "targetId");
        Intrinsics.checkNotNullParameter(r6, "remainNum");
        Intrinsics.checkNotNullParameter(r7, "source");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "shop_panel_rule_entrance_click").p("into_panel_source", r7).p("upgrade_state", r4).p("message_remain", r6).p("ai_character", r5));
    }

    public final void c(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        Intrinsics.checkNotNullParameter(r5, "targetId");
        Intrinsics.checkNotNullParameter(r6, "remainNum");
        Intrinsics.checkNotNullParameter(r7, "source");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "rule_panel_show").p("into_panel_source", r7).p("upgrade_state", r4).p("message_remain", r6).p("ai_character", r5));
    }

    public final void d(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "state");
        Intrinsics.checkNotNullParameter(r5, "targetId");
        Intrinsics.checkNotNullParameter(r6, "remainNum");
        Intrinsics.checkNotNullParameter(r7, "source");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "shop_panel_show").p("upgrade_state", r4).p("message_remain", r6).p("ai_character", r5).p("into_panel_source", r7));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "plus_panel_close_click").p("ai_character", r4));
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "plus_panel_show").p("ai_character", r4));
    }
}
