package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.protobuf.ProtoNumber;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class f0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final List<Long> d;

    @NotNull
    private final byte[] e;

    @Nullable
    private final ImProto.d f;

    @NotNull
    private final List<String> g;

    @NotNull
    private final String h;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<f0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.NotifyProto.BatchNotifyRequest", r0, 8);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("toUids", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("osPushMsg", false);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("targetUserTags", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(8));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public f0 a(@NotNull kotlinx.serialization.encoding.e r23) {
            Intrinsics.checkNotNullParameter(r23, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r23.b(r1);
            int r3 = 7;
            String r11 = null;
            if (r0.m() == false) goto L5;
            long r12 = r0.g(r1, 0);
            long r9 = r0.g(r1, 1);
            long r14 = r0.g(r1, 2);
            Object r2 = r0.z(r1, 3, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), null);
            Object r6 = r0.z(r1, 4, kotlinx.serialization.internal.k.c, null);
            Object r5 = r0.l(r1, 5, ImProto.d.a.a, null);
            Object r4 = r0.z(r1, 6, new kotlinx.serialization.internal.f(z1.a), null);
            long r7 = r9;
            long r19 = r14;
            String r15 = r0.k(r1, 7);
            Object r10 = r4;
            Object r13 = r5;
            Object r8 = r6;
            long r16 = r12;
            int r17 = 255;
        L23:
            r0.c(r1);
            return new f0(r17, r16, r7, r19, (List) r2, (byte[]) r8, (ImProto.d) r13, (List) r10, r15, null);
        L5:
            long r18 = 0;
            r13 = null;
            r10 = null;
            Object r110 = null;
            Object r111 = null;
            long r112 = 0;
            r19 = 0;
            int r20 = 0;
            boolean r21 = true;
        L6:
            if (r21 == false) goto L22;
            int r22 = r0.S(r1);
            switch(r22) {
                case -1: goto L21;
                case 0: goto L18;
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L15;
                case 4: goto L14;
                case 5: goto L13;
                case 6: goto L12;
                case 7: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r22);
        L21:
            r3 = 7;
            r21 = false;
            goto L6
        L11:
            r11 = r0.k(r1, r3);
            r20 = r20 | TJ.FLAG_FORCESSE3;
            goto L6
        L12:
            r10 = r0.z(r1, 6, new kotlinx.serialization.internal.f(z1.a), r10);
            r20 = r20 | 64;
        L19:
            r3 = 7;
            goto L6
        L13:
            r13 = r0.l(r1, 5, ImProto.d.a.a, r13);
            r20 = r20 | 32;
            goto L19
        L14:
            r111 = r0.z(r1, 4, kotlinx.serialization.internal.k.c, r111);
            r20 = r20 | 16;
            goto L19
        L15:
            r110 = r0.z(r1, 3, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r110);
            r20 = r20 | 8;
            goto L19
        L16:
            r19 = r0.g(r1, 2);
            r20 = r20 | 4;
            goto L19
        L17:
            r18 = r0.g(r1, 1);
            r20 = r20 | 2;
            goto L19
        L18:
            r112 = r0.g(r1, 0);
            r20 = r20 | 1;
            goto L19
        L22:
            r17 = r20;
            r7 = r18;
            r2 = r110;
            r8 = r111;
            r16 = r112;
            r15 = r11;
            goto L23
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull f0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            f0.e(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, new kotlinx.serialization.internal.f(r1), kotlinx.serialization.internal.k.c, kotlinx.serialization.builtins.a.t(ImProto.d.a.a), new kotlinx.serialization.internal.f(r2), r2};
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
            return a(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return b;
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            b(r1, (f0) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return kotlinx.serialization.internal.g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {
        private long a;
        private long b;
        private long c;

        @NotNull
        private List<Long> d;

        @NotNull
        private byte[] e;

        @Nullable
        private ImProto.d f;

        @NotNull
        private List<String> g;

        @NotNull
        private String h;

        @Nullable
        private f0 i;

        public b() {
            this.d = kotlin.collections.r.m();
            this.e = new byte[0];
            this.g = kotlin.collections.r.m();
            this.h = "";
        }

        @NotNull
        public final f0 a() {
            f0 r0 = this.i;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new f0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.i = (f0) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(f0.class)), r4);
            return this;
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final b a() {
            return new b();
        }

        @NotNull
        public final kotlinx.serialization.c<f0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    @Deprecated
    public /* synthetic */ f0(int r3, @ProtoNumber(number = 1) long r4, @ProtoNumber(number = 2) long r6, @ProtoNumber(number = 3) long r8, @ProtoNumber(number = 4) List r10, @ProtoNumber(number = 5) byte[] r11, @ProtoNumber(number = 6) ImProto.d r12, @ProtoNumber(number = 7) List r13, @ProtoNumber(number = 8) String r14, u1 r15) {
        if (32 == (r3 & 32)) goto L6;
        kotlinx.serialization.internal.k1.a(r3, 32, a.a.getDescriptor());
    L6:
        if ((r3 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r3 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r3 & 4) != 0) goto L16;
        this.c = 0;
    L18:
        if ((r3 & 8) != 0) goto L20;
        this.d = kotlin.collections.r.m();
    L22:
        if ((r3 & 16) != 0) goto L24;
        this.e = new byte[0];
    L25:
        this.f = r12;
        if ((r3 & 64) != 0) goto L28;
        this.g = kotlin.collections.r.m();
    L30:
        if ((r3 & TJ.FLAG_FORCESSE3) != 0) goto L32;
        this.h = "";
        return;
    L32:
        this.h = r14;
        return;
    L28:
        this.g = r13;
        goto L30
    L24:
        this.e = r11;
        goto L25
    L20:
        this.d = r10;
        goto L22
    L16:
        this.c = r8;
        goto L18
    L12:
        this.b = r6;
        goto L14
    L8:
        this.a = r4;
        goto L10
    }

    public f0(long r2, long r4, long r6, @NotNull List<Long> r8, @NotNull byte[] r9, @Nullable ImProto.d r10, @NotNull List<String> r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r8, "toUids");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r11, "targetUserTags");
        Intrinsics.checkNotNullParameter(r12, "uuid");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r9;
        this.f = r10;
        this.g = r11;
        this.h = r12;
    }

    @JvmStatic
    public static final void e(@NotNull f0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.I(r10, 0, r8.a);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.I(r10, 1, r8.b);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r9.I(r10, 2, r8.c);
    L30:
        if (r9.E(r10, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r9.h0(r10, 3, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r5 = true;
    L45:
        if (r5 == false) goto L47;
        r9.h0(r10, 4, kotlinx.serialization.internal.k.c, r8.e);
    L47:
        r9.N(r10, 5, ImProto.d.a.a, r8.f);
        if (r9.E(r10, 6) == false) goto L51;
    L49:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L57;
        r9.h0(r10, 6, new kotlinx.serialization.internal.f(z1.a), r8.g);
    L57:
        if (r9.E(r10, 7) == false) goto L60;
    L58:
        r0 = true;
    L62:
        if (r0 == false) goto L65;
        r9.C(r10, 7, r8.h);
        return;
    L65:
        return;
    L60:
        if (Intrinsics.c(r8.h, "") == true) goto L62;
    L51:
        if (Intrinsics.c(r8.g, kotlin.collections.r.m()) == false) goto L49;
        r6 = false;
        goto L54
    L42:
        if (Intrinsics.c(r8.e, new byte[0]) == false) goto L40;
        r5 = false;
        goto L45
    L33:
        if (Intrinsics.c(r8.d, kotlin.collections.r.m()) == false) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r8.c != 0) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r8.b != 0) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final byte[] a() {
        return this.e;
    }

    public final long b() {
        return this.c;
    }

    @Nullable
    public final ImProto.d c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.h;
    }
}
