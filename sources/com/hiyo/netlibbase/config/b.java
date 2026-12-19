package com.hiyo.netlibbase.config;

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

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public final class b {

    @NotNull
    public static final C0507b Companion = null;
    private int a;
    private int b;

    @Metadata
    @Deprecated
    public static final class a implements g0<b> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.netlibbase.config.ConnectionPoolConfig", r0, 2);
            r1.l("max_idle_connections", true);
            r1.l("keep_alive_duration", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public b a(@NotNull kotlinx.serialization.encoding.e r10) {
            Intrinsics.checkNotNullParameter(r10, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r11 = r10.b(r0);
            if (r11.m() == false) goto L5;
            int r1 = r11.h(r0, 0);
            int r2 = r11.h(r0, 1);
            int r3 = 3;
        L17:
            r11.c(r0);
            return new b(r3, r1, r2, null);
        L5:
            r1 = 0;
            int r4 = 0;
            int r5 = 0;
            boolean r6 = true;
        L6:
            if (r6 == false) goto L16;
            int r7 = r11.S(r0);
            if (r7 != (-1)) goto L9;
            r6 = false;
            goto L6
        L9:
            if (r7 != 0) goto L10;
            r1 = r11.h(r0, 0);
            r5 = r5 | 1;
            goto L6
        L10:
            if (r7 != 1) goto L13;
            r4 = r11.h(r0, 1);
            r5 = r5 | 2;
            goto L6
        L13:
            throw new UnknownFieldException(r7);
        L16:
            r2 = r4;
            r3 = r5;
            goto L17
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            b.c(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            p0 r1 = p0.a;
            return new kotlinx.serialization.c[]{r1, r1};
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
            b(r1, (b) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    /* JADX INFO: renamed from: com.hiyo.netlibbase.config.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0507b {
        private C0507b() {
        }

        public /* synthetic */ C0507b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<b> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new C0507b(null);
    }

    public b() {
        this.a = 5;
        this.b = 5;
    }

    @Deprecated
    public /* synthetic */ b(int r2, @SerialName int r3, @SerialName int r4, u1 r5) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = 5;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.b = 5;
        return;
    L12:
        this.b = r4;
        return;
    L8:
        this.a = r3;
        goto L10
    }

    @JvmStatic
    public static final void c(@NotNull b r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r0 = false;
        if (r5.E(r6, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r5.y(r6, 0, r4.a);
    L12:
        if (r5.E(r6, 1) == false) goto L15;
    L13:
        r0 = true;
    L17:
        if (r0 == false) goto L20;
        r5.y(r6, 1, r4.b);
        return;
    L20:
        return;
    L15:
        if (r4.b == 5) goto L17;
    L6:
        if (r4.a != 5) goto L4;
        r1 = false;
        goto L9
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L16:
        return false;
    L8:
        if (Intrinsics.c(b.class, r5.getClass()) == false) goto L16;
        b r6 = (b) r5;
        if (this.a == r6.a) goto L14;
    L12:
        return false;
    L14:
        if (this.b != r6.b) goto L12;
        return true;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }
}
