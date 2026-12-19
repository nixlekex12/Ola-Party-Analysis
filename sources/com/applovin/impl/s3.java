package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends ua {
    public static final Parcelable.Creator<s3> CREATOR = null;
    public final String b;
    public final String c;
    public final String d;

    class a implements Parcelable.Creator {
        a() {
        }

        public s3 a(Parcel r2) {
            return new s3(r2);
        }

        public s3[] a(int r1) {
            return new s3[r1];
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

    s3(Parcel r2) {
        super("COMM");
        this.b = (String) yp.a(r2.readString());
        this.c = (String) yp.a(r2.readString());
        this.d = (String) yp.a(r2.readString());
    }

    public s3(String r2, String r3, String r4) {
        super("COMM");
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (s3.class != r5.getClass()) goto L19;
        s3 r6 = (s3) r5;
        if (yp.a(this.c, r6.c) == true) goto L13;
    L17:
        return false;
    L13:
        if (yp.a(this.b, r6.b) == false) goto L17;
        if (yp.a(this.d, r6.d) == false) goto L17;
        return true;
    }

    public int hashCode() {
        String r0 = this.b;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = (r2 + 527) * 31;
        String r4 = this.c;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.d;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return r6 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.applovin.impl.ua
    public String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.a);
        r1.writeString(this.b);
        r1.writeString(this.d);
    }
}
