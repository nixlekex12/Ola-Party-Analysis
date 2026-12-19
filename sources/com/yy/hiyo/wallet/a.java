package com.yy.hiyo.wallet;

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
    public static final com.yy.hiyo.dyres.inner.d g = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> h;
    private static final Object i = null;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.a$a, reason: collision with other inner class name */
    class C2440a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2440a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("wallet", "bg_lucky_gift_win.png", "09716218e8b1c7009044b6cae1966def", "https://o-static.ihago.net/ctest/09716218e8b1c7009044b6cae1966def/bg_lucky_gift_win.png", 1, 0);
        b = new com.yy.hiyo.dyres.inner.d("wallet", "combo_normal.svga", "51d21c5af6476fdaf525345544331697", "https://o-static.ihago.net/ctest/51d21c5af6476fdaf525345544331697/combo_normal.svga", 1, 0);
        c = new com.yy.hiyo.dyres.inner.d("wallet", "combo_press.svga", "1144dd4683cca2d9992c71eddca74403", "https://o-static.ihago.net/ctest/1144dd4683cca2d9992c71eddca74403/combo_press.svga", 1, 0);
        d = new com.yy.hiyo.dyres.inner.d("wallet", "floating_window_transition.svga", "1905016b4f30b7660a51bfc1487cb86a", "https://o-static.ihago.net/cdyres/1905016b4f30b7660a51bfc1487cb86a/floating_window_transition.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("wallet", "gift_appear_halo.svga", "3ae9989ef68ff56e604965184d252607", "https://o-static.ihago.net/ctest/3ae9989ef68ff56e604965184d252607/gift_appear_halo.svga", 1, 0);
        f = new com.yy.hiyo.dyres.inner.d("wallet", "gift_effect.svga", "7c60a9c1575800594ed65a2b200bb2d9", "https://o-static.ihago.net/ctest/7c60a9c1575800594ed65a2b200bb2d9/gift_effect.svga", 1, 0);
        g = new com.yy.hiyo.dyres.inner.d("wallet", "red_pocket_miss.svga", "aed4af9f442f11ae512ddc1ebdaa6659", "https://o-static.ihago.net/cdyres/aed4af9f442f11ae512ddc1ebdaa6659/red_pocket_miss.svga", 0, 0);
        i = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    public static final void a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (h != null) goto L15;
        Object r0 = i;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (h != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2440a(this));     // Catch: Throwable -> L11
        h = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return h;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "wallet";
    }
}
