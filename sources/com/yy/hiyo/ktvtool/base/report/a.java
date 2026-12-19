package com.yy.hiyo.ktvtool.base.report;

import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void s(a r0, String r1, String r2, Map r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.q(r1, r2, r3);
    }

    public final void a(@Nullable String r5, @Nullable String r6, boolean r7, boolean r8) {
        Pair[] r0 = new Pair[4];
        String r1 = "1";
        if (r7 == false) goto L5;
        Object r9 = "1";
    L6:
        r0[0] = o.a("user_identity", r9);
        if (r8 == true) goto L10;
        r1 = "2";
    L10:
        r0[1] = o.a("panel_state", r1);
        r0[2] = o.a("room_id", r5);
        r0[3] = o.a("game_id", r6);
        r("song_board_expose", j0.k(r0));
        return;
    L5:
        r9 = "2";
        goto L6
    }

    public final void b(@Nullable String r3, @Nullable String r4) {
        r("musi_mode_adjust_click", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void c(@Nullable String r3, @Nullable String r4) {
        r("reduce_scree_click", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void d(@Nullable String r3, @Nullable String r4) {
        r("down_stage_click", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void e(@Nullable String r3, @Nullable String r4) {
        r("down_stage_ensure_click", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void f(@Nullable String r3, @Nullable String r4) {
        r("down_stage_ensure_expose", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void g(@Nullable String r3, @Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "modeId");
        r("mode_adjust", j0.k(new Pair[]{o.a("module_id", r5), o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void h(@Nullable String r3, @Nullable String r4) {
        r("choose_song_stage", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void i(@Nullable String r3, @Nullable String r4, boolean r5) {
        Pair[] r0 = new Pair[3];
        if (r5 == false) goto L5;
        String r6 = "1";
    L6:
        r0[0] = o.a("switch_click_type", r6);
        r0[1] = o.a("room_id", r3);
        r0[2] = o.a("game_id", r4);
        r("ears_back_click", j0.k(r0));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public final void j(@Nullable String r3, @Nullable String r4, boolean r5) {
        Pair[] r0 = new Pair[3];
        if (r5 == false) goto L5;
        String r6 = "1";
    L6:
        r0[0] = o.a("switch_click_type", r6);
        r0[1] = o.a("room_id", r3);
        r0[2] = o.a("game_id", r4);
        r("mute_click", j0.k(r0));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public final void k(@Nullable String r3, @Nullable String r4) {
        r("choose_song_left", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void l(@Nullable String r3, @Nullable String r4) {
        r("choose_song_board", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void m() {
        s(this, "popularity_progress_bar_click", "60131029", null, 4, null);
    }

    public final void n() {
        s(this, "popularity_list_button_click", "60131029", null, 4, null);
    }

    public final void o(@Nullable String r3, @Nullable String r4) {
        r("start_button_click", j0.k(new Pair[]{o.a("room_id", r3), o.a("game_id", r4)}));
    }

    public final void p(@Nullable String r3, @Nullable String r4, boolean r5) {
        Pair[] r0 = new Pair[3];
        if (r5 == false) goto L5;
        String r6 = "1";
    L6:
        r0[0] = o.a("switch_click_type", r6);
        r0[1] = o.a("room_id", r3);
        r0[2] = o.a("game_id", r4);
        r("volume_adjust_click", j0.k(r0));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public final void q(@NotNull String r2, @NotNull String r3, @Nullable Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        Intrinsics.checkNotNullParameter(r3, "eventId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(r3).e(r2).q(r4));
    }

    public final void r(@NotNull String r2, @Nullable Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        q(r2, "20028823", r3);
    }
}
