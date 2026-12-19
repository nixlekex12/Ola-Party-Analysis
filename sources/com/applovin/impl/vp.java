package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class vp extends ua {
    public static final Parcelable.Creator<vp> CREATOR = null;
    public final String b;
    public final String c;

    class a implements Parcelable.Creator {
        a() {
        }

        public vp a(Parcel r2) {
            return new vp(r2);
        }

        public vp[] a(int r1) {
            return new vp[r1];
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

    vp(Parcel r2) {
        super((String) yp.a(r2.readString()));
        this.b = r2.readString();
        this.c = (String) yp.a(r2.readString());
    }

    public vp(String r1, String r2, String r3) {
        super(r1);
        this.b = r2;
        this.c = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (vp.class != r5.getClass()) goto L19;
        vp r6 = (vp) r5;
        if (this.a.equals(r6.a) == true) goto L13;
    L17:
        return false;
    L13:
        if (yp.a(this.b, r6.b) == false) goto L17;
        if (yp.a(this.c, r6.c) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = (this.a.hashCode() + 527) * 31;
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
        return r4 + r2;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.applovin.impl.ua
    public String toString() {
        return this.a + ": url=" + this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.a);
        r1.writeString(this.b);
        r1.writeString(this.c);
    }
}
