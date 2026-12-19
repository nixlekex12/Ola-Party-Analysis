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
public final class c {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final String appId;

    @NotNull
    private final String bundle;

    @NotNull
    private final String ver;

    @Metadata
    @Deprecated
    public static final class a implements g0<c> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AppNode", r0, 3);
            r1.l("bundle", false);
            r1.l("ver", false);
            r1.l("id", false);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public c deserialize(@NotNull kotlinx.serialization.encoding.e r17) {
            Intrinsics.checkNotNullParameter(r17, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r17.b(r1);
            if (r0.m() == false) goto L5;
            String r2 = r0.k(r1, 0);
            String r4 = r0.k(r1, 1);
            String r12 = r2;
            String r14 = r0.k(r1, 2);
            String r13 = r4;
            int r11 = 7;
        L19:
            r0.c(r1);
            return new c(r11, r12, r13, r14, null);
        L5:
            String r3 = null;
            String r6 = null;
            String r7 = null;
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
            r7 = r0.k(r1, 1);
            r8 = r8 | 2;
            goto L6
        L11:
            if (r10 != 2) goto L14;
            r6 = r0.k(r1, 2);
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

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
            return deserialize(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return descriptor;
        }

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            c.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (c) r2);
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
        public final kotlinx.serialization.c<c> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    @Deprecated
    public /* synthetic */ c(int r2, String r3, String r4, @SerialName String r5, u1 r6) {
        if (7 == (r2 & 7)) goto L5;
        k1.a(r2, 7, a.INSTANCE.getDescriptor());
    L5:
        this.bundle = r3;
        this.ver = r4;
        this.appId = r5;
    }

    public c(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "bundle");
        Intrinsics.checkNotNullParameter(r3, "ver");
        Intrinsics.checkNotNullParameter(r4, "appId");
        this.bundle = r2;
        this.ver = r3;
        this.appId = r4;
    }

    public static /* synthetic */ c copy$default(c r0, String r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.bundle;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.ver;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.appId;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @SerialName
    public static /* synthetic */ void getAppId$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull c r2, @NotNull kotlinx.serialization.encoding.d r3, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r2, "self");
        Intrinsics.checkNotNullParameter(r3, "output");
        Intrinsics.checkNotNullParameter(r4, "serialDesc");
        r3.C(r4, 0, r2.bundle);
        r3.C(r4, 1, r2.ver);
        r3.C(r4, 2, r2.appId);
    }

    @NotNull
    public final String component1() {
        return this.bundle;
    }

    @NotNull
    public final String component2() {
        return this.ver;
    }

    @NotNull
    public final String component3() {
        return this.appId;
    }

    @NotNull
    public final c copy(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "bundle");
        Intrinsics.checkNotNullParameter(r3, "ver");
        Intrinsics.checkNotNullParameter(r4, "appId");
        return new c(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.bundle, r6.bundle) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.ver, r6.ver) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.appId, r6.appId) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getAppId() {
        return this.appId;
    }

    @NotNull
    public final String getBundle() {
        return this.bundle;
    }

    @NotNull
    public final String getVer() {
        return this.ver;
    }

    public int hashCode() {
        return (((this.bundle.hashCode() * 31) + this.ver.hashCode()) * 31) + this.appId.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppNode(bundle=" + this.bundle + ", ver=" + this.ver + ", appId=" + this.appId + ')';
    }
}
