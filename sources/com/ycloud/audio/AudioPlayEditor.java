package com.ycloud.audio;

import android.content.Context;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class AudioPlayEditor implements h.a {
    private static int t = 1024;
    private int a;
    private Deque<f> b;
    private AudioPlaybackRateProcessor c;
    private FFTProcessor d;
    private a e;
    private PLAY_STATE f;
    private long g;
    private volatile long h;
    private long i;
    private volatile long j;
    private volatile long k;
    private volatile boolean l;
    private volatile long m;
    private byte[] n;
    private byte[] o;
    private boolean p;
    private boolean q;
    private volatile boolean r;
    private h s;

    public static final enum PLAY_MODE extends Enum<PLAY_MODE> {
        private static final /* synthetic */ PLAY_MODE[] $VALUES = null;
        public static final PLAY_MODE PLAY_MODE_BACKGROUND_MUSIC = null;
        public static final PLAY_MODE PLAY_MODE_EFFECT = null;

        static {
            PLAY_MODE r0 = new PLAY_MODE("PLAY_MODE_BACKGROUND_MUSIC", 0);
            PLAY_MODE_BACKGROUND_MUSIC = r0;
            PLAY_MODE r1 = new PLAY_MODE("PLAY_MODE_EFFECT", 1);
            PLAY_MODE_EFFECT = r1;
            $VALUES = new PLAY_MODE[]{r0, r1};
        }

        private PLAY_MODE(String r1, int r2) {
            super(r1, r2);
        }

        public static PLAY_MODE valueOf(String r1) {
            return (PLAY_MODE) Enum.valueOf(PLAY_MODE.class, r1);
        }

        public static PLAY_MODE[] values() {
            return (PLAY_MODE[]) $VALUES.clone();
        }
    }

    private static final enum PLAY_STATE extends Enum<PLAY_STATE> {
        private static final /* synthetic */ PLAY_STATE[] $VALUES = null;
        public static final PLAY_STATE PLAY_STATE_PAUSE = null;
        public static final PLAY_STATE PLAY_STATE_PLAYING = null;
        public static final PLAY_STATE PLAY_STATE_STOP = null;
        public static final PLAY_STATE PLAY_STATE_WAIT_TO_PAUSE = null;
        public static final PLAY_STATE PLAY_STATE_WAIT_TO_PLAY = null;

        static {
            PLAY_STATE r0 = new PLAY_STATE("PLAY_STATE_WAIT_TO_PLAY", 0);
            PLAY_STATE_WAIT_TO_PLAY = r0;
            PLAY_STATE r1 = new PLAY_STATE("PLAY_STATE_PLAYING", 1);
            PLAY_STATE_PLAYING = r1;
            PLAY_STATE r3 = new PLAY_STATE("PLAY_STATE_WAIT_TO_PAUSE", 2);
            PLAY_STATE_WAIT_TO_PAUSE = r3;
            PLAY_STATE r5 = new PLAY_STATE("PLAY_STATE_PAUSE", 3);
            PLAY_STATE_PAUSE = r5;
            PLAY_STATE r7 = new PLAY_STATE("PLAY_STATE_STOP", 4);
            PLAY_STATE_STOP = r7;
            $VALUES = new PLAY_STATE[]{r0, r1, r3, r5, r7};
        }

        private PLAY_STATE(String r1, int r2) {
            super(r1, r2);
        }

        public static PLAY_STATE valueOf(String r1) {
            return (PLAY_STATE) Enum.valueOf(PLAY_STATE.class, r1);
        }

        public static PLAY_STATE[] values() {
            return (PLAY_STATE[]) $VALUES.clone();
        }
    }

    public interface a {
        void onAudioPlayStart();

        void onAudioPlayStop(long r1);
    }

    static {
        com.ycloud.api.common.g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("AudioPlayEditor", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        com.ycloud.api.common.g.e(true);
        return;
    }

    public AudioPlayEditor() {
        this.a = 1;
        this.b = new ArrayDeque();
        this.d = new FFTProcessor();
        this.h = 0;
        this.r = false;
        this.s = null;
        this.f = PLAY_STATE.PLAY_STATE_STOP;
        this.g = 0;
        this.l = false;
        this.d.e(t);
        this.s = new h();
    }

    private void E() {
        if (this.f == PLAY_STATE.PLAY_STATE_PAUSE) goto L5;
        return;
    L5:
        if (this.r == true) goto L7;
        return;
    L7:
        if (this.d.f() == false) goto L17;
        byte[] r1 = new byte[7056];
        long r2 = this.h;
        Arrays.fill(r1, (byte) 0);
        p(r1, 7056);
        this.d.g(r1, 0, 7056, 2);
        this.r = false;
        Iterator<f> r0 = this.b.iterator();
    L10:
        if (r0.hasNext() == false) goto L12;
        r0.next().h(r2);
        goto L10
    L12:
        this.h = r2;
        this.g = r2;
        return;
    }

    private void h() {
        AudioPlaybackRateProcessor r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.n == null) goto L9;
        int r1 = r0.e();
        int r2 = this.c.f();
        this.c.b();
        com.ycloud.toolbox.log.c.k("AudioPlayEditor", "flush playback rate processor %d %d >> %d %d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r2), Integer.valueOf(this.c.e()), Integer.valueOf(this.c.f())});
        return;
    }

    private int l() {
        monitor-enter(this);
        int r0 = this.a;     // Catch: Throwable -> L8
        int r1 = r0 + 1;     // Catch: Throwable -> L8
        this.a = r1;     // Catch: Throwable -> L8
        if (r1 != Integer.MAX_VALUE) goto L6;
        this.a = 0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    private boolean m(long r3) {
        Iterator<f> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().e(r3) == true) goto L4;
        return false;
    L9:
        return true;
    }

    private int p(byte[] r10, int r11) {
        Arrays.fill(r10, (byte) 0);
        Iterator<f> r1 = this.b.iterator();
        boolean r2 = false;
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L13;
        f r4 = r1.next();
        r4.i(r2);
        Arrays.fill(this.n, (byte) 0);
        int r5 = r4.f(this.n, r11, this.h);
        if (r5 <= 0) goto L8;
        g.b(this.n, r4.b(), r10, 1.0f, r5);
    L8:
        if (r5 <= r3) goto L11;
        r3 = r5;
    L11:
        if (r4.d(this.g) == false) goto L4;
        r2 = true;
        goto L4
    L13:
        int r12 = (int) ((((long) r11) * 20) / 3528);
        monitor-enter(this);
        this.h += (long) r12;     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return r11;
    L18:
        th = move-exception;
        throw th;
    }

    private int q(byte[] r8, int r9) {
        int r2 = r9;
        int r1 = 0;
        int r3 = 0;
    L3:
        int r4 = this.c.g(r8, r1, r2);
        r1 = r1 + r4;
        r2 = r2 - r4;
        r3 = r3 + r4;
        if (r2 <= 0) goto L5;
        if (r4 != 0) goto L3;
        byte[] r5 = this.o;
        if (r5 != null) goto L10;
    L11:
        this.o = new byte[r9];
    L13:
        if (this.p == true) goto L15;
        int r6 = p(this.o, r9);
    L16:
        if (r6 <= 0) goto L18;
        this.c.h(this.o, r6);
        goto L3
    L18:
        return r3;
    L15:
        r6 = 0;
        goto L16
    L10:
        if (r5.length >= r9) goto L13;
    L5:
        return r3;
    }

    public void A() {
        monitor-enter(this);
        boolean r0 = true;
        this.q = true;     // Catch: Throwable -> L16
        this.p = false;     // Catch: Throwable -> L16
        PLAY_STATE r2 = this.f;     // Catch: Throwable -> L16
        if (r2 != PLAY_STATE.PLAY_STATE_STOP) goto L8;
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "start ");     // Catch: Throwable -> L16
    L10:
        monitor-exit(this);     // Catch: Throwable -> L16
        if (r0 == false) goto L20;
        this.s.n(this);
        return;
    L20:
        return;
    L8:
        if (r2 != PLAY_STATE.PLAY_STATE_PAUSE) goto L14;
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "resume " + this.g);     // Catch: Throwable -> L16
        r0 = false;
        goto L10
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public void B() {
        monitor-enter(this);
        this.f = PLAY_STATE.PLAY_STATE_STOP;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        this.s.r(this);
        this.s.u();
        this.h = 0;
        this.g = 0;
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "stop ");
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void C(long r4) {
        monitor-enter(this);
        if (r4 == (-1)) goto L18;
    L6:
        Iterator<f> r0 = this.b.iterator();     // Catch: Throwable -> L15
    L8:
        if (r0.hasNext() == false) goto L12;
        f r1 = r0.next();     // Catch: Throwable -> L15
        if (r1 == null) goto L8;
        r1.k(r4);     // Catch: Throwable -> L15
        goto L8
    L12:
        monitor-exit(this);     // Catch: Throwable -> L15
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "stopPlayAllPlayer ");
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        r4 = this.g;     // Catch: Throwable -> L15
        goto L6
    }

    public void D(int r4, long r5) {
        monitor-enter(this);
        Iterator<f> r0 = this.b.iterator();     // Catch: Throwable -> L12
    L5:
        if (r0.hasNext() == false) goto L9;
        f r1 = r0.next();     // Catch: Throwable -> L12
        if (r1.c() != r4) goto L5;
        r1.k(r5);     // Catch: Throwable -> L12
    L9:
        monitor-exit(this);     // Catch: Throwable -> L12
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "stopPlayPlayer " + r4);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.audio.h.a
    public int a(byte[] r12, int r13, int r14) {
        int r0 = 0;
        Arrays.fill(r12, (byte) 0);
        monitor-enter(this);
    L71:
        th = move-exception;
        throw th;
    L5:
        if (this.l == false) goto L8;
        monitor-exit(this);     // Catch: Throwable -> L71
        return 0;
    L8:
        this.m = r14;     // Catch: Throwable -> L71
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L71
        if (this.q == false) goto L15;
        PLAY_STATE r3 = this.f;     // Catch: Throwable -> L71
        if (r3 == PLAY_STATE.PLAY_STATE_PLAYING) goto L15;
        PLAY_STATE r4 = PLAY_STATE.PLAY_STATE_WAIT_TO_PLAY;     // Catch: Throwable -> L71
        if (r3 == r4) goto L15;
        this.f = r4;     // Catch: Throwable -> L71
        this.i = r1;     // Catch: Throwable -> L71
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", " PLAY_STATE_WAIT_TO_PLAY");     // Catch: Throwable -> L71
    L15:
        PLAY_STATE r5 = this.f;     // Catch: Throwable -> L71
        PLAY_STATE r6 = PLAY_STATE.PLAY_STATE_WAIT_TO_PAUSE;     // Catch: Throwable -> L71
        if (r5 != r6) goto L18;
    L34:
        int r7 = 0;
    L36:
        if (this.q == false) goto L43;
        PLAY_STATE r15 = this.f;     // Catch: Throwable -> L71
        if (r15 == PLAY_STATE.PLAY_STATE_PLAYING) goto L43;
        if (r15 != PLAY_STATE.PLAY_STATE_WAIT_TO_PLAY) goto L43;
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", " start delay " + this.m);     // Catch: Throwable -> L71
        this.k = (System.currentTimeMillis() + this.m) + 60;     // Catch: Throwable -> L71
        this.q = false;     // Catch: Throwable -> L71
    L43:
        if (this.f == PLAY_STATE.PLAY_STATE_WAIT_TO_PLAY) goto L45;
    L50:
        if (r7 == r13) goto L58;
        if (this.p == false) goto L58;
        PLAY_STATE r16 = this.f;     // Catch: Throwable -> L71
        if (r16 == PLAY_STATE.PLAY_STATE_PAUSE) goto L58;
        if (r16 == r6) goto L58;
        this.f = r6;     // Catch: Throwable -> L71
        this.j = (System.currentTimeMillis() + this.m) + 60;     // Catch: Throwable -> L71
        this.p = false;     // Catch: Throwable -> L71
        com.ycloud.toolbox.log.c.k("AudioPlayEditor", " PLAY_STATE_WAIT_TO_PAUSE %d", new Object[]{Long.valueOf(this.m)});     // Catch: Throwable -> L71
    L58:
        if (this.f == r6) goto L60;
    L68:
        E();     // Catch: Throwable -> L71
        monitor-exit(this);     // Catch: Throwable -> L71
        return r7;
    L60:
        if (r1 < this.j) goto L68;
        if (this.e == null) goto L67;
        AudioPlaybackRateProcessor r17 = this.c;     // Catch: Throwable -> L71
        if (r17 == null) goto L66;
        r0 = r17.f();     // Catch: Throwable -> L71
    L66:
        this.e.onAudioPlayStop(k() - ((long) r0));     // Catch: Throwable -> L71
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", " onAudioPlayStop ");     // Catch: Throwable -> L71
    L67:
        this.f = PLAY_STATE.PLAY_STATE_PAUSE;     // Catch: Throwable -> L71
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", " PLAY_STATE_PAUSE");     // Catch: Throwable -> L71
        goto L68
    L45:
        if (r1 < this.k) goto L50;
        a r18 = this.e;     // Catch: Throwable -> L71
        if (r18 == null) goto L49;
        r18.onAudioPlayStart();     // Catch: Throwable -> L71
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", " onAudioPlayStart " + this.h + " >> " + r14);     // Catch: Throwable -> L71
    L49:
        this.f = PLAY_STATE.PLAY_STATE_PLAYING;     // Catch: Throwable -> L71
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", " PLAY_STATE_PLAYING");     // Catch: Throwable -> L71
        goto L50
    L18:
        if (r5 == PLAY_STATE.PLAY_STATE_PAUSE) goto L34;
        byte[] r8 = this.n;     // Catch: Throwable -> L71
        if (r8 != null) goto L22;
    L23:
        this.n = new byte[r13];     // Catch: Throwable -> L71
    L25:
        if (this.c == null) goto L28;
        r7 = q(r12, r13);     // Catch: Throwable -> L71
    L31:
        if (r7 <= 0) goto L33;
        this.d.g(r12, 0, r7, 2);     // Catch: Throwable -> L71
    L33:
        this.g += r1 - this.i;     // Catch: Throwable -> L71
        this.i = r1;     // Catch: Throwable -> L71
        goto L36
    L28:
        if (this.p == true) goto L30;
        r7 = p(r12, r13);     // Catch: Throwable -> L71
        goto L31
    L30:
        r7 = 0;
        goto L31
    L22:
        if (r8.length >= r13) goto L25;
        goto L23
    }

    public int b(int r3, String[] r4) {
        if (r4 != null) goto L4;
        return -1;
    L4:
        if (r4.length < 3) goto L19;
        int r0 = l();
        i r1 = new i(r0);
        r1.m(r4);
        r1.n(r3);
        monitor-enter(this);
        this.b.addFirst(r1);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "addEffectPlayer " + r0);
        return r0;
    L12:
        th = move-exception;
        throw th;
    L19:
        return -1;
    }

    public int c(int r5) {
        int r0 = l();
        k r1 = new k(r0);
        r1.l(r5);
        monitor-enter(this);
        this.b.addFirst(r1);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "addErasurePlayer " + r0);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    public int d(int r3, String[] r4, boolean r5) {
        if (r4 != null) goto L4;
        return -1;
    L4:
        if (r4.length < 3) goto L22;
        int r0 = l();
        FingerMagicAudioPlayer r1 = new FingerMagicAudioPlayer(r0);
        if (r5 == true) goto L9;
        r1.l();
    L9:
        r1.m(r4);
        r1.n(r3);
        monitor-enter(this);
        this.b.addFirst(r1);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "addMagicPlayer " + r0);
        return r0;
    L15:
        th = move-exception;
        throw th;
    L22:
        return -1;
    }

    public int e(String r11, long r12, long r14, boolean r16, long r17) {
        if (r11 != null) goto L6;
        return -1;
    L6:
        int r0 = l();
        d r9 = new d(r0);
        r9.m(r11, r12, r14, r16);
        r9.p(r17);
        monitor-enter(this);
        this.b.addFirst(r9);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        com.ycloud.toolbox.log.c.k("AudioPlayEditor", "addPlayer %d : %s %d %d %d %d", new Object[]{Integer.valueOf(r0), r11, Long.valueOf(r12), Long.valueOf(r14), Integer.valueOf(r16 ? 1 : 0), Long.valueOf(r17)});
        return r0;
    L12:
        th = move-exception;
        throw th;
    }

    public void f() {
        monitor-enter(this);
        Iterator<f> r0 = this.b.iterator();     // Catch: Throwable -> L13
    L5:
        if (r0.hasNext() == false) goto L9;
        f r1 = r0.next();     // Catch: Throwable -> L13
        if (r1 == null) goto L5;
        r1.g();     // Catch: Throwable -> L13
        goto L5
    L9:
        this.b.clear();     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "clearPlayers ");
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public void g(boolean r2) {
        this.d.h(r2);
    }

    public int i(float[] r2, int r3) {
        return this.d.d(r2, r3);
    }

    public f j(int r4) {
        monitor-enter(this);
        Iterator<f> r0 = this.b.iterator();     // Catch: Throwable -> L13
    L5:
        if (r0.hasNext() == false) goto L10;
        f r1 = r0.next();     // Catch: Throwable -> L13
        if (r1.c() != r4) goto L5;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L13
        return null;
    L13:
        th = move-exception;
        throw th;
    }

    public long k() {
        monitor-enter(this);
        long r0 = this.h;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public void n() {
        monitor-enter(this);
        this.p = true;     // Catch: Throwable -> L7
        this.q = false;     // Catch: Throwable -> L7
        h();     // Catch: Throwable -> L7
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "pause " + this.g + " >> " + this.h);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void o(Context r2) {
        c.d().e(com.ycloud.toolbox.file.a.k(r2) + File.separator);
    }

    public String r(String r2, long r3) {
        return s(r2, null, r3);
    }

    public String s(String r29, String r30, long r31) {
        monitor-enter(this);
        boolean r3 = this.l;     // Catch: Throwable -> L87
        this.l = true;     // Catch: Throwable -> L87
        long r5 = k();     // Catch: Throwable -> L87
        int r7 = (t * 2) * 2;     // Catch: Throwable -> L87
        byte r11 = 0;
        if (this.b.isEmpty() == false) goto L7;
        long r18 = r31;
        int r20 = 0;
        boolean r21 = false;
    L76:
        w(r5);     // Catch: Throwable -> L87
        this.l = r3;     // Catch: Throwable -> L87
        Object[] r4 = new Object[4];     // Catch: Throwable -> L87
        if (r21 == false) goto L79;
        int r8 = 1;
    L80:
        r4[0] = Integer.valueOf(r8);     // Catch: Throwable -> L87
        r4[1] = Integer.valueOf(r20);     // Catch: Throwable -> L87
        r4[2] = Long.valueOf(r18);     // Catch: Throwable -> L87
        r4[3] = r29;     // Catch: Throwable -> L87
        com.ycloud.toolbox.log.c.k("AudioPlayEditor", "exportAudioFile %d %d %d %s", r4);     // Catch: Throwable -> L87
        if (r21 == false) goto L84;
        monitor-exit(this);     // Catch: Throwable -> L87
        return r29;
    L84:
        monitor-exit(this);     // Catch: Throwable -> L87
        return null;
    L79:
        r8 = 0;
        goto L80
    L7:
        if (this.d.f() == false) goto L13;
        if (r30 == null) goto L13;
        FileOutputStream r9 = new FileOutputStream(r30);     // Catch: FileNotFoundException -> L11 Throwable -> L87
    L14:
        if (r9 == null) goto L16;
        int r0 = t;     // Catch: Throwable -> L87
        float[] r13 = new float[r0 / 2];     // Catch: Throwable -> L87
        boolean r14 = true;
        byte[] r12 = new byte[r0 / 2];     // Catch: Throwable -> L87
    L17:
        w(0);     // Catch: Throwable -> L87
        n r6 = new n();     // Catch: Throwable -> L87
        r6.c(r29, 44100, 2);     // Catch: Throwable -> L87
        if (r31 >= 0) goto L20;
        r18 = 60000;
    L21:
        int r10 = 3528;
        byte[] r15 = new byte[3528];     // Catch: Throwable -> L87
        byte[] r16 = new byte[3528];     // Catch: Throwable -> L87
        FileOutputStream r23 = r9;
        long r17 = 0;
        r20 = 0;
        r21 = false;
        int r24 = 0;
    L22:
        long r25 = r17 + 20;     // Catch: Throwable -> L87
        if (r25 >= r18) goto L67;
        if (m(r17) == true) goto L67;
        Arrays.fill(r15, r11);     // Catch: Throwable -> L87
        Iterator<f> r1 = this.b.iterator();     // Catch: Throwable -> L87
        boolean r19 = false;
    L29:
        if (r1.hasNext() == false) goto L39;
        f r110 = r1.next();     // Catch: Throwable -> L87
        r110.i(r19);     // Catch: Throwable -> L87
        Iterator<f> r32 = r1;
        int r2 = r110.f(r16, r10, r17);     // Catch: Throwable -> L87
        if (r2 <= 0) goto L35;
        g.b(r16, r110.b(), r15, 1.0f, r2);     // Catch: Throwable -> L87
        r20 = r20 + 20;     // Catch: Throwable -> L87
        r21 = true;
    L35:
        if (r110.d(r17) == false) goto L37;
        r19 = true;
    L38:
        r1 = r32;
        r10 = 3528;
        goto L29
    L37:
        r19 = r19;
        goto L38
    L39:
        r6.f(r15, 0, r10);     // Catch: Throwable -> L87
        if (r14 == false) goto L65;
        int r22 = 0;
        int r26 = 0;
        int r27 = 3528;
    L42:
        if (r27 <= 0) goto L64;
        r26 = r7 - r24;     // Catch: Throwable -> L87
        if (r26 <= r27) goto L46;
        r26 = r27;
    L46:
        this.d.g(r15, r22, r26, 2);     // Catch: Throwable -> L87
        r27 = r27 - r26;     // Catch: Throwable -> L87
        int r111 = r22 + r26;     // Catch: Throwable -> L87
        if ((r26 + r24) != r7) goto L62;
        this.d.d(r13, t / 2);     // Catch: Throwable -> L87
        int r28 = 0;
    L49:
        int r33 = t;     // Catch: Throwable -> L87
        if (r28 >= (r33 / 2)) goto L94;
        r12[r28] = (byte) (r13[r28] * 256.0f);     // Catch: Throwable -> L87
        r28 = r28 + 1;
        goto L49
    L94:
        FileOutputStream r112 = r23;
        byte[] r210 = r15;
        r112.write(r12, 0, r33 / 2);     // Catch: IOException -> L57 Throwable -> L87
    L63:
        r22 = r111;
        r15 = r210;
        r23 = r112;
    L57:
        e = e;
    L61:
        e.printStackTrace();     // Catch: Throwable -> L87
    L59:
        e = e;
        r112 = r23;
        r210 = r15;
        goto L61
    L62:
        r112 = r23;
        r210 = r15;
        goto L63
    L64:
        FileOutputStream r113 = r23;
        byte[] r211 = r15;
        r24 = r26 % r7;     // Catch: Throwable -> L87
    L66:
        r15 = r211;
        r17 = r25;
        r10 = 3528;
        r23 = r113;
        r11 = 0;
        goto L22
    L65:
        r113 = r23;
        r211 = r15;
    L67:
        FileOutputStream r114 = r23;
        r6.a();     // Catch: Throwable -> L87
        if (r114 == null) goto L76;
        r114.close();     // Catch: IOException -> L71 Throwable -> L87
    L71:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L87
        goto L76
    L20:
        r18 = r31;
        goto L21
    L16:
        r12 = null;
        r13 = null;
        r14 = false;
        goto L17
    L11:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L87
    L13:
        r9 = null;
    L87:
        th = move-exception;
        throw th;
    }

    public void t() {
        this.s.r(this);
        f();
        AudioPlaybackRateProcessor r0 = this.c;
        if (r0 == null) goto L5;
        r0.j();
        this.c = null;
    L5:
        this.f = PLAY_STATE.PLAY_STATE_STOP;
        this.g = 0;
        this.l = false;
        this.d.b();
    }

    public void u(int r2) {
        v(r2, false);
    }

    public void v(int r4, boolean r5) {
        monitor-enter(this);
        Iterator<f> r0 = this.b.iterator();     // Catch: Throwable -> L14
    L5:
        if (r0.hasNext() == false) goto L11;
        f r1 = r0.next();     // Catch: Throwable -> L14
        if (r1.c() != r4) goto L5;
        if (r5 == false) goto L10;
        r1.a();     // Catch: Throwable -> L14
    L10:
        r1.g();     // Catch: Throwable -> L14
        this.b.remove(r1);     // Catch: Throwable -> L14
    L11:
        monitor-exit(this);     // Catch: Throwable -> L14
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "removePlayer " + r4);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public void w(long r6) {
        monitor-enter(this);
        Iterator<f> r0 = this.b.iterator();     // Catch: Throwable -> L13
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().h(r6);     // Catch: Throwable -> L13
        goto L5
    L8:
        if (this.h == r6) goto L10;
        this.h = r6;     // Catch: Throwable -> L13
        this.g = r6;     // Catch: Throwable -> L13
        this.d.f();     // Catch: Throwable -> L13
    L10:
        com.ycloud.toolbox.log.c.k("AudioPlayEditor", "seek %d >> %d ", new Object[]{Long.valueOf(r6), Long.valueOf(this.h)});     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public void x(a r1) {
        monitor-enter(this);
        this.e = r1;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void y(float r5) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (Float.compare(r5, 1.0f) != 0) goto L7;
    L9:
        AudioPlaybackRateProcessor r0 = this.c;     // Catch: Throwable -> L15
        if (r0 == null) goto L12;
        r0.i(r5);     // Catch: Throwable -> L15
    L12:
        monitor-exit(this);     // Catch: Throwable -> L15
        com.ycloud.toolbox.log.c.l("AudioPlayEditor", "setPlaybackRate " + r5);
        return;
    L7:
        if (this.c != null) goto L9;
        AudioPlaybackRateProcessor r1 = new AudioPlaybackRateProcessor();     // Catch: Throwable -> L15
        this.c = r1;     // Catch: Throwable -> L15
        r1.c(44100, 2, false);     // Catch: Throwable -> L15
        goto L9
    }

    public void z(int r4, float r5) {
        monitor-enter(this);
        Iterator<f> r0 = this.b.iterator();     // Catch: Throwable -> L11
    L5:
        if (r0.hasNext() == false) goto L9;
        f r1 = r0.next();     // Catch: Throwable -> L11
        if (r1.c() != r4) goto L5;
        r1.j(r5);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
