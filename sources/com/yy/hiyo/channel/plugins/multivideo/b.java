package com.yy.hiyo.channel.plugins.multivideo;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> c;
    private static final Object d = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ b a;

        a(b r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("multivideo", "multi_video_main_page_loading.svga", "ffd5e5d52f5dcc36315859e6e110c257", "https://o-static.ihago.net/ctest/ffd5e5d52f5dcc36315859e6e110c257/multi_video_main_page_loading.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("multivideo", "multi_video_main_page_video_tip", "8ec17aa8e227ab74ede1f406ef16d38a", "https://o-static.ihago.net/ctest/8ec17aa8e227ab74ede1f406ef16d38a/multi_video_main_page_video_tip", 0, 0);
        d = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new b());
    }

    private b() {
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
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        c = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "multivideo";
    }
}
