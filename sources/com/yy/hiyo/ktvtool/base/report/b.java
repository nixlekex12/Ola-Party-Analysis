package com.yy.hiyo.ktvtool.base.report;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final com.yy.yylite.commonbase.hiido.a d() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60129485");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final void e(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    public final void a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "popularity_stage_ent_click");
    }

    public final void b(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "sound_control_btn_click");
    }

    public final void c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "sound_control_list_quality_click");
    }

    public final void f(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "popularity_degrade_current_month_show");
    }

    public final void g(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "popularity_degrade_last_month_show");
    }

    public final void h(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "popularity_result_page_show");
    }

    public final void i(@NotNull String r3, int r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r6 = d().p("room_id", r3).p("cg_grade", String.valueOf(r4)).p("cur_singer_uid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n            .put…r_singer_uid\", \"$singer\")");
        e(r6, "popularity_stage_cg_show");
    }

    public final void j(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "popularity_stage_ent_show");
    }

    public final void k(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "popularity_upgrade_page_show");
    }

    public final void l(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.yylite.commonbase.hiido.a r4 = d().p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event()\n            .put(\"room_id\", cid)");
        e(r4, "sound_control_btn_show");
    }
}
