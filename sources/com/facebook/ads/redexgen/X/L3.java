package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdSize;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class L3 {
    public static byte[] A00;
    public static String[] A01;
    public static final Map<EnumC3388Je, EnumC3390Jg> A02 = null;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 25);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A00 = new byte[]{125, 95, 80, 25, 74, 30, 93, 76, 91, 95, 74, 91, 30, 127, 90, 109, 87, 68, 91, 30, 75, 77, 87, 80, 89, 30, 74, 86, 87, 77, 30, 73, 87, 90, 74, 86, 30, 95, 80, 90, 30, 86, 91, 87, 89, 86, 74, 16, 115, 72, 77, 72, 73, 81, 72, 6, 103, 66, 117, 79, 92, 67, 6, 82, 95, 86, 67, 8};
    }

    static {
        A01 = new String[]{"gFe3mTVqEc", "o3XICwck3thy8t5khkuFfgIyTYcE10rb", "CXZamXhEArpjjLRWzP01hTJHhdHKIPhL", "oFEH5ENhqq8Jzm18l75xaKQx7AXJNwzV", "R1QKRY6v8stJjzPTGoE1sFm3d511QSKK", "fRlItu1oZcW1vgjv2TfsauDW1x1gg146", "rMZj8KW6uJSswCV0wJ61u4oJuHgPLcpr", "VRcOG4k1oxgWu574CIBxVkEWQ"};
        A07();
        HashMap r2 = new HashMap();
        A02 = r2;
        r2.put(EnumC3388Je.A08, EnumC3390Jg.A0C);
        r2.put(EnumC3388Je.A06, EnumC3390Jg.A0E);
        r2.put(EnumC3388Je.A05, EnumC3390Jg.A0D);
    }

    public static AdSize A00(EnumC3388Je r2) {
        return AdSize.fromWidthAndHeight(r2.A03(), r2.A02());
    }

    public static AdSize A01(EnumC3390Jg r3) {
        Iterator<Map.Entry<EnumC3388Je, EnumC3390Jg>> r2 = A02.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Map.Entry<EnumC3388Je, EnumC3390Jg> r1 = r2.next();
        if (r1.getValue() != r3) goto L4;
        return A00(r1.getKey());
    L9:
        AdSize r4 = AdSize.BANNER_320_50;
        if (A01[2].charAt(13) != 'L') goto L12;
        String[] r5 = A01;
        r5[3] = "8yxIcOBY3dyXYw8tx9RnPYEelWv3PiEU";
        r5[5] = "RuT7gwLbx9UlwnZGushHq4GsGVsr9kdh";
        return r4;
    L12:
        throw new RuntimeException();
    }

    public static EnumC3388Je A02(int r2) {
        switch(r2) {
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 100: goto L6;
            default: goto L4;
        };
    L4:
        throw new IllegalArgumentException(A06(48, 20, 63));
    L6:
        return EnumC3388Je.A07;
    L8:
        return EnumC3388Je.A08;
    L10:
        return EnumC3388Je.A06;
    L12:
        return EnumC3388Je.A05;
    L14:
        return EnumC3388Je.A04;
    }

    public static EnumC3388Je A03(int r2, int r3) {
        if (EnumC3388Je.A07.A02() != r3) goto L13;
        if (EnumC3388Je.A07.A03() != r2) goto L13;
        EnumC3388Je r4 = EnumC3388Je.A07;
        if (A01[2].charAt(13) != 'L') goto L9;
        String[] r5 = A01;
        r5[4] = "oPyqycdUDaMLkpnFUSD1lOVVut5Ak4ux";
        r5[6] = "t44MnsVi8idfM7jbHI01veBsrnLqKP4H";
        return r4;
    L9:
        throw new RuntimeException();
    L13:
        if (EnumC3388Je.A04.A02() != r3) goto L19;
        if (EnumC3388Je.A04.A03() != r2) goto L19;
        return EnumC3388Je.A04;
    L19:
        if (EnumC3388Je.A05.A02() != r3) goto L29;
        if (EnumC3388Je.A05.A03() != r2) goto L29;
        EnumC3388Je r6 = EnumC3388Je.A05;
        if (A01[1].charAt(1) == 'd') goto L27;
        String[] r7 = A01;
        r7[4] = "zTuOoFSTcjvo6siKnZ91TQqR6FN8Kxgy";
        r7[6] = "bIxUq8CGRMwo1zGvdui1T5X5wsDAfXTH";
        return r6;
    L27:
        throw new RuntimeException();
    L29:
        if (EnumC3388Je.A06.A02() != r3) goto L35;
        if (EnumC3388Je.A06.A03() != r2) goto L35;
        return EnumC3388Je.A06;
    L35:
        if (EnumC3388Je.A08.A02() != r3) goto L41;
        if (EnumC3388Je.A08.A03() != r2) goto L41;
        return EnumC3388Je.A08;
    L41:
        throw new IllegalArgumentException(A06(0, 48, 39));
    }

    public static EnumC3388Je A04(AdSize r2) {
        return A03(r2.getWidth(), r2.getHeight());
    }

    public static EnumC3390Jg A05(EnumC3388Je r3) {
        EnumC3390Jg adTemplate = A02.get(r3);
        if (adTemplate != null) goto L10;
        EnumC3390Jg r4 = EnumC3390Jg.A0F;
        if (A01[1].charAt(1) == 'd') goto L9;
        String[] r2 = A01;
        r2[3] = "UG6JCyDXDBzWMb76AfK0hQ3l3bgkgswO";
        r2[5] = "9YhmwLNWXnVy8pTRO5fFllqJZ4ALiPvn";
        return r4;
    L9:
        throw new RuntimeException();
    L10:
        return adTemplate;
    }
}
