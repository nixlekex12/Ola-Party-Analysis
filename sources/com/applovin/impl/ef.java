package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ef extends ua {
    public static final Parcelable.Creator<ef> CREATOR = null;
    public final int b;
    public final int c;
    public final int d;
    public final int[] f;
    public final int[] g;

    class a implements Parcelable.Creator {
        a() {
        }

        public ef a(Parcel r2) {
            return new ef(r2);
        }

        public ef[] a(int r1) {
            return new ef[r1];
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

    public ef(int r2, int r3, int r4, int[] r5, int[] r6) {
        super("MLLT");
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    ef(Parcel r2) {
        super("MLLT");
        this.b = r2.readInt();
        this.c = r2.readInt();
        this.d = r2.readInt();
        this.f = (int[]) yp.a(r2.createIntArray());
        this.g = (int[]) yp.a(r2.createIntArray());
    }

    @Override // com.applovin.impl.ua, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (ef.class != r5.getClass()) goto L23;
        ef r6 = (ef) r5;
        if (this.b == r6.b) goto L13;
    L21:
        return false;
    L13:
        if (this.c != r6.c) goto L21;
        if (this.d != r6.d) goto L21;
        if (Arrays.equals(this.f, r6.f) == false) goto L21;
        if (Arrays.equals(this.g, r6.g) == false) goto L21;
        return true;
    }

    public int hashCode() {
        return ((((((((this.b + 527) * 31) + this.c) * 31) + this.d) * 31) + Arrays.hashCode(this.f)) * 31) + Arrays.hashCode(this.g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.b);
        r1.writeInt(this.c);
        r1.writeInt(this.d);
        r1.writeIntArray(this.f);
        r1.writeIntArray(this.g);
    }
}
