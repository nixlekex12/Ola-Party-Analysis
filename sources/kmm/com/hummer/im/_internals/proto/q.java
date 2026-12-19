package kmm.com.hummer.im._internals.proto;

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

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class q {

    @NotNull
    public static final b Companion = null;
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final int e;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<q> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.MsgOption", r0, 5);
            r1.l("notAsLastMsg", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("notInUnreadCount", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("notStoreLocalHistory", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("addToChatList", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("syncToMultiDevice", true);
            r1.r(new ProtoNumber.Impl(5));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public q a(@NotNull kotlinx.serialization.encoding.e r23) {
            Intrinsics.checkNotNullParameter(r23, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r23.b(r1);
            if (r0.m() == false) goto L5;
            boolean r2 = r0.d0(r1, 0);
            boolean r6 = r0.d0(r1, 1);
            boolean r5 = r0.d0(r1, 2);
            boolean r3 = r0.d0(r1, 3);
            boolean r16 = r2;
            boolean r19 = r3;
            int r20 = r0.h(r1, 4);
            boolean r18 = r5;
            boolean r17 = r6;
            int r15 = 31;
        L23:
            r0.c(r1);
            return new q(r15, r16, r17, r18, r19, r20, null);
        L5:
            boolean r4 = false;
            boolean r8 = false;
            int r9 = 0;
            boolean r10 = false;
            boolean r11 = false;
            int r12 = 0;
            boolean r13 = true;
        L6:
            if (r13 == false) goto L22;
            int r14 = r0.S(r1);
            if (r14 != (-1)) goto L9;
            r13 = false;
            goto L6
        L9:
            if (r14 != 0) goto L10;
            r4 = r0.d0(r1, 0);
            r12 = r12 | 1;
            goto L6
        L10:
            if (r14 != 1) goto L11;
            r11 = r0.d0(r1, 1);
            r12 = r12 | 2;
            goto L6
        L11:
            if (r14 != 2) goto L12;
            r10 = r0.d0(r1, 2);
            r12 = r12 | 4;
            goto L6
        L12:
            if (r14 != 3) goto L13;
            r8 = r0.d0(r1, 3);
            r12 = r12 | 8;
            goto L6
        L13:
            if (r14 != 4) goto L16;
            r9 = r0.h(r1, 4);
            r12 = r12 | 16;
            goto L6
        L16:
            throw new UnknownFieldException(r14);
        L22:
            r16 = r4;
            r19 = r8;
            r20 = r9;
            r18 = r10;
            r17 = r11;
            r15 = r12;
            goto L23
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull q r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            q.a(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.i r1 = kotlinx.serialization.internal.i.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, kotlinx.serialization.internal.p0.a};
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
            b(r1, (q) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return kotlinx.serialization.internal.g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<q> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public q() {
        this(false, false, false, false, 0, 31, null);
    }

    @Deprecated
    public /* synthetic */ q(int r2, @ProtoNumber(number = 1) boolean r3, @ProtoNumber(number = 2) boolean r4, @ProtoNumber(number = 3) boolean r5, @ProtoNumber(number = 4) boolean r6, @ProtoNumber(number = 5) int r7, u1 r8) {
        if ((r2 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = false;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.b = false;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.c = false;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.d = false;
    L22:
        if ((r2 & 16) != 0) goto L24;
        this.e = 0;
        return;
    L24:
        this.e = r7;
        return;
    L20:
        this.d = r6;
        goto L22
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

    public q(boolean r1, boolean r2, boolean r3, boolean r4, int r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public /* synthetic */ q(boolean r5, boolean r6, boolean r7, boolean r8, int r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L5;
        boolean r12 = false;
    L7:
        if ((r10 & 2) == 0) goto L9;
        boolean r1 = false;
    L11:
        if ((r10 & 4) == 0) goto L13;
        boolean r2 = false;
    L15:
        if ((r10 & 8) == 0) goto L17;
        boolean r3 = false;
    L19:
        if ((r10 & 16) == 0) goto L21;
        int r13 = 0;
    L22:
        this(r12, r1, r2, r3, r13);
        return;
    L21:
        r13 = r9;
        goto L22
    L17:
        r3 = r8;
        goto L19
    L13:
        r2 = r7;
        goto L15
    L9:
        r1 = r6;
        goto L11
    L5:
        r12 = r5;
        goto L7
    }

    @JvmStatic
    public static final void a(@NotNull q r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r0 = false;
        if (r5.E(r6, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r5.B(r6, 0, r4.a);
    L12:
        if (r5.E(r6, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r5.B(r6, 1, r4.b);
    L21:
        if (r5.E(r6, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r5.B(r6, 2, r4.c);
    L30:
        if (r5.E(r6, 3) == false) goto L33;
    L31:
        boolean r7 = true;
    L36:
        if (r7 == false) goto L39;
        r5.B(r6, 3, r4.d);
    L39:
        if (r5.E(r6, 4) == false) goto L42;
    L40:
        r0 = true;
    L44:
        if (r0 == false) goto L47;
        r5.y(r6, 4, r4.e);
        return;
    L47:
        return;
    L42:
        if (r4.e == 0) goto L44;
    L33:
        if (r4.d == true) goto L31;
        r7 = false;
        goto L36
    L24:
        if (r4.c == true) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r4.b == true) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r4.a == true) goto L4;
        r1 = false;
        goto L9
    }
}
