package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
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

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class i1 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final int b;

    @NotNull
    private final String c;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<i1> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.UserProto.SetMaxAcquiredGroupSeqIDResponse", r0, 3);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("code", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l(RemoteMessageConst.MessageBody.MSG, true);
            r1.r(new ProtoNumber.Impl(3));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public i1 a(@NotNull kotlinx.serialization.encoding.e r19) {
            Intrinsics.checkNotNullParameter(r19, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r19.b(r1);
            if (r0.m() == false) goto L5;
            long r6 = r0.g(r1, 0);
            int r15 = r0.h(r1, 1);
            String r16 = r0.k(r1, 2);
            long r13 = r6;
            int r12 = 7;
        L19:
            r0.c(r1);
            return new i1(r12, r13, r15, r16, null);
        L5:
            long r8 = 0;
            int r7 = 0;
            boolean r10 = true;
            String r9 = null;
            int r2 = 0;
        L6:
            if (r10 == false) goto L18;
            int r11 = r0.S(r1);
            if (r11 != (-1)) goto L9;
            r10 = false;
            goto L6
        L9:
            if (r11 != 0) goto L10;
            r8 = r0.g(r1, 0);
            r7 = r7 | 1;
            goto L6
        L10:
            if (r11 != 1) goto L11;
            r2 = r0.h(r1, 1);
            r7 = r7 | 2;
            goto L6
        L11:
            if (r11 != 2) goto L14;
            r9 = r0.k(r1, 2);
            r7 = r7 | 4;
            goto L6
        L14:
            throw new UnknownFieldException(r11);
        L18:
            r15 = r2;
            r16 = r9;
            r12 = r7;
            r13 = r8;
            goto L19
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull i1 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            i1.c(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{kotlinx.serialization.internal.z0.a, kotlinx.serialization.internal.p0.a, z1.a};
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
            b(r1, (i1) r2);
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
        private int b;

        @NotNull
        private String c;

        @Nullable
        private i1 d;

        public b() {
            this.c = "";
        }

        @NotNull
        public final i1 a() {
            i1 r0 = this.d;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new i1(this.a, this.b, this.c);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.d = (i1) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(i1.class)), r4);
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

        @NotNull
        public final b a() {
            return new b();
        }

        @NotNull
        public final kotlinx.serialization.c<i1> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public i1() {
        this(0, 0, null, 7, null);
    }

    @Deprecated
    public /* synthetic */ i1(int r2, @ProtoNumber(number = 1) long r3, @ProtoNumber(number = 2) int r5, @ProtoNumber(number = 3) String r6, u1 r7) {
        if ((r2 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        r3 = 0;
    L8:
        this.a = r3;
        if ((r2 & 2) != 0) goto L11;
        this.b = 0;
    L13:
        if ((r2 & 4) != 0) goto L15;
        this.c = "";
        return;
    L15:
        this.c = r6;
        return;
    L11:
        this.b = r5;
        goto L13
    }

    public i1(long r2, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    public /* synthetic */ i1(long r1, int r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = 0;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r1, r3, r4);
    }

    @JvmStatic
    public static final void c(@NotNull i1 r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
        Intrinsics.checkNotNullParameter(r7, "self");
        Intrinsics.checkNotNullParameter(r8, "output");
        Intrinsics.checkNotNullParameter(r9, "serialDesc");
        boolean r0 = false;
        if (r8.E(r9, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r8.I(r9, 0, r7.a);
    L12:
        if (r8.E(r9, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r8.y(r9, 1, r7.b);
    L21:
        if (r8.E(r9, 2) == false) goto L24;
    L22:
        r0 = true;
    L26:
        if (r0 == false) goto L29;
        r8.C(r9, 2, r7.c);
        return;
    L29:
        return;
    L24:
        if (Intrinsics.c(r7.c, "") == true) goto L26;
    L15:
        if (r7.b != 0) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r7.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }
}
