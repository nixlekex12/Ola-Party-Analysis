package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class vh extends pk {
    public static final Parcelable.Creator<vh> CREATOR = null;
    public final long a;
    public final long b;
    public final byte[] c;

    class a implements Parcelable.Creator {
        a() {
        }

        public vh a(Parcel r3) {
            return new vh(r3, null);
        }

        public vh[] a(int r1) {
            return new vh[r1];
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

    private vh(long r1, byte[] r3, long r4) {
        this.a = r4;
        this.b = r1;
        this.c = r3;
    }

    private vh(Parcel r3) {
        this.a = r3.readLong();
        this.b = r3.readLong();
        this.c = (byte[]) yp.a(r3.createByteArray());
    }

    /* synthetic */ vh(Parcel r1, a r2) {
        this(r1);
    }

    static vh a(yg r6, int r7, long r8) {
        long r1 = r6.y();
        int r9 = r7 - 4;
        byte[] r3 = new byte[r9];
        r6.a(r3, 0, r9);
        return new vh(r1, r3, r8);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.a);
        r3.writeLong(this.b);
        r3.writeByteArray(this.c);
    }
}
