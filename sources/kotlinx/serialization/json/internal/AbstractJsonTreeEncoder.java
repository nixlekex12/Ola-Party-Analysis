package kotlinx.serialization.json.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.internal.d1;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonNull;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
abstract class AbstractJsonTreeEncoder extends d1 implements kotlinx.serialization.json.k {

    @NotNull
    private final kotlinx.serialization.json.a b;

    @NotNull
    private final Function1<kotlinx.serialization.json.g, Unit> c;

    @JvmField
    @NotNull
    protected final kotlinx.serialization.json.e d;

    @Nullable
    private String e;

    @Metadata
    public static final class a extends kotlinx.serialization.encoding.b {

        @NotNull
        private final kotlinx.serialization.modules.d a;
        final /* synthetic */ AbstractJsonTreeEncoder b;
        final /* synthetic */ String c;

        a(AbstractJsonTreeEncoder r1, String r2) {
            this.b = r1;
            this.c = r2;
            this.a = r1.d().a();
        }

        @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
        public void G(int r1) {
            j(d.a(kotlin.r.b(r1)));
        }

        @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
        public void U(long r1) {
            j(e.a(kotlin.t.b(r1)));
        }

        @Override // kotlinx.serialization.encoding.f
        @NotNull
        public kotlinx.serialization.modules.d a() {
            return this.a;
        }

        @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
        public void f(byte r1) {
            j(kotlin.p.e(kotlin.p.b(r1)));
        }

        public final void j(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "s");
            this.b.s0(this.c, new kotlinx.serialization.json.n(r5, false));
        }

        @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.f
        public void v(short r1) {
            j(kotlin.w.e(kotlin.w.b(r1)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AbstractJsonTreeEncoder(kotlinx.serialization.json.a r1, Function1<? super kotlinx.serialization.json.g, Unit> r2) {
        this.b = r1;
        this.c = r2;
        this.d = r1.g();
    }

    public /* synthetic */ AbstractJsonTreeEncoder(kotlinx.serialization.json.a r1, Function1 r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public static final /* synthetic */ String c0(AbstractJsonTreeEncoder r0) {
        return r0.M();
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void A(String r1, String r2) {
        q0(r1, r2);
    }

    @Override // kotlinx.serialization.internal.a2
    protected void D(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        this.c.invoke(r0());
    }

    @Override // kotlinx.serialization.encoding.d
    public boolean E(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return this.d.e();
    }

    @Override // kotlinx.serialization.json.k
    public void F(@NotNull kotlinx.serialization.json.g r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        e(JsonElementSerializer.a, r2);
    }

    @Override // kotlinx.serialization.internal.d1
    @NotNull
    protected String T(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "parentName");
        Intrinsics.checkNotNullParameter(r3, "childName");
        return r3;
    }

    @Override // kotlinx.serialization.encoding.f
    public void X() {
        String r0 = O();
        if (r0 != null) goto L6;
        this.c.invoke(JsonNull.INSTANCE);
        return;
    L6:
        o0(r0);
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public final kotlinx.serialization.modules.d a() {
        return this.b.a();
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.encoding.d b(@NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        if (O() != null) goto L5;
        Function1<kotlinx.serialization.json.g, Unit> r0 = this.c;
    L6:
        kotlinx.serialization.descriptors.h r1 = r6.e();
        if (Intrinsics.c(r1, kotlinx.serialization.descriptors.i.b.a) == false) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L13;
        AbstractJsonTreeEncoder r3 = new e0(this.b, r0);
    L26:
        String r4 = this.e;
        if (r4 == null) goto L29;
        Intrinsics.e(r4);
        r3.s0(r4, kotlinx.serialization.json.i.c(r6.i()));
        this.e = null;
    L29:
        return r3;
    L13:
        if (Intrinsics.c(r1, kotlinx.serialization.descriptors.i.c.a) == false) goto L25;
        kotlinx.serialization.json.a r5 = this.b;
        kotlinx.serialization.descriptors.f r7 = q0.a(r6.d(0), r5.a());
        kotlinx.serialization.descriptors.h r8 = r7.e();
        if ((r8 instanceof kotlinx.serialization.descriptors.e) == false) goto L17;
    L24:
        r3 = new g0(this.b, r0);
        goto L26
    L17:
        if (Intrinsics.c(r8, kotlinx.serialization.descriptors.h.b.a) == true) goto L24;
        if (r5.g().b() == false) goto L23;
        r3 = new e0(this.b, r0);
        goto L26
    L23:
        throw w.d(r7);
    L25:
        r3 = new c0(this.b, r0);
        goto L26
    L9:
        r2 = r1 instanceof kotlinx.serialization.descriptors.d;
        goto L10
    L5:
        r0 = new AbstractJsonTreeEncoder$beginStructure$consumer$1(this);
        goto L6
    }

    @Override // kotlinx.serialization.encoding.f
    public void b0() {
    }

    @Override // kotlinx.serialization.json.k
    @NotNull
    public final kotlinx.serialization.json.a d() {
        return this.b;
    }

    protected void d0(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.a(Boolean.valueOf(r3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.a2, kotlinx.serialization.encoding.f
    public <T> void e(@NotNull kotlinx.serialization.g<? super T> r4, T r5) {
        Intrinsics.checkNotNullParameter(r4, "serializer");
        if (O() != null) goto L9;
        if (TreeJsonEncoderKt.a(q0.a(r4.getDescriptor(), a())) == false) goto L9;
        z r0 = new z(this.b, this.c);
        r0.e(r4, r5);
        r0.D(r4.getDescriptor());
        return;
    L9:
        if ((r4 instanceof kotlinx.serialization.internal.b) == true) goto L11;
    L14:
        r4.serialize(this, r5);
        return;
    L11:
        if (d().g().k() == true) goto L14;
        kotlinx.serialization.internal.b r1 = (kotlinx.serialization.internal.b) r4;
        String r6 = i0.c(r4.getDescriptor(), d());
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Any");
        kotlinx.serialization.g r2 = kotlinx.serialization.d.b(r1, this, r5);
        i0.a(r1, r2, r6);
        i0.b(r2.getDescriptor().e());
        this.e = r6;
        r2.serialize(this, r5);
    }

    protected void e0(@NotNull String r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.b(Byte.valueOf(r3)));
    }

    protected void f0(@NotNull String r2, char r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.c(String.valueOf(r3)));
    }

    protected void g0(@NotNull String r2, double r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.b(Double.valueOf(r3)));
        if (this.d.a() == false) goto L5;
        return;
    L5:
        if (Double.isInfinite(r3) == false) goto L7;
    L9:
        boolean r0 = false;
    L10:
        if (r0 == false) goto L13;
        return;
    L13:
        throw w.c(Double.valueOf(r3), r2, r0().toString());
    L7:
        if (Double.isNaN(r3) == true) goto L9;
        r0 = true;
        goto L10
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void i(String r1, boolean r2) {
        d0(r1, r2);
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void j(String r1, byte r2) {
        e0(r1, r2);
    }

    protected void j0(@NotNull String r2, @NotNull kotlinx.serialization.descriptors.f r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "enumDescriptor");
        s0(r2, kotlinx.serialization.json.i.c(r3.g(r4)));
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void k(String r1, char r2) {
        f0(r1, r2);
    }

    protected void k0(@NotNull String r2, float r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.b(Float.valueOf(r3)));
        if (this.d.a() == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r3) == false) goto L7;
    L9:
        boolean r0 = false;
    L10:
        if (r0 == false) goto L13;
        return;
    L13:
        throw w.c(Float.valueOf(r3), r2, r0().toString());
    L7:
        if (Float.isNaN(r3) == true) goto L9;
        r0 = true;
        goto L10
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void l(String r1, double r2) {
        g0(r1, r2);
    }

    @SuppressAnimalSniffer
    @NotNull
    protected kotlinx.serialization.encoding.f l0(@NotNull String r2, @NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "inlineDescriptor");
        if (m0.a(r3) == false) goto L6;
        return new a(this, r2);
    L6:
        return super.q(r2, r3);
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void m(String r1, kotlinx.serialization.descriptors.f r2, int r3) {
        j0(r1, r2, r3);
    }

    protected void m0(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.b(Integer.valueOf(r3)));
    }

    protected void n0(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.b(Long.valueOf(r3)));
    }

    protected void o0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, JsonNull.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void p(String r1, float r2) {
        k0(r1, r2);
    }

    protected void p0(@NotNull String r2, short r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        s0(r2, kotlinx.serialization.json.i.b(Short.valueOf(r3)));
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ kotlinx.serialization.encoding.f q(String r1, kotlinx.serialization.descriptors.f r2) {
        return l0(r1, r2);
    }

    protected void q0(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "value");
        s0(r2, kotlinx.serialization.json.i.c(r3));
    }

    @NotNull
    public abstract kotlinx.serialization.json.g r0();

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void s(String r1, int r2) {
        m0(r1, r2);
    }

    public abstract void s0(@NotNull String r1, @NotNull kotlinx.serialization.json.g r2);

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void u(String r1, long r2) {
        n0(r1, r2);
    }

    @Override // kotlinx.serialization.internal.a2
    public /* bridge */ /* synthetic */ void z(String r1, short r2) {
        p0(r1, r2);
    }
}
