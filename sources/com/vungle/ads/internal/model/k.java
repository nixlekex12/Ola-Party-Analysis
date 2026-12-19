package com.vungle.ads.internal.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class k {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final g device;

    @Nullable
    private final d.g ext;
    private final int ordinalView;

    @Nullable
    private final j request;

    @Nullable
    private final d.i user;

    @Metadata
    @Deprecated
    public static final class a implements g0<k> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.RtbToken", r0, 5);
            r1.l("device", false);
            r1.l("user", true);
            r1.l("ext", true);
            r1.l("request", true);
            r1.l("ordinal_view", false);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{g.a.INSTANCE, kotlinx.serialization.builtins.a.t(d.i.a.INSTANCE), kotlinx.serialization.builtins.a.t(d.g.a.INSTANCE), kotlinx.serialization.builtins.a.t(j.a.INSTANCE), p0.a};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public k deserialize(@NotNull kotlinx.serialization.encoding.e r17) {
            Intrinsics.checkNotNullParameter(r17, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r17.b(r1);
            if (r0.m() == false) goto L5;
            Object r2 = r0.z(r1, 0, g.a.INSTANCE, null);
            Object r7 = r0.l(r1, 1, d.i.a.INSTANCE, null);
            Object r5 = r0.l(r1, 2, d.g.a.INSTANCE, null);
            Object r3 = r0.l(r1, 3, j.a.INSTANCE, null);
            int r10 = r0.h(r1, 4);
            Object r11 = r5;
            int r6 = 31;
        L23:
            r0.c(r1);
            return new k(r6, (g) r2, (d.i) r7, (d.g) r11, (j) r3, r10, null);
        L5:
            Object r9 = null;
            Object r12 = null;
            r11 = null;
            Object r13 = null;
            int r4 = 0;
            int r8 = 0;
            boolean r14 = true;
        L6:
            if (r14 == false) goto L22;
            int r15 = r0.S(r1);
            if (r15 != (-1)) goto L9;
            r14 = false;
            goto L6
        L9:
            if (r15 != 0) goto L10;
            r9 = r0.z(r1, 0, g.a.INSTANCE, r9);
            r8 = r8 | 1;
            goto L6
        L10:
            if (r15 != 1) goto L11;
            r12 = r0.l(r1, 1, d.i.a.INSTANCE, r12);
            r8 = r8 | 2;
            goto L6
        L11:
            if (r15 != 2) goto L12;
            r11 = r0.l(r1, 2, d.g.a.INSTANCE, r11);
            r8 = r8 | 4;
            goto L6
        L12:
            if (r15 != 3) goto L13;
            r13 = r0.l(r1, 3, j.a.INSTANCE, r13);
            r8 = r8 | 8;
            goto L6
        L13:
            if (r15 != 4) goto L16;
            r4 = r0.h(r1, 4);
            r8 = r8 | 16;
            goto L6
        L16:
            throw new UnknownFieldException(r15);
        L22:
            r6 = r8;
            r7 = r12;
            r3 = r13;
            r10 = r4;
            r2 = r9;
            goto L23
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
            return deserialize(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return descriptor;
        }

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull k r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            k.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (k) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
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
        public final kotlinx.serialization.c<k> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    @Deprecated
    public /* synthetic */ k(int r2, g r3, d.i r4, d.g r5, j r6, @SerialName int r7, u1 r8) {
        if (17 == (r2 & 17)) goto L5;
        k1.a(r2, 17, a.INSTANCE.getDescriptor());
    L5:
        this.device = r3;
        if ((r2 & 2) != 0) goto L8;
        this.user = null;
    L10:
        if ((r2 & 4) != 0) goto L12;
        this.ext = null;
    L14:
        if ((r2 & 8) != 0) goto L16;
        this.request = null;
    L17:
        this.ordinalView = r7;
        return;
    L16:
        this.request = r6;
        goto L17
    L12:
        this.ext = r5;
        goto L14
    L8:
        this.user = r4;
        goto L10
    }

    public k(@NotNull g r2, @Nullable d.i r3, @Nullable d.g r4, @Nullable j r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "device");
        this.device = r2;
        this.user = r3;
        this.ext = r4;
        this.request = r5;
        this.ordinalView = r6;
    }

    public /* synthetic */ k(g r8, d.i r9, d.g r10, j r11, int r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L5;
        d.i r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        d.g r4 = null;
    L11:
        if ((r13 & 8) == 0) goto L13;
        j r5 = null;
    L14:
        this(r8, r3, r4, r5, r12);
        return;
    L13:
        r5 = r11;
        goto L14
    L9:
        r4 = r10;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    public static /* synthetic */ k copy$default(k r3, g r4, d.i r5, d.g r6, j r7, int r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.device;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.user;
    L8:
        d.i r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.ext;
    L11:
        d.g r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r7 = r3.request;
    L14:
        j r1 = r7;
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.ordinalView;
    L17:
        g r12 = r4;
        return r3.copy(r12, r11, r0, r1, r8);
    }

    @SerialName
    public static /* synthetic */ void getOrdinalView$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull k r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r2 = false;
        r6.h0(r7, 0, g.a.INSTANCE, r5.device);
        if (r6.E(r7, 1) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 1, d.i.a.INSTANCE, r5.user);
    L12:
        if (r6.E(r7, 2) == false) goto L15;
    L13:
        boolean r3 = true;
    L18:
        if (r3 == false) goto L21;
        r6.N(r7, 2, d.g.a.INSTANCE, r5.ext);
    L21:
        if (r6.E(r7, 3) == false) goto L24;
    L22:
        r2 = true;
    L26:
        if (r2 == false) goto L28;
        r6.N(r7, 3, j.a.INSTANCE, r5.request);
    L28:
        r6.y(r7, 4, r5.ordinalView);
        return;
    L24:
        if (r5.request == null) goto L26;
    L15:
        if (r5.ext != null) goto L13;
        r3 = false;
        goto L18
    L6:
        if (r5.user != null) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final g component1() {
        return this.device;
    }

    @Nullable
    public final d.i component2() {
        return this.user;
    }

    @Nullable
    public final d.g component3() {
        return this.ext;
    }

    @Nullable
    public final j component4() {
        return this.request;
    }

    public final int component5() {
        return this.ordinalView;
    }

    @NotNull
    public final k copy(@NotNull g r8, @Nullable d.i r9, @Nullable d.g r10, @Nullable j r11, int r12) {
        Intrinsics.checkNotNullParameter(r8, "device");
        return new k(r8, r9, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k) == true) goto L8;
        return false;
    L8:
        k r6 = (k) r5;
        if (Intrinsics.c(this.device, r6.device) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.user, r6.user) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.ext, r6.ext) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.request, r6.request) == true) goto L21;
        return false;
    L21:
        if (this.ordinalView == r6.ordinalView) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final g getDevice() {
        return this.device;
    }

    @Nullable
    public final d.g getExt() {
        return this.ext;
    }

    public final int getOrdinalView() {
        return this.ordinalView;
    }

    @Nullable
    public final j getRequest() {
        return this.request;
    }

    @Nullable
    public final d.i getUser() {
        return this.user;
    }

    public int hashCode() {
        int r0 = this.device.hashCode() * 31;
        d.i r1 = this.user;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        d.g r5 = this.ext;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        j r8 = this.request;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return ((r7 + r2) * 31) + this.ordinalView;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "RtbToken(device=" + this.device + ", user=" + this.user + ", ext=" + this.ext + ", request=" + this.request + ", ordinalView=" + this.ordinalView + ')';
    }
}
