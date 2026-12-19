package com.yy.hiyo.pk;

import com.yy.hiyo.dyres.inner.c;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements n {
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    public static final d d = null;
    public static final d e = null;
    public static final d f = null;
    public static final d g = null;
    public static final d h = null;
    public static final d i = null;
    public static final d j = null;
    public static final d k = null;
    public static final d l = null;
    public static final d m = null;
    public static final d n = null;
    public static final d o = null;
    public static final d p = null;
    public static final d q = null;
    public static final d r = null;
    private static volatile List<d> s;
    private static final Object t = null;

    /* JADX INFO: renamed from: com.yy.hiyo.pk.a$a, reason: collision with other inner class name */
    class C2208a implements Comparator<d> {
        final /* synthetic */ a a;

        C2208a(a r1) {
            this.a = r1;
        }

        public int a(d r3, d r4) {
            return Long.compare(r3.e(), r4.e());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(d r1, d r2) {
            return a(r1, r2);
        }
    }

    static {
        a = new d("pk", "lose_5s_v2.svga", "971a85603969143247e1814a4c47d6c0", "https://o-static.ihago.net/ctest/971a85603969143247e1814a4c47d6c0/lose_5s_v2.svga", 0, 0);
        b = new d("pk", "low_video_pk_progress_blue.svga", "d30ed3c48afd3a90951b51430d90bbea", "https://o-static.ihago.net/ctest/d30ed3c48afd3a90951b51430d90bbea/low_video_pk_progress_blue.svga", 0, 0);
        c = new d("pk", "low_video_pk_progress_red.svga", "e94aba35b9f8f38cf40497d17cf8ff3b", "https://o-static.ihago.net/ctest/e94aba35b9f8f38cf40497d17cf8ff3b/low_video_pk_progress_red.svga", 0, 0);
        d = new d("pk", "pk_last_20s.svga", "64c1081a0f39df40396051e354ed43bb", "https://o-static.ihago.net/ctest/64c1081a0f39df40396051e354ed43bb/pk_last_20s.svga", 0, 0);
        e = new d("pk", "pk_level_settlement_bg.png", "043d7f9d80cf3d07940e73cab6b317fc", "https://o-static.ihago.net/cdyres/043d7f9d80cf3d07940e73cab6b317fc/pk_level_settlement_bg.png", 0, 0);
        f = new d("pk", "pk_level_upgrade_bg_max.png", "18eb9a788f724cb25ca57ab613b1487f", "https://o-static.ihago.net/cdyres/18eb9a788f724cb25ca57ab613b1487f/pk_level_upgrade_bg_max.png", 0, 0);
        g = new d("pk", "pk_level_upgrade_bg_min.png", "73c4eb826067757343c92fdd11e6cf25", "https://o-static.ihago.net/cdyres/73c4eb826067757343c92fdd11e6cf25/pk_level_upgrade_bg_min.png", 0, 0);
        h = new d("pk", "pk_progress_left_direction.svga", "7d313f9563a0d141c1d8bda2160fc670", "https://o-static.ihago.net/cdyres/7d313f9563a0d141c1d8bda2160fc670/pk_progress_left_direction.svga", 0, 0);
        i = new d("pk", "pk_progress_left_direction_gift.svga", "f20f98b0bd9c45c519a4f6999d9e9609", "https://o-static.ihago.net/cdyres/f20f98b0bd9c45c519a4f6999d9e9609/pk_progress_left_direction_gift.svga", 0, 0);
        j = new d("pk", "pk_progress_left_direction_gift_low.svga", "197a39c55265eb7574bb8bb11618ea97", "https://o-static.ihago.net/cdyres/197a39c55265eb7574bb8bb11618ea97/pk_progress_left_direction_gift_low.svga", 0, 0);
        k = new d("pk", "pk_progress_right_direction.svga", "e2abb12d0d5058f999dbca160cc6fb6e", "https://o-static.ihago.net/cdyres/e2abb12d0d5058f999dbca160cc6fb6e/pk_progress_right_direction.svga", 0, 0);
        l = new d("pk", "pk_progress_right_direction_gift.svga", "50e2af2a862f0e036ebbd4d5dbb96f28", "https://o-static.ihago.net/cdyres/50e2af2a862f0e036ebbd4d5dbb96f28/pk_progress_right_direction_gift.svga", 0, 0);
        m = new d("pk", "pk_progress_right_direction_gift_low.svga", "00d78229406c1c25a898ffcc14ee562f", "https://o-static.ihago.net/cdyres/00d78229406c1c25a898ffcc14ee562f/pk_progress_right_direction_gift_low.svga", 0, 0);
        n = new d("pk", "start_2s_v2.svga", "c65fb60e578dc21b62a8756ce0493a8a", "https://o-static.ihago.net/ctest/c65fb60e578dc21b62a8756ce0493a8a/start_2s_v2.svga", 0, 0);
        o = new d("pk", "tie_5s_v2.svga", "f72df81b148e7f038a8485900f75a654", "https://o-static.ihago.net/ctest/f72df81b148e7f038a8485900f75a654/tie_5s_v2.svga", 0, 0);
        p = new d("pk", "video_pk_progress_blue.svga", "812bdcf45cc0bb19901a1276425b1e11", "https://o-static.ihago.net/ctest/812bdcf45cc0bb19901a1276425b1e11/video_pk_progress_blue.svga", 0, 0);
        q = new d("pk", "video_pk_progress_red.svga", "cf17a23b892135d606f554d27f6eeb53", "https://o-static.ihago.net/ctest/cf17a23b892135d606f554d27f6eeb53/video_pk_progress_red.svga", 0, 0);
        r = new d("pk", "win_5s_v2.svga", "dbea3bc9dc075d3ae751fd0938812445", "https://o-static.ihago.net/ctest/dbea3bc9dc075d3ae751fd0938812445/win_5s_v2.svga", 0, 0);
        t = new Object();
        c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<d> getAllRes() {
        if (s != null) goto L15;
        Object r0 = t;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (s != null) goto L9;
        List r1 = Arrays.asList(new d[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2208a(this));     // Catch: Throwable -> L11
        s = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return s;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "pk";
    }
}
