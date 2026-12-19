package com.yy.hiyo.channel.plugins.party3d;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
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

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.a$a, reason: collision with other inner class name */
    class C1606a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1606a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("party3d", "ad_act.svga", "a65a45ad193bef496d9b5da7181dc718", "https://o-static.ihago.net/cdyres/a65a45ad193bef496d9b5da7181dc718/ad_act.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("party3d", "bg_level_upgrade_1.webp", "991344ba7e2fd0d2decc063c4934cef5", "https://o-static.ihago.net/cdyres/991344ba7e2fd0d2decc063c4934cef5/bg_level_upgrade_1.webp", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("party3d", "bg_level_upgrade_2.webp", "aa33480cb564ba82e7ed2067453bcf48", "https://o-static.ihago.net/cdyres/aa33480cb564ba82e7ed2067453bcf48/bg_level_upgrade_2.webp", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("party3d", "bg_level_upgrade_3.webp", "9c598ed3eb1f72d7a3493a43db305578", "https://o-static.ihago.net/cdyres/9c598ed3eb1f72d7a3493a43db305578/bg_level_upgrade_3.webp", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("party3d", "bg_level_upgrade_4.webp", "9f202ee8ca42b1409abe62b825d73997", "https://o-static.ihago.net/cdyres/9f202ee8ca42b1409abe62b825d73997/bg_level_upgrade_4.webp", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("party3d", "camp_football_goal_anim.svga", "fbd20ab5d55fb14ee8536d26a31932d5", "https://o-static.ihago.net/cdyres/fbd20ab5d55fb14ee8536d26a31932d5/camp_football_goal_anim.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("party3d", "ktv3d_popular_swipe_light.svga", "5de166ae111298deecf0a177f4aa20a0", "https://o-static.ihago.net/cdyres/5de166ae111298deecf0a177f4aa20a0/ktv3d_popular_swipe_light.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("party3d", "ktv3d_popular_top.svga", "e6ff63d9a7301fed3859640130a22113", "https://o-static.ihago.net/cdyres/e6ff63d9a7301fed3859640130a22113/ktv3d_popular_top.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("party3d", "ktv3d_popular_top_upgrade.svga", "86ff40ded286db418090f50b703f6955", "https://o-static.ihago.net/cdyres/86ff40ded286db418090f50b703f6955/ktv3d_popular_top_upgrade.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("party3d", "ktv3d_popular_twinklight.svga", "d6f6836e4586284cd2d97a4b242b5e39", "https://o-static.ihago.net/cdyres/d6f6836e4586284cd2d97a4b242b5e39/ktv3d_popular_twinklight.svga", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("party3d", "newloading_party_3d_download_loading.svga", "86a7c52330589f49ca172b4b1ec0e2f9", "https://o-static.ihago.net/cdyres/86a7c52330589f49ca172b4b1ec0e2f9/newloading_party_3d_download_loading.svga", 0, 0);
        l = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_box.svga", "acf605ba5c1a8723879373df518bbff7", "https://o-static.ihago.net/cdyres/acf605ba5c1a8723879373df518bbff7/party_3d_box.svga", 0, 0);
        m = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_enter_room_guide_one.svga", "63ed44cef94d94293eae84976a00dc47", "https://o-static.ihago.net/cdyres/63ed44cef94d94293eae84976a00dc47/party_3d_enter_room_guide_one.svga", 0, 0);
        n = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_enter_room_guide_three.svga", "b2ca610cde89567344b68e16a2952a39", "https://o-static.ihago.net/cdyres/b2ca610cde89567344b68e16a2952a39/party_3d_enter_room_guide_three.svga", 0, 0);
        o = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_enter_room_guide_two.svga", "9ea43b7cf7b05213390c7943f6a0024b", "https://o-static.ihago.net/cdyres/9ea43b7cf7b05213390c7943f6a0024b/party_3d_enter_room_guide_two.svga", 0, 0);
        p = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_lv1_box.svga", "1c53265f82aa2e3348be72c12b0f4b4c", "https://o-static.ihago.net/cdyres/1c53265f82aa2e3348be72c12b0f4b4c/party_3d_lv1_box.svga", 0, 0);
        q = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_lv_change_bg.svga", "a0174436dda10755871b999d68dedfb6", "https://o-static.ihago.net/cdyres/a0174436dda10755871b999d68dedfb6/party_3d_lv_change_bg.svga", 0, 0);
        r = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_rocket_bg.svga", "09d1ed489beb266ee3242ca79ba1fee5", "https://o-static.ihago.net/cdyres/09d1ed489beb266ee3242ca79ba1fee5/party_3d_rocket_bg.svga", 0, 0);
        s = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_room_level_up.svga", "4d1863aba8429e9b19ce00e70372119c", "https://o-static.ihago.net/cdyres/4d1863aba8429e9b19ce00e70372119c/party_3d_room_level_up.svga", 0, 0);
        t = new com.yy.hiyo.dyres.inner.d("party3d", "party_3d_send_dress_guide.svga", "e375ddd9f90c465c7f230f40db52dc93", "https://o-static.ihago.net/cdyres/e375ddd9f90c465c7f230f40db52dc93/party_3d_send_dress_guide.svga", 0, 0);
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
        Collections.sort(r1, new C1606a(this));     // Catch: Throwable -> L11
        u = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return u;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "party3d";
    }
}
