package com.ycloud.mediaprocess;

import com.ycloud.mediafilters.AbstractYYMediaFilter;
import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.mediafilters.YYMediaFilterListener;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public class i extends AbstractYYMediaFilter {
    private static final byte[] y = null;
    private long a;
    private int b;
    private Timer c;
    private TimerTask d;
    private MediaFilterContext f;
    private int g;
    private long[] h;
    private long[] i;
    private long[] j;
    private long[] k;
    private long[] l;
    private long[] m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private int w;
    protected Object x;

    class a extends TimerTask {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (i.p(this.a) == false) goto L14;
            Object r0 = this.a.x;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (i.q(this.a) != (-1)) goto L9;
            this.a.K();     // Catch: Throwable -> L11
            this.a.J();     // Catch: Throwable -> L11
            this.a.x();     // Catch: Throwable -> L11
            this.a.L();     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        }
    }

    static {
        y = new byte[1];
    }

    public i() {
        this.a = 1000;
        this.b = 5;
        this.h = new long[6];
        this.i = new long[6];
        this.j = new long[6];
        this.k = new long[6];
        this.l = new long[6];
        this.m = new long[6];
        this.w = -1;
        this.x = new Object();
        this.g = 0;
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "construct.");
    }

    private void O() {
        if (this.c != null) goto L6;
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "[timer] startTimer.....");
        this.c = new com.yy.base.taskexecutor.hook.h("\u200bcom.ycloud.mediaprocess.StateMonitor", "com.ycloud.mediaprocess.StateMonitor#startTimer");
        a r4 = new a(this);
        this.d = r4;
        this.c.schedule(r4, 1000, this.a);
        return;
    }

    static /* synthetic */ boolean p(i r0) {
        return r0.n;
    }

    static /* synthetic */ int q(i r0) {
        return r0.w;
    }

    public void A(int r8, long r9) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (r8 != 0) goto L7;
        int r10 = 0;
    L8:
        long[] r0 = this.j;
        r0[r10] = r0[r10] + 1;
        int r1 = r10 + 2;
        r0[r1] = r0[r1] + 1;
        r0[r10 + 4] = r9;
        return;
    L7:
        r10 = 1;
        goto L8
    }

    public void B(int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("GPU end, type ");
        if (r3 != 0) goto L5;
        String r1 = "video";
    L6:
        r0.append(r1);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        if (r3 != 0) goto L10;
        this.q = true;
        return;
    L10:
        return;
    L5:
        r1 = "audio";
        goto L6
    }

    public void C(int r5) {
        long[] r0 = this.j;
        r0[3] = 0;
        r0[2] = 0;
        StringBuilder r1 = new StringBuilder();
        r1.append("GPU start, type ");
        if (r5 != 0) goto L5;
        String r6 = "video";
    L6:
        r1.append(r6);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r1.toString());
        return;
    L5:
        r6 = "audio";
        goto L6
    }

    public void D(int r8, long r9) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (r8 != 0) goto L7;
        int r10 = 0;
    L8:
        long[] r0 = this.h;
        r0[r10] = r0[r10] + 1;
        int r1 = r10 + 2;
        r0[r1] = r0[r1] + 1;
        r0[r10 + 4] = r9;
        return;
    L7:
        r10 = 1;
        goto L8
    }

    public void E(int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("input end, type ");
        if (r3 != 0) goto L5;
        String r1 = "video";
    L6:
        r0.append(r1);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        if (r3 != 1) goto L9;
        this.t = true;
        return;
    L9:
        if (r3 != 0) goto L13;
        this.o = true;
        return;
    L13:
        return;
    L5:
        r1 = "audio";
        goto L6
    }

    public void F(int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("input start, type ");
        if (r3 != 0) goto L5;
        String r4 = "video";
    L6:
        r0.append(r4);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        return;
    L5:
        r4 = "audio";
        goto L6
    }

    public void G(int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("MediaMuxer end, type ");
        if (r3 != 0) goto L5;
        String r1 = "video";
    L6:
        r0.append(r1);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        if (r3 != 1) goto L9;
        this.v = true;
        return;
    L9:
        if (r3 != 0) goto L13;
        this.s = true;
        return;
    L13:
        return;
    L5:
        r1 = "audio";
        goto L6
    }

    public void H(int r5) {
        long[] r0 = this.m;
        r0[3] = 0;
        r0[2] = 0;
        StringBuilder r1 = new StringBuilder();
        r1.append("MediaMuxer start, type ");
        if (r5 != 0) goto L5;
        String r6 = "video";
    L6:
        r1.append(r6);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r1.toString());
        return;
    L5:
        r6 = "audio";
        goto L6
    }

    public void I(int r8, long r9) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (r8 != 0) goto L7;
        int r10 = 0;
    L8:
        long[] r0 = this.m;
        r0[r10] = r0[r10] + 1;
        int r1 = r10 + 2;
        r0[r1] = r0[r1] + 1;
        r0[r10 + 4] = r9;
        return;
    L7:
        r10 = 1;
        goto L8
    }

    public void J() {
        MediaFilterContext r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getRecordConfig() == null) goto L10;
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "MeidaMuxer[audio]     [" + this.m[1] + "]  total " + this.m[3] + " pts " + this.m[5] + " eof " + this.v + " enable " + this.f.getRecordConfig().getEnableAudioRecord());
        return;
    }

    public void K() {
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "Input[video]          [" + this.h[0] + "]  total " + this.h[2] + " pts " + this.h[4] + " eof " + this.o);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "Decoder[video]        [" + this.i[0] + "]  total " + this.i[2] + " pts " + this.i[4] + " eof " + this.p);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "GPU[video]            [" + this.j[0] + "]  total " + this.j[2] + " pts " + this.j[4] + " eof " + this.q);
        StringBuilder r0 = new StringBuilder();
        r0.append("Encode[video]         [");
        r0.append(this.k[0]);
        r0.append("]  total ");
        r0.append(this.k[2]);
        r0.append(" pts ");
        r0.append(this.k[4]);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "FormatAdapter[video]  [" + this.l[0] + "]  total " + this.l[2] + " pts " + this.l[4] + " eof " + this.r);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "MeidaMuxer[video]     [" + this.m[0] + "]  total " + this.m[2] + " pts " + this.m[4] + " eof " + this.s);
    }

    public void L() {
        long[] r0 = this.h;
        r0[0] = 0;
        long[] r4 = this.i;
        r4[0] = 0;
        long[] r5 = this.j;
        r5[0] = 0;
        long[] r6 = this.k;
        r6[0] = 0;
        long[] r7 = this.l;
        r7[0] = 0;
        long[] r8 = this.m;
        r8[0] = 0;
        r0[1] = 0;
        r4[1] = 0;
        r5[1] = 0;
        r6[1] = 0;
        r7[1] = 0;
        r8[1] = 0;
    }

    public void M(int r1) {
        this.b = r1;
        this.g = 0;
    }

    public void N(MediaFilterContext r1) {
        this.f = r1;
        this.g = 0;
        this.o = false;
        this.p = false;
        this.s = false;
        this.v = false;
        this.w = -1;
    }

    public void P() {
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "[timer] stopTimer.....");
        Timer r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel();
        this.c = null;
    L5:
        TimerTask r1 = this.d;
        if (r1 == null) goto L9;
        r1.cancel();
        this.d = null;
        return;
    }

    public void r(int r8, long r9) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (r8 != 0) goto L7;
        int r10 = 0;
    L8:
        long[] r0 = this.i;
        r0[r10] = r0[r10] + 1;
        int r1 = r10 + 2;
        r0[r1] = r0[r1] + 1;
        r0[r10 + 4] = r9;
        return;
    L7:
        r10 = 1;
        goto L8
    }

    public void s(int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("Decoder end, type ");
        if (r3 != 0) goto L5;
        String r1 = "video";
    L6:
        r0.append(r1);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        if (r3 != 1) goto L9;
        this.u = true;
        return;
    L9:
        if (r3 != 0) goto L13;
        this.p = true;
        return;
    L13:
        return;
    L5:
        r1 = "audio";
        goto L6
    }

    public void start() {
        L();
        O();
        this.n = true;
    }

    public void stop() {
        K();
        J();
        P();
        Object r0 = this.x;
        monitor-enter(r0);
        this.mFilterListener = null;     // Catch: Throwable -> L8
        this.f = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void t(int r5) {
        long[] r0 = this.i;
        r0[3] = 0;
        r0[2] = 0;
        StringBuilder r1 = new StringBuilder();
        r1.append("Decoder start, type ");
        if (r5 != 0) goto L5;
        String r6 = "video";
    L6:
        r1.append(r6);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r1.toString());
        return;
    L5:
        r6 = "audio";
        goto L6
    }

    public void u(int r8, long r9) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (r8 != 0) goto L7;
        int r10 = 0;
    L8:
        long[] r0 = this.k;
        r0[r10] = r0[r10] + 1;
        int r1 = r10 + 2;
        r0[r1] = r0[r1] + 1;
        r0[r10 + 4] = r9;
        return;
    L7:
        r10 = 1;
        goto L8
    }

    public void v(int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("Encode end, type ");
        if (r3 != 0) goto L5;
        String r4 = "video";
    L6:
        r0.append(r4);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        return;
    L5:
        r4 = "audio";
        goto L6
    }

    public void w(int r5) {
        long[] r0 = this.k;
        r0[3] = 0;
        r0[2] = 0;
        StringBuilder r1 = new StringBuilder();
        r1.append("Encode start, type ");
        if (r5 != 0) goto L5;
        String r6 = "video";
    L6:
        r1.append(r6);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r1.toString());
        return;
    L5:
        r6 = "audio";
        goto L6
    }

    public void x() {
        MediaFilterContext r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getRecordConfig() != null) goto L8;
        return;
    L8:
        if (this.o == false) goto L10;
    L12:
        String r1 = "";
        byte r5 = -1;
    L14:
        if (this.p == false) goto L16;
    L18:
        int r7 = 16;
        if (this.s == true) goto L24;
        if (this.m[0] > 0) goto L24;
        r1 = "no video mux in this minute";
        r5 = 16;
    L24:
        if (this.v == true) goto L31;
        if (this.m[1] > 0) goto L31;
        if (this.f.getRecordConfig().getEnableAudioRecord() == false) goto L31;
        r5 = 32;
        r1 = "no audio mux in this minute";
    L31:
        if (r5 == (-1)) goto L34;
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "warning: " + r1);
    L34:
        if (this.m[0] <= 0) goto L36;
    L41:
        boolean r2 = true;
    L43:
        if (this.s == true) goto L45;
    L49:
        boolean r3 = false;
    L50:
        if (r2 == true) goto L53;
        if (r3 == true) goto L53;
        r1 = "video export failed.";
    L54:
        if (r7 == (-1)) goto L66;
        int r4 = this.g + 1;
        this.g = r4;
        if (r4 > this.b) goto L59;
        com.ycloud.toolbox.log.c.l("[StateMonitor]", "curErrorCount " + this.g + " maxErrorCount " + this.b + " error " + r7);
        return;
    L59:
        YYMediaFilterListener r6 = this.mFilterListener.get();
        if (r6 == null) goto L67;
        com.ycloud.toolbox.log.c.e("[StateMonitor]", "Error : " + r7 + " " + r1);
        if (this.w == r7) goto L68;
        r6.onFilterError(this, -22, r1);
        this.w = r7;
        this.g = 0;
        return;
    L68:
        return;
    L67:
        return;
    L66:
        return;
    L53:
        this.g = 0;
        r7 = -1;
        goto L54
    L45:
        if (this.f.getRecordConfig().getEnableAudioRecord() == true) goto L47;
    L48:
        r3 = true;
        goto L50
    L47:
        if (this.v == false) goto L49;
    L36:
        if (this.f.getRecordConfig().getEnableAudioRecord() == true) goto L38;
    L40:
        r2 = false;
        goto L43
    L38:
        if (this.m[1] <= 0) goto L40;
    L16:
        if (this.i[0] > 0) goto L18;
        r5 = 2;
        r1 = "no decoded video in this minute";
        goto L18
    L10:
        if (this.h[0] > 0) goto L12;
        r1 = "no video input in this minute";
        r5 = 0;
        goto L14
    }

    public void y(int r8, long r9) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (r8 != 0) goto L7;
        int r10 = 0;
    L8:
        long[] r0 = this.l;
        r0[r10] = r0[r10] + 1;
        int r1 = r10 + 2;
        r0[r1] = r0[r1] + 1;
        r0[r10 + 4] = r9;
        return;
    L7:
        r10 = 1;
        goto L8
    }

    public void z(int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("FormatAdapter start, type ");
        if (r3 != 0) goto L5;
        String r4 = "video";
    L6:
        r0.append(r4);
        com.ycloud.toolbox.log.c.l("[StateMonitor]", r0.toString());
        return;
    L5:
        r4 = "audio";
        goto L6
    }
}
