package com.yy.hiyo.channel.plugins.innerpk;

import com.yy.hiyo.dyres.inner.c;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements n {
    public static final d a = null;
    public static final d b = null;
    private static volatile List<d> c;
    private static final Object d = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.innerpk.a$a, reason: collision with other inner class name */
    class C1588a implements Comparator<d> {
        final /* synthetic */ a a;

        C1588a(a r1) {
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
        a = new d("audio-innerpk", "icon_inner_pk_blue_win.png", "f0554b56884eb12b9ba532d4b15a1038", "https://o-static.ihago.net/ctest/f0554b56884eb12b9ba532d4b15a1038/icon_inner_pk_blue_win.png", 0, 0);
        b = new d("audio-innerpk", "icon_inner_pk_red_win_bg.png", "e479c6e1cb416941690b4475c47dea32", "https://o-static.ihago.net/ctest/e479c6e1cb416941690b4475c47dea32/icon_inner_pk_red_win_bg.png", 0, 0);
        d = new Object();
        c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<d> getAllRes() {
        if (c != null) goto L15;
        Object r0 = d;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        List r1 = Arrays.asList(new d[]{a, b});     // Catch: Throwable -> L11
        Collections.sort(r1, new C1588a(this));     // Catch: Throwable -> L11
        c = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "audio-innerpk";
    }
}
