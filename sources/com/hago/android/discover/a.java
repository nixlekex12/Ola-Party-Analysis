package com.hago.android.discover;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> e;
    private static final Object f = null;

    /* JADX INFO: renamed from: com.hago.android.discover.a$a, reason: collision with other inner class name */
    class C0389a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C0389a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("discover", "svga_discover_chat_room.svga", "d29764b8dcd6b359d1b7fa22462fc9fa", "https://o-static.ihago.net/cdyres/d29764b8dcd6b359d1b7fa22462fc9fa/svga_discover_chat_room.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("discover", "svga_discover_ktv_room.svga", "afc20fa0203543c2cecb7adc6589b5d1", "https://o-static.ihago.net/cdyres/afc20fa0203543c2cecb7adc6589b5d1/svga_discover_ktv_room.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("discover", "svga_discover_new_match_anim.svga", "f35c0b9bb1d83f32f123d8ba31bbb3fe", "https://o-static.ihago.net/cdyres/f35c0b9bb1d83f32f123d8ba31bbb3fe/svga_discover_new_match_anim.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("discover", "svga_discover_pick_me_room.svga", "807bbeef6c8dc4f8aa40073edd019614", "https://o-static.ihago.net/cdyres/807bbeef6c8dc4f8aa40073edd019614/svga_discover_pick_me_room.svga", 0, 0);
        f = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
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
        Collections.sort(r1, new C0389a(this));     // Catch: Throwable -> L11
        e = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "discover";
    }
}
