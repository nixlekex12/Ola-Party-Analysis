package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends ua {
    public static final Parcelable.Creator<u0> CREATOR = null;
    public final String b;
    public final String c;
    public final int d;
    public final byte[] f;

    class a implements Parcelable.Creator {
        a() {
        }

        public u0 a(Parcel r2) {
            return new u0(r2);
        }

        public u0[] a(int r1) {
            return new u0[r1];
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

    u0(Parcel r2) {
        super("APIC");
        this.b = (String) yp.a(r2.readString());
        this.c = r2.readString();
        this.d = r2.readInt();
        this.f = (byte[]) yp.a(r2.createByteArray());
    }

    public u0(String r2, String r3, int r4, byte[] r5) {
        super("APIC");
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @Override // com.applovin.impl.ua, com.applovin.impl.we.b
    public void a(qd.b r3) {
        r3.a(this.f, this.d);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (u0.class != r5.getClass()) goto L21;
        u0 r6 = (u0) r5;
        if (this.d == r6.d) goto L13;
    L19:
        return false;
    L13:
        if (yp.a(this.b, r6.b) == false) goto L19;
        if (yp.a(this.c, r6.c) == false) goto L19;
        if (Arrays.equals(this.f, r6.f) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = (this.d + 527) * 31;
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
        return ((r4 + r2) * 31) + Arrays.hashCode(this.f);
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.applovin.impl.ua
    public String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.b);
        r1.writeString(this.c);
        r1.writeInt(this.d);
        r1.writeByteArray(this.f);
    }
}
