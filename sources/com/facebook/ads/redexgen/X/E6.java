package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class E6 implements Runnable {
    public final /* synthetic */ E7 A00;
    public final /* synthetic */ DownloadAction[] A01;

    public E6(E7 r1, DownloadAction[] r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L30;
        return;
    L30:
    L27:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (EG.A0L(this.A00.A00) == false) goto L9;
        return;
    L9:
        ArrayList r0 = new ArrayList(EG.A06(this.A00.A00));     // Catch: Throwable -> L27
        EG.A06(this.A00.A00).clear();     // Catch: Throwable -> L27
        DownloadAction[] r6 = this.A01;     // Catch: Throwable -> L27
        int r5 = r6.length;     // Catch: Throwable -> L27
        int r4 = 0;
    L10:
        if (r4 >= r5) goto L12;
        DownloadAction r2 = r6[r4];     // Catch: Throwable -> L27
        EG.A03(this.A00.A00, r2);     // Catch: Throwable -> L27
        r4 = r4 + 1;     // Catch: Throwable -> L27
        goto L10
    L12:
        EG.A0M(this.A00.A00, true);     // Catch: Throwable -> L27
        Iterator r7 = EG.A07(this.A00.A00).iterator();     // Catch: Throwable -> L27
    L14:
        if (r7.hasNext() == false) goto L17;
        ((E9) r7.next()).ABk(this.A00.A00);     // Catch: Throwable -> L27
        goto L14
    L17:
        if (r0.isEmpty() == true) goto L19;
        EG.A06(this.A00.A00).addAll(r0);     // Catch: Throwable -> L27
        EG.A0F(this.A00.A00);     // Catch: Throwable -> L27
    L19:
        EG.A0G(this.A00.A00);     // Catch: Throwable -> L27
        int i = 0;
    L20:
        if (i >= EG.A06(this.A00.A00).size()) goto L26;
        ED r1 = (ED) EG.A06(this.A00.A00).get(i);     // Catch: Throwable -> L27
        if (ED.A03(r1) != 0) goto L25;
        EG.A0H(this.A00.A00, r1);     // Catch: Throwable -> L27
    L25:
        i = i + 1;     // Catch: Throwable -> L27
        goto L20
    }
}
