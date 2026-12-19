package com.yy.hiyo.coins;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    public static final com.yy.hiyo.dyres.inner.d g = null;
    public static final com.yy.hiyo.dyres.inner.d h = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> i;
    private static final Object j = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ h a;

        a(h r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("coins", "coins_new_guide_1.png", "3688bcc3257156665ddfc160305bfe00", "https://o-static.ihago.net/ctest/3688bcc3257156665ddfc160305bfe00/coins_new_guide_1.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("coins", "coins_new_guide_2.png", "7d144849b91e7778d6ee45f7e5f5fa3d", "https://o-static.ihago.net/ctest/7d144849b91e7778d6ee45f7e5f5fa3d/coins_new_guide_2.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("coins", "coins_new_guide_title.png", "0d76f88b89d48c23f1b06c78eb43a82c", "https://o-static.ihago.net/ctest/0d76f88b89d48c23f1b06c78eb43a82c/coins_new_guide_title.png", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("coins", "ico_coins_new_guide_bg.png", "2e67dcef1a6d5f17c8873164f0364423", "https://o-static.ihago.net/ctest/2e67dcef1a6d5f17c8873164f0364423/ico_coins_new_guide_bg.png", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("coins", "icon_gamecoins_desk_1.webp", "2bd0fcdcf1b5f52275c218b09e1a3354", "https://o-static.ihago.net/cdyres/2bd0fcdcf1b5f52275c218b09e1a3354/icon_gamecoins_desk_1.webp", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("coins", "icon_gamecoins_desk_2.webp", "a79029914f8b8185fb7e5d82aa2a1f09", "https://o-static.ihago.net/cdyres/a79029914f8b8185fb7e5d82aa2a1f09/icon_gamecoins_desk_2.webp", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("coins", "icon_gamecoins_desk_land_1.webp", "7c252ad86e2bf6eb457abffdd74bf571", "https://o-static.ihago.net/cdyres/7c252ad86e2bf6eb457abffdd74bf571/icon_gamecoins_desk_land_1.webp", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("coins", "icon_gamecoins_desk_land_2.webp", "6c843c5c9066b195f9cf7e8acb57f8a2", "https://o-static.ihago.net/cdyres/6c843c5c9066b195f9cf7e8acb57f8a2/icon_gamecoins_desk_land_2.webp", 0, 0);
        j = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new h());
    }

    private h() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (i != null) goto L15;
        Object r0 = j;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (i != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        i = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return i;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "coins";
    }
}
