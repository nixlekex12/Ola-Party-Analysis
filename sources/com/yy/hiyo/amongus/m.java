package com.yy.hiyo.amongus;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> e;
    private static final Object f = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ m a;

        a(m r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("amongus", "among_us_match_avatar.svga", "db9ef91b8479f6b899266f391dacce6c", "https://o-static.ihago.net/ctest/db9ef91b8479f6b899266f391dacce6c/among_us_match_avatar.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("amongus", "among_us_match_bg.svga", "f5bf834c2a1af333291ac5ceb20bf984", "https://o-static.ihago.net/ctest/f5bf834c2a1af333291ac5ceb20bf984/among_us_match_bg.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("amongus", "among_us_match_finger.svga", "c050bf9194cf4d52412ad5ac314ad817", "https://o-static.ihago.net/ctest/c050bf9194cf4d52412ad5ac314ad817/among_us_match_finger.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("amongus", "among_us_matching.svga", "afcb139cf06df289a7043b050734f3f1", "https://o-static.ihago.net/ctest/afcb139cf06df289a7043b050734f3f1/among_us_matching.svga", 0, 0);
        f = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new m());
    }

    private m() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (e != null) goto L15;
        Object r0 = f;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        e = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "amongus";
    }
}
