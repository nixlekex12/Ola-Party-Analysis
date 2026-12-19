package com.yy.hiyo.match_game;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> b;
    private static final Object c = null;

    /* JADX INFO: renamed from: com.yy.hiyo.match_game.a$a, reason: collision with other inner class name */
    class C2075a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2075a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("match-game", "bg_matching.svga", "6c9976f792c7d8a6329c2282a382a648", "https://o-static.ihago.net/cdyres/6c9976f792c7d8a6329c2282a382a648/bg_matching.svga", 0, 0);
        c = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (b != null) goto L15;
        Object r0 = c;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2075a(this));     // Catch: Throwable -> L11
        b = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "match-game";
    }
}
