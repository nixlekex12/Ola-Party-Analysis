package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3811Zt implements InterfaceC30313z {
    public final /* synthetic */ C3267Ef A00;
    public final /* synthetic */ C30273u A01;

    public C3811Zt(C3267Ef r1, C30273u r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30313z
    public final Object A4W(int r2) {
        C30253s compatInfo = this.A01.A00(r2);
        if (compatInfo != null) goto L7;
        return null;
    L7:
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30313z
    public final List<Object> A5h(String r6, int r7) {
        List<C30253s> r4 = this.A01.A03(r6, r7);
        if (r4 != null) goto L6;
        return null;
    L6:
        ArrayList r3 = new ArrayList();
        int infoCount = r4.size();
        int r1 = 0;
    L7:
        if (r1 >= infoCount) goto L9;
        r3.add(r4.get(r1).A0M());
        r1 = r1 + 1;
        goto L7
    L9:
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30313z
    public final Object A5i(int r2) {
        C30253s compatInfo = this.A01.A01(r2);
        if (compatInfo != null) goto L7;
        return null;
    L7:
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC30313z
    public final boolean ADx(int r2, int r3, Bundle r4) {
        return this.A01.A04(r2, r3, r4);
    }
}
