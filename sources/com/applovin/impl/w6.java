package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class w6 implements Comparator, Parcelable {
    public static final Parcelable.Creator<w6> CREATOR = null;
    private final b[] a;
    private int b;
    public final String c;
    public final int d;

    class a implements Parcelable.Creator {
        a() {
        }

        public w6 a(Parcel r2) {
            return new w6(r2);
        }

        public w6[] a(int r1) {
            return new w6[r1];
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

    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = null;
        private int a;
        public final UUID b;
        public final String c;
        public final String d;
        public final byte[] f;

        class a implements Parcelable.Creator {
            a() {
            }

            public b a(Parcel r2) {
                return new b(r2);
            }

            public b[] a(int r1) {
                return new b[r1];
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

        b(Parcel r6) {
            this.b = new UUID(r6.readLong(), r6.readLong());
            this.c = r6.readString();
            this.d = (String) yp.a(r6.readString());
            this.f = r6.createByteArray();
        }

        public b(UUID r1, String r2, String r3, byte[] r4) {
            this.b = (UUID) a1.a(r1);
            this.c = r2;
            this.d = (String) a1.a(r3);
            this.f = r4;
        }

        public b(UUID r2, String r3, byte[] r4) {
            this(r2, null, r3, r4);
        }

        public b a(byte[] r5) {
            return new b(this.b, this.c, this.d, r5);
        }

        public boolean a(UUID r3) {
            if (r2.a.equals(this.b) == false) goto L5;
        L8:
            return true;
        L5:
            if (r3.equals(this.b) == true) goto L8;
            return false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object r5) {
            if ((r5 instanceof b) == true) goto L6;
            return false;
        L6:
            if (r5 != this) goto L8;
            return true;
        L8:
            b r6 = (b) r5;
            if (yp.a(this.c, r6.c) == true) goto L11;
            return false;
        L11:
            if (yp.a(this.d, r6.d) == true) goto L13;
            return false;
        L13:
            if (yp.a(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Arrays.equals(this.f, r6.f) == false) goto L21;
            return true;
        L21:
            return false;
        }

        public int hashCode() {
            if (this.a != 0) goto L10;
            int r0 = this.b.hashCode() * 31;
            String r1 = this.c;
            if (r1 != null) goto L7;
            int r2 = 0;
        L8:
            this.a = ((((r0 + r2) * 31) + this.d.hashCode()) * 31) + Arrays.hashCode(this.f);
            goto L10
        L7:
            r2 = r1.hashCode();
        L10:
            return this.a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.b.getMostSignificantBits());
            r3.writeLong(this.b.getLeastSignificantBits());
            r3.writeString(this.c);
            r3.writeString(this.d);
            r3.writeByteArray(this.f);
        }
    }

    static {
        CREATOR = new a();
    }

    w6(Parcel r2) {
        this.c = r2.readString();
        b[] r3 = (b[]) yp.a((b[]) r2.createTypedArray(b.CREATOR));
        this.a = r3;
        this.d = r3.length;
    }

    private w6(String r1, boolean r2, b... r3) {
        this.c = r1;
        if (r2 == false) goto L5;
        r3 = (b[]) r3.clone();
    L5:
        this.a = r3;
        this.d = r3.length;
        Arrays.sort(r3, this);
    }

    public w6(String r2, b... r3) {
        this(r2, true, r3);
    }

    public w6(List r3) {
        this(null, false, (b[]) r3.toArray(new b[0]));
    }

    public w6(b... r2) {
        this(null, r2);
    }

    public int a(b r3, b r4) {
        UUID r0 = r2.a;
        if (r0.equals(r3.b) == false) goto L9;
        if (r0.equals(r4.b) == false) goto L7;
        return 0;
    L7:
        return 1;
    L9:
        return r3.b.compareTo(r4.b);
    }

    public b a(int r2) {
        return this.a[r2];
    }

    public w6 a(String r4) {
        if (yp.a(this.c, r4) == false) goto L6;
        return this;
    L6:
        return new w6(r4, false, this.a);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
        return a((b) r1, (b) r2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (w6.class != r5.getClass()) goto L17;
        w6 r6 = (w6) r5;
        if (yp.a(this.c, r6.c) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.a, r6.a) == false) goto L15;
        return true;
    }

    public int hashCode() {
        if (this.b != 0) goto L10;
        String r0 = this.c;
        if (r0 != null) goto L7;
        int r1 = 0;
    L8:
        this.b = (r1 * 31) + Arrays.hashCode(this.a);
        goto L10
    L7:
        r1 = r0.hashCode();
    L10:
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.c);
        r2.writeTypedArray(this.a, 0);
    }
}
