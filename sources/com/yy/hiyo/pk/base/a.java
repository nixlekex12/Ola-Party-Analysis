package com.yy.hiyo.pk.base;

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
    public static final d s = null;
    public static final d t = null;
    public static final d u = null;
    public static final d v = null;
    private static volatile List<d> w;
    private static final Object x = null;

    /* JADX INFO: renamed from: com.yy.hiyo.pk.base.a$a, reason: collision with other inner class name */
    class C2209a implements Comparator<d> {
        final /* synthetic */ a a;

        C2209a(a r1) {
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
        a = new d("pk-base", "audio_pk_blue_vs_red_bg.png", "8e9b1e7636094e4519f034040177e17a", "https://o-static.ihago.net/ctest/8e9b1e7636094e4519f034040177e17a/audio_pk_blue_vs_red_bg.png", 0, 0);
        b = new d("pk-base", "audio_pk_progress_light_v2.svga", "cdbc41aae8e16a7d2d92ab10e88ae3db", "https://o-static.ihago.net/ctest/cdbc41aae8e16a7d2d92ab10e88ae3db/audio_pk_progress_light_v2.svga", 0, 0);
        c = new d("pk-base", "audio_pk_red_vs_blue_bg.png", "9f3848127a28bb03ca99338c1c848b65", "https://o-static.ihago.net/ctest/9f3848127a28bb03ca99338c1c848b65/audio_pk_red_vs_blue_bg.png", 0, 0);
        d = new d("pk-base", "low_pk_progress_bg_blue.svga", "7abf3015e6cc937fcb53cbb6dfe40904", "https://o-static.ihago.net/ctest/7abf3015e6cc937fcb53cbb6dfe40904/low_pk_progress_bg_blue.svga", 0, 0);
        e = new d("pk-base", "low_pk_progress_bg_red.svga", "bb0860aec5b7eb529d9202d2374f2849", "https://o-static.ihago.net/ctest/bb0860aec5b7eb529d9202d2374f2849/low_pk_progress_bg_red.svga", 0, 0);
        f = new d("pk-base", "low_pk_progress_blue.svga", "35b4da116c5ce1093bd47d4c127eb305", "https://o-static.ihago.net/ctest/35b4da116c5ce1093bd47d4c127eb305/low_pk_progress_blue.svga", 0, 0);
        g = new d("pk-base", "low_pk_progress_head_blue.svga", "9f57ecbebdeb180913a1ce1e89a00c84", "https://o-static.ihago.net/ctest/9f57ecbebdeb180913a1ce1e89a00c84/low_pk_progress_head_blue.svga", 0, 0);
        h = new d("pk-base", "low_pk_progress_head_blue_and_red.svga", "064347384f5beeb0d747df409e3df913", "https://o-static.ihago.net/cdyres/064347384f5beeb0d747df409e3df913/low_pk_progress_head_blue_and_red.svga", 0, 0);
        i = new d("pk-base", "low_pk_progress_head_red.svga", "beb2555bf8b1e96007a341c78b449f41", "https://o-static.ihago.net/ctest/beb2555bf8b1e96007a341c78b449f41/low_pk_progress_head_red.svga", 0, 0);
        j = new d("pk-base", "low_pk_progress_red.svga", "c836e462dfb34d2ff497c7c1f6979153", "https://o-static.ihago.net/ctest/c836e462dfb34d2ff497c7c1f6979153/low_pk_progress_red.svga", 0, 0);
        k = new d("pk-base", "pk_add_gift.svga", "3fc9a29c7f754f866fbf72a9bf55ecac", "https://o-static.ihago.net/ctest/3fc9a29c7f754f866fbf72a9bf55ecac/pk_add_gift.svga", 0, 0);
        l = new d("pk-base", "pk_freeze_gift.svga", "9386266503ae63665b02bdf453323698", "https://o-static.ihago.net/ctest/9386266503ae63665b02bdf453323698/pk_freeze_gift.svga", 0, 0);
        m = new d("pk-base", "pk_freeze_gift_progress_bg.png", "7bf9293e6fba6a20dbc1922b10168fa0", "https://o-static.ihago.net/ctest/7bf9293e6fba6a20dbc1922b10168fa0/pk_freeze_gift_progress_bg.png", 0, 0);
        n = new d("pk-base", "pk_progress_bg_blue.svga", "8addac5f738f4ef3c9c75f5d6015b2e2", "https://o-static.ihago.net/ctest/8addac5f738f4ef3c9c75f5d6015b2e2/pk_progress_bg_blue.svga", 0, 0);
        o = new d("pk-base", "pk_progress_bg_red.svga", "033d301b61b5ed7477ba581e6bf181cf", "https://o-static.ihago.net/ctest/033d301b61b5ed7477ba581e6bf181cf/pk_progress_bg_red.svga", 0, 0);
        p = new d("pk-base", "pk_progress_blue.svga", "dc8d777804fe1811dc393bdc94df93c0", "https://o-static.ihago.net/ctest/dc8d777804fe1811dc393bdc94df93c0/pk_progress_blue.svga", 0, 0);
        q = new d("pk-base", "pk_progress_freeze_bg.svga", "e29ffc08a5bdfccb8cce133db4f944d0", "https://o-static.ihago.net/ctest/e29ffc08a5bdfccb8cce133db4f944d0/pk_progress_freeze_bg.svga", 0, 0);
        r = new d("pk-base", "pk_progress_head_blue.svga", "0a61d27b99febfa0b0079cdae1ab276b", "https://o-static.ihago.net/ctest/0a61d27b99febfa0b0079cdae1ab276b/pk_progress_head_blue.svga", 0, 0);
        s = new d("pk-base", "pk_progress_head_blue_and_red.svga", "68123f442fee750f3fe994b777d2eb73", "https://o-static.ihago.net/cdyres/68123f442fee750f3fe994b777d2eb73/pk_progress_head_blue_and_red.svga", 0, 0);
        t = new d("pk-base", "pk_progress_head_red.svga", "283f8c175fa73f8e2de08b7be307d879", "https://o-static.ihago.net/ctest/283f8c175fa73f8e2de08b7be307d879/pk_progress_head_red.svga", 0, 0);
        u = new d("pk-base", "pk_progress_red.svga", "a9e7ded6a1febc7eb84d39957e147556", "https://o-static.ihago.net/ctest/a9e7ded6a1febc7eb84d39957e147556/pk_progress_red.svga", 0, 0);
        v = new d("pk-base", "pk_reduce_gift_bg.svga", "10b83643e66212e7a0022f7713b57a52", "https://o-static.ihago.net/ctest/10b83643e66212e7a0022f7713b57a52/pk_reduce_gift_bg.svga", 0, 0);
        x = new Object();
        c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<d> getAllRes() {
        if (w != null) goto L15;
        Object r0 = x;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (w != null) goto L9;
        List r1 = Arrays.asList(new d[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2209a(this));     // Catch: Throwable -> L11
        w = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return w;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "pk-base";
    }
}
