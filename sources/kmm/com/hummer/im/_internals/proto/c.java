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
public final class c {

    @NotNull
    public static final C2775c Companion = null;

    @Nullable
    private final ImProto.b a;
    private final long b;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<c> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatListProto.ChatStatus", r0, 2);
            r1.l("chatId", false);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("lastReadTimeStamp", true);
            r1.r(new ProtoNumber.Impl(2));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public c a(@NotNull kotlinx.serialization.encoding.e r11) {
            Intrinsics.checkNotNullParameter(r11, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r12 = r11.b(r0);
            if (r12.m() == false) goto L5;
            Object r1 = r12.l(r0, 0, ImProto.b.a.a, null);
            long r5 = r12.g(r0, 1);
            int r3 = 3;
        L17:
            r12.c(r0);
            return new c(r3, (ImProto.b) r1, r5, null);
        L5:
            r5 = 0;
            r1 = null;
            int r4 = 0;
            boolean r7 = true;
        L6:
            if (r7 == false) goto L16;
            int r8 = r12.S(r0);
            if (r8 != (-1)) goto L9;
            r7 = false;
            goto L6
        L9:
            if (r8 != 0) goto L10;
            r1 = r12.l(r0, 0, ImProto.b.a.a, r1);
            r4 = r4 | 1;
            goto L6
        L10:
            if (r8 != 1) goto L13;
            r5 = r12.g(r0, 1);
            r4 = r4 | 2;
            goto L6
        L13:
            throw new UnknownFieldException(r8);
        L16:
            r3 = r4;
            goto L17
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            c.a(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(ImProto.b.a.a), kotlinx.serialization.internal.z0.a};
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
            b(r1, (c) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return kotlinx.serialization.internal.g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {

        @Nullable
        private ImProto.b a;
        private long b;

        @Nullable
        private c c;

        public b() {
        }

        @NotNull
        public final c a() {
            c r0 = this.c;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new c(this.a, this.b);
        }

        @NotNull
        public final b b(@NotNull ImProto.b r2) {
            Intrinsics.checkNotNullParameter(r2, "chatId");
            this.a = r2;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.b = r1;
            return this;
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.proto.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C2775c {
        private C2775c() {
        }

        public /* synthetic */ C2775c(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a() {
            return new b();
        }

        @NotNull
        public final kotlinx.serialization.c<c> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new C2775c(null);
    }

    @Deprecated
    public /* synthetic */ c(int r2, @ProtoNumber(number = 1) ImProto.b r3, @ProtoNumber(number = 2) long r4, u1 r6) {
        if (1 == (r2 & 1)) goto L5;
        kotlinx.serialization.internal.k1.a(r2, 1, a.a.getDescriptor());
    L5:
        this.a = r3;
        if ((r2 & 2) != 0) goto L8;
        this.b = 0;
        return;
    L8:
        this.b = r4;
    }

    public c(@Nullable ImProto.b r1, long r2) {
        this.a = r1;
        this.b = r2;
    }

    @JvmStatic
    public static final void a(@NotNull c r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
        Intrinsics.checkNotNullParameter(r7, "self");
        Intrinsics.checkNotNullParameter(r8, "output");
        Intrinsics.checkNotNullParameter(r9, "serialDesc");
        boolean r2 = false;
        r8.N(r9, 0, ImProto.b.a.a, r7.a);
        if (r8.E(r9, 1) == false) goto L6;
    L4:
        r2 = true;
    L8:
        if (r2 == false) goto L11;
        r8.I(r9, 1, r7.b);
        return;
    L11:
        return;
    L6:
        if (r7.b == 0) goto L8;
        goto L8
    }
}
