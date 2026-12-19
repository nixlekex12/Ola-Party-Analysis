package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ra implements we.b {
    public static final Parcelable.Creator<ra> CREATOR = null;
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean f;
    public final int g;

    class a implements Parcelable.Creator {
        a() {
        }

        public ra a(Parcel r2) {
            return new ra(r2);
        }

        public ra[] a(int r1) {
            return new ra[r1];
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

    public ra(int r2, String r3, String r4, String r5, boolean r6, int r7) {
        if (r7 == (-1)) goto L7;
        if (r7 > 0) goto L7;
        boolean r0 = false;
    L8:
        a1.a(r0);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = r7;
        return;
    L7:
        r0 = true;
        goto L8
    }

    ra(Parcel r2) {
        this.a = r2.readInt();
        this.b = r2.readString();
        this.c = r2.readString();
        this.d = r2.readString();
        this.f = yp.a(r2);
        this.g = r2.readInt();
    }

    public static ra a(Map r14) {
        List r1 = (List) r14.get("icy-br");
        int r3 = -1;
        boolean r4 = true;
        if (r1 == null) goto L13;
        String r2 = (String) r1.get(0);
        int r6 = Integer.parseInt(r2) * 1000;
        if (r6 <= 0) goto L48;
        int r8 = r6;
        boolean r5 = true;
    L14:
        List r7 = (List) r14.get("icy-genre");
        if (r7 == null) goto L17;
        String r9 = (String) r7.get(0);
        r5 = true;
    L18:
        List r10 = (List) r14.get("icy-name");
        if (r10 == null) goto L21;
        String r11 = (String) r10.get(0);
        r5 = true;
    L22:
        List r12 = (List) r14.get("icy-url");
        if (r12 == null) goto L25;
        String r13 = (String) r12.get(0);
        r5 = true;
    L26:
        List r15 = (List) r14.get("icy-pub");
        if (r15 == null) goto L29;
        boolean r16 = ((String) r15.get(0)).equals("1");
        r5 = true;
    L30:
        List r17 = (List) r14.get("icy-metaint");
        if (r17 == null) goto L40;
        String r18 = (String) r17.get(0);
        int r19 = Integer.parseInt(r18);     // Catch: NumberFormatException -> L44
        if (r19 <= 0) goto L50;
        int r110 = r19;
    L41:
        if (r4 == true) goto L43;
        return null;
    L43:
        return new ra(r8, r9, r11, r13, r16, r110);
    L50:
        kc.d("IcyHeaders", "Invalid metadata interval: " + r18);     // Catch: NumberFormatException -> L38
    L38:
        r3 = r19;
    L39:
        kc.d("IcyHeaders", "Invalid metadata interval: " + r18);
        r4 = r5;
        r110 = r3;
    L40:
        r4 = r5;
        r110 = -1;
        goto L41
    L29:
        r16 = false;
        goto L30
    L25:
        r13 = null;
        goto L26
    L21:
        r11 = null;
        goto L22
    L17:
        r9 = null;
        goto L18
    L48:
        kc.d("IcyHeaders", "Invalid bitrate: " + r2);     // Catch: NumberFormatException -> L45
    L12:
        kc.d("IcyHeaders", "Invalid bitrate header: " + r2);
        r8 = r6;
        r5 = false;
    L11:
        r6 = -1;
    L13:
        r5 = false;
        r8 = -1;
        goto L14
    }

    @Override // com.applovin.impl.we.b
    public /* synthetic */ void a(qd.b r1) {
        f90.a(this, r1);
    }

    @Override // com.applovin.impl.we.b
    public /* synthetic */ byte[] a() {
        return f90.b(this);
    }

    @Override // com.applovin.impl.we.b
    public /* synthetic */ d9 b() {
        return f90.c(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L25:
        return false;
    L8:
        if (ra.class != r5.getClass()) goto L25;
        ra r6 = (ra) r5;
        if (this.a == r6.a) goto L13;
    L23:
        return false;
    L13:
        if (yp.a(this.b, r6.b) == false) goto L23;
        if (yp.a(this.c, r6.c) == false) goto L23;
        if (yp.a(this.d, r6.d) == false) goto L23;
        if (this.f != r6.f) goto L23;
        if (this.g != r6.g) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = (this.a + 527) * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.c;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.d;
        if (r8 == null) goto L14;
        r2 = r8.hashCode();
    L14:
        return ((((r7 + r2) * 31) + (this.f ? 1 : 0)) * 31) + this.g;
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.c + "\", genre=\"" + this.b + "\", bitrate=" + this.a + ", metadataInterval=" + this.g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.a);
        r1.writeString(this.b);
        r1.writeString(this.c);
        r1.writeString(this.d);
        yp.a(r1, this.f);
        r1.writeInt(this.g);
    }
}
