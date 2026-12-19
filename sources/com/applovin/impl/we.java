package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class we implements Parcelable {
    public static final Parcelable.Creator<we> CREATOR = null;
    private final b[] a;

    class a implements Parcelable.Creator {
        a() {
        }

        public we a(Parcel r2) {
            return new we(r2);
        }

        public we[] a(int r1) {
            return new we[r1];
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

    public interface b extends Parcelable {
        void a(qd.b r1);

        byte[] a();

        d9 b();
    }

    static {
        CREATOR = new a();
    }

    we(Parcel r4) {
        this.a = new b[r4.readInt()];
        int r0 = 0;
    L3:
        b[] r1 = this.a;
        if (r0 >= r1.length) goto L6;
        r1[r0] = (b) r4.readParcelable(b.class.getClassLoader());
        r0 = r0 + 1;
        goto L3
    }

    public we(List r2) {
        this.a = (b[]) r2.toArray(new b[0]);
    }

    public we(b... r1) {
        this.a = r1;
    }

    public b a(int r2) {
        return this.a[r2];
    }

    public we a(we r1) {
        if (r1 != null) goto L5;
        return this;
    L5:
        return a(r1.a);
    }

    public we a(b... r3) {
        if (r3.length != 0) goto L6;
        return this;
    L6:
        return new we((b[]) yp.a(this.a, r3));
    }

    public int c() {
        return this.a.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (we.class == r3.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.a, ((we) r3).a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        return "entries=" + Arrays.toString(this.a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r5, int r6) {
        r5.writeInt(this.a.length);
        b[] r7 = this.a;
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r5.writeParcelable(r7[r2], 0);
        r2 = r2 + 1;
        goto L3
    }
}
