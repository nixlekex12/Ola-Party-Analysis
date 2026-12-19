package com.yy.appbase.ui.widget.volume;

import android.media.AudioManager;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.q1;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static volatile int a = 100;
    private static g b;

    /* JADX INFO: renamed from: com.yy.appbase.ui.widget.volume.a$a, reason: collision with other inner class name */
    class RunnableC0781a implements Runnable {
        final /* synthetic */ int a;

        RunnableC0781a(int r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AudioManager r0 = a.e();
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = (int) ((((double) this.a) / 100.0d) * ((double) a.h()));
            m.o();
            r0.setStreamVolume(0, r1, 0);
            a.a(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;

        b(int r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AudioManager r0 = a.e();
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = (int) ((((double) this.a) / 100.0d) * ((double) a.f()));
            m.o();
            m.o();
            m.o();
            r0.setMode(0);
            r0.setStreamVolume(3, r1, 0);     // Catch: SecurityException -> L8
            return;
        L8:
            e = move-exception;
            m.e("PKGameVolumeModel", e);
        }
    }

    static {
    }

    static /* synthetic */ int a(int r0) {
        a = r0;
        return r0;
    }

    public static void b(int r1) {
        d(new b(r1));
    }

    public static void c(int r0, boolean r1) {
        d(new RunnableC0781a(r0));
    }

    private static void d(Runnable r3) {
        if (b != null) goto L5;
        b = u.h(500, false);
    L5:
        b.execute(r3);
    }

    @Nullable
    public static AudioManager e() {
        return q1.e(com.yy.base.g.b);
    }

    public static int f() {
        AudioManager r0 = e();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getStreamMaxVolume(3);
    }

    public static int g() {
        AudioManager r0 = e();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getStreamVolume(3);
    }

    public static int h() {
        AudioManager r0 = e();
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.getStreamMaxVolume(0);
    }

    public static int i() {
        AudioManager r0 = e();
        if (r0 != null) goto L5;
        return 0;
    L5:
        int r1 = r0.getStreamVolume(0);
        m.l("PKGameVolumeModel", "getPlayerVolume mPlayerVolume:%d,callVolume:%d", new Object[]{Integer.valueOf(a), Integer.valueOf(r1)});
        if (a != 0) goto L10;
        if (r1 > 1) goto L10;
        return 0;
    L10:
        if (a <= 0) goto L13;
        if (r1 != 0) goto L13;
        return 1;
    L13:
        return r1;
    }

    public static void j(int r0, int r1) {
    }
}
