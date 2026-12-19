package com.yy.game.module.matchgame.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static String b;

    @NotNull
    private static String c;

    static {
        a = new a();
        b = "";
        c = "";
    }

    private a() {
    }

    private final String a(int r2) {
        if (r2 == 11) goto L14;
        switch(r2) {
            case 0: goto L13;
            case 1: goto L12;
            case 2: goto L11;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            default: goto L5;
        };
    L5:
        return "unknown error";
    L6:
        return "error_no_uid";
    L7:
        return "error_full";
    L8:
        return "error_maintaining";
    L9:
        return "error_not_game";
    L10:
        return "load_game_time_out";
    L11:
        return "cancel";
    L12:
        return "error";
    L13:
        return "success";
    L14:
        return "download_fail";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void c(a r0, String r1, Map r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = j0.h();
    L5:
        r0.b(r1, r2);
    }

    private final void d(String r3, String r4, long r5, String r7, boolean r8, String r9) {
        Pair[] r0 = new Pair[8];
        r0[0] = o.a("gid", r3);
        r0[1] = o.a("match_type", r4);
        r0[2] = o.a("uid", String.valueOf(com.yy.appbase.account.b.n()));
        r0[3] = o.a("other_uid", String.valueOf(r5));
        r0[4] = o.a("pk_challenge_game_session_id", r7);
        if (r8 == false) goto L5;
        String r6 = "1";
    L6:
        r0[5] = o.a("is_success", r6);
        r0[6] = o.a("fail_reason", r9);
        r0[7] = o.a(CrashHianalyticsData.TIME, String.valueOf(System.currentTimeMillis()));
        b("pk_challenge_match_info", j0.k(r0));
        return;
    L5:
        r6 = "-1";
        goto L6
    }

    public final void b(@NotNull String r3, @NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r3, "funId");
        Intrinsics.checkNotNullParameter(r4, "params");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133185").e(r3).p("activity_id", c).p(CrashHianalyticsData.TIME, String.valueOf(System.currentTimeMillis())).p("gid", b).q(r4));
    }

    public final void e(@NotNull String r10, long r11, @NotNull String r13, int r14) {
        Intrinsics.checkNotNullParameter(r10, "gid");
        Intrinsics.checkNotNullParameter(r13, "pkId");
        d(r10, "", r11, r13, false, a(r14));
    }

    public final void f(@NotNull String r10, @NotNull String r11, long r12, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r10, "gid");
        Intrinsics.checkNotNullParameter(r11, "matchType");
        Intrinsics.checkNotNullParameter(r14, "pkId");
        d(r10, r11, r12, r14, true, "");
    }

    public final void g(@NotNull String r4, boolean r5, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r4, "pkGameResult");
        Intrinsics.checkNotNullParameter(r6, "pkId");
        b("pk_challnge_result_page_show", j0.k(new Pair[]{o.a("gid", b), o.a("uid", String.valueOf(com.yy.appbase.account.b.n())), o.a("pk_game_result", r4), o.a("is_promotion", String.valueOf(r5)), o.a("other_uid", String.valueOf(r7)), o.a("pk_challenge_game_session_id", r6)}));
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        c = r2;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        b = r2;
    }
}
