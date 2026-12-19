package com.yy.hiyo.plugintools;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    public static final com.yy.hiyo.dyres.inner.d g = null;
    public static final com.yy.hiyo.dyres.inner.d h = null;
    public static final com.yy.hiyo.dyres.inner.d i = null;
    public static final com.yy.hiyo.dyres.inner.d j = null;
    public static final com.yy.hiyo.dyres.inner.d k = null;
    public static final com.yy.hiyo.dyres.inner.d l = null;
    public static final com.yy.hiyo.dyres.inner.d m = null;
    public static final com.yy.hiyo.dyres.inner.d n = null;
    public static final com.yy.hiyo.dyres.inner.d o = null;
    public static final com.yy.hiyo.dyres.inner.d p = null;
    public static final com.yy.hiyo.dyres.inner.d q = null;
    public static final com.yy.hiyo.dyres.inner.d r = null;
    public static final com.yy.hiyo.dyres.inner.d s = null;
    public static final com.yy.hiyo.dyres.inner.d t = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> u;
    private static final Object v = null;

    /* JADX INFO: renamed from: com.yy.hiyo.plugintools.a$a, reason: collision with other inner class name */
    class C2228a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2228a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("plugintools", "bg_bomb_panel.png", "393cf5ee17d01104c1aaebba79b6f20d", "https://o-static.ihago.net/cdyres/393cf5ee17d01104c1aaebba79b6f20d/bg_bomb_panel.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("plugintools", "bg_bombo_dialog.png", "11ec8ced96fbce437dd74977931065f9", "https://o-static.ihago.net/cdyres/11ec8ced96fbce437dd74977931065f9/bg_bombo_dialog.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("plugintools", "bg_bud_redhead_cp_operate.png", "baeb240b193975515d6af993a9957dcf", "https://o-static.ihago.net/cdyres/baeb240b193975515d6af993a9957dcf/bg_bud_redhead_cp_operate.png", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("plugintools", "bg_bud_redhead_cp_result.png", "aa868a35caa871e2903d45066c8756a8", "https://o-static.ihago.net/cdyres/aa868a35caa871e2903d45066c8756a8/bg_bud_redhead_cp_result.png", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("plugintools", "bg_bud_redhead_operate.png", "625095f9a2131208ef44355d195ad067", "https://o-static.ihago.net/cdyres/625095f9a2131208ef44355d195ad067/bg_bud_redhead_operate.png", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("plugintools", "bg_bud_redhead_result.png", "4261b68f7e165059f1e1ebb6cc0fcc2a", "https://o-static.ihago.net/cdyres/4261b68f7e165059f1e1ebb6cc0fcc2a/bg_bud_redhead_result.png", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_bud_redhead_upgrade.png", "15b129e865f97bdf99c13fb0760b91bc", "https://o-static.ihago.net/cdyres/15b129e865f97bdf99c13fb0760b91bc/icon_bud_redhead_upgrade.png", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_budredhead_top.png", "9cdb09d137c968fb8f97609c9cb30ca0", "https://o-static.ihago.net/cdyres/9cdb09d137c968fb8f97609c9cb30ca0/icon_budredhead_top.png", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_recommend_top.png", "f3a9d09194e054c61e027af81d717eba", "https://o-static.ihago.net/cdyres/f3a9d09194e054c61e027af81d717eba/icon_recommend_top.png", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_seat_exmple.png", "d6b54ac17e5d73d9ebfae3a17bcf3474", "https://o-static.ihago.net/cdyres/d6b54ac17e5d73d9ebfae3a17bcf3474/icon_seat_exmple.png", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_seat_exmple_cp.png", "fd129613bbf397458b467f097566d4c0", "https://o-static.ihago.net/cdyres/fd129613bbf397458b467f097566d4c0/icon_seat_exmple_cp.png", 0, 0);
        l = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_throw_thunder_bg_max.png", "11295628ab245189112eefd0e4ac80cf", "https://o-static.ihago.net/cdyres/11295628ab245189112eefd0e4ac80cf/icon_throw_thunder_bg_max.png", 0, 0);
        m = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_throw_thunder_bg_min.png", "121860129731b7513de19ed188f6430d", "https://o-static.ihago.net/cdyres/121860129731b7513de19ed188f6430d/icon_throw_thunder_bg_min.png", 0, 0);
        n = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_throw_thunder_seat_exmple.png", "110f8140f213474404ca22282672d8e6", "https://o-static.ihago.net/cdyres/110f8140f213474404ca22282672d8e6/icon_throw_thunder_seat_exmple.png", 0, 0);
        o = new com.yy.hiyo.dyres.inner.d("plugintools", "icon_throw_thunder_top.png", "14dbb1c4d485a3f59fa634c5f6beb6e1", "https://o-static.ihago.net/cdyres/14dbb1c4d485a3f59fa634c5f6beb6e1/icon_throw_thunder_top.png", 0, 0);
        p = new com.yy.hiyo.dyres.inner.d("plugintools", "throw_thunder_anim_end.svga", "2319804da4a8d3aa65eae34c1921d614", "https://o-static.ihago.net/cdyres/2319804da4a8d3aa65eae34c1921d614/throw_thunder_anim_end.svga", 0, 0);
        q = new com.yy.hiyo.dyres.inner.d("plugintools", "throw_thunder_anim_last_time.svga", "92dfc85e699b2e82c4f9472838840b58", "https://o-static.ihago.net/cdyres/92dfc85e699b2e82c4f9472838840b58/throw_thunder_anim_last_time.svga", 0, 0);
        r = new com.yy.hiyo.dyres.inner.d("plugintools", "throw_thunder_anim_normal.svga", "c616fe80e510f5331c75d0b1bd8f0777", "https://o-static.ihago.net/cdyres/c616fe80e510f5331c75d0b1bd8f0777/throw_thunder_anim_normal.svga", 0, 0);
        s = new com.yy.hiyo.dyres.inner.d("plugintools", "throw_thunder_anim_seat_bg.svga", "8b652cb84a355eef2bfb923c37b09ae4", "https://o-static.ihago.net/cdyres/8b652cb84a355eef2bfb923c37b09ae4/throw_thunder_anim_seat_bg.svga", 0, 0);
        t = new com.yy.hiyo.dyres.inner.d("plugintools", "throw_thunder_result_bg.png", "46d777124c435495e0899ebeef8ef6c8", "https://o-static.ihago.net/cdyres/46d777124c435495e0899ebeef8ef6c8/throw_thunder_result_bg.png", 0, 0);
        v = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (u != null) goto L15;
        Object r0 = v;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (u != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2228a(this));     // Catch: Throwable -> L11
        u = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return u;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "plugintools";
    }
}
