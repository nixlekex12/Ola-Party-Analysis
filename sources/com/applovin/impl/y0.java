package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements we.b {
    public static final Parcelable.Creator<y0> CREATOR = null;
    public final int a;
    public final String b;

    class a implements Parcelable.Creator {
        a() {
        }

        public y0 a(Parcel r3) {
            String r0 = (String) a1.a(r3.readString());
            return new y0(r3.readInt(), r0);
        }

        public y0[] a(int r1) {
            return new y0[r1];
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

    public y0(int r1, String r2) {
        this.a = r1;
        this.b = r2;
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

    public String toString() {
        return "Ait(controlCode=" + this.a + ",url=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.b);
        r1.writeInt(this.a);
    }
}
