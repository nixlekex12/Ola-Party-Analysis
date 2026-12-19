package com.hiyo.netlibbase.config;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public final class e {

    @NotNull
    public static final b Companion = null;
    private boolean a;

    @Nullable
    private String b;

    @Nullable
    private List<f> c;

    @Metadata
    @Deprecated
    public static final class a implements g0<e> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.netlibbase.config.QuicConfig", r0, 3);
            r1.l("enable", true);
            r1.l("quic_options_map", true);
            r1.l("quic_hint", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public e a(@NotNull kotlinx.serialization.encoding.e r17) {
            Intrinsics.checkNotNullParameter(r17, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r17.b(r1);
            Object r3 = null;
            if (r0.m() == false) goto L5;
            boolean r2 = r0.d0(r1, 0);
            Object r5 = r0.l(r1, 1, z1.a, null);
            Object r4 = r0.l(r1, 2, new kotlinx.serialization.internal.f(f.a.a), null);
            boolean r12 = r2;
            int r11 = 7;
        L19:
            r0.c(r1);
            return new e(r11, r12, (String) r5, (List) r4, null);
        L5:
            Object r7 = null;
            boolean r6 = false;
            int r8 = 0;
            boolean r9 = true;
        L6:
            if (r9 == false) goto L18;
            int r10 = r0.S(r1);
            if (r10 != (-1)) goto L9;
            r9 = false;
            goto L6
        L9:
            if (r10 != 0) goto L10;
            r6 = r0.d0(r1, 0);
            r8 = r8 | 1;
            goto L6
        L10:
            if (r10 != 1) goto L11;
            r3 = r0.l(r1, 1, z1.a, r3);
            r8 = r8 | 2;
            goto L6
        L11:
            if (r10 != 2) goto L14;
            r7 = r0.l(r1, 2, new kotlinx.serialization.internal.f(f.a.a), r7);
            r8 = r8 | 4;
            goto L6
        L14:
            throw new UnknownFieldException(r10);
        L18:
            r12 = r6;
            r5 = r3;
            r4 = r7;
            r11 = r8;
            goto L19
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
            return new kotlinx.serialization.c[]{i.a, kotlinx.serialization.builtins.a.t(z1.a), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(f.a.a))};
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
        public final kotlinx.serialization.c<e> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public e() {
        this.a = true;
    }

    @Deprecated
    public /* synthetic */ e(int r2, @SerialName boolean r3, @SerialName String r4, @SerialName List r5, u1 r6) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        r3 = true;
    L8:
        this.a = r3;
        if ((r2 & 2) != 0) goto L11;
        this.b = null;
    L13:
        if ((r2 & 4) != 0) goto L15;
        this.c = null;
        return;
    L15:
        this.c = r5;
        return;
    L11:
        this.b = r4;
        goto L13
    }

    @JvmStatic
    public static final void d(@NotNull e r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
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
        r5.N(r6, 1, z1.a, r4.b);
    L21:
        if (r5.E(r6, 2) == false) goto L24;
    L22:
        r0 = true;
    L26:
        if (r0 == false) goto L29;
        r5.N(r6, 2, new kotlinx.serialization.internal.f(f.a.a), r4.c);
        return;
    L29:
        return;
    L24:
        if (r4.c == null) goto L26;
    L15:
        if (r4.b != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r4.a != true) goto L4;
        r1 = false;
        goto L9
    }

    public final boolean a() {
        return this.a;
    }

    @Nullable
    public final List<f> b() {
        return this.c;
    }

    @Nullable
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L20:
        return false;
    L8:
        if (Intrinsics.c(z.b(e.class), z.b(r5.getClass())) == false) goto L20;
        e r6 = (e) r5;
        if (this.a == r6.a) goto L14;
        return false;
    L14:
        if (Intrinsics.c(this.b, r6.b) == true) goto L17;
        return false;
    L17:
        if (Intrinsics.c(this.c, r6.c) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adid.a.a(this.a) * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        List<f> r5 = this.c;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return r4 + r2;
    L5:
        r3 = 0;
        goto L6
    }
}
