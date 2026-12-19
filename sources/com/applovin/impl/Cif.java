package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.applovin.impl.if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Cif implements we.b {
    public static final Parcelable.Creator<Cif> CREATOR = null;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long f;

    /* JADX INFO: renamed from: com.applovin.impl.if$a */
    class a implements Parcelable.Creator {
        a() {
        }

        public Cif a(Parcel r3) {
            return new Cif(r3, null);
        }

        public Cif[] a(int r1) {
            return new Cif[r1];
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

    public Cif(long r1, long r3, long r5, long r7, long r9) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
        this.f = r9;
    }

    private Cif(Parcel r3) {
        this.a = r3.readLong();
        this.b = r3.readLong();
        this.c = r3.readLong();
        this.d = r3.readLong();
        this.f = r3.readLong();
    }

    /* synthetic */ Cif(Parcel r1, a r2) {
        this(r1);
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

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L23:
        return false;
    L8:
        if (Cif.class != r8.getClass()) goto L23;
        Cif r9 = (Cif) r8;
        if (this.a == r9.a) goto L13;
    L21:
        return false;
    L13:
        if (this.b != r9.b) goto L21;
        if (this.c != r9.c) goto L21;
        if (this.d != r9.d) goto L21;
        if (this.f != r9.f) goto L21;
        return true;
    }

    public int hashCode() {
        return ((((((((nc.a(this.a) + 527) * 31) + nc.a(this.b)) * 31) + nc.a(this.c)) * 31) + nc.a(this.d)) * 31) + nc.a(this.f);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.a);
        r3.writeLong(this.b);
        r3.writeLong(this.c);
        r3.writeLong(this.d);
        r3.writeLong(this.f);
    }
}
