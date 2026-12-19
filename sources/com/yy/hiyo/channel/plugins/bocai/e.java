package com.yy.hiyo.channel.plugins.bocai;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    public static final com.yy.hiyo.dyres.inner.d g = null;
    public static final com.yy.hiyo.dyres.inner.d h = null;
    public static final com.yy.hiyo.dyres.inner.d i = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> j;
    private static final Object k = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ e a;

        a(e r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("bocai", "first_chest.svga", "444458ef5be220ed8249e2449679b46a", "https://o-static.ihago.net/ctest/444458ef5be220ed8249e2449679b46a/first_chest.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("bocai", "four_chest.svga", "59160bf37bef180ebf8d988f359a7627", "https://o-static.ihago.net/ctest/59160bf37bef180ebf8d988f359a7627/four_chest.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("bocai", "gift_to_gold_1.svga", "14e9a966c7ca3c31d8b553e0316dafff", "https://o-static.ihago.net/ctest/14e9a966c7ca3c31d8b553e0316dafff/gift_to_gold_1.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("bocai", "gift_to_gold_2.svga", "d8a76786c5db1e52c6cd6401c08a1298", "https://o-static.ihago.net/ctest/d8a76786c5db1e52c6cd6401c08a1298/gift_to_gold_2.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("bocai", "gift_to_gold_3.svga", "c1b9591f6c6cb3ddc94a4b2b9e91e6d9", "https://o-static.ihago.net/ctest/c1b9591f6c6cb3ddc94a4b2b9e91e6d9/gift_to_gold_3.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("bocai", "gold_absorb.svga", "ab981201c4f6c68fe9acf1c34209f22c", "https://o-static.ihago.net/ctest/ab981201c4f6c68fe9acf1c34209f22c/gold_absorb.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("bocai", "second_chest.svga", "02a74daf637f22d9a5f85c5957db7083", "https://o-static.ihago.net/ctest/02a74daf637f22d9a5f85c5957db7083/second_chest.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("bocai", "third_chest.svga", "69fcab753ad8b42e43767bc26afb5a41", "https://o-static.ihago.net/ctest/69fcab753ad8b42e43767bc26afb5a41/third_chest.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("bocai", "winner_ribbon.svga", "875c9348b8999335107daeda6111a3c5", "https://o-static.ihago.net/ctest/875c9348b8999335107daeda6111a3c5/winner_ribbon.svga", 0, 0);
        k = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new e());
    }

    private e() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (j != null) goto L15;
        Object r0 = k;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (j != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        j = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return j;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "bocai";
    }
}
