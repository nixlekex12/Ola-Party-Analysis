package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class l0 extends kotlinx.serialization.encoding.b implements kotlinx.serialization.json.k {

    @NotNull
    private final j a;

    @NotNull
    private final kotlinx.serialization.json.a b;

    @NotNull
    private final WriteMode c;

    @Nullable
    private final kotlinx.serialization.json.k[] d;

    @NotNull
    private final kotlinx.serialization.modules.d e;

    @NotNull
    private final kotlinx.serialization.json.e f;
    private boolean g;

    @Nullable
    private String h;

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[WriteMode.values().length];
            r0[WriteMode.LIST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[WriteMode.MAP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[WriteMode.POLY_OBJ.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public l0(@NotNull h0 r2, @NotNull kotlinx.serialization.json.a r3, @NotNull WriteMode r4, @NotNull kotlinx.serialization.json.k[] r5) {
        Intrinsics.checkNotNullParameter(r2, "output");
        Intrinsics.checkNotNullParameter(r3, "json");
        Intrinsics.checkNotNullParameter(r4, "mode");
        Intrinsics.checkNotNullParameter(r5, "modeReuseCache");
        this(s.a(r2, r3), r3, r4, r5);
    }

    public l0(@NotNull j r2, @NotNull kotlinx.serialization.json.a r3, @NotNull WriteMode r4, @Nullable kotlinx.serialization.json.k[] r5) {
        Intrinsics.checkNotNullParameter(r2, "composer");
        Intrinsics.checkNotNullParameter(r3, "json");
        Intrinsics.checkNotNullParameter(r4, "mode");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = d().a();
        this.f = d().g();
        int r6 = r4.ordinal();
        if (r5 == null) goto L9;
        kotlinx.serialization.json.k r7 = r5[r6];
        if (r7 != null) goto L7;
        if (r7 != this) goto L7;
        return;
    L7:
        r5[r6] = this;
        return;
    }

    private final j j() {
        j r0 = this.a;
        if ((r0 instanceof q) == false) goto L6;
        return r0;
    L6:
        return new q(r0.a, this.g);
    }

    private final void k(kotlinx.serialization.descriptors.f r3) {
        this.a.c();
        String r0 = this.h;
        Intrinsics.e(r0);
        J(r0);
        this.a.e(':');
        this.a.o();
        J(r3.i());
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.d
    public boolean E(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return this.f.e();
    }

    @Override // kotlinx.serialization.json.k
    public void F(@NotNull kotlinx.serialization.json.g r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        e(JsonElementSerializer.a, r2);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void G(int r2) {
        if (this.g == false) goto L5;
        J(String.valueOf(r2));
        return;
    L5:
        this.a.h(r2);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void J(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.a.m(r2);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void L(double r2) {
        if (this.g == false) goto L5;
        J(String.valueOf(r2));
    L7:
        if (this.f.a() == false) goto L9;
        return;
    L9:
        if (Double.isInfinite(r2) == false) goto L11;
    L13:
        boolean r0 = false;
    L14:
        if (r0 == false) goto L17;
        return;
    L17:
        throw w.b(Double.valueOf(r2), this.a.a.toString());
    L11:
        if (Double.isNaN(r2) == true) goto L13;
        r0 = true;
        goto L14
    L5:
        this.a.f(r2);
        goto L7
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.d
    public <T> void N(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull kotlinx.serialization.g<? super T> r4, @Nullable T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "serializer");
        if (r5 == null) goto L5;
    L6:
        super.N(r2, r3, r4, r5);
        return;
    L5:
        if (this.f.f() == true) goto L6;
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void U(long r2) {
        if (this.g == false) goto L5;
        J(String.valueOf(r2));
        return;
    L5:
        this.a.i(r2);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void X() {
        this.a.j("null");
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.modules.d a() {
        return this.e;
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void a0(char r1) {
        J(String.valueOf(r1));
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.encoding.d b(@NotNull kotlinx.serialization.descriptors.f r5) {
        Intrinsics.checkNotNullParameter(r5, "descriptor");
        WriteMode r0 = q0.b(d(), r5);
        char r1 = r0.begin;
        if (r1 == 0) goto L6;
        this.a.e(r1);
        this.a.b();
    L6:
        if (this.h == null) goto L9;
        k(r5);
        this.h = null;
    L9:
        if (this.c != r0) goto L11;
        return this;
    L11:
        kotlinx.serialization.json.k[] r6 = this.d;
        if (r6 == null) goto L17;
        kotlinx.serialization.json.k r7 = r6[r0.ordinal()];
        if (r7 == null) goto L17;
        return r7;
    L17:
        return new l0(this.a, d(), r0, this.d);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.d
    public void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (this.c.end == 0) goto L6;
        this.a.p();
        this.a.c();
        this.a.e(this.c.end);
        return;
    }

    @Override // kotlinx.serialization.json.k
    @NotNull
    public kotlinx.serialization.json.a d() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public <T> void e(@NotNull kotlinx.serialization.g<? super T> r3, T r4) {
        Intrinsics.checkNotNullParameter(r3, "serializer");
        if ((r3 instanceof kotlinx.serialization.internal.b) == true) goto L5;
    L8:
        r3.serialize(this, r4);
        return;
    L5:
        if (d().g().k() == true) goto L8;
        kotlinx.serialization.internal.b r0 = (kotlinx.serialization.internal.b) r3;
        String r5 = i0.c(r3.getDescriptor(), d());
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Any");
        kotlinx.serialization.g r1 = kotlinx.serialization.d.b(r0, this, r4);
        i0.a(r0, r1, r5);
        i0.b(r1.getDescriptor().e());
        this.h = r5;
        r1.serialize(this, r4);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void f(byte r2) {
        if (this.g == false) goto L5;
        J(String.valueOf(r2));
        return;
    L5:
        this.a.d(r2);
    }

    @Override // kotlinx.serialization.encoding.b
    public boolean g(@NotNull kotlinx.serialization.descriptors.f r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "descriptor");
        WriteMode r0 = this.c;
        int r1 = a.a[r0.ordinal()];
        if (r1 == 1) goto L26;
        boolean r3 = false;
        if (r1 == 2) goto L19;
        if (r1 != 3) goto L9;
        if (r8 != 0) goto L14;
        this.g = true;
    L14:
        if (r8 != 1) goto L29;
        this.a.e(',');
    L16:
        this.a.o();
    L17:
        this.g = r3;
    L29:
        return true;
    L9:
        if (this.a.a() == true) goto L11;
        this.a.e(',');
    L11:
        this.a.c();
        J(r7.g(r8));
        this.a.e(':');
        this.a.o();
        goto L29
    L19:
        if (this.a.a() == true) goto L24;
        int r9 = r8 % 2;
        j r10 = this.a;
        if (r9 != 0) goto L23;
        r10.e(',');
        this.a.c();
        r3 = true;
        goto L17
    L23:
        r10.e(':');
        goto L16
    L24:
        this.g = true;
    L28:
        this.a.c();
        goto L29
    L26:
        if (this.a.a() == true) goto L28;
        this.a.e(',');
        goto L28
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void n(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "enumDescriptor");
        J(r2.g(r3));
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.encoding.f o(@NotNull kotlinx.serialization.descriptors.f r5) {
        Intrinsics.checkNotNullParameter(r5, "descriptor");
        if (m0.a(r5) == false) goto L6;
        return new l0(j(), d(), this.c, null);
    L6:
        return super.o(r5);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void v(short r2) {
        if (this.g == false) goto L5;
        J(String.valueOf(r2));
        return;
    L5:
        this.a.k(r2);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void w(boolean r2) {
        if (this.g == false) goto L5;
        J(String.valueOf(r2));
        return;
    L5:
        this.a.l(r2);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
    public void x(float r2) {
        if (this.g == false) goto L5;
        J(String.valueOf(r2));
    L7:
        if (this.f.a() == false) goto L9;
        return;
    L9:
        if (Float.isInfinite(r2) == false) goto L11;
    L13:
        boolean r0 = false;
    L14:
        if (r0 == false) goto L17;
        return;
    L17:
        throw w.b(Float.valueOf(r2), this.a.a.toString());
    L11:
        if (Float.isNaN(r2) == true) goto L13;
        r0 = true;
        goto L14
    L5:
        this.a.g(r2);
        goto L7
    }
}
