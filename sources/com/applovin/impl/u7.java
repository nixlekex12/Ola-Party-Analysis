package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u7 implements we.b {
    public static final Parcelable.Creator<u7> CREATOR = null;
    private static final d9 h = null;
    private static final d9 i = null;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] f;
    private int g;

    class a implements Parcelable.Creator {
        a() {
        }

        public u7 a(Parcel r2) {
            return new u7(r2);
        }

        public u7[] a(int r1) {
            return new u7[r1];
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
        h = new d9.b().f("application/id3").a();
        i = new d9.b().f("application/x-scte35").a();
        CREATOR = new a();
    }

    u7(Parcel r3) {
        this.a = (String) yp.a(r3.readString());
        this.b = (String) yp.a(r3.readString());
        this.c = r3.readLong();
        this.d = r3.readLong();
        this.f = (byte[]) yp.a(r3.createByteArray());
    }

    public u7(String r1, String r2, long r3, long r5, byte[] r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r5;
        this.f = r7;
    }

    @Override // com.applovin.impl.we.b
    public /* synthetic */ void a(qd.b r1) {
        f90.a(this, r1);
    }

    @Override // com.applovin.impl.we.b
    public byte[] a() {
        if (b() != null) goto L7;
        return null;
    L7:
        return this.f;
    }

    @Override // com.applovin.impl.we.b
    public d9 b() {
        String r0 = this.a;
        r0.hashCode();
        byte r2 = -1;
        switch(r0.hashCode()) {
            case -1468477611: goto L14;
            case -795945609: goto L10;
            case 1303648457: goto L6;
            default: goto L17;
        };
    L17:
        switch(r2) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L21;
            default: goto L18;
        };
    L18:
        return null;
    L21:
        return h;
    L23:
        return i;
    L6:
        if (r0.equals("https://developer.apple.com/streaming/emsg-id3") == false) goto L17;
        r2 = 2;
        goto L17
    L10:
        if (r0.equals("https://aomedia.org/emsg/ID3") == false) goto L17;
        r2 = 1;
        goto L17
    L14:
        if (r0.equals("urn:scte:scte35:2014:bin") == false) goto L17;
        r2 = 0;
        goto L17
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L23:
        return false;
    L8:
        if (u7.class != r8.getClass()) goto L23;
        u7 r9 = (u7) r8;
        if (this.c == r9.c) goto L13;
    L21:
        return false;
    L13:
        if (this.d != r9.d) goto L21;
        if (yp.a(this.a, r9.a) == false) goto L21;
        if (yp.a(this.b, r9.b) == false) goto L21;
        if (Arrays.equals(this.f, r9.f) == false) goto L21;
        return true;
    }

    public int hashCode() {
        if (this.g != 0) goto L13;
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L7;
        int r2 = r0.hashCode();
    L8:
        int r3 = (r2 + 527) * 31;
        String r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        int r5 = (r3 + r1) * 31;
        long r6 = this.c;
        int r7 = (r5 + ((int) (r6 ^ (r6 >>> 32)))) * 31;
        long r8 = this.d;
        this.g = ((r7 + ((int) (r8 ^ (r8 >>> 32)))) * 31) + Arrays.hashCode(this.f);
        goto L13
    L7:
        r2 = 0;
    L13:
        return this.g;
    }

    public String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.a);
        r3.writeString(this.b);
        r3.writeLong(this.c);
        r3.writeLong(this.d);
        r3.writeByteArray(this.f);
    }
}
