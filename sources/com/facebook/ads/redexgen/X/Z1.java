package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Z1 {
    public static byte[] A02;
    public static final String A03 = null;
    public final AnonymousClass66 A00;
    public final C30856c A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 112);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{50, 84, 71, 78, 81, 67, 70, 75, 80, 73, 2, 7, 70, 2, 67, 85, 85, 71, 86, 85, 58, 92, 79, 86, 89, 75, 78, 83, 88, 81, 10, 83, 87, 75, 81, 79, 36, 10, 15, 93, 35, 69, 56, Utf8.REPLACEMENT_BYTE, 66, 52, 55, 60, 65, 58, -13, 64, 52, 69, 62, 72, 67, 13, -13, -8, 70, 25, 59, 46, 53, 56, 42, 45, 50, 55, 48, -23, Utf8.REPLACEMENT_BYTE, 50, 45, 46, 56, 3, -23, -18, 60, -33, -82, -31, -31, -79, -78, -81, -81, -88, -35, -77, -82, -83, -88, -84, -84, -32, -76, -88, -36, -83, -36, -82, -88, -83, -36, -83, -36, -32, -83, -33, -35, -34, -34, -32, -81, 58, 60, 47, 48, 47, 62, 45, 50, 19, 12, 9, 12, 13, 21, 12};
    }

    static {
        A02();
        A03 = Z1.class.getSimpleName();
    }

    public Z1(AnonymousClass66 r2, C3779Ym r3) {
        this.A00 = r2;
        r2.A3P(new Z3(this));
        this.A01 = new C30856c(r3);
        A01();
    }

    private void A01() {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(0, 20, 114), new Object[]{Integer.valueOf(this.A00.A62().size())});
    L5:
        Iterator<AnonymousClass69> r3 = this.A00.A62().iterator();
    L7:
        if (r3.hasNext() == false) goto L14;
        AnonymousClass69 r2 = r3.next();
        switch(AnonymousClass65.A00[r2.A8D().ordinal()]) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            default: goto L7;
        };
    L11:
        A05(r2.getUrl());
        goto L7
    L12:
        A06(r2.getUrl());
        goto L7
    L13:
        A04(r2.getUrl());
        goto L7
    L14:
        this.A01.A0W(new Z2(this), new C6V(A00(81, 36, 11), A00(125, 7, 46)));
    }

    public static /* synthetic */ void A03(Z1 r0) {
        r0.A01();
    }

    private void A04(String r11) {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(20, 20, 122), new Object[]{r11});
    L5:
        C30836a r4 = new C30836a(r11, -1, -1, A00(81, 36, 11), A00(125, 7, 46));
        r4.A01 = A00(117, 8, 90);
        this.A01.A0b(r4);
    }

    private void A05(String r7) {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(40, 21, 99), new Object[]{r7});
    L5:
        C6Y r3 = new C6Y(r7, A00(81, 36, 11), A00(125, 7, 46));
        r3.A04 = true;
        r3.A02 = A00(117, 8, 90);
        this.A01.A0X(r3);
    }

    private void A06(String r7) {
        if (BuildConfigApi.isDebug() == false) goto L5;
        String.format(Locale.US, A00(61, 20, 89), new Object[]{r7});
    L5:
        C6Y r3 = new C6Y(r7, A00(81, 36, 11), A00(125, 7, 46));
        r3.A04 = false;
        r3.A02 = A00(117, 8, 90);
        this.A01.A0a(r3);
    }
}
