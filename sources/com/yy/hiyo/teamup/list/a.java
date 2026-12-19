package com.yy.hiyo.teamup.list;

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

    /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.a$a, reason: collision with other inner class name */
    class C2349a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2349a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("teamup-list", "bg_matching_optimize_dialog.svga", "b72ed181dada4580a699e6d95f5db8ae", "https://o-static.ihago.net/cdyres/b72ed181dada4580a699e6d95f5db8ae/bg_matching_optimize_dialog.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("teamup-list", "welfare_center_entrance.svga", "ecb67ee684d538386d570139888d2c7a", "https://o-static.ihago.net/cdyres/ecb67ee684d538386d570139888d2c7a/welfare_center_entrance.svga", 0, 0);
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
        Collections.sort(r1, new C2349a(this));     // Catch: Throwable -> L11
        c = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "teamup-list";
    }
}
