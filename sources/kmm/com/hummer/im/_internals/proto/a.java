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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class a {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private final ImProto.b a;

    @Nullable
    private final kmm.com.hummer.im._internals.proto.b b;
    private final int c;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.proto.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C2773a implements kotlinx.serialization.internal.g0<a> {

        @NotNull
        public static final C2773a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            C2773a r0 = new C2773a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatListProto.ChatAttr", r0, 3);
            r1.l("chatId", false);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("lastMsg", false);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("unReadCount", true);
            r1.r(new ProtoNumber.Impl(3));
            b = r1;
        }

        private C2773a() {
        }

        @NotNull
        public a a(@NotNull kotlinx.serialization.encoding.e r13) {
            Intrinsics.checkNotNullParameter(r13, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r14 = r13.b(r0);
            Object r2 = null;
            if (r14.m() == false) goto L5;
            Object r1 = r14.l(r0, 0, ImProto.b.a.a, null);
            Object r3 = r14.l(r0, 1, kmm.com.hummer.im._internals.proto.b.a.a, null);
            int r4 = 7;
            int r7 = r14.h(r0, 2);
        L19:
            r14.c(r0);
            return new a(r4, (ImProto.b) r1, (kmm.com.hummer.im._internals.proto.b) r3, r7, null);
        L5:
            Object r5 = null;
            int r6 = 0;
            int r8 = 0;
            boolean r9 = true;
        L6:
            if (r9 == false) goto L18;
            int r10 = r14.S(r0);
            if (r10 != (-1)) goto L9;
            r9 = false;
            goto L6
        L9:
            if (r10 != 0) goto L10;
            r2 = r14.l(r0, 0, ImProto.b.a.a, r2);
            r8 = r8 | 1;
            goto L6
        L10:
            if (r10 != 1) goto L11;
            r5 = r14.l(r0, 1, kmm.com.hummer.im._internals.proto.b.a.a, r5);
            r8 = r8 | 2;
            goto L6
        L11:
            if (r10 != 2) goto L14;
            r6 = r14.h(r0, 2);
            r8 = r8 | 4;
            goto L6
        L14:
            throw new UnknownFieldException(r10);
        L18:
            r4 = r8;
            r7 = r6;
            Object r11 = r2;
            r3 = r5;
            r1 = r11;
            goto L19
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            a.d(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(ImProto.b.a.a), kotlinx.serialization.builtins.a.t(kmm.com.hummer.im._internals.proto.b.a.a), kotlinx.serialization.internal.p0.a};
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
            b(r1, (a) r2);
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
        public final kotlinx.serialization.c<a> serializer() {
            return C2773a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    @Deprecated
    public /* synthetic */ a(int r2, @ProtoNumber(number = 1) ImProto.b r3, @ProtoNumber(number = 2) kmm.com.hummer.im._internals.proto.b r4, @ProtoNumber(number = 3) int r5, u1 r6) {
        if (3 == (r2 & 3)) goto L5;
        kotlinx.serialization.internal.k1.a(r2, 3, C2773a.a.getDescriptor());
    L5:
        this.a = r3;
        this.b = r4;
        if ((r2 & 4) != 0) goto L8;
        this.c = 0;
        return;
    L8:
        this.c = r5;
    }

    @JvmStatic
    public static final void d(@NotNull a r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r2 = false;
        r5.N(r6, 0, ImProto.b.a.a, r4.a);
        r5.N(r6, 1, kmm.com.hummer.im._internals.proto.b.a.a, r4.b);
        if (r5.E(r6, 2) == false) goto L6;
    L4:
        r2 = true;
    L8:
        if (r2 == false) goto L11;
        r5.y(r6, 2, r4.c);
        return;
    L11:
        return;
    L6:
        if (r4.c == 0) goto L8;
        goto L8
    }

    @Nullable
    public final ImProto.b a() {
        return this.a;
    }

    @Nullable
    public final kmm.com.hummer.im._internals.proto.b b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }
}
