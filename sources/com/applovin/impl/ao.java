package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ao extends ua {
    public static final Parcelable.Creator<ao> CREATOR = null;
    public final String b;
    public final String c;

    class a implements Parcelable.Creator {
        a() {
        }

        public ao a(Parcel r2) {
            return new ao(r2);
        }

        public ao[] a(int r1) {
            return new ao[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int r1) {
            return a(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    ao(Parcel r2) {
        super((String) yp.a(r2.readString()));
        this.b = r2.readString();
        this.c = (String) yp.a(r2.readString());
    }

    public ao(String r1, String r2, String r3) {
        super(r1);
        this.b = r2;
        this.c = r3;
    }

    private static List a(String r7) {
        ArrayList r0 = new ArrayList();
        if (r7.length() < 10) goto L8;
        r0.add(Integer.valueOf(Integer.parseInt(r7.substring(0, 4))));     // Catch: NumberFormatException -> L15
        r0.add(Integer.valueOf(Integer.parseInt(r7.substring(5, 7))));     // Catch: NumberFormatException -> L15
        int r8 = Integer.parseInt(r7.substring(8, 10));     // Catch: NumberFormatException -> L15
    L6:
        r0.add(Integer.valueOf(r8));     // Catch: NumberFormatException -> L15
    L14:
        return r0;
    L8:
        if (r7.length() < 7) goto L11;
        r0.add(Integer.valueOf(Integer.parseInt(r7.substring(0, 4))));     // Catch: NumberFormatException -> L15
        r8 = Integer.parseInt(r7.substring(5, 7));     // Catch: NumberFormatException -> L15
        goto L6
    L11:
        if (r7.length() < 4) goto L14;
        r8 = Integer.parseInt(r7.substring(0, 4));     // Catch: NumberFormatException -> L15
    L16:
        return new ArrayList();
    }

    @Override // com.applovin.impl.ua, com.applovin.impl.we.b
    public void a(qd.b r9) {
        String r0 = this.a;
        r0.hashCode();
        byte r7 = -1;
        switch(r0.hashCode()) {
            case 82815: goto L90;
            case 82878: goto L86;
            case 82897: goto L82;
            case 83253: goto L78;
            case 83254: goto L74;
            case 83255: goto L70;
            case 83341: goto L66;
            case 83378: goto L62;
            case 83536: goto L58;
            case 83552: goto L54;
            case 2567331: goto L50;
            case 2569357: goto L46;
            case 2569891: goto L42;
            case 2570401: goto L38;
            case 2570410: goto L34;
            case 2571565: goto L30;
            case 2575251: goto L26;
            case 2581512: goto L22;
            case 2581513: goto L18;
            case 2581514: goto L14;
            case 2583398: goto L10;
            case 2590194: goto L6;
            default: goto L131;
        };
    L131:
        switch(r7) {
            case 0: goto L128;
            case 1: goto L127;
            case 2: goto L125;
            case 3: goto L124;
            case 4: goto L123;
            case 5: goto L122;
            case 6: goto L115;
            case 7: goto L114;
            case 8: goto L113;
            case 9: goto L111;
            case 10: goto L128;
            case 11: goto L127;
            case 12: goto L125;
            case 13: goto L103;
            case 14: goto L95;
            case 15: goto L113;
            case 16: goto L114;
            case 17: goto L124;
            case 18: goto L123;
            case 19: goto L122;
            case 20: goto L115;
            case 21: goto L111;
            default: goto L140;
        };
    L95:
        List r1 = a(this.c);
        int r2 = r1.size();
        if (r2 == 1) goto L102;
        if (r2 == 2) goto L101;
        if (r2 != 3) goto L141;
        r9.f((Integer) r1.get(2));
        goto L101
    L141:
        return;
    L101:
        r9.g((Integer) r1.get(1));
    L102:
        r9.h((Integer) r1.get(0));
        return;
    L103:
        List r3 = a(this.c);
        int r4 = r3.size();
        if (r4 == 1) goto L110;
        if (r4 == 2) goto L109;
        if (r4 != 3) goto L142;
        r9.c((Integer) r3.get(2));
        goto L109
    L142:
        return;
    L109:
        r9.d((Integer) r3.get(1));
    L110:
        r9.e((Integer) r3.get(0));
        return;
    L111:
        r9.e(Integer.valueOf(Integer.parseInt(this.c)));     // Catch: Throwable -> L130
        return;
    L113:
        r9.l(this.c);
        return;
    L114:
        r9.k(this.c);
        return;
    L115:
        String[] r5 = yp.a(this.c, "/");
        int r6 = Integer.parseInt(r5[0]);     // Catch: Throwable -> L130
        if (r5.length <= 1) goto L119;
        Integer r8 = Integer.valueOf(Integer.parseInt(r5[1]));     // Catch: Throwable -> L130
    L120:
        r9.k(Integer.valueOf(r6)).j(r8);     // Catch: Throwable -> L130
        return;
    L119:
        r8 = null;
        goto L120
    L122:
        r9.f(this.c);
        return;
    L123:
        r9.a(this.c);
        return;
    L124:
        r9.c(this.c);
        return;
    L125:
        int r10 = Integer.parseInt(this.c.substring(2, 4));     // Catch: Throwable -> L130
        int r11 = Integer.parseInt(this.c.substring(0, 2));     // Catch: Throwable -> L130
        r9.d(Integer.valueOf(r10)).c(Integer.valueOf(r11));     // Catch: Throwable -> L130
        return;
    L127:
        r9.e(this.c);
        return;
    L128:
        r9.b(this.c);
        return;
    L140:
        return;
    L146:
        return;
    L6:
        if (r0.equals("TYER") == false) goto L131;
        r7 = 21;
        goto L131
    L10:
        if (r0.equals("TRCK") == false) goto L131;
        r7 = 20;
        goto L131
    L14:
        if (r0.equals("TPE3") == false) goto L131;
        r7 = 19;
        goto L131
    L18:
        if (r0.equals("TPE2") == false) goto L131;
        r7 = 18;
        goto L131
    L22:
        if (r0.equals("TPE1") == false) goto L131;
        r7 = 17;
        goto L131
    L26:
        if (r0.equals("TIT2") == false) goto L131;
        r7 = 16;
        goto L131
    L30:
        if (r0.equals("TEXT") == false) goto L131;
        r7 = 15;
        goto L131
    L34:
        if (r0.equals("TDRL") == false) goto L131;
        r7 = 14;
        goto L131
    L38:
        if (r0.equals("TDRC") == false) goto L131;
        r7 = 13;
        goto L131
    L42:
        if (r0.equals("TDAT") == false) goto L131;
        r7 = 12;
        goto L131
    L46:
        if (r0.equals("TCOM") == false) goto L131;
        r7 = 11;
        goto L131
    L50:
        if (r0.equals("TALB") == false) goto L131;
        r7 = 10;
        goto L131
    L54:
        if (r0.equals("TYE") == false) goto L131;
        r7 = 9;
        goto L131
    L58:
        if (r0.equals("TXT") == false) goto L131;
        r7 = 8;
        goto L131
    L62:
        if (r0.equals("TT2") == false) goto L131;
        r7 = 7;
        goto L131
    L66:
        if (r0.equals("TRK") == false) goto L131;
        r7 = 6;
        goto L131
    L70:
        if (r0.equals("TP3") == false) goto L131;
        r7 = 5;
        goto L131
    L74:
        if (r0.equals("TP2") == false) goto L131;
        r7 = 4;
        goto L131
    L78:
        if (r0.equals("TP1") == false) goto L131;
        r7 = 3;
        goto L131
    L82:
        if (r0.equals("TDA") == false) goto L131;
        r7 = 2;
        goto L131
    L86:
        if (r0.equals("TCM") == false) goto L131;
        r7 = 1;
        goto L131
    L90:
        if (r0.equals("TAL") == false) goto L131;
        r7 = 0;
        goto L131
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (ao.class != r5.getClass()) goto L19;
        ao r6 = (ao) r5;
        if (yp.a(this.a, r6.a) == true) goto L13;
    L17:
        return false;
    L13:
        if (yp.a(this.b, r6.b) == false) goto L17;
        if (yp.a(this.c, r6.c) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = (this.a.hashCode() + 527) * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.c;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return r4 + r2;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.applovin.impl.ua
    public String toString() {
        return this.a + ": description=" + this.b + ": value=" + this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.a);
        r1.writeString(this.b);
        r1.writeString(this.c);
    }
}
