package com.ycloud.audio;

import android.media.AudioTrack;
import android.os.Process;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    private AudioTrack a;
    private int b;
    private byte[] c;
    private byte[] d;
    private b e;
    private volatile boolean f;
    private volatile boolean g;
    Set<a> h;
    private int i;
    private int j;

    public interface a {
        int a(byte[] r1, int r2, int r3);
    }

    private class b extends Thread {
        final /* synthetic */ h a;

        b(h r2) {
            this.a = r2;
            super(com.yy.base.taskexecutor.hook.f.f("AudioTrackWrapperWorkThread", "\u200bcom.ycloud.audio.AudioTrackWrapper$WorkThread"));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-14);
            if (h.a(this.a) == true) goto L11;
            monitor-enter(this);
            h.c(this.a, false);     // Catch: Throwable -> L8
            monitor-exit(this);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        L11:
            h.d(this.a, false);
            h r0 = this.a;
            int r1 = h.g(r0, h.e(r0), (h.f(this.a) * 2) * 2, 0);
            h.i(this.a, 0);
            h.k(this.a, 0);
            if (r1 <= 0) goto L14;
            h.k(this.a, (h.l(this.a).write(h.e(this.a), 0, r1) / 2) / 2);
        L14:
            h.l(this.a).play();
            int r2 = 0;
            boolean r3 = false;
        L16:
            if (h.m(this.a) == true) goto L36;
            h r5 = this.a;
            h.i(r5, h.l(r5).getPlaybackHeadPosition());
            int r6 = h.j(this.a) - h.h(this.a);
            int r7 = h.f(this.a) - r6;
            int r8 = (r6 * 1000) / 44100;
            if (r7 < h.f(this.a)) goto L20;
            com.ycloud.toolbox.log.c.u("AudioTrackWrapper", "overrun " + h.j(this.a) + " : " + h.h(this.a));
            h r4 = this.a;
            h.k(r4, h.h(r4));
            r3 = true;
        L20:
            if (r7 >= 882) goto L28;
            if (r2 > 2) goto L28;
            Thread.sleep(20);     // Catch: InterruptedException -> L26
            r2 = r2 + 1;
        L26:
            e = move-exception;
            e.printStackTrace();
        L28:
            h r9 = this.a;
            int r10 = h.g(r9, h.e(r9), 3528, r8);
            if (r3 == false) goto L33;
            if (r10 > 0) goto L32;
            r10 = 3528;
            goto L33
        L32:
            r3 = false;
        L33:
            if (r10 <= 0) goto L35;
            int r11 = h.l(this.a).write(h.e(this.a), 0, 3528);
            h r12 = this.a;
            h.k(r12, h.j(r12) + ((r11 / 2) / 2));
        L35:
            r2 = 0;
            goto L16
        L36:
            h.b(this.a);
            monitor-enter(this);
            h.c(this.a, false);     // Catch: Throwable -> L41
            this.a.h.clear();     // Catch: Throwable -> L41
            monitor-exit(this);     // Catch: Throwable -> L41
            return;
        L41:
            th = move-exception;
            throw th;
        }
    }

    public h() {
        this.h = new HashSet();
    }

    static /* synthetic */ boolean a(h r0) {
        return r0.o();
    }

    static /* synthetic */ void b(h r0) {
        r0.q();
    }

    static /* synthetic */ boolean c(h r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ boolean d(h r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ byte[] e(h r0) {
        return r0.c;
    }

    static /* synthetic */ int f(h r0) {
        return r0.b;
    }

    static /* synthetic */ int g(h r0, byte[] r1, int r2, int r3) {
        return r0.p(r1, r2, r3);
    }

    static /* synthetic */ int h(h r0) {
        return r0.j;
    }

    static /* synthetic */ int i(h r0, int r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ int j(h r0) {
        return r0.i;
    }

    static /* synthetic */ int k(h r0, int r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ AudioTrack l(h r0) {
        return r0.a;
    }

    static /* synthetic */ boolean m(h r0) {
        return r0.s();
    }

    private boolean o() {
        int r0 = AudioTrack.getMinBufferSize(44100, 12, 2);
        int r3 = 14112;
        if (14112 >= r0) goto L5;
        r3 = ((r0 / 3528) + 1) * 3528;
    L5:
        this.b = (r3 / 2) / 2;
        AudioTrack r1 = new AudioTrack(3, 44100, 12, 2, r3, 1);
        this.a = r1;
        if (r1.getState() == 1) goto L9;
        com.ycloud.toolbox.log.c.d("AudioTrackWrapper", "create audio track failed : " + this.a.getState());
        this.a.release();
        this.a = null;
        return false;
    L9:
        int r2 = this.b;
        this.c = new byte[(r2 * 2) * 2];
        this.d = new byte[(r2 * 2) * 2];
        com.ycloud.toolbox.log.c.l("AudioTrackWrapper", " AudioTrackBufferSizeMS " + ((((long) r3) * 1000) / 176400));
        return true;
    }

    private int p(byte[] r7, int r8, int r9) {
        Arrays.fill(r7, (byte) 0);
        monitor-enter(this);
        Iterator<a> r1 = this.h.iterator();     // Catch: Throwable -> L14
        int r2 = 0;
    L6:
        if (r1.hasNext() == false) goto L12;
        a r3 = r1.next();     // Catch: Throwable -> L14
        Arrays.fill(this.d, (byte) 0);     // Catch: Throwable -> L14
        int r4 = r3.a(this.d, r8, r9);     // Catch: Throwable -> L14
        if (r4 <= 0) goto L10;
        g.b(this.d, 1.0f, r7, 1.0f, r4);     // Catch: Throwable -> L14
    L10:
        if (r4 <= r2) goto L6;
        r2 = r4;
        goto L6
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return r2;
    L14:
        th = move-exception;
        throw th;
    }

    private void q() {
        AudioTrack r0 = this.a;
        if (r0 == null) goto L5;
        r0.stop();
        this.a.release();
        this.a = null;
    L5:
        com.ycloud.toolbox.log.c.l("AudioTrackWrapper", "release");
    }

    private boolean s() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.g == false) goto L6;
    L9:
        boolean r0 = true;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return r0;
    L6:
        if (this.h.isEmpty() == true) goto L9;
        r0 = false;
        goto L10
    }

    private void v() {
        b r0 = this.e;
        if (r0 != null) goto L10;
        return;
    L10:
        r0.join(1000);     // Catch: InterruptedException -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    public void n(a r2) {
        monitor-enter(this);
        this.h.add(r2);     // Catch: Throwable -> L8
        if (this.f == true) goto L6;
        t();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void r(a r2) {
        monitor-enter(this);
        this.h.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void t() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f == true) goto L6;
        b r0 = new b(this);     // Catch: Throwable -> L8
        this.e = r0;     // Catch: Throwable -> L8
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.ycloud.audio.AudioTrackWrapper").start();     // Catch: Throwable -> L8
        this.f = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
    }

    public void u() {
        monitor-enter(this);
        this.g = true;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        v();
        if (this.g == true) goto L16;
        com.ycloud.toolbox.log.c.d("AudioTrackWrapper", "thread was stop twice");
        monitor-enter(this);
        this.g = true;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        v();
        return;
    L13:
        th = move-exception;
        throw th;
    L16:
        return;
    L17:
        th = move-exception;
        throw th;
    }
}
