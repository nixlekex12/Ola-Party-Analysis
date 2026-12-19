package com.yy.hiyo.game.framework;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> g;
    private static final Object h = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        public int a(com.yy.hiyo.dyres.inner.d r3, com.yy.hiyo.dyres.inner.d r4) {
            return Long.compare(r3.e(), r4.e());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.hiyo.dyres.inner.d r1, com.yy.hiyo.dyres.inner.d r2) {
            return a(r1, r2);
        }
    }

    static {
        a = new com.yy.hiyo.dyres.inner.d("game-framework", "ar_bg_yellow.jpg", "977555b856666be131095cbd0f3d6e42", "https://o-static.ihago.net/cdyres/977555b856666be131095cbd0f3d6e42/ar_bg_yellow.jpg", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("game-framework", "bg_support_rank_game.png", "4623ee255342896daeb3fe265ff430ba", "https://o-static.ihago.net/cdyres/4623ee255342896daeb3fe265ff430ba/bg_support_rank_game.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("game-framework", "common_game_loading_bg.png", "5a3a1bd1ccecb27d280045a48cfaedf9", "https://o-static.ihago.net/cdyres/5a3a1bd1ccecb27d280045a48cfaedf9/common_game_loading_bg.png", 1, 0);
        d = new com.yy.hiyo.dyres.inner.d("game-framework", "game_loading.svga", "5936caa73ad962c5a30665a1ae9f972c", "https://o-static.ihago.net/ctest/5936caa73ad962c5a30665a1ae9f972c/game_loading.svga", 1, 0);
        e = new com.yy.hiyo.dyres.inner.d("game-framework", "poker_game_loading_bg.png", "3a0c034ab609515d996f9ff88ecd2a21", "https://o-static.ihago.net/cdyres/3a0c034ab609515d996f9ff88ecd2a21/poker_game_loading_bg.png", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("game-framework", "room_game_loading.svga", "147b04072339a864eccb327d435b9b61", "https://o-static.ihago.net/ctest/147b04072339a864eccb327d435b9b61/room_game_loading.svga", 0, 0);
        h = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new f());
    }

    private f() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (g != null) goto L15;
        Object r0 = h;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (g != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        g = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return g;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "game-framework";
    }
}
