package com.yy.hiyo.game.audio;

import com.yy.base.utils.p1;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.audio.b$b, reason: collision with other inner class name */
    private static class C1820b {
        static b a;

        static {
            a = new b(null);
        }
    }

    private b() {
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static b b() {
        return C1820b.a;
    }

    public boolean a(PKGameAudioInfo r3) {
        if (r3 != null) goto L5;
    L12:
        return false;
    L5:
        if (p1.E(r3.url) == true) goto L12;
        String r4 = com.yy.hiyo.game.audio.a.b(r3.url);
        if (p1.E(r4) == false) goto L11;
        return false;
    L11:
        return new File(r4).exists();
    }
}
