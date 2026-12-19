package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class sh extends ua {
    public static final Parcelable.Creator<sh> CREATOR = null;
    public final String b;
    public final byte[] c;

    class a implements Parcelable.Creator {
        a() {
        }

        public sh a(Parcel r2) {
            return new sh(r2);
        }

        public sh[] a(int r1) {
            return new sh[r1];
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

    sh(Parcel r2) {
        super("PRIV");
        this.b = (String) yp.a(r2.readString());
        this.c = (byte[]) yp.a(r2.createByteArray());
    }

    public sh(String r2, byte[] r3) {
        super("PRIV");
        this.b = r2;
        this.c = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (sh.class != r5.getClass()) goto L17;
        sh r6 = (sh) r5;
        if (yp.a(this.b, r6.b) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.c, r6.c) == false) goto L15;
        return true;
    }

    public int hashCode() {
        String r0 = this.b;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return ((r1 + 527) * 31) + Arrays.hashCode(this.c);
    L5:
        r1 = 0;
        goto L7
    }

    @Override // com.applovin.impl.ua
    public String toString() {
        return this.a + ": owner=" + this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.b);
        r1.writeByteArray(this.c);
    }
}
