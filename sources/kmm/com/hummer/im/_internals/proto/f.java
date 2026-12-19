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
import kotlinx.serialization.protobuf.ProtoNumber;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class f {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final List<ImProto.b> d;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<f> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatListProto.NotifyChatAttrChangedRequest", r0, 4);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("chatId", true);
            r1.r(new ProtoNumber.Impl(4));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public f a(@NotNull kotlinx.serialization.encoding.e r19) {
            Intrinsics.checkNotNullParameter(r19, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r19.b(r1);
            Object r7 = null;
            if (r0.m() == false) goto L5;
            long r8 = r0.g(r1, 0);
            long r5 = r0.g(r1, 1);
            long r10 = r0.g(r1, 2);
            Object r2 = r0.z(r1, 3, new kotlinx.serialization.internal.f(ImProto.b.a.a), null);
            int r4 = 15;
            long r9 = r10;
            long r11 = r5;
            long r6 = r8;
        L22:
            r0.c(r1);
            return new f(r4, r6, r11, r9, (List) r2, null);
        L5:
            long r12 = 0;
            long r13 = 0;
            long r14 = 0;
            int r3 = 0;
            boolean r15 = true;
        L6:
            if (r15 == false) goto L21;
            int r16 = r0.S(r1);
            if (r16 != (-1)) goto L9;
            r15 = false;
            goto L6
        L9:
            if (r16 != 0) goto L10;
            r13 = r0.g(r1, 0);
            r3 = r3 | 1;
            goto L6
        L10:
            if (r16 == 1) goto L17;
            if (r16 == 2) goto L16;
            if (r16 != 3) goto L15;
            r7 = r0.z(r1, 3, new kotlinx.serialization.internal.f(ImProto.b.a.a), r7);
            r3 = r3 | 8;
            goto L6
        L15:
            throw new UnknownFieldException(r16);
        L16:
            r14 = r0.g(r1, 2);
            r3 = r3 | 4;
            goto L6
        L17:
            r12 = r0.g(r1, 1);
            r3 = r3 | 2;
            goto L6
        L21:
            r4 = r3;
            r2 = r7;
            r11 = r12;
            r6 = r13;
            r9 = r14;
            goto L22
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull f r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            f.d(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, new kotlinx.serialization.internal.f(ImProto.b.a.a)};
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
            b(r1, (f) r2);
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
        private List<ImProto.b> d;

        @Nullable
        private f e;

        public b() {
            this.d = kotlin.collections.r.m();
        }

        @NotNull
        public final f a() {
            f r0 = this.e;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new f(this.a, this.b, this.c, this.d);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.e = (f) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(f.class)), r4);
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
        public final kotlinx.serialization.c<f> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public f() {
        this(0, 0, 0, null, 15, null);
    }

    @Deprecated
    public /* synthetic */ f(int r3, @ProtoNumber(number = 1) long r4, @ProtoNumber(number = 2) long r6, @ProtoNumber(number = 3) long r8, @ProtoNumber(number = 4) List r10, u1 r11) {
        if ((r3 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r3, 0, a.a.getDescriptor());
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
        return;
    L20:
        this.d = r10;
        return;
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

    public f(long r2, long r4, long r6, @NotNull List<ImProto.b> r8) {
        Intrinsics.checkNotNullParameter(r8, "chatId");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
    }

    public /* synthetic */ f(long r7, long r9, long r11, List r13, int r14, DefaultConstructorMarker r15) {
        long r0 = 0;
        if ((r14 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r14 & 2) == 0) goto L9;
        long r4 = 0;
    L11:
        if ((r14 & 4) != 0) goto L15;
        r0 = r11;
    L15:
        if ((r14 & 8) == 0) goto L17;
        r13 = kotlin.collections.r.m();
    L17:
        this(r2, r4, r0, r13);
        return;
    L9:
        r4 = r9;
        goto L11
    L5:
        r2 = r7;
        goto L7
    }

    @JvmStatic
    public static final void d(@NotNull f r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r0 = true;
    L35:
        if (r0 == false) goto L38;
        r9.h0(r10, 3, new kotlinx.serialization.internal.f(ImProto.b.a.a), r8.d);
        return;
    L38:
        return;
    L33:
        if (Intrinsics.c(r8.d, kotlin.collections.r.m()) == true) goto L35;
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

    public final long a() {
        return this.b;
    }

    @NotNull
    public final List<ImProto.b> b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }
}
