package com.ycloud.audio;

/* JADX INFO: loaded from: classes4.dex */
public class FingerMagicAudioPlayer extends f {
    private long c;
    private String d;
    private l e;
    private long f;
    private long g;
    private String h;
    private l i;
    private long j;
    private long k;
    private int l;
    private int m;
    private String n;
    private l o;
    private long p;
    private long q;
    private int r;
    protected PLAY_STATE s;
    private boolean t;
    private boolean u;

    static final enum PLAY_STATE extends Enum<PLAY_STATE> {
        private static final /* synthetic */ PLAY_STATE[] $VALUES = null;
        public static final PLAY_STATE PLAY_STATE_FINISH = null;
        public static final PLAY_STATE PLAY_STATE_PLAYING = null;
        public static final PLAY_STATE PLAY_STATE_WAIT_TO_PLAY = null;

        static {
            PLAY_STATE r0 = new PLAY_STATE("PLAY_STATE_WAIT_TO_PLAY", 0);
            PLAY_STATE_WAIT_TO_PLAY = r0;
            PLAY_STATE r1 = new PLAY_STATE("PLAY_STATE_PLAYING", 1);
            PLAY_STATE_PLAYING = r1;
            PLAY_STATE r3 = new PLAY_STATE("PLAY_STATE_FINISH", 2);
            PLAY_STATE_FINISH = r3;
            $VALUES = new PLAY_STATE[]{r0, r1, r3};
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

    public FingerMagicAudioPlayer(int r3) {
        super(r3);
        this.c = -1;
        this.u = true;
    }

    @Override // com.ycloud.audio.f
    public void a() {
        this.e.m();
        this.i.m();
        this.o.m();
    }

    @Override // com.ycloud.audio.f
    public boolean e(long r1) {
        if (this.s != PLAY_STATE.PLAY_STATE_FINISH) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.ycloud.audio.f
    public int f(byte[] r9, int r10, long r11) {
        int r0 = 0;
        PLAY_STATE r1 = this.s;     // Catch: Exception -> L43
        PLAY_STATE r2 = PLAY_STATE.PLAY_STATE_FINISH;     // Catch: Exception -> L43
        if (r1 != r2) goto L6;
        return 0;
    L6:
        long r3 = this.c;     // Catch: Exception -> L43
        if (r3 == (-1)) goto L13;
        if (r11 < r3) goto L13;
        this.s = r2;     // Catch: Exception -> L43
        return 0;
    L13:
        if (r1 != PLAY_STATE.PLAY_STATE_WAIT_TO_PLAY) goto L19;
        if (r11 < this.g) goto L17;
        this.s = PLAY_STATE.PLAY_STATE_PLAYING;     // Catch: Exception -> L43
        this.r = 0;     // Catch: Exception -> L43
        goto L19
    L17:
        return 0;
    L19:
        if (this.r != 0) goto L30;
        if (this.g < 0) goto L23;
        r0 = this.e.h(r9, r10);     // Catch: Exception -> L43
    L24:
        if (r0 > 0) goto L30;
        if (this.l <= 0) goto L28;
        this.r = 1;     // Catch: Exception -> L43
        goto L30
    L28:
        this.r = 2;     // Catch: Exception -> L43
        goto L30
    L23:
        r0 = -1;
    L30:
        if (this.r != 1) goto L38;
        r0 = this.i.h(r9, r10);     // Catch: Exception -> L43
        if (r0 > 0) goto L38;
        int r12 = this.m + 1;     // Catch: Exception -> L43
        this.m = r12;     // Catch: Exception -> L43
        if (r12 >= this.l) goto L36;
        this.i.j(0);     // Catch: Exception -> L43
        r0 = this.i.h(r9, r10);     // Catch: Exception -> L43
        goto L38
    L36:
        this.r = 2;     // Catch: Exception -> L43
    L38:
        if (this.r != 2) goto L45;
        r0 = this.o.h(r9, r10);     // Catch: Exception -> L43
        if (r0 > 0) goto L45;
        this.r = -1;     // Catch: Exception -> L43
        this.s = r2;     // Catch: Exception -> L43
        com.ycloud.toolbox.log.c.l("FingerMagicAudioPlayer", " finish play magic audio ");     // Catch: Exception -> L43
    L45:
        return r0;
    L43:
        e = move-exception;
        e.printStackTrace();
        goto L45
    }

    @Override // com.ycloud.audio.f
    public void g() {
        l r0 = this.e;
        if (r0 == null) goto L5;
        r0.b();
        this.e = null;
    L5:
        l r1 = this.i;
        if (r1 == null) goto L8;
        r1.b();
        this.i = null;
    L8:
        l r2 = this.o;
        if (r2 == null) goto L12;
        r2.b();
        this.o = null;
        return;
    }

    @Override // com.ycloud.audio.f
    public void h(long r9) {
        long r0 = this.c;
        if (r0 != (-1)) goto L5;
    L8:
        this.r = -1;
        this.m = 0;
        this.s = PLAY_STATE.PLAY_STATE_WAIT_TO_PLAY;
        this.e.j(0);
        this.i.j(0);
        this.o.j(0);
        long r4 = this.g;
        if (r9 >= r4) goto L11;
    L17:
        long r1 = this.j;
        if (r9 >= r1) goto L20;
    L25:
        long r2 = this.p;
        if (r9 >= r2) goto L28;
        return;
    L28:
        if (r9 >= this.c) goto L33;
        long r10 = r9 - r2;
        this.o.j(r10);
        int r11 = 2;
    L30:
        this.r = r11;
    L16:
        this.s = PLAY_STATE.PLAY_STATE_PLAYING;
        return;
    L33:
        return;
    L20:
        if (r9 >= this.p) goto L25;
        long r12 = r9 - r1;
        long r3 = this.k;
        if (r3 <= 0) goto L24;
        this.m = (int) (r12 / r3);
        r12 = r12 % r3;
    L24:
        this.i.j(r12);
        r11 = 1;
        goto L30
    L11:
        if (r9 >= this.j) goto L17;
        if (r4 < 0) goto L15;
        l r5 = this.e;
        r5.j(r9 - r4);
    L15:
        this.r = 0;
        goto L16
    L5:
        if (r9 <= r0) goto L8;
        this.s = PLAY_STATE.PLAY_STATE_FINISH;
    }

    @Override // com.ycloud.audio.f
    public void k(long r9) {
        if (this.t == true) goto L5;
        return;
    L5:
        if (this.r != 1) goto L7;
        this.l = this.m + 1;
    L8:
        long r2 = this.q;
        if (r2 <= 0) goto L11;
        r9 = this.j + (((long) this.l) * this.k);
    L11:
        this.p = r9;
        this.c = this.p + r2;
        com.ycloud.toolbox.log.c.l("FingerMagicAudioPlayer", " endEdit " + this.g + " : " + this.j + " : " + this.p + " >> " + this.c);
        this.t = false;
        this.s = PLAY_STATE.PLAY_STATE_FINISH;
        return;
    L7:
        this.l = 0;
        goto L8
    }

    public void l() {
        this.u = false;
    }

    public int m(String[] r6) {
        this.d = r6[0];
        this.h = r6[1];
        this.n = r6[2];
        l r7 = new l(this.u);
        this.e = r7;
        r7.l(44100, 2);
        long r3 = this.e.g(this.d);
        this.f = r3;
        this.j = r3;
        l r8 = new l(this.u);
        this.i = r8;
        r8.l(44100, 2);
        this.k = this.i.g(this.h);
        l r9 = new l(this.u);
        this.o = r9;
        r9.l(44100, 2);
        this.q = this.o.g(this.n);
        this.t = false;
        this.c = -1;
        return 0;
    }

    public void n(long r3) {
        if (this.t == true) goto L6;
        this.g = r3 - this.f;
        this.j = r3;
        this.s = PLAY_STATE.PLAY_STATE_PLAYING;
        this.r = 1;
        this.l = 99;
        this.m = 0;
        this.t = true;
        com.ycloud.toolbox.log.c.l("FingerMagicAudioPlayer", "begin edit " + r3);
        return;
    }
}
