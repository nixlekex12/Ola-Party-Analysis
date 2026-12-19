package com.yy.hiyo.matchlist;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> d;
    private static final Object e = null;

    /* JADX INFO: renamed from: com.yy.hiyo.matchlist.a$a, reason: collision with other inner class name */
    class C2079a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2079a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("match-list", "ani_mask_match.svga", "0f2b45f7f5a49dbaabe7707e5b2dbdc5", "https://o-static.ihago.net/cdyres/0f2b45f7f5a49dbaabe7707e5b2dbdc5/ani_mask_match.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("match-list", "ani_nearby_match.svga", "00f5028f48c3d5574c0671f7199302df", "https://o-static.ihago.net/cdyres/00f5028f48c3d5574c0671f7199302df/ani_nearby_match.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("match-list", "ani_soul_match.svga", "94b7262e213b5468807a1e4c7c19088e", "https://o-static.ihago.net/cdyres/94b7262e213b5468807a1e4c7c19088e/ani_soul_match.svga", 0, 0);
        e = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (d != null) goto L15;
        Object r0 = e;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2079a(this));     // Catch: Throwable -> L11
        d = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "match-list";
    }
}
