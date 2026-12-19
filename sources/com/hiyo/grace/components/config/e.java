package com.hiyo.grace.components.config;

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
import kotlinx.serialization.internal.u1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class e extends com.hiyo.grace.components.config.b {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private com.hiyo.netlibbase.config.c a;

    @Nullable
    private com.hiyo.netlibbase.config.d b;

    @Metadata
    @Deprecated
    public static final class a implements g0<e> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.components.config.NetLibConfig", r0, 2);
            r1.l("cronet_config", true);
            r1.l("okhttp_config", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public e a(@NotNull kotlinx.serialization.encoding.e r11) {
            Intrinsics.checkNotNullParameter(r11, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r12 = r11.b(r0);
            u1 r2 = null;
            if (r12.m() == false) goto L5;
            Object r1 = r12.l(r0, 0, com.hiyo.netlibbase.config.c.a.a, null);
            Object r3 = r12.l(r0, 1, com.hiyo.netlibbase.config.d.a.a, null);
            int r4 = 3;
        L17:
            r12.c(r0);
            return new e(r4, (com.hiyo.netlibbase.config.c) r1, (com.hiyo.netlibbase.config.d) r3, r2);
        L5:
            r1 = null;
            Object r5 = null;
            int r6 = 0;
            boolean r7 = true;
        L6:
            if (r7 == false) goto L16;
            int r8 = r12.S(r0);
            if (r8 != (-1)) goto L9;
            r7 = false;
            goto L6
        L9:
            if (r8 != 0) goto L10;
            r1 = r12.l(r0, 0, com.hiyo.netlibbase.config.c.a.a, r1);
            r6 = r6 | 1;
            goto L6
        L10:
            if (r8 != 1) goto L13;
            r5 = r12.l(r0, 1, com.hiyo.netlibbase.config.d.a.a, r5);
            r6 = r6 | 2;
            goto L6
        L13:
            throw new UnknownFieldException(r8);
        L16:
            r3 = r5;
            r4 = r6;
            goto L17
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
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(com.hiyo.netlibbase.config.c.a.a), kotlinx.serialization.builtins.a.t(com.hiyo.netlibbase.config.d.a.a)};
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
    }

    @Deprecated
    public /* synthetic */ e(int r3, @SerialName com.hiyo.netlibbase.config.c r4, @SerialName com.hiyo.netlibbase.config.d r5, u1 r6) {
        if ((r3 & 0) == 0) goto L5;
        k1.a(r3, 0, a.a.getDescriptor());
    L5:
        super(r3, r6);
        if ((r3 & 1) != 0) goto L8;
        this.a = null;
    L10:
        if ((r3 & 2) != 0) goto L12;
        this.b = null;
        return;
    L12:
        this.b = r5;
        return;
    L8:
        this.a = r4;
        goto L10
    }

    @JvmStatic
    public static final void d(@NotNull e r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        com.hiyo.grace.components.config.b.a(r4, r5, r6);
        boolean r0 = false;
        if (r5.E(r6, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r5.N(r6, 0, com.hiyo.netlibbase.config.c.a.a, r4.a);
    L12:
        if (r5.E(r6, 1) == false) goto L15;
    L13:
        r0 = true;
    L17:
        if (r0 == false) goto L20;
        r5.N(r6, 1, com.hiyo.netlibbase.config.d.a.a, r4.b);
        return;
    L20:
        return;
    L15:
        if (r4.b == null) goto L17;
    L6:
        if (r4.a != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final com.hiyo.netlibbase.config.c b() {
        return this.a;
    }

    @Nullable
    public final com.hiyo.netlibbase.config.d c() {
        return this.b;
    }
}
