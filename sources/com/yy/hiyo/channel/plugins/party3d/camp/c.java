package com.yy.hiyo.channel.plugins.party3d.camp;

import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static String b;

    static {
        a = new c();
        b = "";
    }

    private c() {
    }

    public final void a(@Nullable String r3, @Nullable String r4) {
        h("football_select_expose", j0.k(new Pair[]{o.a("game_id", r3), o.a("room_id", r4)}));
    }

    public final void b(@Nullable String r3, @Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "scoreStr");
        h("football_score_reset", j0.k(new Pair[]{o.a("game_id", r3), o.a("room_id", r4), o.a("football_score_reset_type", "2"), o.a("football_score_reset_resuit", r5)}));
    }

    @NotNull
    public final String c() {
        return b;
    }

    public final void d(@Nullable String r3, @Nullable String r4, boolean r5, boolean r6, int r7, int r8) {
        Pair[] r0 = new Pair[6];
        r0[0] = o.a("game_id", r3);
        r0[1] = o.a("room_id", r4);
        String r9 = "2";
        if (r5 == false) goto L5;
        Object r10 = "2";
    L6:
        r0[2] = o.a("goal_type", r10);
        if (r6 == false) goto L9;
        r9 = "1";
    L9:
        r0[3] = o.a("goal_whether_contest", r9);
        r0[4] = o.a("goal_user_all_number", String.valueOf(r7));
        r0[5] = o.a("goal_user_same_number", String.valueOf(r8));
        h("football_goal", j0.k(r0));
        return;
    L5:
        r10 = "1";
        goto L6
    }

    public final void e(@Nullable String r3, @Nullable String r4, boolean r5, boolean r6) {
        Pair[] r0 = new Pair[5];
        r0[0] = o.a("game_id", r3);
        r0[1] = o.a("room_id", r4);
        String r7 = "2";
        if (r5 == false) goto L5;
        Object r8 = "2";
    L6:
        r0[2] = o.a("select_team", r8);
        if (r6 == false) goto L9;
        r7 = "1";
    L9:
        r0[3] = o.a("select_result", r7);
        r0[4] = o.a("football_session_id", b);
        h("football_select_ok", j0.k(r0));
        return;
    L5:
        r8 = "1";
        goto L6
    }

    public final void f(@Nullable String r3, @Nullable String r4) {
        h("football_quit", j0.k(new Pair[]{o.a("game_id", r3), o.a("room_id", r4), o.a("football_session_id", b)}));
    }

    public final void g(@NotNull String r2, @NotNull String r3, @Nullable Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        Intrinsics.checkNotNullParameter(r3, "eventId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(r3).e(r2).q(r4));
    }

    public final void h(@NotNull String r2, @Nullable Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        g(r2, "20028823", r3);
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        b = r2;
    }
}
