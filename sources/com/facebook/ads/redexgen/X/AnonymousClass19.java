package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.19, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass19 extends BroadcastReceiver {
    public static String[] A03;
    public AbstractC3887b9 A00;
    public AnonymousClass18 A01;
    public String A02;

    static {
        A03 = new String[]{"JgmY627JJ4fVvMUsUI7dBJzvca", "2Fivc7ze9Y6M7vLBAhVCw66dd2zEUTp", "oqNyJxLxp23hnAfKGRpFUMlaCTnSy4au", "HRO7fC4J0U3bXqsrOiWljP6J940cuLTJ", "rhEs9JkkityiMJcgD18RNPKtdGmllPs6", "c8I5EiJJKjWgwuyghylYWruaZ4nXJiut", "YeKDqRnNq5JcEGU0HYsnt6sxK1D4K6hE", "zIQMBMVVQmczFglCifMrZtV9RNUhKeCf"};
    }

    public AnonymousClass19(String r1, AbstractC3887b9 r2, AnonymousClass18 r3) {
        this.A00 = r2;
        this.A01 = r3;
        this.A02 = r1;
    }

    public final IntentFilter A00() {
        IntentFilter r2 = new IntentFilter();
        r2.addAction(QP.A06.A03(this.A02));
        r2.addAction(QP.A09.A03(this.A02));
        r2.addAction(QP.A04.A03(this.A02));
        r2.addAction(QP.A0A.A03(this.A02));
        r2.addAction(QP.A05.A03(this.A02));
        r2.addAction(QP.A0C.A03(this.A02));
        r2.addAction(QP.A0B.A03(this.A02));
        r2.addAction(QP.A03.A03(this.A02));
        return r2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r7, Intent r8) {
        String r2 = r8.getAction();
        QP r1 = QP.A06;
        String action = this.A02;
        if (r1.A03(action).equals(r2) == false) goto L8;
        AnonymousClass18 r4 = this.A01;
        AbstractC3887b9 r3 = this.A00;
        String action2 = A03[1];
        if (action2.length() == 11) goto L38;
        A03[0] = "z37hhVYNur1y5njE4t22VYTMbB";
        r4.AD0(r3);
        return;
    L38:
        throw new RuntimeException();
    L8:
        QP r5 = QP.A09;
        String action3 = this.A02;
        if (r5.A03(action3).equals(r2) == false) goto L19;
        boolean r6 = C3369Ih.A1V(r7);
        String[] r9 = A03;
        String r10 = r9[3];
        String r11 = r9[4];
        if (r10.charAt(16) == r11.charAt(16)) goto L38;
        A03[0] = "a2nbOp8yH430aeg70B0MHQFnwN";
        if (r6 == false) goto L18;
        AnonymousClass18 r12 = this.A01;
        AbstractC3887b9 r13 = this.A00;
        AdError r14 = AdError.AD_PRESENTATION_ERROR;
        String[] r15 = A03;
        String r16 = r15[3];
        String r17 = r15[4];
        if (r16.charAt(16) == r17.charAt(16)) goto L17;
        String[] r18 = A03;
        r18[2] = "Smm3aT6IchFgLH9ob00fwQqxHFnPPG6O";
        r18[5] = "wzZfDEncWZ9M4YUYJFr8Gzf2lfnMb6hd";
        r12.AD1(r13, r14);
        return;
    L17:
        String[] r19 = A03;
        r19[6] = "douVyTcHxmEKv1YyJqQbVTsvWWCOpXBn";
        r19[7] = "x6yn97aV8hj96Z0WREVv4HAdEeLr9VIY";
        r12.AD1(r13, r14);
        return;
    L18:
        this.A01.AD1(this.A00, AdError.INTERNAL_ERROR);
        return;
    L19:
        QP r20 = QP.A04;
        String action4 = this.A02;
        if (r20.A03(action4).equals(r2) == false) goto L22;
        this.A01.ACx(this.A00);
        return;
    L22:
        QP r21 = QP.A0A;
        String action5 = this.A02;
        if (r21.A03(action5).equals(r2) == false) goto L25;
        this.A01.ACz(this.A00);
        return;
    L25:
        QP r22 = QP.A05;
        String action6 = this.A02;
        if (r22.A03(action6).equals(r2) == false) goto L28;
        this.A01.onRewardedVideoClosed();
        return;
    L28:
        QP r23 = QP.A0B;
        String action7 = this.A02;
        if (r23.A03(action7).equals(r2) == false) goto L31;
        this.A01.ACv(this.A00);
        return;
    L31:
        QP r24 = QP.A0C;
        String action8 = this.A02;
        if (r24.A03(action8).equals(r2) == false) goto L34;
        this.A01.ACw(this.A00);
        return;
    L34:
        QP r25 = QP.A03;
        String action9 = this.A02;
        if (r25.A03(action9).equals(r2) == false) goto L47;
        this.A01.onRewardedVideoActivityDestroyed();
        return;
    }
}
