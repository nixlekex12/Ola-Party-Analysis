package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UP implements MA {
    public static String[] A02;
    public final /* synthetic */ C5V A00;
    public final /* synthetic */ UL A01;

    static {
        A02 = new String[]{"9zQQ", "ignw1BD", "Iwiu", "Rj9759ruFeEHfZFHtC0tN77N", "Yw9WW67qBp7nurOongm62UMTZpj72Daq", "XdprQx2", "zMrI2nkZvee1EVY6Hu3DKwgaLEX6aHI5", "7LD9TnQa5MzlVBDCJJS9JW3wW2x"};
    }

    public UP(UL r1, C5V r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.MA
    public final void AB6() {
        this.A01.A0D.A04(J9.A07, null);
        if (this.A01.A0a() == false) goto L6;
        return;
    L6:
        if (this.A01.A0X() == false) goto L9;
        this.A01.A0W(this.A00);
        return;
    L9:
        C5V r3 = this.A00;
        if (A02[7].length() != 27) goto L12;
        A02[4] = "TQLH18Rv5MEOVOxcIrRMtSKcbgUrlpIS";
        r3.finish(1);
        return;
    L12:
        throw new RuntimeException();
    }
}
