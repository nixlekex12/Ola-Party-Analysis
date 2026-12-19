package com.yy.hiyo.channel.plugins.chat;

import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements n {
    public static final d a = null;
    public static final d b = null;
    private static volatile List<d> c;
    private static final Object d = null;

    class a implements Comparator<d> {
        final /* synthetic */ c a;

        a(c r1) {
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
        a = new d("chat", "chat_theme_act_pulbish_icon.png", "65ad7be2e0a8042d666e6384243b1036", "https://o-static.ihago.net/cdyres/65ad7be2e0a8042d666e6384243b1036/chat_theme_act_pulbish_icon.png", 0, 0);
        b = new d("chat", "chat_theme_upgrade_panel_bg.png", "b10473d58d66de0040b5cc0ad2dd82de", "https://o-static.ihago.net/cdyres/b10473d58d66de0040b5cc0ad2dd82de/chat_theme_upgrade_panel_bg.png", 0, 0);
        d = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new c());
    }

    private c() {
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
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        c = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "chat";
    }
}
