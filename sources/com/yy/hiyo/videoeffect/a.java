package com.yy.hiyo.videoeffect;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    public static final com.yy.hiyo.dyres.inner.d g = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> h;
    private static final Object i = null;

    /* JADX INFO: renamed from: com.yy.hiyo.videoeffect.a$a, reason: collision with other inner class name */
    class C2429a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2429a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("videoeffect", "model0.vnmodel", "ab0b83f746d1037d684557fa8f53d4ad", "https://o-static.ihago.net/ctest/ab0b83f746d1037d684557fa8f53d4ad/model0.vnmodel", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("videoeffect", "model1.vnmodel", "07826704d8d8804878b244380fbef3c7", "https://o-static.ihago.net/ctest/07826704d8d8804878b244380fbef3c7/model1.vnmodel", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("videoeffect", "model2.vnmodel", "873bfa3a16b8f0636e35b46a82f348cb", "https://o-static.ihago.net/ctest/873bfa3a16b8f0636e35b46a82f348cb/model2.vnmodel", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("videoeffect", "model3.vnmodel", "76e0f6cd7786643f3a2158394167e052", "https://o-static.ihago.net/ctest/76e0f6cd7786643f3a2158394167e052/model3.vnmodel", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("videoeffect", "model4.vnmodel", "241fe9e2d10bdf0e7154ecb6a44c88a2", "https://o-static.ihago.net/ctest/241fe9e2d10bdf0e7154ecb6a44c88a2/model4.vnmodel", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("videoeffect", "model5.vnmodel", "dc579796c2346f3313a0ba22a2ae0016", "https://o-static.ihago.net/ctest/dc579796c2346f3313a0ba22a2ae0016/model5.vnmodel", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("videoeffect", "model6.vnmodel", "a15fc6325b40854d633228ee36b06c60", "https://o-static.ihago.net/ctest/a15fc6325b40854d633228ee36b06c60/model6.vnmodel", 0, 0);
        i = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    public static final void a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (h != null) goto L15;
        Object r0 = i;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (h != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2429a(this));     // Catch: Throwable -> L11
        h = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return h;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "videoeffect";
    }
}
