package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c3 extends ua {
    public static final Parcelable.Creator<c3> CREATOR = null;
    public final String b;
    public final int c;
    public final int d;
    public final long f;
    public final long g;
    private final ua[] h;

    class a implements Parcelable.Creator {
        a() {
        }

        public c3 a(Parcel r2) {
            return new c3(r2);
        }

        public c3[] a(int r1) {
            return new c3[r1];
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

    c3(Parcel r5) {
        super("CHAP");
        this.b = (String) yp.a(r5.readString());
        this.c = r5.readInt();
        this.d = r5.readInt();
        this.f = r5.readLong();
        this.g = r5.readLong();
        int r0 = r5.readInt();
        this.h = new ua[r0];
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.h[r1] = (ua) r5.readParcelable(ua.class.getClassLoader());
        r1 = r1 + 1;
        goto L3
    }

    public c3(String r2, int r3, int r4, long r5, long r7, ua[] r9) {
        super("CHAP");
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r7;
        this.h = r9;
    }

    @Override // com.applovin.impl.ua, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L25:
        return false;
    L8:
        if (c3.class != r8.getClass()) goto L25;
        c3 r9 = (c3) r8;
        if (this.c == r9.c) goto L13;
    L23:
        return false;
    L13:
        if (this.d != r9.d) goto L23;
        if (this.f != r9.f) goto L23;
        if (this.g != r9.g) goto L23;
        if (yp.a(this.b, r9.b) == false) goto L23;
        if (Arrays.equals(this.h, r9.h) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = (((((((this.c + 527) * 31) + this.d) * 31) + ((int) this.f)) * 31) + ((int) this.g)) * 31;
        String r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r5, int r6) {
        r5.writeString(this.b);
        r5.writeInt(this.c);
        r5.writeInt(this.d);
        r5.writeLong(this.f);
        r5.writeLong(this.g);
        r5.writeInt(this.h.length);
        ua[] r7 = this.h;
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r5.writeParcelable(r7[r2], 0);
        r2 = r2 + 1;
        goto L3
    }
}
