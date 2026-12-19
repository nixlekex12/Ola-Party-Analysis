package com.vungle.ads.fpd;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.t0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class b {

    @NotNull
    public static final C0677b Companion = null;

    @Nullable
    private Map<String, String> _customData;

    @Nullable
    private volatile com.vungle.ads.fpd.a _demographic;

    @Nullable
    private volatile c _location;

    @Nullable
    private volatile d _revenue;

    @Nullable
    private volatile e _sessionContext;

    @Metadata
    @Deprecated
    public static final class a implements g0<b> {

        @NotNull
        public static final a INSTANCE = null;
        public static final /* synthetic */ f descriptor = null;

        static {
            a r0 = new a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.FirstPartyData", r0, 5);
            r1.l("session_context", true);
            r1.l("demographic", true);
            r1.l("location", true);
            r1.l("revenue", true);
            r1.l("custom_data", true);
            descriptor = r1;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(e.a.INSTANCE), kotlinx.serialization.builtins.a.t(com.vungle.ads.fpd.a.C0676a.INSTANCE), kotlinx.serialization.builtins.a.t(c.a.INSTANCE), kotlinx.serialization.builtins.a.t(d.a.INSTANCE), kotlinx.serialization.builtins.a.t(new t0(r2, r2))};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public b deserialize(@NotNull kotlinx.serialization.encoding.e r17) {
            Intrinsics.checkNotNullParameter(r17, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r17.b(r1);
            if (r0.m() == false) goto L5;
            Object r2 = r0.l(r1, 0, e.a.INSTANCE, null);
            Object r6 = r0.l(r1, 1, com.vungle.ads.fpd.a.C0676a.INSTANCE, null);
            Object r5 = r0.l(r1, 2, c.a.INSTANCE, null);
            Object r3 = r0.l(r1, 3, d.a.INSTANCE, null);
            z1 r9 = z1.a;
            Object r4 = r0.l(r1, 4, new t0(r9, r9), null);
            int r8 = 31;
        L23:
            r0.c(r1);
            return new b(r8, (e) r2, (com.vungle.ads.fpd.a) r6, (c) r5, (d) r3, (Map) r4, null);
        L5:
            r2 = null;
            Object r10 = null;
            Object r11 = null;
            Object r12 = null;
            Object r13 = null;
            int r7 = 0;
            boolean r14 = true;
        L6:
            if (r14 == false) goto L22;
            int r15 = r0.S(r1);
            if (r15 != (-1)) goto L9;
            r14 = false;
            goto L6
        L9:
            if (r15 != 0) goto L10;
            r2 = r0.l(r1, 0, e.a.INSTANCE, r2);
            r7 = r7 | 1;
            goto L6
        L10:
            if (r15 != 1) goto L11;
            r10 = r0.l(r1, 1, com.vungle.ads.fpd.a.C0676a.INSTANCE, r10);
            r7 = r7 | 2;
            goto L6
        L11:
            if (r15 != 2) goto L12;
            r11 = r0.l(r1, 2, c.a.INSTANCE, r11);
            r7 = r7 | 4;
            goto L6
        L12:
            if (r15 != 3) goto L13;
            r12 = r0.l(r1, 3, d.a.INSTANCE, r12);
            r7 = r7 | 8;
            goto L6
        L13:
            if (r15 != 4) goto L16;
            z1 r16 = z1.a;
            r13 = r0.l(r1, 4, new t0(r16, r16), r13);
            r7 = r7 | 16;
            goto L6
        L16:
            throw new UnknownFieldException(r15);
        L22:
            r8 = r7;
            r6 = r10;
            r5 = r11;
            r3 = r12;
            r4 = r13;
            goto L23
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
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
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            b.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (b) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.fpd.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0677b {
        private C0677b() {
        }

        public /* synthetic */ C0677b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<b> serializer() {
            return a.INSTANCE;
        }
    }

    static {
        Companion = new C0677b(null);
    }

    public b() {
    }

    @Deprecated
    public /* synthetic */ b(int r2, @SerialName e r3, @SerialName com.vungle.ads.fpd.a r4, @SerialName c r5, @SerialName d r6, @SerialName Map r7, u1 r8) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.INSTANCE.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this._sessionContext = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this._demographic = null;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this._location = null;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this._revenue = null;
    L22:
        if ((r2 & 16) != 0) goto L24;
        this._customData = null;
        return;
    L24:
        this._customData = r7;
        return;
    L20:
        this._revenue = r6;
        goto L22
    L16:
        this._location = r5;
        goto L18
    L12:
        this._demographic = r4;
        goto L14
    L8:
        this._sessionContext = r3;
        goto L10
    }

    @SerialName
    private static /* synthetic */ void get_customData$annotations() {
    }

    @SerialName
    private static /* synthetic */ void get_demographic$annotations() {
    }

    @SerialName
    private static /* synthetic */ void get_location$annotations() {
    }

    @SerialName
    private static /* synthetic */ void get_revenue$annotations() {
    }

    @SerialName
    private static /* synthetic */ void get_sessionContext$annotations() {
    }

    @JvmStatic
    public static final void write$Self(@NotNull b r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, e.a.INSTANCE, r5._sessionContext);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, com.vungle.ads.fpd.a.C0676a.INSTANCE, r5._demographic);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, c.a.INSTANCE, r5._location);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, d.a.INSTANCE, r5._revenue);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        r0 = true;
    L44:
        if (r0 == false) goto L47;
        z1 r8 = z1.a;
        r6.N(r7, 4, new t0(r8, r8), r5._customData);
        return;
    L47:
        return;
    L42:
        if (r5._customData == null) goto L44;
    L33:
        if (r5._revenue != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5._location != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5._demographic != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5._sessionContext != null) goto L4;
        r1 = false;
        goto L9
    }

    public final synchronized void clearAll() {
        monitor-enter(this);
        this._sessionContext = null;     // Catch: Throwable -> L10
        this._demographic = null;     // Catch: Throwable -> L10
        this._location = null;     // Catch: Throwable -> L10
        this._revenue = null;     // Catch: Throwable -> L10
        Map<String, String> r1 = this._customData;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.clear();     // Catch: Throwable -> L10
    L7:
        this._customData = null;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized Map<String, String> getCustomData() {
        monitor-enter(this);
        Map<String, String> r0 = this._customData;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new ConcurrentHashMap();     // Catch: Throwable -> L8
        this._customData = r0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized com.vungle.ads.fpd.a getDemographic() {
        monitor-enter(this);
        com.vungle.ads.fpd.a r0 = this._demographic;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new com.vungle.ads.fpd.a();     // Catch: Throwable -> L8
        this._demographic = r0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized c getLocation() {
        monitor-enter(this);
        c r0 = this._location;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new c();     // Catch: Throwable -> L8
        this._location = r0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized d getRevenue() {
        monitor-enter(this);
        d r0 = this._revenue;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new d();     // Catch: Throwable -> L8
        this._revenue = r0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized e getSessionContext() {
        monitor-enter(this);
        e r0 = this._sessionContext;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new e();     // Catch: Throwable -> L8
        this._sessionContext = r0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }
}
