package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3730Wp implements D6 {
    public static String[] A05;
    public final int A00;
    public final SparseArray<DD> A01;
    public final SparseIntArray A02;
    public final C3360Hy A03;
    public final /* synthetic */ C3729Wo A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.D6
    public final void A4R(C3361Hz r14) {
        if (r14.A0E() == 2) goto L6;
        return;
    L6:
        if (C3729Wo.A02(this.A04) != 1) goto L8;
    L11:
        IB r7 = (IB) C3729Wo.A0E(this.A04).get(0);
    L12:
        r14.A0Z(2);
        int r6 = r14.A0I();
        int r9 = 5;
        r14.A0Z(5);
        r14.A0a(this.A03, 2);
        int r11 = 4;
        this.A03.A08(4);
        int r8 = 12;
        r14.A0Z(this.A03.A04(12));
        int r10 = 21;
        if (C3729Wo.A02(this.A04) == 2) goto L15;
    L17:
        this.A01.clear();
        this.A02.clear();
        int r12 = r14.A04();
    L18:
        if (r12 <= 0) goto L42;
        r14.A0a(this.A03, r9);
        int r2 = this.A03.A04(8);
        this.A03.A08(3);
        int r13 = this.A03.A04(13);
        this.A03.A08(r11);
        int r15 = this.A03.A04(r8);
        DA r1 = A00(r14, r15);
        if (r2 != 6) goto L22;
        r2 = r1.A00;
    L22:
        r12 = r12 - (r15 + 5);
        if (C3729Wo.A02(this.A04) != 2) goto L40;
        int r16 = r2;
    L26:
        if (C3729Wo.A08(this.A04).get(r16) == true) goto L27;
        if (C3729Wo.A02(this.A04) != 2) goto L39;
        if (r2 != r10) goto L39;
        C3729Wo r17 = this.A04;
        String[] r3 = A05;
        String r4 = r3[2];
        String r0 = r3[3];
        if (r4.length() == r0.length()) goto L54;
        A05[0] = "McoDKrxcl9g055s4tJZatQwjzcY0TxoH";
        DD r5 = C3729Wo.A0B(r17);
    L35:
        if (C3729Wo.A02(this.A04) == 2) goto L37;
    L38:
        this.A02.put(r16, r13);
        this.A01.put(r16, r5);
        goto L27
    L37:
        if (r13 >= this.A02.get(r16, Segment.SIZE)) goto L27;
    L54:
        throw new RuntimeException();
    L39:
        r5 = C3729Wo.A0A(this.A04).A4j(r2, r1);
    L27:
        r9 = 5;
        r11 = 4;
        r8 = 12;
        r10 = 21;
        goto L18
    L40:
        r16 = r13;
        goto L26
    L42:
        int r18 = this.A02.size();
        int r19 = 0;
    L43:
        if (r19 >= r18) goto L56;
        int r110 = this.A02.keyAt(r19);
        C3729Wo.A08(this.A04).put(r110, true);
        DD r20 = this.A01.valueAt(r19);
        if (r20 == null) goto L52;
        C3729Wo r111 = this.A04;
        String[] r21 = A05;
        String r22 = r21[5];
        String r23 = r21[4];
        if (r22.length() == r23.length()) goto L54;
        A05[0] = "prZScD3eoAfWT6wNb9RUJeZXyBQ1ma5M";
        if (r20 == C3729Wo.A0B(r111)) goto L51;
        r20.A8q(r7, C3729Wo.A09(this.A04), new DC(r6, r110, Segment.SIZE));
    L51:
        C3729Wo.A07(this.A04).put(this.A02.valueAt(r19), r20);
    L52:
        r19 = r19 + 1;
        goto L43
    L56:
        if (C3729Wo.A02(this.A04) == 2) goto L58;
        int r24 = 0;
        C3729Wo.A07(this.A04).remove(this.A00);
        C3729Wo r25 = this.A04;
        if (C3729Wo.A02(r25) != 1) goto L66;
    L63:
        C3729Wo.A03(r25, r24);
        if (C3729Wo.A00(this.A04) != 0) goto L77;
        C3729Wo.A09(this.A04).A5Y();
        C3729Wo.A0I(this.A04, true);
        return;
    L77:
        return;
    L66:
        r24 = C3729Wo.A00(this.A04) - 1;
        goto L63
    L58:
        if (C3729Wo.A0H(this.A04) == true) goto L76;
        C3729Wo.A09(this.A04).A5Y();
        C3729Wo.A03(this.A04, 0);
        C3729Wo.A0I(this.A04, true);
        return;
    L76:
        return;
    L15:
        if (C3729Wo.A0B(this.A04) != null) goto L17;
        DA r26 = new DA(21, null, null, new byte[0]);
        C3729Wo r27 = this.A04;
        C3729Wo.A0C(r27, C3729Wo.A0A(r27).A4j(21, r26));
        C3729Wo.A0B(this.A04).A8q(r7, C3729Wo.A09(this.A04), new DC(r6, 21, Segment.SIZE));
        goto L17
    L8:
        if (C3729Wo.A02(this.A04) == 2) goto L11;
        if (C3729Wo.A00(this.A04) == 1) goto L11;
        r7 = new IB(((IB) C3729Wo.A0E(this.A04).get(0)).A03());
        C3729Wo.A0E(this.A04).add(r7);
        goto L12
    }

    static {
        A05 = new String[]{"ZoOhGYHP8SNfCMTpI8hB8esJvCxQNk4a", "iCY0vtQk2BMTn8YKksXnllwhxYcEMWPa", "FRJmrfeKqiG8dvU06WzW6", "wyGcQq4l", "", "l2", "ODNaIWitniiqKmZchEPotBtPtmPon6SS", "r1S7VBlY5d2QYAsiLWImTDUS2fBhu4wR"};
    }

    public C3730Wp(C3729Wo r3, int r4) {
        this.A04 = r3;
        this.A03 = new C3360Hy(new byte[5]);
        this.A01 = new SparseArray();
        this.A02 = new SparseIntArray();
        this.A00 = r4;
    }

    private DA A00(C3361Hz r14, int r15) {
        int r6 = r14.A06();
        int r7 = r6 + r15;
        int r5 = -1;
        String language = null;
        ArrayList r3 = null;
    L4:
        if (r14.A06() >= r7) goto L39;
        int descriptorsStartPosition = r14.A0E();
        int r0 = r14.A0E();
        int positionOfNextDescriptor = r14.A06() + r0;
        if (descriptorsStartPosition != 5) goto L20;
        long r11 = r14.A0M();
        if (r11 != C3729Wo.A06()) goto L11;
        r5 = 129;
    L10:
        r14.A0Z(positionOfNextDescriptor - r14.A06());
        goto L4
    L11:
        long formatIdentifier = C3729Wo.A04();
        if (A05[0].charAt(13) == 108) goto L38;
        String[] r2 = A05;
        r2[5] = "OX";
        r2[4] = "";
        if (r11 != formatIdentifier) goto L17;
        r5 = 135;
        goto L10
    L17:
        if (r11 != C3729Wo.A05()) goto L10;
        r5 = 36;
        goto L10
    L38:
        throw new RuntimeException();
    L20:
        if (descriptorsStartPosition != 106) goto L23;
        r5 = 129;
        goto L10
    L23:
        if (descriptorsStartPosition != 122) goto L26;
        r5 = 135;
        goto L10
    L26:
        if (descriptorsStartPosition != 123) goto L29;
        r5 = 138;
        goto L10
    L29:
        if (descriptorsStartPosition != 10) goto L32;
        language = r14.A0S(3).trim();
        goto L10
    L32:
        if (descriptorsStartPosition != 89) goto L10;
        r5 = 89;
        r3 = new ArrayList();
    L35:
        if (r14.A06() >= positionOfNextDescriptor) goto L10;
        String r10 = r14.A0S(3).trim();
        int r9 = r14.A0E();
        byte[] r1 = new byte[4];
        r14.A0c(r1, 0, 4);
        r3.add(new D9(r10, r9, r1));
        goto L35
    L39:
        r14.A0Y(r7);
        return new DA(r5, language, r3, Arrays.copyOfRange(r14.A00, r6, r7));
    }

    @Override // com.facebook.ads.redexgen.X.D6
    public final void A8q(IB r1, InterfaceC3220Bu r2, DC r3) {
    }
}
