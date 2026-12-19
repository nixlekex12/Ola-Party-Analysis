package com.vungle.ads.internal.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class h {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private final String params;

    @Nullable
    private final String vendorKey;

    @Nullable
    private final String vendorURL;

    @Metadata
    @Deprecated
    public static final class a implements g0<h> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.OmSdkData", r0, 3);
            r1.l("params", true);
            r1.l("vendorKey", true);
            r1.l("vendorURL", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public h deserialize(@NotNull kotlinx.serialization.encoding.e r12) {
            Intrinsics.checkNotNullParameter(r12, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r13 = r12.b(r0);
            if (r13.m() == false) goto L5;
            z1 r1 = z1.a;
            Object r4 = r13.l(r0, 0, r1, null);
            Object r5 = r13.l(r0, 1, r1, null);
            Object r2 = r13.l(r0, 2, r1, null);
            int r3 = 7;
        L19:
            r13.c(r0);
            return new h(r3, (String) r4, (String) r5, (String) r2, null);
        L5:
            Object r6 = null;
            Object r7 = null;
            Object r8 = null;
            int r9 = 0;
            boolean r10 = true;
        L6:
            if (r10 == false) goto L18;
            int r11 = r13.S(r0);
            if (r11 != (-1)) goto L9;
            r10 = false;
            goto L6
        L9:
            if (r11 != 0) goto L10;
            r6 = r13.l(r0, 0, z1.a, r6);
            r9 = r9 | 1;
            goto L6
        L10:
            if (r11 != 1) goto L11;
            r7 = r13.l(r0, 1, z1.a, r7);
            r9 = r9 | 2;
            goto L6
        L11:
            if (r11 != 2) goto L14;
            r8 = r13.l(r0, 2, z1.a, r8);
            r9 = r9 | 4;
            goto L6
        L14:
            throw new UnknownFieldException(r11);
        L18:
            r4 = r6;
            r3 = r9;
            r5 = r7;
            r2 = r8;
            goto L19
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull h r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            h.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (h) r2);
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
        public final kotlinx.serialization.c<h> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    public h() {
        this(null, null, null, 7, null);
    }

    @Deprecated
    public /* synthetic */ h(int r2, String r3, String r4, String r5, u1 r6) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.params = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.vendorKey = null;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.vendorURL = null;
        return;
    L16:
        this.vendorURL = r5;
        return;
    L12:
        this.vendorKey = r4;
        goto L14
    L8:
        this.params = r3;
        goto L10
    }

    public h(@Nullable String r1, @Nullable String r2, @Nullable String r3) {
        this.params = r1;
        this.vendorKey = r2;
        this.vendorURL = r3;
    }

    public /* synthetic */ h(String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = null;
    L11:
        this(r2, r3, r4);
    }

    public static /* synthetic */ h copy$default(h r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.params;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.vendorKey;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.vendorURL;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @JvmStatic
    public static final void write$Self(@NotNull h r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r0 = false;
        if (r5.E(r6, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r5.N(r6, 0, z1.a, r4.params);
    L12:
        if (r5.E(r6, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r5.N(r6, 1, z1.a, r4.vendorKey);
    L21:
        if (r5.E(r6, 2) == false) goto L24;
    L22:
        r0 = true;
    L26:
        if (r0 == false) goto L29;
        r5.N(r6, 2, z1.a, r4.vendorURL);
        return;
    L29:
        return;
    L24:
        if (r4.vendorURL == null) goto L26;
    L15:
        if (r4.vendorKey != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r4.params != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final String component1() {
        return this.params;
    }

    @Nullable
    public final String component2() {
        return this.vendorKey;
    }

    @Nullable
    public final String component3() {
        return this.vendorURL;
    }

    @NotNull
    public final h copy(@Nullable String r2, @Nullable String r3, @Nullable String r4) {
        return new h(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof h) == true) goto L8;
        return false;
    L8:
        h r6 = (h) r5;
        if (Intrinsics.c(this.params, r6.params) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.vendorKey, r6.vendorKey) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.vendorURL, r6.vendorURL) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Nullable
    public final String getParams() {
        return this.params;
    }

    @Nullable
    public final String getVendorKey() {
        return this.vendorKey;
    }

    @Nullable
    public final String getVendorURL() {
        return this.vendorURL;
    }

    public int hashCode() {
        String r0 = this.params;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.vendorKey;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.vendorURL;
        if (r7 == null) goto L15;
        r1 = r7.hashCode();
    L15:
        return r6 + r1;
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "OmSdkData(params=" + this.params + ", vendorKey=" + this.vendorKey + ", vendorURL=" + this.vendorURL + ')';
    }
}
