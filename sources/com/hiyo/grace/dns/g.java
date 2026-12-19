package com.hiyo.grace.dns;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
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
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class g {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final List<String> a;
    private final boolean b;

    @Metadata
    @Deprecated
    public static final class a implements g0<g> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.dns.DnsHardcodeOption", r0, 2);
            r1.l("ips", true);
            r1.l("local_ban", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public g a(@NotNull kotlinx.serialization.encoding.e r11) {
            Intrinsics.checkNotNullParameter(r11, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r12 = r11.b(r0);
            u1 r2 = null;
            if (r12.m() == false) goto L5;
            Object r1 = r12.z(r0, 0, new kotlinx.serialization.internal.f(z1.a), null);
            boolean r3 = r12.d0(r0, 1);
            int r4 = 3;
        L17:
            r12.c(r0);
            return new g(r4, (List) r1, r3, r2);
        L5:
            r1 = null;
            boolean r5 = false;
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
            r1 = r12.z(r0, 0, new kotlinx.serialization.internal.f(z1.a), r1);
            r6 = r6 | 1;
            goto L6
        L10:
            if (r8 != 1) goto L13;
            r5 = r12.d0(r0, 1);
            r6 = r6 | 2;
            goto L6
        L13:
            throw new UnknownFieldException(r8);
        L16:
            r3 = r5;
            r4 = r6;
            goto L17
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull g r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            g.c(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{new kotlinx.serialization.internal.f(z1.a), kotlinx.serialization.internal.i.a};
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
            b(r1, (g) r2);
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
        public final kotlinx.serialization.c<g> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @Deprecated
    public /* synthetic */ g(int r2, @SerialName List r3, @SerialName boolean r4, u1 r5) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        r3 = r.m();
    L8:
        this.a = r3;
        if ((r2 & 2) != 0) goto L11;
        this.b = false;
        return;
    L11:
        this.b = r4;
    }

    public g(@NotNull List<String> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "ipList");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ g(List r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r.m();
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = false;
    L8:
        this(r1, r2);
    }

    @JvmStatic
    public static final void c(@NotNull g r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r0 = false;
        if (r5.E(r6, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r5.h0(r6, 0, new kotlinx.serialization.internal.f(z1.a), r4.a);
    L12:
        if (r5.E(r6, 1) == false) goto L15;
    L13:
        r0 = true;
    L17:
        if (r0 == false) goto L20;
        r5.B(r6, 1, r4.b);
        return;
    L20:
        return;
    L15:
        if (r4.b == false) goto L17;
    L6:
        if (Intrinsics.c(r4.a, r.m()) == false) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }
}
