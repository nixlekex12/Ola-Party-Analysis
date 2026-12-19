package com.inmobi.media;

import android.media.MediaPlayer;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g9 extends MediaPlayer {

    @NotNull
    public static final a d = null;

    @NotNull
    public static final Object e = null;

    @Nullable
    public static g9 f;
    public static int g;
    public int a;
    public int b;

    @Nullable
    public g9 c;

    public static final class a {
        public a() {
        }

        @NotNull
        public final g9 a() {
            Object r0 = g9.e;
            monitor-enter(r0);
            g9 r1 = g9.f;     // Catch: Throwable -> L12
            if (r1 != null) goto L9;
            monitor-exit(r0);
            return new g9();
        L9:
            g9.f = r1.c;     // Catch: Throwable -> L12
            r1.c = null;     // Catch: Throwable -> L12
            g9.g--;     // Catch: Throwable -> L12
            monitor-exit(r0);
            return r1;
        L12:
            th = move-exception;
            throw th;
        }
    }

    static {
        d = new a();
        e = new Object();
    }

    public g9() {
    }

    public final void a() {
        if (3 != this.a) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        Object r1 = e;
        monitor-enter(r1);
        int r2 = g;     // Catch: Throwable -> L16
        if (r2 >= 5) goto L13;
        this.c = f;     // Catch: Throwable -> L16
        f = this;     // Catch: Throwable -> L16
        g = r2 + 1;     // Catch: Throwable -> L16
    L13:
        Unit r3 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r1);
        return;
    L16:
        th = move-exception;
        throw th;
    L5:
        r0 = false;
        goto L6
    }
}
