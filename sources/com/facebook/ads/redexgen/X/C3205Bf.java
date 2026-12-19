package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3205Bf extends O7 {
    public static String[] A01;
    public final /* synthetic */ C3200Ba A00;

    static {
        A01 = new String[]{"3HJrVJ73tbjG2wlGP0Bv3sg114RWReqh", "KjbZJ14", "byIXsJDFT4cdH01hLIEiCoP3oVFxRmF5", "CAUeU9lKsEQJQ8oJs88JTqk7GAcDU2io", "xLviaKB4KZIhZN1GU0dHl8c6bwXdm9iC", "IMgVgO", "Wh2MWpRo7VbT5p9HRfne6LI8Uh8KJseH", "ItjfoHp0lrctiWkbEjfK3EyEN624ZUfA"};
    }

    public C3205Bf(C3200Ba r1) {
        this.A00 = r1;
    }

    private final void A00(O8 r4) {
        if (C3200Ba.A00(this.A00) != null) goto L5;
        return;
    L5:
        C3200Ba.A00(this.A00).ACY();
        if (A01[1].length() != 7) goto L8;
        A01[4] = "hS5VQsWNORhrf4LLsxqD30oOzabUAqI4";
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((O8) r1);
    }
}
