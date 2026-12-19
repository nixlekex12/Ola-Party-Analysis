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

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class e {

    @NotNull
    public static final c Companion = null;
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final List<kmm.com.hummer.im._internals.proto.a> c;
    private final long d;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<e> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatListProto.GetChatAttrResponse", r0, 4);
            r1.l("code", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l(RemoteMessageConst.MessageBody.MSG, true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("chatAttr", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(4));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public e a(@NotNull kotlinx.serialization.encoding.e r22) {
            Intrinsics.checkNotNullParameter(r22, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r22.b(r1);
            String r3 = null;
            if (r0.m() == false) goto L5;
            int r2 = r0.h(r1, 0);
            String r6 = r0.k(r1, 1);
            Object r4 = r0.z(r1, 2, new kotlinx.serialization.internal.f(kmm.com.hummer.im._internals.proto.a.C2773a.a), null);
            int r15 = r2;
            long r18 = r0.g(r1, 3);
            String r16 = r6;
            int r14 = 15;
        L21:
            r0.c(r1);
            return new e(r14, r15, r16, (List) r4, r18, null);
        L5:
            long r9 = 0;
            int r5 = 0;
            int r11 = 0;
            boolean r12 = true;
            Object r8 = null;
        L6:
            if (r12 == false) goto L20;
            int r13 = r0.S(r1);
            if (r13 != (-1)) goto L9;
            r12 = false;
            goto L6
        L9:
            if (r13 != 0) goto L10;
            r5 = r0.h(r1, 0);
            r11 = r11 | 1;
            goto L6
        L10:
            if (r13 != 1) goto L11;
            r3 = r0.k(r1, 1);
            r11 = r11 | 2;
            goto L6
        L11:
            if (r13 != 2) goto L12;
            r8 = r0.z(r1, 2, new kotlinx.serialization.internal.f(kmm.com.hummer.im._internals.proto.a.C2773a.a), r8);
            r11 = r11 | 4;
            goto L6
        L12:
            if (r13 != 3) goto L15;
            r9 = r0.g(r1, 3);
            r11 = r11 | 8;
            goto L6
        L15:
            throw new UnknownFieldException(r13);
        L20:
            r15 = r5;
            r16 = r3;
            r4 = r8;
            r18 = r9;
            r14 = r11;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            e.d(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{kotlinx.serialization.internal.p0.a, z1.a, new kotlinx.serialization.internal.f(kmm.com.hummer.im._internals.proto.a.C2773a.a), kotlinx.serialization.internal.z0.a};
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
            b(r1, (e) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return kotlinx.serialization.internal.g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {
        private int a;

        @NotNull
        private String b;

        @NotNull
        private List<kmm.com.hummer.im._internals.proto.a> c;
        private long d;

        @Nullable
        private e e;

        public b() {
            this.b = "";
            this.c = kotlin.collections.r.m();
        }

        @NotNull
        public final e a() {
            e r0 = this.e;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new e(this.a, this.b, this.c, this.d);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.e = (e) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(e.class)), r4);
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
        public final kotlinx.serialization.c<e> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public e() {
        this(0, null, null, 0, 15, null);
    }

    @Deprecated
    public /* synthetic */ e(int r2, @ProtoNumber(number = 1) int r3, @ProtoNumber(number = 2) String r4, @ProtoNumber(number = 3) List r5, @ProtoNumber(number = 4) long r6, u1 r8) {
        if ((r2 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.b = "";
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.c = kotlin.collections.r.m();
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.d = 0;
        return;
    L20:
        this.d = r6;
        return;
    L16:
        this.c = r5;
        goto L18
    L12:
        this.b = r4;
        goto L14
    L8:
        this.a = r3;
        goto L10
    }

    public e(int r2, @NotNull String r3, @NotNull List<kmm.com.hummer.im._internals.proto.a> r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r4, "chatAttr");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ e(int r4, String r5, List r6, long r7, int r9, DefaultConstructorMarker r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = "";
    L8:
        String r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = kotlin.collections.r.m();
    L11:
        List r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = 0;
    L14:
        int r8 = r4;
        this(r8, r11, r0, r7);
    }

    @JvmStatic
    public static final void d(@NotNull e r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.y(r10, 0, r8.a);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.C(r10, 1, r8.b);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r9.h0(r10, 2, new kotlinx.serialization.internal.f(kmm.com.hummer.im._internals.proto.a.C2773a.a), r8.c);
    L30:
        if (r9.E(r10, 3) == false) goto L33;
    L31:
        r0 = true;
    L35:
        if (r0 == false) goto L38;
        r9.I(r10, 3, r8.d);
        return;
    L38:
        return;
    L33:
        if (r8.d == 0) goto L35;
    L24:
        if (Intrinsics.c(r8.c, kotlin.collections.r.m()) == false) goto L22;
        r3 = false;
        goto L27
    L15:
        if (Intrinsics.c(r8.b, "") == false) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final List<kmm.com.hummer.im._internals.proto.a> a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }
}
