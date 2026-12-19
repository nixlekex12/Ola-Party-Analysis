package com.yy.hiyo.ktvtool;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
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
    private static volatile List<com.yy.hiyo.dyres.inner.d> l;
    private static final Object m = null;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.a$a, reason: collision with other inner class name */
    class C1980a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1980a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("ktvtool", "bg_ktv_singing.svga", "6fccda5eefa4fdcd2fa905ab0c499125", "https://o-static.ihago.net/cdyres/6fccda5eefa4fdcd2fa905ab0c499125/bg_ktv_singing.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_3d_guide_finger.svga", "6573b404d5fd991540f923d3fd8c99b2", "https://o-static.ihago.net/cdyres/6573b404d5fd991540f923d3fd8c99b2/ktv_3d_guide_finger.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_3d_guide_finger_right.svga", "52fcf6db2359f562316c5f349f0f1248", "https://o-static.ihago.net/cdyres/52fcf6db2359f562316c5f349f0f1248/ktv_3d_guide_finger_right.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_ending_clap.svga", "5b1aed9052dfeea4b0380660a1c4cc77", "https://o-static.ihago.net/cdyres/5b1aed9052dfeea4b0380660a1c4cc77/ktv_ending_clap.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_panel_bg.svga", "c2956bc7f9cf893f8080594b4dc2e4c8", "https://o-static.ihago.net/cdyres/c2956bc7f9cf893f8080594b4dc2e4c8/ktv_panel_bg.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_popular_icon.svga", "6435922408b2690551048280858ece54", "https://o-static.ihago.net/cdyres/6435922408b2690551048280858ece54/ktv_popular_icon.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_popular_scan_default.svga", "79ed75866b8ca44c870535f18d28e4c6", "https://o-static.ihago.net/cdyres/79ed75866b8ca44c870535f18d28e4c6/ktv_popular_scan_default.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_popular_top_light_scan.svga", "4b9afde8f7083db82a1f22b6aeba4652", "https://o-static.ihago.net/cdyres/4b9afde8f7083db82a1f22b6aeba4652/ktv_popular_top_light_scan.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_popular_top_scan_default.svga", "f37c70ac9c8a6e3ed2f7d85d7bfc8926", "https://o-static.ihago.net/cdyres/f37c70ac9c8a6e3ed2f7d85d7bfc8926/ktv_popular_top_scan_default.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("ktvtool", "ktv_sound_note.svga", "2763a1b57492b3f89c9303da41b956b0", "https://o-static.ihago.net/cdyres/2763a1b57492b3f89c9303da41b956b0/ktv_sound_note.svga", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("ktvtool", "radio_ktv_mini.svga", "816798fc11b666ef063917ab24856068", "https://o-static.ihago.net/cdyres/816798fc11b666ef063917ab24856068/radio_ktv_mini.svga", 0, 0);
        m = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (l != null) goto L15;
        Object r0 = m;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (l != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k});     // Catch: Throwable -> L11
        Collections.sort(r1, new C1980a(this));     // Catch: Throwable -> L11
        l = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return l;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "ktvtool";
    }
}
