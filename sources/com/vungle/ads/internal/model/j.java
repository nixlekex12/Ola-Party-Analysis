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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class j {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private final String sdkUserAgent;

    @Metadata
    @Deprecated
    public static final class a implements g0<j> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.RtbRequest", r0, 1);
            r1.l("sdk_user_agent", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(z1.a)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public j deserialize(@NotNull kotlinx.serialization.encoding.e r9) {
            Intrinsics.checkNotNullParameter(r9, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r10 = r9.b(r0);
            u1 r2 = null;
            int r3 = 1;
            if (r10.m() == false) goto L5;
            Object r1 = r10.l(r0, 0, z1.a, null);
        L15:
            r10.c(r0);
            return new j(r3, (String) r1, r2);
        L5:
            r1 = null;
            int r5 = 0;
        L6:
            if (r3 == 0) goto L14;
            int r6 = r10.S(r0);
            if (r6 != (-1)) goto L9;
            r3 = 0;
            goto L6
        L9:
            if (r6 != 0) goto L12;
            r1 = r10.l(r0, 0, z1.a, r1);
            r5 = r5 | 1;
            goto L6
        L12:
            throw new UnknownFieldException(r6);
        L14:
            r3 = r5;
            goto L15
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull j r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            j.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (j) r2);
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
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Deprecated
    public /* synthetic */ j(int r2, @SerialName String r3, u1 r4) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.sdkUserAgent = null;
        return;
    L8:
        this.sdkUserAgent = r3;
    }

    public j(@Nullable String r1) {
        this.sdkUserAgent = r1;
    }

    public /* synthetic */ j(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        this(r1);
    }

    public static /* synthetic */ j copy$default(j r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.sdkUserAgent;
    L6:
        return r0.copy(r1);
    }

    @SerialName
    public static /* synthetic */ void getSdkUserAgent$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull j r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
        Intrinsics.checkNotNullParameter(r3, "self");
        Intrinsics.checkNotNullParameter(r4, "output");
        Intrinsics.checkNotNullParameter(r5, "serialDesc");
        boolean r2 = true;
        if (r4.E(r5, 0) == false) goto L6;
    L9:
        if (r2 == false) goto L12;
        r4.N(r5, 0, z1.a, r3.sdkUserAgent);
        return;
    L12:
        return;
    L6:
        if (r3.sdkUserAgent != null) goto L9;
        r2 = false;
        goto L9
    }

    @Nullable
    public final String component1() {
        return this.sdkUserAgent;
    }

    @NotNull
    public final j copy(@Nullable String r2) {
        return new j(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof j) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.sdkUserAgent, ((j) r4).sdkUserAgent) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Nullable
    public final String getSdkUserAgent() {
        return this.sdkUserAgent;
    }

    public int hashCode() {
        String r0 = this.sdkUserAgent;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "RtbRequest(sdkUserAgent=" + this.sdkUserAgent + ')';
    }
}
