package com.yy.hiyo.channel.plugins.party3d.ad;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    public final void a() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "treasure_entrance_click"));
    }

    public final void b(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gesture_exchange_success_expose").p("gesture_id", r4).p("room_id", r5));
    }

    public final void c(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "prop_button_click").p("prop_id", r4).p("room_id", r5));
    }

    public final void d(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "prop_button_success_expose").p("prop_id", r4).p("room_id", r5));
    }

    public final void e(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "seat_exchange_success_expose").p("seat_id", r4).p("room_id", r5));
    }
}
