package com.hiyo.netlibbase.config;

import java.util.List;
import kotlin.Deprecated;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public abstract class BaseNetConfig {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final j<kotlinx.serialization.c<Object>> l = null;

    @NotNull
    private g a;

    @NotNull
    private g b;

    @NotNull
    private g c;

    @NotNull
    private g d;

    @NotNull
    private g e;

    @NotNull
    private g f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    @Nullable
    private List<String> k;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final /* synthetic */ j a() {
            return BaseNetConfig.a();
        }

        @NotNull
        public final kotlinx.serialization.c<BaseNetConfig> serializer() {
            return (kotlinx.serialization.c) a().getValue();
        }
    }

    static {
        Companion = new a(null);
        l = k.a(LazyThreadSafetyMode.PUBLICATION, BaseNetConfig$Companion$$cachedSerializer$delegate$1.INSTANCE);
    }

    public BaseNetConfig() {
        this.a = new g(0, 0, 0, 7, null);
        this.b = new g(9000, 9000, 9000);
        this.c = new g(10000, 10000, 10000);
        this.d = new g(12000, 12000, 12000);
        this.e = new g(14000, 14000, 14000);
        this.f = new g(16000, 16000, 16000);
        this.g = true;
        this.h = true;
        this.i = true;
    }

    @Deprecated
    public /* synthetic */ BaseNetConfig(int r13, @SerialName g r14, @SerialName g r15, @SerialName g r16, @SerialName g r17, @SerialName g r18, @SerialName g r19, @SerialName boolean r20, @SerialName boolean r21, @SerialName boolean r22, @SerialName boolean r23, @SerialName List r24, u1 r25) {
        if ((r13 & 1) != 0) goto L5;
        g r2 = new g(0, 0, 0, 7, null);
    L6:
        this.a = r2;
        if ((r13 & 2) != 0) goto L9;
        g r3 = new g(9000, 9000, 9000);
    L10:
        this.b = r3;
        if ((r13 & 4) != 0) goto L13;
        g r4 = new g(10000, 10000, 10000);
    L14:
        this.c = r4;
        if ((r13 & 8) != 0) goto L17;
        g r5 = new g(12000, 12000, 12000);
    L18:
        this.d = r5;
        if ((r13 & 16) != 0) goto L21;
        g r6 = new g(14000, 14000, 14000);
    L22:
        this.e = r6;
        if ((r13 & 32) != 0) goto L25;
        g r7 = new g(16000, 16000, 16000);
    L26:
        this.f = r7;
        if ((r13 & 64) != 0) goto L29;
        this.g = true;
    L31:
        if ((r13 & TJ.FLAG_FORCESSE3) != 0) goto L33;
        this.h = true;
    L35:
        if ((r13 & 256) != 0) goto L37;
        this.i = true;
    L39:
        if ((r13 & 512) != 0) goto L41;
        boolean r8 = false;
    L42:
        this.j = r8;
        if ((r13 & Segment.SHARE_MINIMUM) != 0) goto L45;
        List r1 = null;
    L46:
        this.k = r1;
        return;
    L45:
        r1 = r24;
        goto L46
    L41:
        r8 = r23;
        goto L42
    L37:
        this.i = r22;
        goto L39
    L33:
        this.h = r21;
        goto L35
    L29:
        this.g = r20;
        goto L31
    L25:
        r7 = r19;
        goto L26
    L21:
        r6 = r18;
        goto L22
    L17:
        r5 = r17;
        goto L18
    L13:
        r4 = r16;
        goto L14
    L9:
        r3 = r15;
        goto L10
    L5:
        r2 = r14;
        goto L6
    }

    public static final /* synthetic */ j a() {
        return l;
    }

    @JvmStatic
    public static final void m(@NotNull BaseNetConfig r13, @NotNull kotlinx.serialization.encoding.d r14, @NotNull kotlinx.serialization.descriptors.f r15) {
        Intrinsics.checkNotNullParameter(r13, "self");
        Intrinsics.checkNotNullParameter(r14, "output");
        Intrinsics.checkNotNullParameter(r15, "serialDesc");
        boolean r0 = false;
        if (r14.E(r15, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r14.h0(r15, 0, g.a.a, r13.a);
    L12:
        if (r14.E(r15, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r14.h0(r15, 1, g.a.a, r13.b);
    L21:
        if (r14.E(r15, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r14.h0(r15, 2, g.a.a, r13.c);
    L30:
        if (r14.E(r15, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r14.h0(r15, 3, g.a.a, r13.d);
    L39:
        if (r14.E(r15, 4) == false) goto L42;
    L40:
        boolean r5 = true;
    L45:
        if (r5 == false) goto L48;
        r14.h0(r15, 4, g.a.a, r13.e);
    L48:
        if (r14.E(r15, 5) == false) goto L51;
    L49:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L57;
        r14.h0(r15, 5, g.a.a, r13.f);
    L57:
        if (r14.E(r15, 6) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r14.B(r15, 6, r13.g);
    L66:
        if (r14.E(r15, 7) == false) goto L69;
    L67:
        boolean r8 = true;
    L72:
        if (r8 == false) goto L75;
        r14.B(r15, 7, r13.h);
    L75:
        if (r14.E(r15, 8) == false) goto L78;
    L76:
        boolean r9 = true;
    L81:
        if (r9 == false) goto L84;
        r14.B(r15, 8, r13.i);
    L84:
        if (r14.E(r15, 9) == false) goto L87;
    L85:
        boolean r10 = true;
    L90:
        if (r10 == false) goto L93;
        r14.B(r15, 9, r13.j);
    L93:
        if (r14.E(r15, 10) == false) goto L96;
    L94:
        r0 = true;
    L98:
        if (r0 == false) goto L101;
        r14.N(r15, 10, new kotlinx.serialization.internal.f(z1.a), r13.k);
        return;
    L101:
        return;
    L96:
        if (r13.k == null) goto L98;
    L87:
        if (r13.j == true) goto L85;
        r10 = false;
        goto L90
    L78:
        if (r13.i != true) goto L76;
        r9 = false;
        goto L81
    L69:
        if (r13.h != true) goto L67;
        r8 = false;
        goto L72
    L60:
        if (r13.g != true) goto L58;
        r7 = false;
        goto L63
    L51:
        if (Intrinsics.c(r13.f, new g(16000, 16000, 16000)) == false) goto L49;
        r6 = false;
        goto L54
    L42:
        if (Intrinsics.c(r13.e, new g(14000, 14000, 14000)) == false) goto L40;
        r5 = false;
        goto L45
    L33:
        if (Intrinsics.c(r13.d, new g(12000, 12000, 12000)) == false) goto L31;
        r4 = false;
        goto L36
    L24:
        if (Intrinsics.c(r13.c, new g(10000, 10000, 10000)) == false) goto L22;
        r3 = false;
        goto L27
    L15:
        if (Intrinsics.c(r13.b, new g(9000, 9000, 9000)) == false) goto L13;
        r2 = false;
        goto L18
    L6:
        if (Intrinsics.c(r13.a, new g(0, 0, 0, 7, null)) == false) goto L4;
        r1 = false;
        goto L9
    }

    public final boolean b() {
        return this.g;
    }

    public final boolean c() {
        return this.h;
    }

    public final boolean d() {
        return this.i;
    }

    @NotNull
    public final g e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BaseNetConfig) == true) goto L8;
        return false;
    L8:
        BaseNetConfig r6 = (BaseNetConfig) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (this.h == r6.h) goto L30;
        return false;
    L30:
        if (this.i == r6.i) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final g f() {
        return this.f;
    }

    @NotNull
    public final g g() {
        return this.e;
    }

    @NotNull
    public final g h() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.h)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.i);
    }

    @NotNull
    public final g i() {
        return this.c;
    }

    @NotNull
    public final g j() {
        return this.b;
    }

    public final boolean k() {
        return this.j;
    }

    @Nullable
    public final List<String> l() {
        return this.k;
    }
}
