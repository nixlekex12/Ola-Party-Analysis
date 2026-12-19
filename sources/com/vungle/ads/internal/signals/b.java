package com.vungle.ads.internal.signals;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.c;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.encoding.e;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class b {

    @NotNull
    public static final C0698b Companion = null;
    private long adAvailabilityCallbackTime;

    @Nullable
    private String eventId;

    @Nullable
    private final Long lastAdLoadTime;
    private final long loadAdTime;
    private long playAdTime;
    private int screenOrientation;

    @Nullable
    private String templateSignals;
    private long timeBetweenAdAvailabilityAndPlayAd;
    private final long timeSinceLastAdLoad;

    @Metadata
    @Deprecated
    public static final class a implements g0<b> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SignaledAd", r0, 5);
            r1.l("500", true);
            r1.l("109", false);
            r1.l("107", true);
            r1.l("110", true);
            r1.l("108", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public c<?>[] childSerializers() {
            z1 r1 = z1.a;
            z0 r2 = z0.a;
            return new c[]{kotlinx.serialization.builtins.a.t(r1), r2, kotlinx.serialization.builtins.a.t(r1), r2, p0.a};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public b deserialize(@NotNull e r19) {
            Intrinsics.checkNotNullParameter(r19, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r19.b(r1);
            Object r3 = null;
            int r4 = 3;
            if (r0.m() == false) goto L5;
            z1 r2 = z1.a;
            Object r7 = r0.l(r1, 0, r2, null);
            long r8 = r0.g(r1, 1);
            Object r5 = r0.l(r1, 2, r2, null);
            long r6 = r0.g(r1, 3);
            int r11 = r0.h(r1, 4);
            r3 = r7;
            long r9 = r8;
            int r10 = 31;
            long r12 = r6;
        L25:
            r0.c(r1);
            return new b(r10, (String) r3, r9, (String) r5, r12, r11, null);
        L5:
            r12 = 0;
            r5 = null;
            long r13 = 0;
            r11 = 0;
            int r14 = 0;
            boolean r15 = true;
        L6:
            if (r15 == false) goto L24;
            int r16 = r0.S(r1);
            if (r16 != (-1)) goto L9;
            r4 = 3;
            r15 = false;
            goto L6
        L9:
            if (r16 == 0) goto L21;
            if (r16 != 1) goto L12;
            r13 = r0.g(r1, 1);
            r14 = r14 | 2;
            goto L6
        L12:
            if (r16 == 2) goto L19;
            if (r16 == r4) goto L18;
            if (r16 != 4) goto L17;
            r11 = r0.h(r1, 4);
            r14 = r14 | 16;
            goto L6
        L17:
            throw new UnknownFieldException(r16);
        L18:
            r12 = r0.g(r1, r4);
            r14 = r14 | 8;
            goto L6
        L19:
            r5 = r0.l(r1, 2, z1.a, r5);
            r14 = r14 | 4;
            goto L6
        L21:
            r3 = r0.l(r1, 0, z1.a, r3);
            r14 = r14 | 1;
            r4 = 3;
            goto L6
        L24:
            r10 = r14;
            r9 = r13;
            goto L25
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(e r1) {
            return deserialize(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public f getDescriptor() {
            return descriptor;
        }

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
            d r4 = r2.b(r0);
            b.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (b) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.internal.signals.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0698b {
        private C0698b() {
        }

        public /* synthetic */ C0698b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c<b> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new C0698b(null);
    }

    public b() {
        this(null, 0, 3, null);
    }

    @Deprecated
    public /* synthetic */ b(int r5, @SerialName String r6, @SerialName long r7, @SerialName String r9, @SerialName long r10, @SerialName int r12, u1 r13) {
        if (2 == (r5 & 2)) goto L5;
        k1.a(r5, 2, a.INSTANCE.getDescriptor());
    L5:
        this.lastAdLoadTime = 0L;
        this.loadAdTime = 0;
        if ((r5 & 1) != 0) goto L8;
        this.templateSignals = null;
    L9:
        this.timeSinceLastAdLoad = r7;
        if ((r5 & 4) != 0) goto L12;
        this.eventId = null;
    L14:
        if ((r5 & 8) != 0) goto L16;
        this.timeBetweenAdAvailabilityAndPlayAd = 0;
    L18:
        if ((r5 & 16) != 0) goto L20;
        this.screenOrientation = 0;
    L21:
        this.adAvailabilityCallbackTime = 0;
        this.playAdTime = 0;
        this.timeSinceLastAdLoad = getTimeDifference(0L, 0);
        return;
    L20:
        this.screenOrientation = r12;
        goto L21
    L16:
        this.timeBetweenAdAvailabilityAndPlayAd = r10;
        goto L18
    L12:
        this.eventId = r9;
        goto L14
    L8:
        this.templateSignals = r6;
        goto L9
    }

    public b(@Nullable Long r1, long r2) {
        this.lastAdLoadTime = r1;
        this.loadAdTime = r2;
        this.timeSinceLastAdLoad = getTimeDifference(r1, r2);
    }

    public /* synthetic */ b(Long r3, long r4, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r3 = 0L;
    L6:
        if ((r6 & 2) == 0) goto L8;
        r4 = 0;
    L8:
        this(r3, r4);
    }

    public static /* synthetic */ b copy$default(b r0, Long r1, long r2, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.lastAdLoadTime;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.loadAdTime;
    L9:
        return r0.copy(r1, r2);
    }

    @Transient
    public static /* synthetic */ void getAdAvailabilityCallbackTime$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getEventId$annotations() {
    }

    @Transient
    public static /* synthetic */ void getLastAdLoadTime$annotations() {
    }

    @Transient
    public static /* synthetic */ void getLoadAdTime$annotations() {
    }

    @Transient
    public static /* synthetic */ void getPlayAdTime$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getScreenOrientation$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getTemplateSignals$annotations() {
    }

    @SerialName
    public static /* synthetic */ void getTimeBetweenAdAvailabilityAndPlayAd$annotations() {
    }

    private final long getTimeDifference(Long r5, long r6) {
        if (r5 == null) goto L9;
        long r7 = r6 - r5.longValue();
        if (r7 >= 0) goto L8;
        return -1;
    L8:
        return r7;
    L9:
        return -1;
    }

    @SerialName
    public static /* synthetic */ void getTimeSinceLastAdLoad$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull b r8, @NotNull d r9, @NotNull f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r9.N(r10, 0, z1.a, r8.templateSignals);
    L11:
        r9.I(r10, 1, r8.timeSinceLastAdLoad);
        if (r9.E(r10, 2) == false) goto L15;
    L13:
        boolean r3 = true;
    L18:
        if (r3 == false) goto L21;
        r9.N(r10, 2, z1.a, r8.eventId);
    L21:
        if (r9.E(r10, 3) == false) goto L24;
    L22:
        boolean r4 = true;
    L27:
        if (r4 == false) goto L30;
        r9.I(r10, 3, r8.timeBetweenAdAvailabilityAndPlayAd);
    L30:
        if (r9.E(r10, 4) == false) goto L33;
    L31:
        r0 = true;
    L35:
        if (r0 == false) goto L38;
        r9.y(r10, 4, r8.screenOrientation);
        return;
    L38:
        return;
    L33:
        if (r8.screenOrientation == 0) goto L35;
    L24:
        if (r8.timeBetweenAdAvailabilityAndPlayAd != 0) goto L22;
        r4 = false;
        goto L27
    L15:
        if (r8.eventId != null) goto L13;
        r3 = false;
        goto L18
    L6:
        if (r8.templateSignals != null) goto L4;
        r1 = false;
        goto L9
    }

    public final void calculateTimeBetweenAdAvailabilityAndPlayAd() {
        this.timeBetweenAdAvailabilityAndPlayAd = getTimeDifference(Long.valueOf(this.adAvailabilityCallbackTime), this.playAdTime);
    }

    @Nullable
    public final Long component1() {
        return this.lastAdLoadTime;
    }

    public final long component2() {
        return this.loadAdTime;
    }

    @NotNull
    public final b copy(@Nullable Long r2, long r3) {
        return new b(r2, r3);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (Intrinsics.c(this.lastAdLoadTime, r9.lastAdLoadTime) == true) goto L12;
        return false;
    L12:
        if (this.loadAdTime == r9.loadAdTime) goto L14;
        return false;
    L14:
        return true;
    }

    public final long getAdAvailabilityCallbackTime() {
        return this.adAvailabilityCallbackTime;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final Long getLastAdLoadTime() {
        return this.lastAdLoadTime;
    }

    public final long getLoadAdTime() {
        return this.loadAdTime;
    }

    public final long getPlayAdTime() {
        return this.playAdTime;
    }

    public final int getScreenOrientation() {
        return this.screenOrientation;
    }

    @Nullable
    public final String getTemplateSignals() {
        return this.templateSignals;
    }

    public final long getTimeBetweenAdAvailabilityAndPlayAd() {
        return this.timeBetweenAdAvailabilityAndPlayAd;
    }

    public final long getTimeSinceLastAdLoad() {
        return this.timeSinceLastAdLoad;
    }

    public int hashCode() {
        Long r0 = this.lastAdLoadTime;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return (r1 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.loadAdTime);
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    public final void setAdAvailabilityCallbackTime(long r1) {
        this.adAvailabilityCallbackTime = r1;
    }

    public final void setEventId(@Nullable String r1) {
        this.eventId = r1;
    }

    public final void setPlayAdTime(long r1) {
        this.playAdTime = r1;
    }

    public final void setScreenOrientation(int r1) {
        this.screenOrientation = r1;
    }

    public final void setTemplateSignals(@Nullable String r1) {
        this.templateSignals = r1;
    }

    public final void setTimeBetweenAdAvailabilityAndPlayAd(long r1) {
        this.timeBetweenAdAvailabilityAndPlayAd = r1;
    }

    @NotNull
    public String toString() {
        return "SignaledAd(lastAdLoadTime=" + this.lastAdLoadTime + ", loadAdTime=" + this.loadAdTime + ')';
    }
}
