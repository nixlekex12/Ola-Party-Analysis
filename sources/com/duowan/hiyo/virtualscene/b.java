package com.duowan.hiyo.virtualscene;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> d;
    private static final Object e = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ b a;

        a(b r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("virtualscene", "game_loading_3d.webp", "adc2b3802beee67520a45097df4405e9", "https://o-static.ihago.net/cdyres/adc2b3802beee67520a45097df4405e9/game_loading_3d.webp", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("virtualscene", "party_3d_download_loading.svga", "86a7c52330589f49ca172b4b1ec0e2f9", "https://o-static.ihago.net/cdyres/86a7c52330589f49ca172b4b1ec0e2f9/party_3d_download_loading.svga", 1, 0);
        c = new com.yy.hiyo.dyres.inner.d("virtualscene", "virtual_game_loading.svga", "9b1aaff8e70a7327e230ec4910320bda", "https://o-static.ihago.net/cdyres/9b1aaff8e70a7327e230ec4910320bda/virtual_game_loading.svga", 0, 0);
        e = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new b());
    }

    private b() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (d != null) goto L15;
        Object r0 = e;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        d = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "virtualscene";
    }
}
