package com.yy.hiyo.im.session;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> f;
    private static final Object g = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ f a;

        a(f r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("im-session", "discovery_channel_guide.svga", "fb7d77261ec2256d4eb9f8a42ffddf10", "https://o-static.ihago.net/cdyres/fb7d77261ec2256d4eb9f8a42ffddf10/discovery_channel_guide.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("im-session", "im_channel_has_party.svga", "cbe14b290ca858825295cc16b2e1b4e5", "https://o-static.ihago.net/cdyres/cbe14b290ca858825295cc16b2e1b4e5/im_channel_has_party.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("im-session", "im_drag_channel_guide.svga", "b60a9c4a571d79864624d11805d88ab5", "https://o-static.ihago.net/cdyres/b60a9c4a571d79864624d11805d88ab5/im_drag_channel_guide.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("im-session", "layout_im_guide_channel_double_click.svga", "e0d26bea021e9b3fcad1ab2bc8b34648", "https://o-static.ihago.net/cdyres/e0d26bea021e9b3fcad1ab2bc8b34648/layout_im_guide_channel_double_click.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("im-session", "red_loading_bubble.svga", "fcd9845f3750ebe0ba3d03275a0ae4b1", "https://o-static.ihago.net/cdyres/fcd9845f3750ebe0ba3d03275a0ae4b1/red_loading_bubble.svga", 0, 0);
        g = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new f());
    }

    private f() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (f != null) goto L15;
        Object r0 = g;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (f != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        f = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return f;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "im-session";
    }
}
