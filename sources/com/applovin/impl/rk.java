package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class rk extends pk {
    public static final Parcelable.Creator<rk> CREATOR = null;
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean f;
    public final long g;
    public final long h;
    public final List i;
    public final boolean j;
    public final long k;
    public final int l;
    public final int m;
    public final int n;

    class a implements Parcelable.Creator {
        a() {
        }

        public rk a(Parcel r3) {
            return new rk(r3, null);
        }

        public rk[] a(int r1) {
            return new rk[r1];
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
        public final long c;

        private b(int r1, long r2, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        /* synthetic */ b(int r1, long r2, long r4, a r6) {
            this(r1, r2, r4);
        }

        public static b a(Parcel r7) {
            return new b(r7.readInt(), r7.readLong(), r7.readLong());
        }

        public void b(Parcel r3) {
            r3.writeInt(this.a);
            r3.writeLong(this.b);
            r3.writeLong(this.c);
        }
    }

    static {
        CREATOR = new a();
    }

    private rk(long r4, boolean r6, boolean r7, boolean r8, boolean r9, long r10, long r12, List r14, boolean r15, long r16, int r18, int r19, int r20) {
        this.a = r4;
        this.b = r6;
        this.c = r7;
        this.d = r8;
        this.f = r9;
        this.g = r10;
        this.h = r12;
        this.i = Collections.unmodifiableList(r14);
        this.j = r15;
        this.k = r16;
        this.l = r18;
        this.m = r19;
        this.n = r20;
    }

    private rk(Parcel r7) {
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
        if (r7.readByte() != 1) goto L17;
        boolean r4 = true;
    L18:
        this.f = r4;
        this.g = r7.readLong();
        this.h = r7.readLong();
        int r5 = r7.readInt();
        ArrayList r6 = new ArrayList(r5);
        int r8 = 0;
    L19:
        if (r8 >= r5) goto L21;
        r6.add(b.a(r7));
        r8 = r8 + 1;
        goto L19
    L21:
        this.i = Collections.unmodifiableList(r6);
        if (r7.readByte() != 1) goto L24;
        r1 = true;
    L24:
        this.j = r1;
        this.k = r7.readLong();
        this.l = r7.readInt();
        this.m = r7.readInt();
        this.n = r7.readInt();
        return;
    L17:
        r4 = false;
        goto L18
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

    /* synthetic */ rk(Parcel r1, a r2) {
        this(r1);
    }

    static rk a(yg r27, long r28, io r30) {
        long r2 = r27.y();
        if ((r27.w() & TJ.FLAG_FORCESSE3) == 0) goto L5;
        boolean r6 = true;
    L6:
        List r1 = Collections.emptyList();
        if (r6 == true) goto L45;
        int r9 = r27.w();
        if ((r9 & TJ.FLAG_FORCESSE3) == 0) goto L11;
        boolean r10 = true;
    L13:
        if ((r9 & 64) == 0) goto L15;
        boolean r11 = true;
    L17:
        if ((r9 & 32) == 0) goto L19;
        boolean r12 = true;
    L21:
        if ((r9 & 16) == 0) goto L23;
        boolean r13 = true;
    L24:
        if (r11 == false) goto L27;
        if (r13 == true) goto L27;
        long r14 = eo.a(r27, r28);
    L28:
        if (r11 == true) goto L37;
        int r3 = r27.w();
        ArrayList r15 = new ArrayList(r3);
        int r4 = 0;
    L30:
        if (r4 >= r3) goto L36;
        int r18 = r27.w();
        if (r13 == true) goto L34;
        long r7 = eo.a(r27, r28);
    L35:
        r15.add(new b(r18, r7, r30.b(r7), null));
        r4 = r4 + 1;
        goto L30
    L34:
        r7 = -9223372036854775807L;
        goto L35
    L36:
        r1 = r15;
    L37:
        if (r12 == false) goto L43;
        long r5 = r27.w();
        if ((128 & r5) == 0) goto L41;
        boolean r16 = true;
    L42:
        long r8 = ((((r5 & 1) << 32) | r27.y()) * 1000) / 90;
        boolean r17 = r16;
    L44:
        int r19 = r27.C();
        int r110 = r19;
        boolean r24 = r11;
        int r111 = r27.w();
        int r112 = r27.w();
        List r113 = r1;
        long r25 = r14;
        boolean r114 = r17;
        long r115 = r8;
        boolean r20 = r13;
        boolean r21 = r10;
        long r22 = r25;
    L47:
        return new rk(r2, r6, r21, r24, r20, r22, r30.b(r22), r113, r114, r115, r110, r111, r112);
    L41:
        r16 = false;
        goto L42
    L43:
        r17 = false;
        r8 = -9223372036854775807L;
    L27:
        r14 = -9223372036854775807L;
        goto L28
    L23:
        r13 = false;
        goto L24
    L19:
        r12 = false;
        goto L21
    L15:
        r11 = false;
        goto L17
    L11:
        r10 = false;
        goto L13
    L45:
        r113 = r1;
        r21 = false;
        r20 = false;
        r22 = -9223372036854775807L;
        r114 = false;
        r115 = -9223372036854775807L;
        r110 = 0;
        r111 = 0;
        r112 = 0;
        r24 = false;
        goto L47
    L5:
        r6 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.a);
        r3.writeByte(this.b ? 1 : 0);
        r3.writeByte(this.c ? 1 : 0);
        r3.writeByte(this.d ? 1 : 0);
        r3.writeByte(this.f ? 1 : 0);
        r3.writeLong(this.g);
        r3.writeLong(this.h);
        int r5 = this.i.size();
        r3.writeInt(r5);
        int r0 = 0;
    L3:
        if (r0 >= r5) goto L5;
        ((b) this.i.get(r0)).b(r3);
        r0 = r0 + 1;
        goto L3
    L5:
        r3.writeByte(this.j ? 1 : 0);
        r3.writeLong(this.k);
        r3.writeInt(this.l);
        r3.writeInt(this.m);
        r3.writeInt(this.n);
    }
}
