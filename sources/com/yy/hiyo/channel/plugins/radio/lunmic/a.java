package com.yy.hiyo.channel.plugins.radio.lunmic;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> g;
    private static final Object h = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.a$a, reason: collision with other inner class name */
    class C1631a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1631a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("lunmic", "icon_radio_bg_official.png", "a1c07517ab9e378fbe599cff526f561f", "https://o-static.ihago.net/ctest/a1c07517ab9e378fbe599cff526f561f/icon_radio_bg_official.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("lunmic", "icon_radio_bg_union.png", "24bc1ffcd4202550a580beabfe9ba2e6", "https://o-static.ihago.net/ctest/24bc1ffcd4202550a580beabfe9ba2e6/icon_radio_bg_union.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("lunmic", "labor_bg.png", "fafbfbc294c8026acbfed1b880b957dd", "https://o-static.ihago.net/ctest/fafbfbc294c8026acbfed1b880b957dd/labor_bg.png", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("lunmic", "labor_no_live.png", "1185832a4326e2e4fb23a87711bdb1ac", "https://o-static.ihago.net/ctest/1185832a4326e2e4fb23a87711bdb1ac/labor_no_live.png", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("lunmic", "official_bg.png", "0b03b01aa8c3cfbcc078590006a1e04b", "https://o-static.ihago.net/ctest/0b03b01aa8c3cfbcc078590006a1e04b/official_bg.png", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("lunmic", "official_no_live.png", "689a4b06a0ce4d8cebf010546c4e9970", "https://o-static.ihago.net/ctest/689a4b06a0ce4d8cebf010546c4e9970/official_no_live.png", 0, 0);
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
        Collections.sort(r1, new C1631a(this));     // Catch: Throwable -> L11
        g = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return g;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "lunmic";
    }
}
