package com.yy.hiyo.channel.plugins.micup;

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
    private static volatile List<com.yy.hiyo.dyres.inner.d> l;
    private static final Object m = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.micup.a$a, reason: collision with other inner class name */
    class C1592a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1592a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_audience_recognizing.svga", "0d5f63e7853d74225820d6ac1d5e5b52", "https://o-static.ihago.net/ctest/0d5f63e7853d74225820d6ac1d5e5b52/mic_up_audience_recognizing.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_audience_singing.svga", "37708a366ec1ee9c01decce3131925ac", "https://o-static.ihago.net/ctest/37708a366ec1ee9c01decce3131925ac/mic_up_audience_singing.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_btn_count_down.svga", "19c81af9c6e94220bc2b012195a2b566", "https://o-static.ihago.net/ctest/19c81af9c6e94220bc2b012195a2b566/mic_up_btn_count_down.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_count_down.svga", "9945616bf334040a02df998372992e87", "https://o-static.ihago.net/cdyres/9945616bf334040a02df998372992e87/mic_up_count_down.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_heart_break.svga", "2d79bc14073a56c5ee7293a0665b0d24", "https://o-static.ihago.net/ctest/2d79bc14073a56c5ee7293a0665b0d24/mic_up_heart_break.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_out.svga", "04a3afd4a53147a0b04b75489fd178b2", "https://o-static.ihago.net/ctest/04a3afd4a53147a0b04b75489fd178b2/mic_up_out.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_recognizing_btn.svga", "63248ea7ecddc55e674c45686326da86", "https://o-static.ihago.net/ctest/63248ea7ecddc55e674c45686326da86/mic_up_recognizing_btn.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_sing_fail.svga", "de87c645b39728489ca4f05806e09005", "https://o-static.ihago.net/ctest/de87c645b39728489ca4f05806e09005/mic_up_sing_fail.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("micup", "mic_up_sing_success.svga", "12e5d0d9984766baaa62a37a668fd3fd", "https://o-static.ihago.net/ctest/12e5d0d9984766baaa62a37a668fd3fd/mic_up_sing_success.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("micup", "micup_plus_one.svga", "26ea83d6a46cd143d3bcc13c71cb8329", "https://o-static.ihago.net/ctest/26ea83d6a46cd143d3bcc13c71cb8329/micup_plus_one.svga", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("micup", "micup_singing.svga", "1ddacd3756a3d3349fab462147d7bc8f", "https://o-static.ihago.net/ctest/1ddacd3756a3d3349fab462147d7bc8f/micup_singing.svga", 0, 0);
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
        Collections.sort(r1, new C1592a(this));     // Catch: Throwable -> L11
        l = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return l;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "micup";
    }
}
