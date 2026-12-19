package com.hiyo.grace.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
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
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class j {

    @NotNull
    public static final b Companion = null;
    private final long a;

    @Nullable
    private final List<String> b;

    @Metadata
    @Deprecated
    public static final class a implements g0<j> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.common.RedirectHostBean", r0, 2);
            r1.l(RemoteMessageConst.TTL, false);
            r1.l("ips", false);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public j a(@NotNull kotlinx.serialization.encoding.e r15) {
            Intrinsics.checkNotNullParameter(r15, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r16 = r15.b(r0);
            if (r16.m() == false) goto L5;
            long r1 = r16.g(r0, 0);
            Object r3 = r16.l(r0, 1, new kotlinx.serialization.internal.f(z1.a), null);
            long r10 = r1;
            int r9 = 3;
        L17:
            r16.c(r0);
            return new j(r9, r10, (List) r3, null);
        L5:
            long r5 = 0;
            Object r2 = null;
            int r4 = 0;
            boolean r7 = true;
        L6:
            if (r7 == false) goto L16;
            int r8 = r16.S(r0);
            if (r8 != (-1)) goto L9;
            r7 = false;
            goto L6
        L9:
            if (r8 != 0) goto L10;
            r5 = r16.g(r0, 0);
            r4 = r4 | 1;
            goto L6
        L10:
            if (r8 != 1) goto L13;
            r2 = r16.l(r0, 1, new kotlinx.serialization.internal.f(z1.a), r2);
            r4 = r4 | 2;
            goto L6
        L13:
            throw new UnknownFieldException(r8);
        L16:
            r3 = r2;
            r9 = r4;
            r10 = r5;
            goto L17
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull j r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            j.c(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{z0.a, kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(z1.a))};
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
            b(r1, (j) r2);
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
        public final kotlinx.serialization.c<j> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    @Deprecated
    public /* synthetic */ j(int r2, @SerialName long r3, @SerialName List r5, u1 r6) {
        if (3 == (r2 & 3)) goto L5;
        k1.a(r2, 3, a.a.getDescriptor());
    L5:
        this.a = r3;
        this.b = r5;
    }

    @JvmStatic
    public static final void c(@NotNull j r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
        Intrinsics.checkNotNullParameter(r3, "self");
        Intrinsics.checkNotNullParameter(r4, "output");
        Intrinsics.checkNotNullParameter(r5, "serialDesc");
        r4.I(r5, 0, r3.a);
        r4.N(r5, 1, new kotlinx.serialization.internal.f(z1.a), r3.b);
    }

    @Nullable
    public final List<String> a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof j) == true) goto L8;
        return false;
    L8:
        j r9 = (j) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
        List<String> r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "RedirectHostBean(ttl=" + this.a + ", ips=" + this.b + ')';
    }
}
