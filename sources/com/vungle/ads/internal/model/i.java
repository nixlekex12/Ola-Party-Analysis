package com.vungle.ads.internal.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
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
public final class i {

    @NotNull
    public static final b Companion = null;
    private final boolean headerBidding;

    @NotNull
    private final String referenceId;

    @Nullable
    private final String type;

    @Nullable
    private Long wakeupTime;

    @Metadata
    @Deprecated
    public static final class a implements g0<i> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.Placement", r0, 3);
            r1.l("placement_ref_id", false);
            r1.l("is_hb", true);
            r1.l("type", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r1 = z1.a;
            return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.i.a, kotlinx.serialization.builtins.a.t(r1)};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public i deserialize(@NotNull kotlinx.serialization.encoding.e r17) {
            Intrinsics.checkNotNullParameter(r17, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r17.b(r1);
            String r3 = null;
            if (r0.m() == false) goto L5;
            String r2 = r0.k(r1, 0);
            boolean r5 = r0.d0(r1, 1);
            Object r4 = r0.l(r1, 2, z1.a, null);
            String r12 = r2;
            boolean r13 = r5;
            int r11 = 7;
        L19:
            r0.c(r1);
            return new i(r11, r12, r13, (String) r4, null);
        L5:
            Object r6 = null;
            int r7 = 0;
            boolean r8 = false;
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
            r7 = r7 | 1;
            goto L6
        L10:
            if (r10 != 1) goto L11;
            r8 = r0.d0(r1, 1);
            r7 = r7 | 2;
            goto L6
        L11:
            if (r10 != 2) goto L14;
            r6 = r0.l(r1, 2, z1.a, r6);
            r7 = r7 | 4;
            goto L6
        L14:
            throw new UnknownFieldException(r10);
        L18:
            r12 = r3;
            r11 = r7;
            r13 = r8;
            r4 = r6;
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull i r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            i.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (i) r2);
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
        public final kotlinx.serialization.c<i> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new b(null);
    }

    @Deprecated
    public /* synthetic */ i(int r2, @SerialName String r3, @SerialName boolean r4, @SerialName String r5, u1 r6) {
        if (1 == (r2 & 1)) goto L5;
        k1.a(r2, 1, a.INSTANCE.getDescriptor());
    L5:
        this.referenceId = r3;
        if ((r2 & 2) != 0) goto L8;
        this.headerBidding = false;
    L10:
        if ((r2 & 4) != 0) goto L12;
        this.type = null;
    L13:
        this.wakeupTime = null;
        return;
    L12:
        this.type = r5;
        goto L13
    L8:
        this.headerBidding = r4;
        goto L10
    }

    public i(@NotNull String r2, boolean r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "referenceId");
        this.referenceId = r2;
        this.headerBidding = r3;
        this.type = r4;
    }

    public /* synthetic */ i(String r1, boolean r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ i copy$default(i r0, String r1, boolean r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.referenceId;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.headerBidding;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.type;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @SerialName
    public static /* synthetic */ void getHeaderBidding$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getReferenceId$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getType$annotations() {
    }

    @Transient
    public static /* synthetic */ void getWakeupTime$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull i r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r1 = false;
        r5.C(r6, 0, r4.referenceId);
        if (r5.E(r6, 1) == false) goto L6;
    L4:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        r5.B(r6, 1, r4.headerBidding);
    L12:
        if (r5.E(r6, 2) == false) goto L15;
    L13:
        r1 = true;
    L17:
        if (r1 == false) goto L20;
        r5.N(r6, 2, z1.a, r4.type);
        return;
    L20:
        return;
    L15:
        if (r4.type == null) goto L17;
    L6:
        if (r4.headerBidding == true) goto L4;
        r2 = false;
        goto L9
    }

    @NotNull
    public final String component1() {
        return this.referenceId;
    }

    public final boolean component2() {
        return this.headerBidding;
    }

    @Nullable
    public final String component3() {
        return this.type;
    }

    @NotNull
    public final i copy(@NotNull String r2, boolean r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "referenceId");
        return new i(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i) == true) goto L8;
        return false;
    L8:
        i r6 = (i) r5;
        if (Intrinsics.c(this.referenceId, r6.referenceId) == true) goto L12;
        return false;
    L12:
        if (this.headerBidding == r6.headerBidding) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.type, r6.type) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean getHeaderBidding() {
        return this.headerBidding;
    }

    @NotNull
    public final String getReferenceId() {
        return this.referenceId;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final Long getWakeupTime() {
        return this.wakeupTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int r0 = this.referenceId.hashCode() * 31;
        boolean r1 = this.headerBidding;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        String r4 = this.type;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return r3 + r5;
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    public final boolean isAppOpen() {
        return Intrinsics.c(this.type, "appopen");
    }

    public final boolean isBanner() {
        return Intrinsics.c(this.type, "banner");
    }

    public final boolean isInline() {
        return Intrinsics.c(this.type, "in_line");
    }

    public final boolean isInterstitial() {
        return Intrinsics.c(this.type, "interstitial");
    }

    public final boolean isMREC() {
        return Intrinsics.c(this.type, "mrec");
    }

    public final boolean isNative() {
        return Intrinsics.c(this.type, "native");
    }

    public final boolean isRewardedVideo() {
        return Intrinsics.c(this.type, "rewarded");
    }

    public final void setWakeupTime(@Nullable Long r1) {
        this.wakeupTime = r1;
    }

    public final void snooze(long r5) {
        this.wakeupTime = Long.valueOf(System.currentTimeMillis() + (r5 * ((long) 1000)));
    }

    @NotNull
    public String toString() {
        return "Placement(referenceId=" + this.referenceId + ", headerBidding=" + this.headerBidding + ", type=" + this.type + ')';
    }
}
