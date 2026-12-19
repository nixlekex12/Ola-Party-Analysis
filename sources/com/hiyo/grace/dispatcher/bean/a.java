package com.hiyo.grace.dispatcher.bean;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.c;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.encoding.e;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class a {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private String a;

    @NotNull
    private String b;
    private int c;
    private boolean d;

    /* JADX INFO: renamed from: com.hiyo.grace.dispatcher.bean.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0493a implements g0<a> {

        @NotNull
        public static final C0493a a = null;
        public static final /* synthetic */ f b = null;

        static {
            C0493a r0 = new C0493a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.dispatcher.bean.NetHostConfigItem", r0, 4);
            r1.l("name", true);
            r1.l("host", true);
            r1.l("percent", true);
            r1.l("failover", true);
            b = r1;
        }

        private C0493a() {
        }

        @NotNull
        public a a(@NotNull e r14) {
            Intrinsics.checkNotNullParameter(r14, "decoder");
            f r0 = getDescriptor();
            c r15 = r14.b(r0);
            Object r2 = null;
            if (r15.m() == false) goto L5;
            Object r1 = r15.l(r0, 0, z1.a, null);
            String r3 = r15.k(r0, 1);
            int r4 = r15.h(r0, 2);
            String r5 = r3;
            boolean r7 = r15.d0(r0, 3);
            int r6 = r4;
            int r8 = 15;
        L21:
            r15.c(r0);
            return new a(r8, (String) r1, r5, r6, r7, null);
        L5:
            String r9 = null;
            r7 = false;
            int r10 = 0;
            int r11 = 0;
            boolean r12 = true;
        L6:
            if (r12 == false) goto L20;
            int r13 = r15.S(r0);
            if (r13 != (-1)) goto L9;
            r12 = false;
            goto L6
        L9:
            if (r13 != 0) goto L10;
            r2 = r15.l(r0, 0, z1.a, r2);
            r11 = r11 | 1;
            goto L6
        L10:
            if (r13 != 1) goto L11;
            r9 = r15.k(r0, 1);
            r11 = r11 | 2;
            goto L6
        L11:
            if (r13 != 2) goto L12;
            r10 = r15.h(r0, 2);
            r11 = r11 | 4;
            goto L6
        L12:
            if (r13 != 3) goto L15;
            r7 = r15.d0(r0, 3);
            r11 = r11 | 8;
            goto L6
        L15:
            throw new UnknownFieldException(r13);
        L20:
            r5 = r9;
            r1 = r2;
            r6 = r10;
            r8 = r11;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
            d r4 = r2.b(r0);
            a.i(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), r1, p0.a, i.a};
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(e r1) {
            return a(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public f getDescriptor() {
            return b;
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            b(r1, (a) r2);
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
        public final kotlinx.serialization.c<a> serializer() {
            return C0493a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public a() {
        this.b = "";
    }

    @Deprecated
    public /* synthetic */ a(int r2, @SerialName String r3, @SerialName String r4, @SerialName int r5, @SerialName boolean r6, u1 r7) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, C0493a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        r3 = null;
    L8:
        this.a = r3;
        if ((r2 & 2) != 0) goto L11;
        this.b = "";
    L13:
        if ((r2 & 4) != 0) goto L15;
        this.c = 0;
    L17:
        if ((r2 & 8) != 0) goto L19;
        this.d = false;
        return;
    L19:
        this.d = r6;
        return;
    L15:
        this.c = r5;
        goto L17
    L11:
        this.b = r4;
        goto L13
    }

    @JvmStatic
    public static final void i(@NotNull a r4, @NotNull d r5, @NotNull f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r0 = false;
        if (r5.E(r6, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r5.N(r6, 0, z1.a, r4.a);
    L12:
        if (r5.E(r6, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r5.C(r6, 1, r4.b);
    L21:
        if (r5.E(r6, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r5.y(r6, 2, r4.c);
    L30:
        if (r5.E(r6, 3) == false) goto L33;
    L31:
        r0 = true;
    L35:
        if (r0 == false) goto L38;
        r5.B(r6, 3, r4.d);
        return;
    L38:
        return;
    L33:
        if (r4.d == false) goto L35;
    L24:
        if (r4.c != 0) goto L22;
        r3 = false;
        goto L27
    L15:
        if (Intrinsics.c(r4.b, "") == false) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r4.a != null) goto L4;
        r1 = false;
        goto L9
    }

    public final boolean a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @Nullable
    public final String c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    public final void e(boolean r1) {
        this.d = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void g(@Nullable String r1) {
        this.a = r1;
    }

    public final void h(int r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "NetCdnItem{name='" + this.a + "', host='" + this.b + "', percent=" + this.c + ", failover=" + this.d + '}';
    }
}
