package com.yy.hiyo.channel.component.familyluckybag;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "location");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086793").p("function_id", "fortune_bag_countdown_animation_click").p("pg_location", r4));
    }

    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "location");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086793").p("function_id", "fortune_bag_countdown_animation_show").p("pg_location", r4));
    }

    public final void c(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "location");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086793").p("function_id", "fortune_bag_streamer_animation_click").p("pg_location", r4));
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "location");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086793").p("function_id", "fortune_bag_streamer_animation_show").p("pg_location", r4));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("30012054").p("function_id", "blessing_bag_get_click").p("get_entry", r4));
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "status");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("30012054").p("function_id", "blessing_bag_get_click").p("get_status", r4));
    }
}
