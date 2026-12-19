package com.yy.hiyo.videorecord;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> c;
    private static final Object d = null;

    /* JADX INFO: renamed from: com.yy.hiyo.videorecord.a$a, reason: collision with other inner class name */
    class C2431a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2431a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("videorecord", "combine2.zip", "d4d643eadd93967b4f6bc1c8d49d5b0e", "https://o-static.ihago.net/ctest/d4d643eadd93967b4f6bc1c8d49d5b0e/combine2.zip", 1, 0);
        b = new com.yy.hiyo.dyres.inner.d("videorecord", "record_count_down.svga", "2d7a6aa43648d0fb2efe5f2d5773d397", "https://o-static.ihago.net/cdyres/2d7a6aa43648d0fb2efe5f2d5773d397/record_count_down.svga", 0, 0);
        d = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (c != null) goto L15;
        Object r0 = d;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2431a(this));     // Catch: Throwable -> L11
        c = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "videorecord";
    }
}
