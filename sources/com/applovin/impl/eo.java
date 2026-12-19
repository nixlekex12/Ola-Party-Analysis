package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class eo extends pk {
    public static final Parcelable.Creator<eo> CREATOR = null;
    public final long a;
    public final long b;

    class a implements Parcelable.Creator {
        a() {
        }

        public eo a(Parcel r8) {
            return new eo(r8.readLong(), r8.readLong(), null);
        }

        public eo[] a(int r1) {
            return new eo[r1];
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

    private eo(long r1, long r3) {
        this.a = r1;
        this.b = r3;
    }

    /* synthetic */ eo(long r1, long r3, a r5) {
        this(r1, r3);
    }

    static long a(yg r7, long r8) {
        long r0 = r7.w();
        if ((128 & r0) != 0) goto L7;
        return -9223372036854775807L;
    L7:
        return 8589934591L & ((((r0 & 1) << 32) | r7.y()) + r8);
    }

    static eo a(yg r1, long r2, io r4) {
        long r3 = a(r1, r2);
        return new eo(r3, r4.b(r3));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.a);
        r3.writeLong(this.b);
    }
}
