package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class sa implements we.b {
    public static final Parcelable.Creator<sa> CREATOR = null;
    public final byte[] a;
    public final String b;
    public final String c;

    class a implements Parcelable.Creator {
        a() {
        }

        public sa a(Parcel r2) {
            return new sa(r2);
        }

        public sa[] a(int r1) {
            return new sa[r1];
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

    sa(Parcel r2) {
        this.a = (byte[]) a1.a(r2.createByteArray());
        this.b = r2.readString();
        this.c = r2.readString();
    }

    public sa(byte[] r1, String r2, String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // com.applovin.impl.we.b
    public void a(qd.b r2) {
        String r0 = this.b;
        if (r0 == null) goto L6;
        r2.k(r0);
        return;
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

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (sa.class == r3.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.a, ((sa) r3).a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", new Object[]{this.b, this.c, Integer.valueOf(this.a.length)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeByteArray(this.a);
        r1.writeString(this.b);
        r1.writeString(this.c);
    }
}
