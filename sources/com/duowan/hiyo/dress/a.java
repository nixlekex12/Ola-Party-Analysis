package com.duowan.hiyo.dress;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> f;
    private static final Object g = null;

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.a$a, reason: collision with other inner class name */
    class C0265a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C0265a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("dress", "dress_product_intro_banner_bg1_min_card.png", "fb720a25e8c79bbc475cca0019be7771", "https://o-static.ihago.net/cdyres/fb720a25e8c79bbc475cca0019be7771/dress_product_intro_banner_bg1_min_card.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("dress", "dress_product_intro_banner_bg2_persion_bg.png", "ef0b7e243e96018dac10d997ed0f80f8", "https://o-static.ihago.net/cdyres/ef0b7e243e96018dac10d997ed0f80f8/dress_product_intro_banner_bg2_persion_bg.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("dress", "dress_product_intro_banner_bg3_room.png", "7819badbe7ec21296e7d2c431efd4ce0", "https://o-static.ihago.net/cdyres/7819badbe7ec21296e7d2c431efd4ce0/dress_product_intro_banner_bg3_room.png", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("dress", "dress_product_intro_banner_bg4_im.png", "cff7bbacc727327b720f4299f0f25835", "https://o-static.ihago.net/cdyres/cff7bbacc727327b720f4299f0f25835/dress_product_intro_banner_bg4_im.png", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("dress", "dress_product_intro_banner_bg5_game.png", "ed96c927845797548303f8dab56fb071", "https://o-static.ihago.net/cdyres/ed96c927845797548303f8dab56fb071/dress_product_intro_banner_bg5_game.png", 0, 0);
        g = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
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
        Collections.sort(r1, new C0265a(this));     // Catch: Throwable -> L11
        f = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return f;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "dress";
    }
}
