package com.yy.hiyo.channel.plugins.game;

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
    private static volatile List<d> b;
    private static final Object c = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.game.a$a, reason: collision with other inner class name */
    class C1576a implements Comparator<d> {
        final /* synthetic */ a a;

        C1576a(a r1) {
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
        a = new d("channel-game", "bg_dezhoupoker_public_screen_default.png", "0ee3ee385fcae782ea9ea59e40ba224d", "https://o-static.ihago.net/cdyres/0ee3ee385fcae782ea9ea59e40ba224d/bg_dezhoupoker_public_screen_default.png", 0, 0);
        c = new Object();
        c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<d> getAllRes() {
        if (b != null) goto L15;
        Object r0 = c;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        List r1 = Arrays.asList(new d[]{a});     // Catch: Throwable -> L11
        Collections.sort(r1, new C1576a(this));     // Catch: Throwable -> L11
        b = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "channel-game";
    }
}
