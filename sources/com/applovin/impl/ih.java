package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ih implements we.b {
    public static final Parcelable.Creator<ih> CREATOR = null;
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int f;
    public final int g;
    public final int h;
    public final byte[] i;

    class a implements Parcelable.Creator {
        a() {
        }

        public ih a(Parcel r2) {
            return new ih(r2);
        }

        public ih[] a(int r1) {
            return new ih[r1];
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

    public ih(int r1, String r2, String r3, int r4, int r5, int r6, int r7, byte[] r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    ih(Parcel r2) {
        this.a = r2.readInt();
        this.b = (String) yp.a(r2.readString());
        this.c = (String) yp.a(r2.readString());
        this.d = r2.readInt();
        this.f = r2.readInt();
        this.g = r2.readInt();
        this.h = r2.readInt();
        this.i = (byte[]) yp.a(r2.createByteArray());
    }

    @Override // com.applovin.impl.we.b
    public void a(qd.b r3) {
        r3.a(this.i, this.a);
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
    L29:
        return false;
    L8:
        if (ih.class != r5.getClass()) goto L29;
        ih r6 = (ih) r5;
        if (this.a == r6.a) goto L13;
    L27:
        return false;
    L13:
        if (this.b.equals(r6.b) == false) goto L27;
        if (this.c.equals(r6.c) == false) goto L27;
        if (this.d != r6.d) goto L27;
        if (this.f != r6.f) goto L27;
        if (this.g != r6.g) goto L27;
        if (this.h != r6.h) goto L27;
        if (Arrays.equals(this.i, r6.i) == false) goto L27;
        return true;
    }

    public int hashCode() {
        return ((((((((((((((this.a + 527) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + Arrays.hashCode(this.i);
    }

    public String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.a);
        r1.writeString(this.b);
        r1.writeString(this.c);
        r1.writeInt(this.d);
        r1.writeInt(this.f);
        r1.writeInt(this.g);
        r1.writeInt(this.h);
        r1.writeByteArray(this.i);
    }
}
