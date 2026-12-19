package com.yy.hiyo.channel.plugins.cp;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> e;
    private static final Object f = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ d a;

        a(d r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("cp", "cp_heart_floating.svga", "829721fc2ad5cec97cafdd36f7ddd738", "https://o-static.ihago.net/cdyres/829721fc2ad5cec97cafdd36f7ddd738/cp_heart_floating.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("cp", "cp_heart_wave.svga", "7b3ed83629b47f949ff29df7bc87e1de", "https://o-static.ihago.net/cdyres/7b3ed83629b47f949ff29df7bc87e1de/cp_heart_wave.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("cp", "cp_progress.svga", "15c7aba7e1822c6a9368322e9855efe6", "https://o-static.ihago.net/cdyres/15c7aba7e1822c6a9368322e9855efe6/cp_progress.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("cp", "cp_theme_bg.svga", "71b7669d01fa6fa87a5d60e4fb7a4a54", "https://o-static.ihago.net/cdyres/71b7669d01fa6fa87a5d60e4fb7a4a54/cp_theme_bg.svga", 0, 0);
        f = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new d());
    }

    private d() {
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
        return "cp";
    }
}
