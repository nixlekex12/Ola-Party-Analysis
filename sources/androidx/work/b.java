package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b i = null;

    @ColumnInfo
    private NetworkType a;

    @ColumnInfo
    private boolean b;

    @ColumnInfo
    private boolean c;

    @ColumnInfo
    private boolean d;

    @ColumnInfo
    private boolean e;

    @ColumnInfo
    private long f;

    @ColumnInfo
    private long g;

    @ColumnInfo
    private c h;

    public static final class a {
        boolean a;
        boolean b;
        NetworkType c;
        boolean d;
        boolean e;
        long f;
        long g;
        c h;

        public a() {
            this.c = NetworkType.NOT_REQUIRED;
            this.f = -1;
            this.g = -1;
            this.h = new c();
        }

        @NonNull
        public b a() {
            return new b(this);
        }

        @NonNull
        public a b(@NonNull NetworkType r1) {
            this.c = r1;
            return this;
        }
    }

    static {
        i = new a().a();
    }

    @RestrictTo
    public b() {
        this.a = NetworkType.NOT_REQUIRED;
        this.f = -1;
        this.g = -1;
        this.h = new c();
    }

    b(a r3) {
        this.a = NetworkType.NOT_REQUIRED;
        this.f = -1;
        this.g = -1;
        this.h = new c();
        this.b = r3.a;
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 23) goto L5;
    L7:
        boolean r1 = false;
    L8:
        this.c = r1;
        this.a = r3.c;
        this.d = r3.d;
        this.e = r3.e;
        if (r0 < 24) goto L12;
        this.h = r3.h;
        this.f = r3.f;
        this.g = r3.g;
        return;
    L12:
        return;
    L5:
        if (r3.b == false) goto L7;
        r1 = true;
        goto L8
    }

    public b(@NonNull b r3) {
        this.a = NetworkType.NOT_REQUIRED;
        this.f = -1;
        this.g = -1;
        this.h = new c();
        this.b = r3.b;
        this.c = r3.c;
        this.a = r3.a;
        this.d = r3.d;
        this.e = r3.e;
        this.h = r3.h;
    }

    @NonNull
    @RequiresApi
    @RestrictTo
    public c a() {
        return this.h;
    }

    @NonNull
    public NetworkType b() {
        return this.a;
    }

    @RestrictTo
    public long c() {
        return this.f;
    }

    @RestrictTo
    public long d() {
        return this.g;
    }

    @RequiresApi
    @RestrictTo
    public boolean e() {
        if (this.h.c() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L33:
        return false;
    L8:
        if (b.class != r7.getClass()) goto L33;
        b r8 = (b) r7;
        if (this.b == r8.b) goto L14;
        return false;
    L14:
        if (this.c == r8.c) goto L17;
        return false;
    L17:
        if (this.d == r8.d) goto L20;
        return false;
    L20:
        if (this.e == r8.e) goto L23;
        return false;
    L23:
        if (this.f == r8.f) goto L26;
        return false;
    L26:
        if (this.g == r8.g) goto L29;
        return false;
    L29:
        if (this.a == r8.a) goto L32;
        return false;
    L32:
        return this.h.equals(r8.h);
    }

    public boolean f() {
        return this.d;
    }

    public boolean g() {
        return this.b;
    }

    @RequiresApi
    public boolean h() {
        return this.c;
    }

    public int hashCode() {
        int r0 = ((((((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long r1 = this.f;
        int r2 = (r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31;
        long r3 = this.g;
        return ((r2 + ((int) (r3 ^ (r3 >>> 32)))) * 31) + this.h.hashCode();
    }

    public boolean i() {
        return this.e;
    }

    @RequiresApi
    @RestrictTo
    public void j(@Nullable c r1) {
        this.h = r1;
    }

    @RestrictTo
    public void k(@NonNull NetworkType r1) {
        this.a = r1;
    }

    @RestrictTo
    public void l(boolean r1) {
        this.d = r1;
    }

    @RestrictTo
    public void m(boolean r1) {
        this.b = r1;
    }

    @RequiresApi
    @RestrictTo
    public void n(boolean r1) {
        this.c = r1;
    }

    @RestrictTo
    public void o(boolean r1) {
        this.e = r1;
    }

    @RestrictTo
    public void p(long r1) {
        this.f = r1;
    }

    @RestrictTo
    public void q(long r1) {
        this.g = r1;
    }
}
