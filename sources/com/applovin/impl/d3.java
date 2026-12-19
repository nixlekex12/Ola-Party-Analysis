package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends ua {
    public static final Parcelable.Creator<d3> CREATOR = null;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] f;
    private final ua[] g;

    class a implements Parcelable.Creator {
        a() {
        }

        public d3 a(Parcel r2) {
            return new d3(r2);
        }

        public d3[] a(int r1) {
            return new d3[r1];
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

    d3(Parcel r5) {
        super("CTOC");
        this.b = (String) yp.a(r5.readString());
        boolean r1 = true;
        int r2 = 0;
        if (r5.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.c = r0;
        if (r5.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.d = r1;
        this.f = (String[]) yp.a(r5.createStringArray());
        int r3 = r5.readInt();
        this.g = new ua[r3];
    L11:
        if (r2 >= r3) goto L13;
        this.g[r2] = (ua) r5.readParcelable(ua.class.getClassLoader());
        r2 = r2 + 1;
        goto L11
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public d3(String r2, boolean r3, boolean r4, String[] r5, ua[] r6) {
        super("CTOC");
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (d3.class != r5.getClass()) goto L23;
        d3 r6 = (d3) r5;
        if (this.c == r6.c) goto L13;
    L21:
        return false;
    L13:
        if (this.d != r6.d) goto L21;
        if (yp.a(this.b, r6.b) == false) goto L21;
        if (Arrays.equals(this.f, r6.f) == false) goto L21;
        if (Arrays.equals(this.g, r6.g) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = ((((this.c ? 1 : 0) + 527) * 31) + (this.d ? 1 : 0)) * 31;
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
        r5.writeByte(this.c ? 1 : 0);
        r5.writeByte(this.d ? 1 : 0);
        r5.writeStringArray(this.f);
        r5.writeInt(this.g.length);
        ua[] r7 = this.g;
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r5.writeParcelable(r7[r2], 0);
        r2 = r2 + 1;
        goto L3
    }
}
