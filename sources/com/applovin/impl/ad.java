package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ad implements we.b {
    public static final Parcelable.Creator<ad> CREATOR = null;
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    class a implements Parcelable.Creator {
        a() {
        }

        public ad a(Parcel r3) {
            return new ad(r3, null);
        }

        public ad[] a(int r1) {
            return new ad[r1];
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

    private ad(Parcel r2) {
        this.a = (String) yp.a(r2.readString());
        this.b = (byte[]) yp.a(r2.createByteArray());
        this.c = r2.readInt();
        this.d = r2.readInt();
    }

    /* synthetic */ ad(Parcel r1, a r2) {
        this(r1);
    }

    public ad(String r1, byte[] r2, int r3, int r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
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
    L21:
        return false;
    L8:
        if (ad.class != r5.getClass()) goto L21;
        ad r6 = (ad) r5;
        if (this.a.equals(r6.a) == true) goto L13;
    L19:
        return false;
    L13:
        if (Arrays.equals(this.b, r6.b) == false) goto L19;
        if (this.c != r6.c) goto L19;
        if (this.d != r6.d) goto L19;
        return true;
    }

    public int hashCode() {
        return ((((((this.a.hashCode() + 527) * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        return "mdta: key=" + this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.a);
        r1.writeByteArray(this.b);
        r1.writeInt(this.c);
        r1.writeInt(this.d);
    }
}
