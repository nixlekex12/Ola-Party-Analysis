package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class hk implements we.b {
    public static final Parcelable.Creator<hk> CREATOR = null;
    public final float a;
    public final int b;

    class a implements Parcelable.Creator {
        a() {
        }

        public hk a(Parcel r3) {
            return new hk(r3, null);
        }

        public hk[] a(int r1) {
            return new hk[r1];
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

    public hk(float r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    private hk(Parcel r2) {
        this.a = r2.readFloat();
        this.b = r2.readInt();
    }

    /* synthetic */ hk(Parcel r1, a r2) {
        this(r1);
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
    L17:
        return false;
    L8:
        if (hk.class != r5.getClass()) goto L17;
        hk r6 = (hk) r5;
        if (this.a == r6.a) goto L13;
    L15:
        return false;
    L13:
        if (this.b != r6.b) goto L15;
        return true;
    }

    public int hashCode() {
        return ((b9.a(this.a) + 527) * 31) + this.b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeFloat(this.a);
        r1.writeInt(this.b);
    }
}
