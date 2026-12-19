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
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public final class f {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private String a;
    private int b;
    private int c;

    @Metadata
    @Deprecated
    public static final class a implements g0<f> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.netlibbase.config.QuicHintItem", r0, 3);
            r1.l("host", true);
            r1.l("port", true);
            r1.l("alternatePort", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public f a(@NotNull kotlinx.serialization.encoding.e r17) {
            Intrinsics.checkNotNullParameter(r17, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r17.b(r1);
            if (r0.m() == false) goto L5;
            String r2 = r0.k(r1, 0);
            int r4 = r0.h(r1, 1);
            String r12 = r2;
            int r14 = r0.h(r1, 2);
            int r13 = r4;
            int r11 = 7;
        L19:
            r0.c(r1);
            return new f(r11, r12, r13, r14, null);
        L5:
            String r3 = null;
            int r6 = 0;
            int r7 = 0;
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
            r3 = r0.k(r1, 0);
            r8 = r8 | 1;
            goto L6
        L10:
            if (r10 != 1) goto L11;
            r7 = r0.h(r1, 1);
            r8 = r8 | 2;
            goto L6
        L11:
            if (r10 != 2) goto L14;
            r6 = r0.h(r1, 2);
            r8 = r8 | 4;
            goto L6
        L14:
            throw new UnknownFieldException(r10);
        L18:
            r12 = r3;
            r14 = r6;
            r13 = r7;
            r11 = r8;
            goto L19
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
            p0 r1 = p0.a;
            return new kotlinx.serialization.c[]{z1.a, r1, r1};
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
        public final kotlinx.serialization.c<f> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public f() {
        this(null, 0, 0, 7, null);
    }

    @Deprecated
    public /* synthetic */ f(int r2, @SerialName String r3, @SerialName int r4, @SerialName int r5, u1 r6) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        r3 = "";
    L8:
        this.a = r3;
        if ((r2 & 2) != 0) goto L11;
        this.b = 443;
    L13:
        if ((r2 & 4) != 0) goto L15;
        this.c = 443;
        return;
    L15:
        this.c = r5;
        return;
    L11:
        this.b = r4;
        goto L13
    }

    public f(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "host");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ f(String r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = 443;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = 443;
    L11:
        this(r2, r3, r4);
    }

    @JvmStatic
    public static final void d(@NotNull f r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.C(r7, 0, r5.a);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.y(r7, 1, r5.b);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        r0 = true;
    L26:
        if (r0 == false) goto L29;
        r6.y(r7, 2, r5.c);
        return;
    L29:
        return;
    L24:
        if (r5.c == 443) goto L26;
    L15:
        if (r5.b != 443) goto L13;
        r2 = false;
        goto L18
    L6:
        if (Intrinsics.c(r5.a, "") == false) goto L4;
        r1 = false;
        goto L9
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "QuicHintItem(host=" + this.a + ", port=" + this.b + ", alternatePort=" + this.c + ')';
    }
}
