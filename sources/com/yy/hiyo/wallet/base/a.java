package com.yy.hiyo.wallet.base;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> g;
    private static final Object h = null;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.a$a, reason: collision with other inner class name */
    class C2454a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2454a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("wallet-base", "bg_atm_recharge.png", "d85c648854ef574cd8f9cc474c621a4c", "https://o-static.ihago.net/cdyres/d85c648854ef574cd8f9cc474c621a4c/bg_atm_recharge.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("wallet-base", "icon_recharge_default_bg.png", "1e1e3eabda00236aa762e3b5cc0db589", "https://o-static.ihago.net/cdyres/1e1e3eabda00236aa762e3b5cc0db589/icon_recharge_default_bg.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("wallet-base", "prop_guide_finger.svga", "6573b404d5fd991540f923d3fd8c99b2", "https://o-static.ihago.net/cdyres/6573b404d5fd991540f923d3fd8c99b2/prop_guide_finger.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("wallet-base", "prop_left_guide_finger.svga", "52fcf6db2359f562316c5f349f0f1248", "https://o-static.ihago.net/cdyres/52fcf6db2359f562316c5f349f0f1248/prop_left_guide_finger.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("wallet-base", "room_gift_entrance.svga", "f3342e27ab5b79056ffb1933a6f85ffa", "https://o-static.ihago.net/cdyres/f3342e27ab5b79056ffb1933a6f85ffa/room_gift_entrance.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("wallet-base", "sv_channel_bottom_gift_box.svga", "b399cb035ae7ea0caf07766758fddd24", "https://o-static.ihago.net/ctest/b399cb035ae7ea0caf07766758fddd24/sv_channel_bottom_gift_box.svga", 0, 0);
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
        Collections.sort(r1, new C2454a(this));     // Catch: Throwable -> L11
        g = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return g;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "wallet-base";
    }
}
