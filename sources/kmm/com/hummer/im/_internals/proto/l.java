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
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.protobuf.ProtoNumber;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class l {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final String d;
    private final long e;
    private final long f;

    @NotNull
    private final String g;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<l> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.DeleteChatHistoryRequest", r0, 7);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("toIdType", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("toId", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("timestamp", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(7));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public l a(@NotNull kotlinx.serialization.encoding.e r29) {
            Intrinsics.checkNotNullParameter(r29, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r29.b(r1);
            if (r0.m() == false) goto L5;
            long r10 = r0.g(r1, 0);
            long r8 = r0.g(r1, 1);
            long r12 = r0.g(r1, 2);
            String r2 = r0.k(r1, 3);
            long r5 = r0.g(r1, 4);
            long r14 = r0.g(r1, 5);
            String r17 = r2;
            String r22 = r0.k(r1, 6);
            long r18 = r5;
            long r20 = r14;
            long r15 = r12;
            long r13 = r8;
            long r11 = r10;
            int r16 = 127;
        L21:
            r0.c(r1);
            return new l(r16, r11, r13, r15, r17, r18, r20, r22, null);
        L5:
            String r3 = null;
            long r19 = 0;
            long r110 = 0;
            long r111 = 0;
            long r112 = 0;
            r20 = 0;
            int r113 = 0;
            boolean r23 = true;
            String r114 = null;
        L6:
            if (r23 == false) goto L20;
            int r9 = r0.S(r1);
            switch(r9) {
                case -1: goto L19;
                case 0: goto L18;
                case 1: goto L16;
                case 2: goto L15;
                case 3: goto L14;
                case 4: goto L13;
                case 5: goto L12;
                case 6: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r9);
        L18:
            r111 = r0.g(r1, 0);
            r113 = r113 | 1;
            goto L6
        L19:
            r23 = false;
            goto L6
        L11:
            r114 = r0.k(r1, 6);
            r113 = r113 | 64;
            goto L6
        L12:
            r20 = r0.g(r1, 5);
            r113 = r113 | 32;
            goto L6
        L13:
            r19 = r0.g(r1, 4);
            r113 = r113 | 16;
            goto L6
        L14:
            r3 = r0.k(r1, 3);
            r113 = r113 | 8;
            goto L6
        L15:
            r112 = r0.g(r1, 2);
            r113 = r113 | 4;
            goto L6
        L16:
            r110 = r0.g(r1, 1);
            r113 = r113 | 2;
            goto L6
        L20:
            r22 = r114;
            r16 = r113;
            r17 = r3;
            r15 = r112;
            r18 = r19;
            r13 = r110;
            r11 = r111;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull l r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            l.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r2, r1, r1, r2};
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
            b(r1, (l) r2);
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
        private l a;
        private long b;
        private long c;
        private long d;

        @NotNull
        private String e;
        private long f;
        private long g;

        @NotNull
        private String h;

        public b() {
            this.e = "";
            this.h = "";
        }

        @NotNull
        public final l a() {
            l r0 = this.a;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new l(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        @NotNull
        public final b b(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b d(long r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final b e(long r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final b f(long r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final b g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "toIdType");
            this.e = r2;
            return this;
        }

        @NotNull
        public final b h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "uuid");
            this.h = r2;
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
        public final kotlinx.serialization.c<l> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public l() {
        this(0, 0, 0, null, 0, 0, null, 127, null);
    }

    @Deprecated
    public /* synthetic */ l(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) String r16, @ProtoNumber(number = 5) long r17, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) String r21, u1 r22) {
        if ((r9 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r9, 0, a.a.getDescriptor());
    L6:
        if ((r9 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r9 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r9 & 4) != 0) goto L16;
        this.c = 0;
    L18:
        if ((r9 & 8) != 0) goto L20;
        this.d = "";
    L22:
        if ((r9 & 16) != 0) goto L24;
        this.e = 0;
    L26:
        if ((r9 & 32) != 0) goto L28;
        this.f = 0;
    L30:
        if ((r9 & 64) != 0) goto L32;
        this.g = "";
        return;
    L32:
        this.g = r21;
        return;
    L28:
        this.f = r19;
        goto L30
    L24:
        this.e = r17;
        goto L26
    L20:
        this.d = r16;
        goto L22
    L16:
        this.c = r14;
        goto L18
    L12:
        this.b = r12;
        goto L14
    L8:
        this.a = r10;
        goto L10
    }

    public l(long r2, long r4, long r6, @NotNull String r8, long r9, long r11, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r8, "toIdType");
        Intrinsics.checkNotNullParameter(r13, "uuid");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r9;
        this.f = r11;
        this.g = r13;
    }

    public /* synthetic */ l(long r14, long r16, long r18, String r20, long r21, long r23, String r25, int r26, DefaultConstructorMarker r27) {
        long r1 = 0;
        if ((r26 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r26 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r26 & 4) == 0) goto L13;
        long r7 = 0;
    L14:
        String r9 = "";
        if ((r26 & 8) == 0) goto L17;
        String r0 = "";
    L19:
        if ((r26 & 16) == 0) goto L21;
        long r10 = 0;
    L23:
        if ((r26 & 32) != 0) goto L27;
        r1 = r23;
    L27:
        if ((r26 & 64) != 0) goto L30;
        r9 = r25;
    L30:
        this(r3, r5, r7, r0, r10, r1, r9);
        return;
    L21:
        r10 = r21;
        goto L23
    L17:
        r0 = r20;
        goto L19
    L13:
        r7 = r18;
        goto L14
    L9:
        r5 = r16;
        goto L11
    L5:
        r3 = r14;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull l r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
        Intrinsics.checkNotNullParameter(r9, "self");
        Intrinsics.checkNotNullParameter(r10, "output");
        Intrinsics.checkNotNullParameter(r11, "serialDesc");
        boolean r0 = false;
        if (r10.E(r11, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r10.I(r11, 0, r9.a);
    L12:
        if (r10.E(r11, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r10.I(r11, 1, r9.b);
    L21:
        if (r10.E(r11, 2) == false) goto L24;
    L22:
        boolean r5 = true;
    L27:
        if (r5 == false) goto L30;
        r10.I(r11, 2, r9.c);
    L30:
        if (r10.E(r11, 3) == false) goto L33;
    L31:
        boolean r6 = true;
    L36:
        if (r6 == false) goto L39;
        r10.C(r11, 3, r9.d);
    L39:
        if (r10.E(r11, 4) == false) goto L42;
    L40:
        boolean r7 = true;
    L45:
        if (r7 == false) goto L48;
        r10.I(r11, 4, r9.e);
    L48:
        if (r10.E(r11, 5) == false) goto L51;
    L49:
        boolean r3 = true;
    L54:
        if (r3 == false) goto L57;
        r10.I(r11, 5, r9.f);
    L57:
        if (r10.E(r11, 6) == false) goto L60;
    L58:
        r0 = true;
    L62:
        if (r0 == false) goto L65;
        r10.C(r11, 6, r9.g);
        return;
    L65:
        return;
    L60:
        if (Intrinsics.c(r9.g, "") == true) goto L62;
    L51:
        if (r9.f != 0) goto L49;
        r3 = false;
        goto L54
    L42:
        if (r9.e != 0) goto L40;
        r7 = false;
        goto L45
    L33:
        if (Intrinsics.c(r9.d, "") == false) goto L31;
        r6 = false;
        goto L36
    L24:
        if (r9.c != 0) goto L22;
        r5 = false;
        goto L27
    L15:
        if (r9.b != 0) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r9.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final byte[] a() {
        kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(l.class)), this);
    }
}
