package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class tk extends pk {
    public static final Parcelable.Creator<tk> CREATOR = null;
    public final List a;

    class a implements Parcelable.Creator {
        a() {
        }

        public tk a(Parcel r3) {
            return new tk(r3, null);
        }

        public tk[] a(int r1) {
            return new tk[r1];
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

    public static final class b {
        public final int a;
        public final long b;

        private b(int r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ b(int r1, long r2, a r4) {
            this(r1, r2);
        }

        static /* synthetic */ b a(Parcel r0) {
            return b(r0);
        }

        static /* synthetic */ void a(b r0, Parcel r1) {
            r0.c(r1);
        }

        private static b b(Parcel r4) {
            return new b(r4.readInt(), r4.readLong());
        }

        private void c(Parcel r3) {
            r3.writeInt(this.a);
            r3.writeLong(this.b);
        }
    }

    public static final class c {
        public final long a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final long e;
        public final List f;
        public final boolean g;
        public final long h;
        public final int i;
        public final int j;
        public final int k;

        private c(long r1, boolean r3, boolean r4, boolean r5, List r6, long r7, boolean r9, long r10, int r12, int r13, int r14) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = Collections.unmodifiableList(r6);
            this.e = r7;
            this.g = r9;
            this.h = r10;
            this.i = r12;
            this.j = r13;
            this.k = r14;
        }

        private c(Parcel r7) {
            this.a = r7.readLong();
            boolean r1 = false;
            if (r7.readByte() != 1) goto L5;
            boolean r0 = true;
        L6:
            this.b = r0;
            if (r7.readByte() != 1) goto L9;
            boolean r2 = true;
        L10:
            this.c = r2;
            if (r7.readByte() != 1) goto L13;
            boolean r3 = true;
        L14:
            this.d = r3;
            int r4 = r7.readInt();
            ArrayList r5 = new ArrayList(r4);
            int r6 = 0;
        L15:
            if (r6 >= r4) goto L17;
            r5.add(b.a(r7));
            r6 = r6 + 1;
            goto L15
        L17:
            this.f = Collections.unmodifiableList(r5);
            this.e = r7.readLong();
            if (r7.readByte() != 1) goto L20;
            r1 = true;
        L20:
            this.g = r1;
            this.h = r7.readLong();
            this.i = r7.readInt();
            this.j = r7.readInt();
            this.k = r7.readInt();
            return;
        L13:
            r3 = false;
            goto L14
        L9:
            r2 = false;
            goto L10
        L5:
            r0 = false;
            goto L6
        }

        static /* synthetic */ c a(Parcel r0) {
            return b(r0);
        }

        static /* synthetic */ c a(yg r0) {
            return b(r0);
        }

        static /* synthetic */ void a(c r0, Parcel r1) {
            r0.c(r1);
        }

        private static c b(Parcel r1) {
            return new c(r1);
        }

        private static c b(yg r21) {
            long r1 = r21.y();
            if ((r21.w() & TJ.FLAG_FORCESSE3) == 0) goto L5;
            boolean r5 = true;
        L6:
            ArrayList r0 = new ArrayList();
            if (r5 == true) goto L36;
            int r8 = r21.w();
            if ((r8 & TJ.FLAG_FORCESSE3) == 0) goto L11;
            boolean r9 = true;
        L13:
            if ((r8 & 64) == 0) goto L15;
            boolean r10 = true;
        L17:
            if ((r8 & 32) == 0) goto L19;
            boolean r11 = true;
        L20:
            if (r10 == false) goto L22;
            long r12 = r21.y();
        L23:
            if (r10 == true) goto L28;
            int r2 = r21.w();
            ArrayList r14 = new ArrayList(r2);
            int r15 = 0;
        L25:
            if (r15 >= r2) goto L27;
            r14.add(new b(r21.w(), r21.y(), null));
            r15 = r15 + 1;
            goto L25
        L27:
            r0 = r14;
        L28:
            if (r11 == false) goto L34;
            long r3 = r21.w();
            if ((128 & r3) == 0) goto L32;
            boolean r16 = true;
        L33:
            long r6 = ((((r3 & 1) << 32) | r21.y()) * 1000) / 90;
            boolean r4 = r16;
        L35:
            int r7 = r21.C();
            int r13 = r21.w();
            boolean r17 = r10;
            int r18 = r21.w();
            long r19 = r6;
            ArrayList r20 = r0;
            long r110 = r12;
            int r111 = r7;
            int r112 = r13;
            long r22 = r110;
            boolean r23 = r9;
            boolean r24 = r4;
            boolean r25 = r23;
        L38:
            return new c(r1, r5, r25, r17, r20, r22, r24, r19, r111, r112, r18);
        L32:
            r16 = false;
            goto L33
        L34:
            r4 = false;
            r6 = -9223372036854775807L;
            goto L35
        L22:
            r12 = -9223372036854775807L;
            goto L23
        L19:
            r11 = false;
            goto L20
        L15:
            r10 = false;
            goto L17
        L11:
            r9 = false;
            goto L13
        L36:
            r20 = r0;
            r25 = false;
            r22 = -9223372036854775807L;
            r24 = false;
            r19 = -9223372036854775807L;
            r111 = 0;
            r112 = 0;
            r18 = 0;
            r17 = false;
            goto L38
        L5:
            r5 = false;
            goto L6
        }

        private void c(Parcel r4) {
            r4.writeLong(this.a);
            r4.writeByte(this.b ? 1 : 0);
            r4.writeByte(this.c ? 1 : 0);
            r4.writeByte(this.d ? 1 : 0);
            int r0 = this.f.size();
            r4.writeInt(r0);
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            b.a((b) this.f.get(r1), r4);
            r1 = r1 + 1;
            goto L3
        L5:
            r4.writeLong(this.e);
            r4.writeByte(this.g ? 1 : 0);
            r4.writeLong(this.h);
            r4.writeInt(this.i);
            r4.writeInt(this.j);
            r4.writeInt(this.k);
        }
    }

    static {
        CREATOR = new a();
    }

    private tk(Parcel r5) {
        int r0 = r5.readInt();
        ArrayList r1 = new ArrayList(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1.add(c.a(r5));
        r2 = r2 + 1;
        goto L3
    L5:
        this.a = Collections.unmodifiableList(r1);
    }

    /* synthetic */ tk(Parcel r1, a r2) {
        this(r1);
    }

    private tk(List r1) {
        this.a = Collections.unmodifiableList(r1);
    }

    static tk a(yg r4) {
        int r0 = r4.w();
        ArrayList r1 = new ArrayList(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L6;
        r1.add(c.a(r4));
        r2 = r2 + 1;
        goto L3
    L6:
        return new tk(r1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        int r5 = this.a.size();
        r3.writeInt(r5);
        int r0 = 0;
    L3:
        if (r0 >= r5) goto L5;
        c.a((c) this.a.get(r0), r3);
        r0 = r0 + 1;
        goto L3
    }
}
