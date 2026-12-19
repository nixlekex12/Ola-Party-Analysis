package com.duowan.hiyo.dress.base;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> g;
    private static final Object h = null;

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.base.a$a, reason: collision with other inner class name */
    class C0266a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C0266a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("dress-base", "dress_collect_cancel.svga", "48a718b9d458fb381ec51e3a8956573c", "https://o-static.ihago.net/cdyres/48a718b9d458fb381ec51e3a8956573c/dress_collect_cancel.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("dress-base", "dress_collect_success.svga", "4374b1443284592ac70af0f50110a7ec", "https://o-static.ihago.net/cdyres/4374b1443284592ac70af0f50110a7ec/dress_collect_success.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("dress-base", "dress_guide_long_click.svga", "df645e9c020c15a7de74ec886e6e4d20", "https://o-static.ihago.net/cdyres/df645e9c020c15a7de74ec886e6e4d20/dress_guide_long_click.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("dress-base", "dress_guide_long_click_right.svga", "2fe1c430340dec5a1eea867c4e5e8955", "https://o-static.ihago.net/cdyres/2fe1c430340dec5a1eea867c4e5e8955/dress_guide_long_click_right.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("dress-base", "party_3d_guide_finger.svga", "6573b404d5fd991540f923d3fd8c99b2", "https://o-static.ihago.net/cdyres/6573b404d5fd991540f923d3fd8c99b2/party_3d_guide_finger.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("dress-base", "party_3d_guide_finger_right.svga", "52fcf6db2359f562316c5f349f0f1248", "https://o-static.ihago.net/cdyres/52fcf6db2359f562316c5f349f0f1248/party_3d_guide_finger_right.svga", 0, 0);
        h = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (g != null) goto L15;
        Object r0 = h;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (g != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f});     // Catch: Throwable -> L11
        Collections.sort(r1, new C0266a(this));     // Catch: Throwable -> L11
        g = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return g;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "dress-base";
    }
}
