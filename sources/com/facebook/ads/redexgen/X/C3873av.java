package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3873av implements C6U {
    public static String[] A05;
    public final /* synthetic */ AbstractC3883b5 A00;
    public final /* synthetic */ InterfaceC29621h A01;
    public final /* synthetic */ C29631i A02;
    public final /* synthetic */ C3780Yn A03;
    public final /* synthetic */ boolean A04;

    static {
        A05 = new String[]{"udExhBBZigXHD765", "VCbgsgLtwNII3DWSf3Df", "sJ3cSki5Ts1gkpIy0", "hudoenMQ7OfQJqKUwYviTAHkC5956B", "3GiDDKpH2PPu7", "VAV0OzmNbR17K1ZAu", "eIBPlY8UdwZIA15YBWaPzTw3Re1i6Niv", "w6ShnqqW6c5InpRu2fdQvGfdyx0XiT7r"};
    }

    public C3873av(C29631i r1, C3780Yn r2, boolean r3, AbstractC3883b5 r4, InterfaceC29621h r5) {
        this.A02 = r1;
        this.A03 = r2;
        this.A04 = r3;
        this.A00 = r4;
        this.A01 = r5;
    }

    private void A00(boolean r6) {
        if (r6 == false) goto L7;
        C3780Yn r3 = this.A03;
        String[] r2 = A05;
        String r1 = r2[7];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L6;
        String[] r4 = A05;
        r4[5] = "ua1Hqbcww3qJrVJ6O";
        r4[2] = "2U70GzBDbPON7gkn8";
        if (C3369Ih.A1O(r3) == true) goto L11;
    L14:
        this.A01.AAf();
        return;
    L11:
        if (this.A04 == false) goto L14;
        C29631i.A05(this.A02).add(PC.A01(this.A03, this.A00, 1, new C3874aw(this)));
        return;
    L6:
        throw new RuntimeException();
    L7:
        this.A01.AAe(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void AB2() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void ABB() {
        A00(true);
    }
}
