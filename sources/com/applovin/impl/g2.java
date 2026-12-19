package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g2 extends ua {
    public static final Parcelable.Creator<g2> CREATOR = null;
    public final byte[] b;

    class a implements Parcelable.Creator {
        a() {
        }

        public g2 a(Parcel r2) {
            return new g2(r2);
        }

        public g2[] a(int r1) {
            return new g2[r1];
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

    g2(Parcel r2) {
        super((String) yp.a(r2.readString()));
        this.b = (byte[]) yp.a(r2.createByteArray());
    }

    public g2(String r1, byte[] r2) {
        super(r1);
        this.b = r2;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (g2.class != r5.getClass()) goto L17;
        g2 r6 = (g2) r5;
        if (this.a.equals(r6.a) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.b, r6.b) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return ((this.a.hashCode() + 527) * 31) + Arrays.hashCode(this.b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.a);
        r1.writeByteArray(this.b);
    }
}
