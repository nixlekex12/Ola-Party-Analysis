package com.yy.hiyo.channel.plugins.ktv;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> c;
    private static final Object d = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.ktv.a$a, reason: collision with other inner class name */
    class C1590a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1590a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("ktv", "ktv_popularity_upgrade_ribbon.svga", "0c91ab51a210efc8ea397e77960d7ae6", "https://o-static.ihago.net/cdyres/0c91ab51a210efc8ea397e77960d7ae6/ktv_popularity_upgrade_ribbon.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("ktv", "ktv_popularity_upgrade_sound_waves.svga", "496116d649a426c1f599451067b72490", "https://o-static.ihago.net/cdyres/496116d649a426c1f599451067b72490/ktv_popularity_upgrade_sound_waves.svga", 0, 0);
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
        Collections.sort(r1, new C1590a(this));     // Catch: Throwable -> L11
        c = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "ktv";
    }
}
