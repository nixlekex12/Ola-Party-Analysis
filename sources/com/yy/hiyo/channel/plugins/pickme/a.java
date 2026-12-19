package com.yy.hiyo.channel.plugins.pickme;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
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
    public static final com.yy.hiyo.dyres.inner.d u = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> v;
    private static final Object w = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.a$a, reason: collision with other inner class name */
    class C1616a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1616a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("pickme", "ico_pick_me_annouce.webp", "d986b406a8e861fb5c0d0f9f6f2c28ec", "https://o-static.ihago.net/ctest/d986b406a8e861fb5c0d0f9f6f2c28ec/ico_pick_me_annouce.webp", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("pickme", "ico_pick_me_rules.webp", "404242ef2d008cc7649b392696abdc24", "https://o-static.ihago.net/ctest/404242ef2d008cc7649b392696abdc24/ico_pick_me_rules.webp", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv1_batch2.mp4", "77bbc13ffb0c74fabe6a5f9da9229c87", "https://o-static.ihago.net/cdyres/77bbc13ffb0c74fabe6a5f9da9229c87/pick_me_match_lv1_batch2.mp4", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv1_bg.mp4", "f9049aa8213609442c2bc10b358c7ae7", "https://o-static.ihago.net/cdyres/f9049aa8213609442c2bc10b358c7ae7/pick_me_match_lv1_bg.mp4", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv2_batch2.mp4", "ff81ef7d757c92f244b07609e04f6696", "https://o-static.ihago.net/cdyres/ff81ef7d757c92f244b07609e04f6696/pick_me_match_lv2_batch2.mp4", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv2_bg.mp4", "32fcc3a808ed8c6d5429729632a2940d", "https://o-static.ihago.net/cdyres/32fcc3a808ed8c6d5429729632a2940d/pick_me_match_lv2_bg.mp4", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv3_batch2.mp4", "f17fc8b1c06724dd520ed9c3a2dca01c", "https://o-static.ihago.net/cdyres/f17fc8b1c06724dd520ed9c3a2dca01c/pick_me_match_lv3_batch2.mp4", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv3_bg.mp4", "96653a6dea2012c35ee7ce2ba870fb1d", "https://o-static.ihago.net/cdyres/96653a6dea2012c35ee7ce2ba870fb1d/pick_me_match_lv3_bg.mp4", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv4_batch2.mp4", "fddabc28eeebce5230fd524c610fbbde", "https://o-static.ihago.net/cdyres/fddabc28eeebce5230fd524c610fbbde/pick_me_match_lv4_batch2.mp4", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("pickme", "pick_me_match_lv4_bg.mp4", "0971954e89964c953e9c32bd307d65ba", "https://o-static.ihago.net/cdyres/0971954e89964c953e9c32bd307d65ba/pick_me_match_lv4_bg.mp4", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("pickme", "pickme_picked.svga", "dd71ea38c5b0648bb8f0c92724bfa979", "https://o-static.ihago.net/ctest/dd71ea38c5b0648bb8f0c92724bfa979/pickme_picked.svga", 0, 0);
        l = new com.yy.hiyo.dyres.inner.d("pickme", "pickme_result.svga", "736d6a82c23ddcc5ebbe26f28642f256", "https://o-static.ihago.net/ctest/736d6a82c23ddcc5ebbe26f28642f256/pickme_result.svga", 0, 0);
        m = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_1.svga", "9a0fd332ea7257b2cd694ba853e73b78", "https://o-static.ihago.net/ctest/9a0fd332ea7257b2cd694ba853e73b78/sv_pick_me_match_1.svga", 0, 0);
        n = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_1_old.svga", "04228efa4f8872313bac3c9041064a7f", "https://o-static.ihago.net/ctest/04228efa4f8872313bac3c9041064a7f/sv_pick_me_match_1_old.svga", 0, 0);
        o = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_2.svga", "529ce33ea4d37b8f9f104b75c0e3fde4", "https://o-static.ihago.net/ctest/529ce33ea4d37b8f9f104b75c0e3fde4/sv_pick_me_match_2.svga", 0, 0);
        p = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_2_old.svga", "632e924de9f11ede3f2b03f61e1cc18e", "https://o-static.ihago.net/ctest/632e924de9f11ede3f2b03f61e1cc18e/sv_pick_me_match_2_old.svga", 0, 0);
        q = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_3.svga", "b3cd6deb23a09631d10fbd853c07534d", "https://o-static.ihago.net/ctest/b3cd6deb23a09631d10fbd853c07534d/sv_pick_me_match_3.svga", 0, 0);
        r = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_3_old.svga", "b5b57d3eb03469d43006ecc777f4d998", "https://o-static.ihago.net/ctest/b5b57d3eb03469d43006ecc777f4d998/sv_pick_me_match_3_old.svga", 0, 0);
        s = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_4.svga", "90b6c25f413b44eff51a46133ddf5509", "https://o-static.ihago.net/ctest/90b6c25f413b44eff51a46133ddf5509/sv_pick_me_match_4.svga", 0, 0);
        t = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_5.svga", "3ecfca03ad137d5b6842d9c1b957ce1c", "https://o-static.ihago.net/ctest/3ecfca03ad137d5b6842d9c1b957ce1c/sv_pick_me_match_5.svga", 0, 0);
        u = new com.yy.hiyo.dyres.inner.d("pickme", "sv_pick_me_match_6.svga", "b6067dbaef092244cbab7109a9eea39e", "https://o-static.ihago.net/ctest/b6067dbaef092244cbab7109a9eea39e/sv_pick_me_match_6.svga", 0, 0);
        w = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (v != null) goto L15;
        Object r0 = w;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (v != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u});     // Catch: Throwable -> L11
        Collections.sort(r1, new C1616a(this));     // Catch: Throwable -> L11
        v = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return v;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "pickme";
    }
}
