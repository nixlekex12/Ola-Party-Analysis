package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3288Fa extends AbstractC3868aq {
    public static String[] A04;
    public final /* synthetic */ FY A00;
    public final /* synthetic */ AbstractC3887b9 A01;
    public final /* synthetic */ FS A02;
    public final /* synthetic */ boolean A03;

    static {
        A04 = new String[]{"9yCAU6vHH5iW2uzgCW6HgdGPEZSQZZfL", "J47", "6rlZoFx9Uu0Bsrona1cKRXumzm4YYBbS", "bhq", "umQrlUDl61wUXIIBom7yT3QugrS", "j4Wkewb2uBFqLUCHLR63rcK9C", "eNU4QeIs11d2vjS0Im22LGZCKxJhHCKO", "6j5HGQ5u8FmBkqYMwiejF76PKOqfr1XC"};
    }

    public C3288Fa(FY r1, boolean r2, boolean r3, FS r4, AbstractC3887b9 r5) {
        this.A00 = r1;
        this.A03 = r3;
        this.A02 = r4;
        this.A01 = r5;
        super(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3868aq
    public final void A00() {
        FY.A00(this.A00).AD1(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3868aq
    public final void A01(boolean r6) {
        if (C3369Ih.A1R(FY.A02(this.A00)) == true) goto L5;
    L8:
        AtomicBoolean r4 = FY.A05(this.A00);
        if (A04[4].length() == 16) goto L12;
        String[] r2 = A04;
        r2[1] = "NG7";
        r2[3] = "cbl";
        r4.set(true);
        FY.A00(this.A00).ACy(this.A01);
        return;
    L12:
        throw new RuntimeException();
    L5:
        if (this.A03 == false) goto L8;
        FY r5 = this.A00;
        FY.A03(r5, PC.A01(FY.A02(r5), this.A02, 0, new C3894bG(this)));
    }
}
