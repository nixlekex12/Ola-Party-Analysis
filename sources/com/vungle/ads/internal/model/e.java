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
public final class e {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private final String configExt;

    @Nullable
    private final Boolean needRefresh;

    @Metadata
    @Deprecated
    public static final class a implements g0<e> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigExtension", r0, 2);
            r1.l("need_refresh", true);
            r1.l("config_extension", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(kotlinx.serialization.internal.i.a), kotlinx.serialization.builtins.a.t(z1.a)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public e deserialize(@NotNull kotlinx.serialization.encoding.e r11) {
            Intrinsics.checkNotNullParameter(r11, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r12 = r11.b(r0);
            u1 r2 = null;
            if (r12.m() == false) goto L5;
            Object r1 = r12.l(r0, 0, kotlinx.serialization.internal.i.a, null);
            Object r3 = r12.l(r0, 1, z1.a, null);
            int r4 = 3;
        L17:
            r12.c(r0);
            return new e(r4, (Boolean) r1, (String) r3, r2);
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
            r1 = r12.l(r0, 0, kotlinx.serialization.internal.i.a, r1);
            r6 = r6 | 1;
            goto L6
        L10:
            if (r8 != 1) goto L13;
            r5 = r12.l(r0, 1, z1.a, r5);
            r6 = r6 | 2;
            goto L6
        L13:
            throw new UnknownFieldException(r8);
        L16:
            r3 = r5;
            r4 = r6;
            goto L17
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            e.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (e) r2);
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
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    @Deprecated
    public /* synthetic */ e(int r2, @SerialName Boolean r3, @SerialName String r4, u1 r5) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.needRefresh = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.configExt = null;
        return;
    L12:
        this.configExt = r4;
        return;
    L8:
        this.needRefresh = r3;
        goto L10
    }

    public e(@Nullable Boolean r1, @Nullable String r2) {
        this.needRefresh = r1;
        this.configExt = r2;
    }

    public /* synthetic */ e(Boolean r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3);
    }

    public static /* synthetic */ e copy$default(e r0, Boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.needRefresh;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.configExt;
    L9:
        return r0.copy(r1, r2);
    }

    @SerialName
    public static /* synthetic */ void getConfigExt$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getNeedRefresh$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull e r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r0 = false;
        if (r5.E(r6, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r5.N(r6, 0, kotlinx.serialization.internal.i.a, r4.needRefresh);
    L12:
        if (r5.E(r6, 1) == false) goto L15;
    L13:
        r0 = true;
    L17:
        if (r0 == false) goto L20;
        r5.N(r6, 1, z1.a, r4.configExt);
        return;
    L20:
        return;
    L15:
        if (r4.configExt == null) goto L17;
    L6:
        if (r4.needRefresh != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final Boolean component1() {
        return this.needRefresh;
    }

    @Nullable
    public final String component2() {
        return this.configExt;
    }

    @NotNull
    public final e copy(@Nullable Boolean r2, @Nullable String r3) {
        return new e(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (Intrinsics.c(this.needRefresh, r6.needRefresh) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.configExt, r6.configExt) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Nullable
    public final String getConfigExt() {
        return this.configExt;
    }

    @Nullable
    public final Boolean getNeedRefresh() {
        return this.needRefresh;
    }

    public int hashCode() {
        Boolean r0 = this.needRefresh;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.configExt;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ConfigExtension(needRefresh=" + this.needRefresh + ", configExt=" + this.configExt + ')';
    }
}
