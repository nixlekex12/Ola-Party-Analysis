package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class G7 {
    public static byte[] A07;
    public static String[] A08;
    public static final byte[] A09 = null;
    public static final byte[] A0A = null;
    public static final byte[] A0B = null;
    public Bitmap A00;
    public final Canvas A01;
    public final Paint A02;
    public final Paint A03;
    public final C3311Fz A04;
    public final G0 A05;
    public final G6 A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3311Fz A04(C3360Hy r17, int r18) {
        int r1 = 8;
        int r11 = r17.A04(8);
        r17.A08(8);
        int r16 = r18 - 2;
        int[] r10 = A0F();
        int[] r7 = A0G();
        int[] r6 = A0H();
    L3:
        if (r16 <= 0) goto L19;
        int r19 = r17.A04(r1);
        int r3 = r17.A04(r1);
        int r2 = r16 - 2;
        if ((r3 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L15;
        int[] r110 = r10;
    L8:
        if ((r3 & 1) == 0) goto L13;
        int r9 = r17.A04(r1);
        int r13 = r17.A04(r1);
        int r12 = r17.A04(r1);
        int r0 = r17.A04(r1);
        r16 = r2 - 4;
    L10:
        if (r9 != 0) goto L12;
        r13 = 0;
        r12 = 0;
        r0 = 255;
    L12:
        r110[r19] = A00((byte) (255 - (r0 & 255)), IF.A06((int) (((double) r9) + (((double) (r13 - 128)) * 1.402d)), 0, 255), IF.A06((int) ((((double) r9) - (((double) (r12 - 128)) * 0.34414d)) - (((double) (r13 - 128)) * 0.71414d)), 0, 255), IF.A06((int) (((double) r9) + (((double) (r12 - 128)) * 1.772d)), 0, 255));
        r1 = 8;
        goto L3
    L13:
        r9 = r17.A04(6) << 2;
        r13 = r17.A04(4) << 4;
        r12 = r17.A04(4) << 4;
        r0 = r17.A04(2) << 6;
        r16 = r2 - 2;
        goto L10
    L15:
        if ((r3 & 64) == 0) goto L17;
        r110 = r7;
        goto L8
    L17:
        r110 = r6;
        goto L8
    L19:
        return new C3311Fz(r11, r10, r7, r6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static G0 A05(C3360Hy r7) {
        r7.A08(4);
        boolean r1 = r7.A0F();
        r7.A08(3);
        int r2 = r7.A04(16);
        int r3 = r7.A04(16);
        if (r1 == false) goto L7;
        int r4 = r7.A04(16);
        int r5 = r7.A04(16);
        int r6 = r7.A04(16);
        int r8 = r7.A04(16);
    L6:
        return new G0(r2, r3, r4, r5, r6, r8);
    L7:
        r4 = 0;
        r6 = 0;
        r8 = r3;
        r5 = r2;
        goto L6
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static G4 A08(C3360Hy r25, int r26) {
        int r1 = 8;
        int r10 = r25.A04(8);
        r25.A08(4);
        boolean r11 = r25.A0F();
        r25.A08(3);
        int r12 = r25.A04(16);
        int r13 = r25.A04(16);
        int r14 = r25.A04(3);
        int r15 = r25.A04(3);
        r25.A08(2);
        int r16 = r25.A04(8);
        int r17 = r25.A04(8);
        int r18 = r25.A04(4);
        int r19 = r25.A04(2);
        r25.A08(2);
        int r9 = r26 - 10;
        SparseArray r8 = new SparseArray();
    L3:
        if (r9 <= 0) goto L10;
        int r7 = r25.A04(16);
        int r6 = r25.A04(2);
        int r22 = r25.A04(2);
        int r23 = r25.A04(12);
        r25.A08(4);
        int r24 = r25.A04(12);
        r9 = r9 - 6;
        int r27 = 0;
        int r28 = 0;
        if (r6 == 1) goto L7;
        if (r6 == 2) goto L7;
    L8:
        r8.put(r7, new G5(r6, r22, r23, r24, r27, r28));
        r1 = 8;
    L7:
        r27 = r25.A04(r1);
        r28 = r25.A04(r1);
        r9 = r9 - 2;
        goto L8
    L10:
        return new G4(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r8);
    }

    public static String A09(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 17);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0A() {
        A07 = new byte[]{18, 55, 34, 55, 118, 48, Utf8.REPLACEMENT_BYTE, 51, 58, 50, 118, 58, 51, 56, 49, 34, 62, 118, 51, 46, 53, 51, 51, 50, 37, 118, 58, Utf8.REPLACEMENT_BYTE, 59, Utf8.REPLACEMENT_BYTE, 34, 106, 88, 76, 126, 79, 92, 93, 75, 92};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final List<C3299Fn> A0I(byte[] r26, int r27) {
        C3360Hy r2 = new C3360Hy(r26, r27);
    L4:
        if (r2.A01() < 48) goto L9;
        if (r2.A04(8) != 15) goto L9;
        A0C(r2, this.A06);
    L9:
        if (this.A06.A01 != null) goto L13;
        return Collections.emptyList();
    L13:
        if (this.A06.A00 == null) goto L56;
        G0 r3 = this.A06.A00;
    L16:
        if (this.A00 != null) goto L18;
    L21:
        Bitmap r1 = Bitmap.createBitmap(r3.A05 + 1, r3.A00 + 1, Bitmap.Config.ARGB_8888);
        this.A00 = r1;
        this.A01.setBitmap(r1);
    L22:
        ArrayList r16 = new ArrayList();
        SparseArray<G3> r6 = this.A06.A01.A03;
        int r4 = 0;
    L24:
        if (r4 >= r6.size()) goto L59;
        G3 r7 = r6.valueAt(r4);
        G4 r0 = this.A06.A08.get(r6.keyAt(r4));
        int r5 = r7.A00 + r3.A02;
        int r8 = r7.A01 + r3.A04;
        this.A01.clipRect(r5, r8, Math.min(r0.A08 + r5, r3.A01), Math.min(r0.A02 + r8, r3.A03), Region.Op.REPLACE);
        C3311Fz r10 = this.A06.A06.get(r0.A00);
        if (r10 != null) goto L30;
        r10 = this.A06.A04.get(r0.A00);
        if (r10 != null) goto L30;
        r10 = this.A04;
    L30:
        SparseArray<G5> r13 = r0.A09;
        int r12 = 0;
    L32:
        if (r12 >= r13.size()) goto L46;
        int r15 = r13.keyAt(r12);
        G5 r14 = r13.valueAt(r12);
        G1 r11 = this.A06.A07.get(r15);
        String[] r9 = A08;
        if (r9[0].charAt(24) == r9[7].charAt(24)) goto L58;
        A08[1] = "0wDldquZfVkccfOmGfzJ1HL0d6oT0";
        if (r11 != null) goto L38;
        r11 = this.A06.A05.get(r15);
    L38:
        if (r11 == null) goto L43;
        if (r11.A01 == false) goto L44;
        Paint r17 = null;
    L42:
        G1 r18 = r11;
        A0B(r18, r10, r0.A01, r5 + r14.A02, r8 + r14.A05, r17, this.A01);
        goto L43
    L44:
        r17 = this.A02;
    L43:
        r12 = r12 + 1;
        goto L32
    L58:
        throw new RuntimeException();
    L46:
        if (r0.A0A == false) goto L51;
        if (r0.A01 != 3) goto L53;
        int r19 = r10.A03[r0.A07];
    L50:
        this.A03.setColor(r19);
        this.A01.drawRect(r5, r8, r0.A08 + r5, r0.A02 + r8, this.A03);
        goto L51
    L53:
        if (r0.A01 != 2) goto L55;
        r19 = r10.A02[r0.A06];
        goto L50
    L55:
        r19 = r10.A01[r0.A05];
    L51:
        r16.add(new C3299Fn(Bitmap.createBitmap(this.A00, r5, r8, r0.A08, r0.A02), r5 / r3.A05, 0, r8 / r3.A00, 0, r0.A08 / r3.A05, r0.A02 / r3.A00));
        this.A01.drawColor(0, PorterDuff.Mode.CLEAR);
        r4 = r4 + 1;
        goto L24
    L59:
        return r16;
    L18:
        if ((r3.A05 + 1) != this.A00.getWidth()) goto L21;
        if ((r3.A00 + 1) == this.A00.getHeight()) goto L22;
    L56:
        r3 = this.A05;
        goto L16
    }

    static {
        A08 = new String[]{"qcU5l5rVDanZ0IBZnB67EILhI18GgdFe", "32XpuNghlFeF4zyqPL948gmCUNCGk", "bftD5DkqR73p2Uf2yBhEF5T9UOvyv9s", "0", "qryxRa4yOsFNWhLtu25s3YxhDLRy", "", "tLr9RBWs5E21", "UeFN6nMF8sjHvHxScJIKm37Ehl9oCVg2"};
        A0A();
        A09 = new byte[]{0, 7, 8, 15};
        A0A = new byte[]{0, 119, -120, -1};
        A0B = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public G7(int r9, int r10) {
        Paint r2 = new Paint();
        this.A02 = r2;
        r2.setStyle(Paint.Style.FILL_AND_STROKE);
        r2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        r2.setPathEffect(null);
        Paint r3 = new Paint();
        this.A03 = r3;
        r3.setStyle(Paint.Style.FILL);
        r3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        r3.setPathEffect(null);
        this.A01 = new Canvas();
        this.A05 = new G0(719, 575, 0, 719, 0, 575);
        this.A04 = new C3311Fz(0, A0F(), A0G(), A0H());
        this.A06 = new G6(r9, r10);
    }

    public static int A00(int r1, int r2, int r3, int r4) {
        return (((r1 << 24) | (r2 << 16)) | (r3 << 8)) | r4;
    }

    public static int A01(C3360Hy r14, int[] r15, byte[] r16, int r17, int r18, Paint r19, Canvas r20) {
        int r3 = r17;
        boolean r6 = false;
    L3:
        int r7 = 0;
        int r5 = 0;
        r5 = 0;
        r5 = 0;
        r5 = 0;
        int r8 = r14.A04(2);
        if (r8 == 0) goto L10;
        r7 = 1;
        if (A08[1].length() != 29) goto L8;
        A08[6] = "cKDkKJCaTP5Z";
        r5 = r8;
    L30:
        if (r7 != 0) goto L32;
    L36:
        r3 = r3 + r7;
        if (r6 == false) goto L3;
        return r3;
    L32:
        if (r19 == null) goto L36;
        if (r16 == null) goto L35;
        r5 = r16[r5];
    L35:
        r19.setColor(r15[r5]);
        r20.drawRect(r3, r18, r3 + r7, r18 + 1, r19);
        goto L36
    L8:
        throw new RuntimeException();
    L10:
        if (r14.A0F() == false) goto L16;
        r7 = r14.A04(3) + 3;
        r5 = r14.A04(2);
        if (A08[1].length() != 29) goto L30;
        A08[1] = "Xe5wyvwrL1rxQiCfD8ENREY9AaRUH";
        goto L30
    L16:
        if (r14.A0F() == false) goto L19;
        r7 = 1;
        goto L30
    L19:
        switch(r14.A04(2)) {
            case 0: goto L28;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L21;
            default: goto L30;
        };
    L21:
        r7 = r14.A04(8) + 29;
        if (A08[1].length() != 29) goto L24;
        A08[5] = "eZC8v48u";
        r5 = r14.A04(2);
        goto L30
    L24:
        throw new RuntimeException();
    L26:
        r7 = r14.A04(4) + 12;
        r5 = r14.A04(2);
        goto L30
    L27:
        r7 = 2;
        goto L30
    L28:
        r6 = true;
        goto L30
    }

    public static int A02(C3360Hy r14, int[] r15, byte[] r16, int r17, int r18, Paint r19, Canvas r20) {
        int r3 = r17;
        boolean r7 = false;
    L3:
        int peek = 0;
        int r0 = r14.A04(4);
        if (r0 == 0) goto L20;
        peek = 1;
    L6:
        if (peek != 0) goto L8;
    L16:
        r3 = r3 + peek;
        if (r7 == false) goto L3;
        return r3;
    L8:
        if (r19 == null) goto L16;
        if (r16 == null) goto L11;
        r0 = r16[r0];
    L11:
        r19.setColor(r15[r0]);
        float r9 = r3;
        float r10 = r18;
        if (A08[6].length() != 12) goto L14;
        A08[1] = "PxagUxU0Gd3Wd2jZQY5J7se2mW8fT";
        r20.drawRect(r9, r10, r3 + peek, r18 + 1, r19);
        goto L16
    L14:
        throw new RuntimeException();
    L20:
        if (r14.A0F() == true) goto L26;
        int r1 = r14.A04(3);
        if (r1 == 0) goto L24;
        peek = r1 + 2;
        r0 = 0;
        goto L6
    L24:
        r7 = true;
        r0 = 0;
        goto L6
    L26:
        if (r14.A0F() == true) goto L29;
        peek = r14.A04(2) + 4;
        r0 = r14.A04(4);
        goto L6
    L29:
        switch(r14.A04(2)) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L31;
            default: goto L30;
        };
    L30:
        r0 = 0;
        goto L6
    L31:
        peek = r14.A04(8) + 25;
        String[] r2 = A08;
        if (r2[3].length() == r2[4].length()) goto L41;
        A08[6] = "tDVEwF5JbpPt";
        r0 = r14.A04(4);
        goto L6
    L41:
        throw new RuntimeException();
    L34:
        peek = r14.A04(4) + 9;
        r0 = r14.A04(4);
        goto L6
    L35:
        peek = 2;
        r0 = 0;
        goto L6
    L36:
        peek = 1;
        if (A08[1].length() == 29) goto L39;
        r0 = 0;
        goto L6
    L39:
        String[] r4 = A08;
        r4[3] = "b";
        r4[4] = "RKCQrML1KI9i2rbeBXbE06C32ORX";
        r0 = 0;
        goto L6
    }

    public static int A03(C3360Hy r14, int[] r15, byte[] r16, int r17, int r18, Paint r19, Canvas r20) {
        int r3 = r17;
        boolean r7 = false;
    L3:
        int r0 = r14.A04(8);
        if (r0 == 0) goto L16;
        int clutIndex = 1;
    L6:
        if (clutIndex != 0) goto L8;
    L12:
        r3 = r3 + clutIndex;
        if (r7 == false) goto L3;
        return r3;
    L8:
        if (r19 == null) goto L12;
        if (r16 == null) goto L11;
        r0 = r16[r0];
    L11:
        r19.setColor(r15[r0]);
        r20.drawRect(r3, r18, r3 + clutIndex, r18 + 1, r19);
        goto L12
    L16:
        if (r14.A0F() == true) goto L25;
        clutIndex = r14.A04(7);
        if (A08[6].length() != 12) goto L20;
        A08[1] = "SuejjuLnG0h9t9VMaryqiTg33Oi2Z";
        if (clutIndex == 0) goto L24;
        r0 = 0;
        goto L6
    L24:
        r7 = true;
        clutIndex = 0;
        r0 = 0;
        goto L6
    L20:
        throw new RuntimeException();
    L25:
        clutIndex = r14.A04(7);
        r0 = r14.A04(8);
        goto L6
    }

    public static G1 A06(C3360Hy r7) {
        int r5 = r7.A04(16);
        r7.A08(4);
        int objectId = r7.A04(2);
        boolean r4 = r7.A0F();
        r7.A08(1);
        byte[] r3 = null;
        byte[] r2 = null;
        if (objectId != 1) goto L7;
        int numberOfCodes = r7.A04(8);
        r7.A08(numberOfCodes * 16);
    L6:
        return new G1(r5, r4, r3, r2);
    L7:
        if (objectId != 0) goto L6;
        int objectCodingMethod = r7.A04(16);
        int objectId2 = r7.A04(16);
        if (objectCodingMethod <= 0) goto L11;
        r3 = new byte[objectCodingMethod];
        r7.A0E(r3, 0, objectCodingMethod);
    L11:
        if (objectId2 <= 0) goto L13;
        r2 = new byte[objectId2];
        r7.A0E(r2, 0, objectId2);
        goto L6
    L13:
        r2 = r3;
        goto L6
    }

    public static G2 A07(C3360Hy r10, int r11) {
        int r8 = r10.A04(8);
        int r7 = r10.A04(4);
        int r6 = r10.A04(2);
        r10.A08(2);
        int r5 = r11 - 2;
        SparseArray r4 = new SparseArray();
    L3:
        if (r5 <= 0) goto L6;
        int remainingLength = r10.A04(8);
        r10.A08(8);
        int version = r10.A04(16);
        int timeoutSecs = r10.A04(16);
        r5 = r5 - 6;
        r4.put(remainingLength, new G3(version, timeoutSecs));
        goto L3
    L6:
        return new G2(r8, r7, r6, r4);
    }

    public static void A0B(G1 r9, C3311Fz r10, int r11, int r12, int r13, Paint r14, Canvas r15) {
        if (r11 != 3) goto L8;
        int[] r3 = r10.A03;
    L5:
        A0D(r9.A03, r3, r11, r12, r13, r14, r15);
        A0D(r9.A02, r3, r11, r12, r13 + 1, r14, r15);
        return;
    L8:
        if (A08[2].length() == 20) goto L14;
        A08[1] = "74G7JuTvJBV0INH1XI3DUfK6d2EWZ";
        if (r11 != 2) goto L12;
        r3 = r10.A02;
        goto L5
    L12:
        r3 = r10.A01;
        goto L5
    L14:
        throw new RuntimeException();
    }

    public static void A0C(C3360Hy r6, G6 r7) {
        int r5 = r6.A04(8);
        int r4 = r6.A04(16);
        int pageId = r6.A04(16);
        int dataFieldLimit = r6.A02() + pageId;
        int dataFieldLength = pageId * 8;
        int segmentType = r6.A01();
        if (dataFieldLength <= segmentType) goto L6;
        Log.w(A09(31, 9, 63), A09(0, 31, 71));
        int segmentType2 = r6.A01();
        r6.A08(segmentType2);
        return;
    L6:
        switch(r5) {
            case 16: goto L33;
            case 17: goto L24;
            case 18: goto L18;
            case 19: goto L12;
            case 20: goto L9;
            default: goto L7;
        };
    L7:
        int segmentType3 = r6.A02();
        r6.A09(dataFieldLimit - segmentType3);
        return;
    L9:
        int segmentType4 = r7.A03;
        if (r4 != segmentType4) goto L7;
        r7.A00 = A05(r6);
        goto L7
    L12:
        int segmentType5 = r7.A03;
        if (r4 != segmentType5) goto L15;
        G1 r2 = A06(r6);
        SparseArray<G1> r1 = r7.A07;
        int segmentType6 = r2.A00;
        r1.put(segmentType6, r2);
        goto L7
    L15:
        int segmentType7 = r7.A02;
        if (r4 != segmentType7) goto L7;
        G1 r3 = A06(r6);
        SparseArray<G1> r8 = r7.A05;
        int segmentType8 = r3.A00;
        r8.put(segmentType8, r3);
        goto L7
    L18:
        int segmentType9 = r7.A03;
        if (r4 != segmentType9) goto L21;
        C3311Fz r9 = A04(r6, pageId);
        SparseArray<C3311Fz> r10 = r7.A06;
        int segmentType10 = r9.A00;
        r10.put(segmentType10, r9);
        goto L7
    L21:
        int segmentType11 = r7.A02;
        if (r4 != segmentType11) goto L7;
        C3311Fz r11 = A04(r6, pageId);
        SparseArray<C3311Fz> r12 = r7.A04;
        int segmentType12 = r11.A00;
        r12.put(segmentType12, r11);
        goto L7
    L24:
        G2 r13 = r7.A01;
        int segmentType13 = r7.A03;
        if (r4 != segmentType13) goto L7;
        if (r13 == null) goto L7;
        G4 regionComposition = A08(r6, pageId);
        int segmentType14 = r13.A00;
        if (segmentType14 != 0) goto L30;
        SparseArray<G4> r14 = r7.A08;
        int segmentType15 = regionComposition.A03;
        regionComposition.A00(r14.get(segmentType15));
    L30:
        SparseArray<G4> r15 = r7.A08;
        String[] r16 = A08;
        String r17 = r16[3];
        String r0 = r16[4];
        int dataFieldLength2 = r17.length();
        int segmentType16 = r0.length();
        if (dataFieldLength2 == segmentType16) goto L48;
        A08[6] = "mahKYWCII7kQ";
        int segmentType17 = regionComposition.A03;
        r15.put(segmentType17, regionComposition);
        goto L7
    L48:
        throw new RuntimeException();
    L33:
        int segmentType18 = r7.A03;
        if (r4 != segmentType18) goto L7;
        G2 pageComposition = r7.A01;
        G2 current = A07(r6, pageId);
        int dataFieldLength3 = A08[2].length();
        if (dataFieldLength3 == 20) goto L40;
        String[] r18 = A08;
        r18[0] = "SOWWurFjCTsQ5JKY9OnGZdezCI3KtXYI";
        r18[7] = "V4dNvY88haURe4qy074bHXOdfnJc7iQY";
        int segmentType19 = current.A00;
        if (segmentType19 == 0) goto L43;
    L39:
        r7.A01 = current;
        r7.A08.clear();
        r7.A06.clear();
        r7.A07.clear();
    L43:
        if (pageComposition == null) goto L7;
        int dataFieldLength4 = pageComposition.A02;
        int segmentType20 = current.A02;
        if (dataFieldLength4 == segmentType20) goto L7;
        r7.A01 = current;
        goto L7
    L40:
        A08[5] = "eHaCLq5ayPLh";
        int segmentType21 = current.A00;
        if (segmentType21 == 0) goto L43;
        goto L43
    }

    public static void A0D(byte[] r14, int[] r15, int r16, int r17, int r18, Paint r19, Canvas r20) {
        int line = r18;
        C3360Hy r8 = new C3360Hy(r14);
        byte[] clutMapTable2To8 = null;
        byte[] clutMapTable2To4 = null;
        int column = r17;
    L4:
        if (r8.A01() == 0) goto L38;
        switch(r8.A04(8)) {
            case 16: goto L19;
            case 17: goto L13;
            case 18: goto L12;
            case 32: goto L11;
            case 33: goto L10;
            case 34: goto L9;
            case 240: goto L8;
            default: goto L4;
        };
    L8:
        line = line + 2;
        column = r17;
        goto L4
    L9:
        clutMapTable2To4 = A0E(16, 8, r8);
        goto L4
    L10:
        clutMapTable2To4 = A0E(4, 8, r8);
        goto L4
    L11:
        clutMapTable2To8 = A0E(4, 4, r8);
        goto L4
    L12:
        column = A03(r8, r15, null, column, line, r19, r20);
        goto L4
    L13:
        if (r16 != 3) goto L18;
        if (0 != 0) goto L17;
        byte[] clutMapTable4To8 = A0B;
    L16:
        column = A02(r8, r15, clutMapTable4To8, column, line, r19, r20);
        r8.A05();
        goto L4
    L17:
        clutMapTable4To8 = null;
        goto L16
    L18:
        clutMapTable4To8 = null;
        goto L16
    L19:
        if (r16 != 3) goto L27;
        if (clutMapTable2To4 != null) goto L25;
        byte[] clutMapTable4To9 = A0A;
    L23:
        if (A08[5].length() == 5) goto L35;
        A08[1] = "sxwfPuAvCy0meNXm9qprXKFgJpDmZ";
        column = A01(r8, r15, clutMapTable4To9, column, line, r19, r20);
        r8.A05();
        goto L4
    L35:
        throw new RuntimeException();
    L25:
        clutMapTable4To9 = clutMapTable2To4;
        goto L23
    L27:
        if (r16 != 2) goto L31;
        if (clutMapTable2To8 != null) goto L30;
        clutMapTable4To9 = A09;
        goto L23
    L30:
        clutMapTable4To9 = clutMapTable2To8;
        goto L23
    L31:
        clutMapTable4To9 = null;
        if (A08[5].length() == 5) goto L37;
        String[] r2 = A08;
        r2[0] = "aCQdDxqS2bkmSWw219FL9FrVQLNlGxjh";
        r2[7] = "CXVqOrR1KNECyNPiemwICdwFVxmD3XsB";
        goto L23
    L37:
        throw new RuntimeException();
    }

    public static byte[] A0E(int r3, int r4, C3360Hy r5) {
        byte[] r2 = new byte[r3];
        int i = 0;
    L3:
        if (i >= r3) goto L5;
        r2[i] = (byte) r5.A04(r4);
        i = i + 1;
        goto L3
    L5:
        return r2;
    }

    public static int[] A0F() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public static int[] A0G() {
        int[] r5 = new int[16];
        r5[0] = 0;
        int r4 = 1;
    L4:
        if (r4 >= r5.length) goto L37;
        if (r4 >= 8) goto L11;
        int r3 = r4 & 1;
        if (A08[1].length() != 29) goto L10;
        A08[6] = "OBOqbcJ5TVgi";
        if (r3 == 0) goto L36;
        int i = 255;
    L27:
        if ((r4 & 2) == 0) goto L35;
        int r1 = 255;
    L30:
        if ((r4 & 4) == 0) goto L34;
        int r0 = 255;
    L32:
        r5[r4] = A00(255, i, r1, r0);
    L33:
        r4 = r4 + 1;
        goto L4
    L34:
        r0 = 0;
        goto L32
    L35:
        r1 = 0;
        goto L30
    L36:
        i = 0;
        goto L27
    L10:
        throw new RuntimeException();
    L11:
        int r6 = 127;
        if ((r4 & 1) == 0) goto L22;
        int i2 = 127;
    L15:
        if ((r4 & 2) == 0) goto L21;
        int r2 = 127;
    L18:
        if ((r4 & 4) == 0) goto L20;
    L19:
        r5[r4] = A00(255, i2, r2, r6);
        goto L33
    L20:
        r6 = 0;
        goto L19
    L21:
        r2 = 0;
        goto L18
    L22:
        i2 = 0;
        goto L15
    L37:
        return r5;
    }

    public static int[] A0H() {
        int[] r4 = new int[256];
        r4[0] = 0;
        int r3 = 0;
    L4:
        if (r3 >= r4.length) goto L136;
        int r6 = 255;
        if (A08[5].length() == 5) goto L135;
        A08[5] = "yMmopDV0PROTT6iUygdI9MoWuRB";
        if (r3 < 8) goto L10;
        int r9 = 170;
        int r7 = 43;
        int r5 = 85;
        switch((r3 & 136)) {
            case 0: goto L101;
            case 8: goto L78;
            case 128: goto L53;
            case 136: goto L26;
            default: goto L18;
        };
    L26:
        if ((r3 & 1) == 0) goto L51;
        int r10 = 43;
    L29:
        if ((r3 & 16) == 0) goto L50;
        int r0 = 85;
    L31:
        int r11 = r10 + r0;
        if ((r3 & 2) == 0) goto L49;
        int r8 = 43;
    L35:
        if ((r3 & 32) == 0) goto L48;
        int r1 = 85;
    L37:
        int r12 = r8 + r1;
        if (A08[2].length() == 20) goto L135;
        A08[5] = "gSUXJnsqi";
        if ((r3 & 4) == 0) goto L47;
    L41:
        int r13 = r3 & 64;
        if (A08[2].length() == 20) goto L135;
        String[] r2 = A08;
        r2[0] = "whmrMiK0u12tANJBqhusYeSDK3rkmMFj";
        r2[7] = "x13RVeSrZB6JEJa4BQjiEaMCBMX5qcSw";
        if (r13 == 0) goto L46;
    L45:
        r4[r3] = A00(255, r11, r12, r7 + r5);
        goto L18
    L46:
        r5 = 0;
        goto L45
    L47:
        r7 = 0;
        goto L41
    L48:
        r1 = 0;
        goto L37
    L49:
        r8 = 0;
        goto L35
    L50:
        r0 = 0;
        goto L31
    L51:
        r10 = 0;
        goto L29
    L53:
        if ((r3 & 1) == 0) goto L76;
        int i = 43;
    L55:
        int i2 = i + 127;
        if ((r3 & 16) == 0) goto L75;
        int r14 = 85;
    L58:
        int i3 = i2 + r14;
        if ((r3 & 2) == 0) goto L74;
        int r15 = 43;
    L61:
        int r16 = r15 + 127;
        if ((r3 & 32) == 0) goto L73;
        int r17 = 85;
    L64:
        int r18 = r16 + r17;
        if ((r3 & 4) == 0) goto L72;
    L66:
        int r19 = r7 + 127;
        if ((r3 & 64) == 0) goto L71;
    L68:
        int r20 = A00(255, i3, r18, r19 + r5);
        String[] r21 = A08;
        String r22 = r21[3];
        String r23 = r21[4];
        if (r22.length() == r23.length()) goto L131;
        String[] r24 = A08;
        r24[0] = "aybqBWwtY0DT9MvKUrSszXiCsWNuAoGt";
        r24[7] = "n5OaccyWXsmPzT0g59BcvtkeBPKtga8v";
        r4[r3] = r20;
        goto L18
    L131:
        throw new RuntimeException();
    L71:
        r5 = 0;
        goto L68
    L72:
        r7 = 0;
        goto L66
    L73:
        r17 = 0;
        goto L64
    L74:
        r15 = 0;
        goto L61
    L75:
        r14 = 0;
        goto L58
    L76:
        i = 0;
        goto L55
    L78:
        if ((r3 & 1) == 0) goto L99;
        int i4 = 85;
    L81:
        if ((r3 & 16) == 0) goto L98;
        int r25 = 170;
    L83:
        int i5 = i4 + r25;
        if ((r3 & 2) == 0) goto L97;
        int r26 = 85;
    L87:
        if ((r3 & 32) == 0) goto L96;
        int r27 = 170;
    L89:
        int r28 = r26 + r27;
        if ((r3 & 4) != 0) goto L92;
        r5 = 0;
    L92:
        if ((r3 & 64) == 0) goto L94;
    L93:
        r4[r3] = A00(127, i5, r28, r5 + r9);
        goto L18
    L94:
        r9 = 0;
        goto L93
    L96:
        r27 = 0;
        goto L89
    L97:
        r26 = 0;
        goto L87
    L98:
        r25 = 0;
        goto L83
    L99:
        i4 = 0;
        goto L81
    L101:
        if ((r3 & 1) == 0) goto L129;
        int r29 = 85;
    L103:
        int r30 = r3 & 16;
        if (A08[6].length() == 12) goto L125;
        A08[6] = "5kFBsD3TZCPr";
        if (r30 == 0) goto L128;
    L107:
        int r31 = 170;
    L108:
        int r32 = r29 + r31;
        if ((r3 & 2) == 0) goto L124;
        int r33 = 85;
    L112:
        if ((r3 & 32) == 0) goto L123;
        int r34 = 170;
    L114:
        int r35 = r33 + r34;
        if ((r3 & 4) != 0) goto L117;
        r5 = 0;
    L117:
        if ((r3 & 64) == 0) goto L121;
    L118:
        int r36 = r5 + r9;
        String[] r37 = A08;
        String r38 = r37[0];
        String r39 = r37[7];
        if (r38.charAt(24) == r39.charAt(24)) goto L133;
        String[] r40 = A08;
        r40[3] = "N";
        r40[4] = "KgCT6FPPbQR5Gt38AZY6Kgkq0L3q";
        r4[r3] = A00(255, r32, r35, r36);
        goto L18
    L133:
        throw new RuntimeException();
    L121:
        r9 = 0;
        goto L118
    L123:
        r34 = 0;
        goto L114
    L124:
        r33 = 0;
    L128:
        r31 = 0;
        goto L108
    L125:
        A08[5] = "e5fZNa";
        if (r30 == 0) goto L128;
    L129:
        r29 = 0;
    L18:
        r3 = r3 + 1;
        goto L4
    L10:
        if ((r3 & 1) == 0) goto L21;
        int i6 = 255;
    L13:
        if ((r3 & 2) == 0) goto L20;
        int r41 = 255;
    L16:
        if ((r3 & 4) == 0) goto L19;
    L17:
        r4[r3] = A00(63, i6, r41, r6);
        goto L18
    L19:
        r6 = 0;
        goto L17
    L20:
        r41 = 0;
        goto L16
    L21:
        i6 = 0;
    L135:
        throw new RuntimeException();
    L136:
        return r4;
    }

    public final void A0J() {
        this.A06.A00();
    }
}
