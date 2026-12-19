package com.yy.hiyo.channel.module.endpage.hiido;

import com.yy.hiyo.channel.module.endpage.data.b;
import com.yy.hiyo.channel.module.endpage.data.d;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final void b(String r8, String r9, boolean r10, int r11, int r12, int r13, long r14, int r16, int r17, double r18, String r20, int r21, int r22, int r23, d r24) {
        if (r10 == false) goto L4;
        String r0 = "1";
    L5:
        int r1 = 0;
        if (r24 == null) goto L8;
        int r2 = r24.d();
    L9:
        if (r24 == null) goto L11;
        int r3 = r24.c();
    L12:
        if (r24 == null) goto L14;
        r1 = r24.e();
    L14:
        com.yy.yylite.commonbase.hiido.a r4 = c().p("function_id", "close_room_pg_show").p("gid", r8).p("room_id", r9).p("if_recommended", r0).p("audience_num", String.valueOf(r12)).p("new_fans_num", String.valueOf(r13)).p("gold_bear_num", String.valueOf(r14)).p("close_pg_enter", r20).p("audience_up_rate", String.valueOf(r16)).p("new_fans_up_rate", String.valueOf(r17)).p("gold_bear_up_rate", String.valueOf(r18)).p("all_server_time", String.valueOf(r11)).p("all_client_time", String.valueOf(r2)).p("video_server_time", String.valueOf(r22)).p("audio_server_time", String.valueOf(r23)).p("video_client_time", String.valueOf(r1)).p("audio_client_time", String.valueOf(r3));
        if (r21 < 0) goto L17;
        r4.p("level_id", String.valueOf(r21));
    L17:
        i.O(r4);
        return;
    L11:
        r3 = 0;
        goto L12
    L8:
        r2 = 0;
        goto L9
    L4:
        r0 = "2";
        goto L5
    }

    private final com.yy.yylite.commonbase.hiido.a c() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    public final void a(@NotNull String r19, @NotNull String r20, @NotNull b r21, @NotNull String r22, long r23, double r25, int r27) {
        Intrinsics.checkNotNullParameter(r19, "gid");
        Intrinsics.checkNotNullParameter(r20, "roomId");
        Intrinsics.checkNotNullParameter(r21, "endPageData");
        Intrinsics.checkNotNullParameter(r22, "closePgEnter");
        b(r19, r20, r21.i(), r21.k(), r21.d(), r21.f(), r23, r21.e(), r21.g(), r25, r22, r27, r21.n(), r21.c(), r21.h());
    }

    public final void d() {
        i.O(c().p("function_id", "close_room_pg_level_click"));
    }
}
