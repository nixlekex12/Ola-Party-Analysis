package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3191Ar {
    public static String[] A06;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public final C3189Ap A05;

    static {
        A06 = new String[]{"tMW2fkMpy5HihKk0yN3j3FySApib3JSJ", "DmNw9hS4nxXBj6Mr2INd4L8q1xMEyvKq", "0eqkaL3Dsezuu4pOs0MDPfwpckzWpND4", "49OOFjFtCxl3f3ujLPMCOchIYt8uEQEa", "MWNNllbG7VNHRaURq2pyYfck8pAxQtjw", "ldwZ0eJIezAamtWPjZLM2iroOhc1OYkS", "11ihmkQKk", "Tg3NlfrAQ4uSsG9"};
    }

    public C3191Ar(AudioTrack r3) {
        if (IF.A02 < 19) goto L6;
        this.A05 = new C3189Ap(r3);
        A05();
        return;
    L6:
        this.A05 = null;
        A00(3);
    }

    private void A00(int r10) {
        this.A00 = r10;
        switch(r10) {
            case 0: goto L9;
            case 1: goto L8;
            case 2: goto L7;
            case 3: goto L7;
            case 4: goto L6;
            default: goto L5;
        };
    L6:
        this.A04 = 500000;
        return;
    L7:
        this.A04 = 10000000;
        return;
    L8:
        this.A04 = 5000;
        return;
    L9:
        this.A03 = 0;
        this.A01 = -1;
        long r5 = System.nanoTime();
        if (A06[6].length() != 9) goto L12;
        A06[6] = "I3kIT2QQI";
        this.A02 = r5 / 1000;
        this.A04 = 5000;
        return;
    L12:
        throw new RuntimeException();
    L5:
        throw new IllegalStateException();
    }

    public final long A01() {
        C3189Ap r0 = this.A05;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.A00();
    }

    public final long A02() {
        C3189Ap r0 = this.A05;
        if (r0 != null) goto L5;
        return -9223372036854775807L;
    L5:
        return r0.A01();
    }

    public final void A03() {
        if (this.A00 != 4) goto L6;
        A05();
        return;
    }

    public final void A04() {
        A00(4);
    }

    public final void A05() {
        if (this.A05 == null) goto L6;
        A00(0);
        return;
    }

    public final boolean A06() {
        int r2 = this.A00;
        if (r2 != 1) goto L5;
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    L8:
        return true;
    }

    public final boolean A07() {
        if (this.A00 != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A08(long r7) {
        C3189Ap r5 = this.A05;
        if (r5 != null) goto L5;
        return false;
    L5:
        if ((r7 - this.A03) < this.A04) goto L41;
        this.A03 = r7;
        boolean r6 = r5.A02();
        switch(this.A00) {
            case 0: goto L21;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L30;
            default: goto L11;
        };
    L12:
        if (r6 == false) goto L31;
        A05();
        return r6;
    L31:
        return r6;
    L14:
        if (r6 == true) goto L33;
        A05();
        return r6;
    L33:
        return r6;
    L16:
        if (r6 == false) goto L20;
        long r3 = this.A05.A00();
        long timestampPositionFrames = this.A01;
        if (r3 <= timestampPositionFrames) goto L35;
        A00(2);
        return r6;
    L35:
        return r6;
    L20:
        A05();
        return r6;
    L21:
        if (r6 == false) goto L28;
        long r4 = this.A05.A01();
        long timestampPositionFrames2 = this.A02;
        if (r4 < timestampPositionFrames2) goto L26;
        this.A01 = this.A05.A00();
        A00(1);
        return r6;
    L26:
        return false;
    L28:
        if ((r7 - this.A02) <= 500000) goto L39;
        A00(3);
        return r6;
    L39:
        return r6;
    L30:
        return r6;
    L11:
        throw new IllegalStateException();
    L41:
        return false;
    }
}
