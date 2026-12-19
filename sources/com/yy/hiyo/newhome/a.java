package com.yy.hiyo.newhome;

import com.yy.hiyo.dyres.inner.c;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements n {
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    public static final d d = null;
    public static final d e = null;
    public static final d f = null;
    private static volatile List<d> g;
    private static final Object h = null;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.a$a, reason: collision with other inner class name */
    class C2188a implements Comparator<d> {
        final /* synthetic */ a a;

        C2188a(a r1) {
            this.a = r1;
        }

        public int a(d r3, d r4) {
            return Long.compare(r3.e(), r4.e());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(d r1, d r2) {
            return a(r1, r2);
        }
    }

    static {
        a = new d("newhome", "bg_rate_friend.webp", "df65ed11c29200c65e6dba65b2171b34", "https://o-static.ihago.net/cdyres/df65ed11c29200c65e6dba65b2171b34/bg_rate_friend.webp", 0, 0);
        b = new d("newhome", "bg_rate_game.webp", "f1d1bffde6c64e2ca3b228a7e70c0c5c", "https://o-static.ihago.net/cdyres/f1d1bffde6c64e2ca3b228a7e70c0c5c/bg_rate_game.webp", 0, 0);
        c = new d("newhome", "bg_rate_voice_room.webp", "795e6835d9b788b82a9b4841cf319cfe", "https://o-static.ihago.net/cdyres/795e6835d9b788b82a9b4841cf319cfe/bg_rate_voice_room.webp", 0, 0);
        d = new d("newhome", "v5_footer_loading.svga", "22e9921c8b9df3246fbf84c2d7d9e156", "https://o-static.ihago.net/cdyres/22e9921c8b9df3246fbf84c2d7d9e156/v5_footer_loading.svga", 0, 0);
        e = new d("newhome", "v5_header_pull.svga", "a3f22a0c5261854a2e771a4c405c5a41", "https://o-static.ihago.net/cdyres/a3f22a0c5261854a2e771a4c405c5a41/v5_header_pull.svga", 0, 0);
        f = new d("newhome", "v5_header_release.svga", "32a01aa56a5f87e752e541efbec7c5e6", "https://o-static.ihago.net/cdyres/32a01aa56a5f87e752e541efbec7c5e6/v5_header_release.svga", 0, 0);
        h = new Object();
        c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<d> getAllRes() {
        if (g != null) goto L15;
        Object r0 = h;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (g != null) goto L9;
        List r1 = Arrays.asList(new d[]{a, b, c, d, e, f});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2188a(this));     // Catch: Throwable -> L11
        g = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return g;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "newhome";
    }
}
