package com.duowan.hiyo.soloshow;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> c;
    private static final Object d = null;

    /* JADX INFO: renamed from: com.duowan.hiyo.soloshow.a$a, reason: collision with other inner class name */
    class C0280a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C0280a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("soloshow", "solo_show_page_loading.svga", "8773df21dccd65d6866bf092ad775eac", "https://o-static.ihago.net/cdyres/8773df21dccd65d6866bf092ad775eac/solo_show_page_loading.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("soloshow", "soloshow_page_new_loading.svga", "13b1384eb24abd35791488720035e991", "https://o-static.ihago.net/cdyres/13b1384eb24abd35791488720035e991/soloshow_page_new_loading.svga", 0, 0);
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
        Collections.sort(r1, new C0280a(this));     // Catch: Throwable -> L11
        c = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "soloshow";
    }
}
