package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.applovin.exoplayer2.common.base.Objects;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gk implements we.b {
    public static final Parcelable.Creator<gk> CREATOR = null;
    public final List a;

    class a implements Parcelable.Creator {
        a() {
        }

        public gk a(Parcel r3) {
            ArrayList r0 = new ArrayList();
            r3.readList(r0, b.class.getClassLoader());
            return new gk(r0);
        }

        public gk[] a(int r1) {
            return new gk[r1];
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
        public static final Comparator d = null;
        public final long a;
        public final long b;
        public final int c;

        class a implements Parcelable.Creator {
            a() {
            }

            public b a(Parcel r7) {
                return new b(r7.readLong(), r7.readLong(), r7.readInt());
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
            d = new ux();
            CREATOR = new a();
        }

        public b(long r2, long r4, int r6) {
            if (r2 >= r4) goto L5;
            boolean r0 = true;
        L6:
            a1.a(r0);
            this.a = r2;
            this.b = r4;
            this.c = r6;
            return;
        L5:
            r0 = false;
            goto L6
        }

        private static /* synthetic */ int a(b r5, b r6) {
            return w3.e().a(r5.a, r6.a).a(r5.b, r6.b).a(r5.c, r6.c).d();
        }

        public static /* synthetic */ int b(b r0, b r1) {
            return a(r0, r1);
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
        L19:
            return false;
        L8:
            if (b.class != r8.getClass()) goto L19;
            b r9 = (b) r8;
            if (this.a == r9.a) goto L13;
        L17:
            return false;
        L13:
            if (this.b != r9.b) goto L17;
            if (this.c != r9.c) goto L17;
            return true;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c)});
        }

        public String toString() {
            return yp.a("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c)});
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.a);
            r3.writeLong(this.b);
            r3.writeInt(this.c);
        }
    }

    static {
        CREATOR = new a();
    }

    public gk(List r1) {
        this.a = r1;
        a1.a(!a(r1));
    }

    private static boolean a(List r8) {
        if (r8.isEmpty() == false) goto L5;
        return false;
    L5:
        long r2 = ((b) r8.get(0)).b;
        int r4 = 1;
    L7:
        if (r4 >= r8.size()) goto L12;
        if (((b) r8.get(r4)).a < r2) goto L10;
        r2 = ((b) r8.get(r4)).b;
        r4 = r4 + 1;
        goto L7
    L10:
        return true;
    L12:
        return false;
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

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (gk.class == r3.getClass()) goto L10;
        return false;
    L10:
        return this.a.equals(((gk) r3).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeList(this.a);
    }
}
