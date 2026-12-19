package com.vungle.ads.internal.model;

import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.z;
import kotlin.text.Regex;
import kotlinx.serialization.Contextual;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.t0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.q;
import kotlinx.serialization.json.v;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
@Serializable
public final class a {

    @NotNull
    public static final e Companion = null;

    @Nullable
    private AdConfig adConfig;

    @Nullable
    private final List<f> ads;

    @Nullable
    private File assetDirectory;
    private boolean assetsFullyDownloaded;

    @Nullable
    private final com.vungle.ads.internal.model.e config;

    @NotNull
    private Map<String, String> incentivizedTextSettings;

    @NotNull
    private ConcurrentHashMap<String, String> mraidFiles;

    /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0681a implements g0<a> {

        @NotNull
        public static final C0681a INSTANCE = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

        static {
            C0681a r0 = new C0681a();
            INSTANCE = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload", r0, 5);
            r1.l("ads", true);
            r1.l("config", true);
            r1.l("mraidFiles", true);
            r1.l("incentivizedTextSettings", true);
            r1.l("assetsFullyDownloaded", true);
            descriptor = r1;
        }

        private C0681a() {
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlin.reflect.c r4 = z.b(ConcurrentHashMap.class);
            z1 r7 = z1.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(f.C0686a.INSTANCE)), kotlinx.serialization.builtins.a.t(com.vungle.ads.internal.model.e.a.INSTANCE), new ContextualSerializer(r4, null, new kotlinx.serialization.c[]{r7, r7}), new t0(r7, r7), kotlinx.serialization.internal.i.a};
        }

        @Override // kotlinx.serialization.b
        @NotNull
        public a deserialize(@NotNull kotlinx.serialization.encoding.e r18) {
            Intrinsics.checkNotNullParameter(r18, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r18.b(r1);
            int r3 = 3;
            int r4 = 4;
            if (r0.m() == false) goto L5;
            Object r2 = r0.l(r1, 0, new kotlinx.serialization.internal.f(f.C0686a.INSTANCE), null);
            Object r9 = r0.l(r1, 1, com.vungle.ads.internal.model.e.a.INSTANCE, null);
            kotlin.reflect.c r11 = z.b(ConcurrentHashMap.class);
            z1 r13 = z1.a;
            Object r5 = r0.z(r1, 2, new ContextualSerializer(r11, null, new kotlinx.serialization.c[]{r13, r13}), null);
            Object r6 = r0.z(r1, 3, new t0(r13, r13), null);
            boolean r10 = r0.d0(r1, 4);
            Object r12 = r5;
            int r7 = 31;
        L25:
            r0.c(r1);
            return new a(r7, (List) r2, (com.vungle.ads.internal.model.e) r9, (ConcurrentHashMap) r12, (Map) r6, r10, null);
        L5:
            r2 = null;
            Object r14 = null;
            r12 = null;
            Object r15 = null;
            r10 = false;
            int r16 = 0;
            boolean r17 = true;
        L6:
            if (r17 == false) goto L24;
            int r19 = r0.S(r1);
            if (r19 != (-1)) goto L9;
            r17 = false;
            goto L6
        L9:
            if (r19 == 0) goto L21;
            if (r19 == 1) goto L20;
            if (r19 != 2) goto L12;
            kotlin.reflect.c r110 = z.b(ConcurrentHashMap.class);
            z1 r111 = z1.a;
            Object r8 = null;
            r12 = r0.z(r1, 2, new ContextualSerializer(r110, null, new kotlinx.serialization.c[]{r111, r111}), r12);
            r16 = r16 | 4;
        L22:
            r3 = 3;
            r4 = 4;
            goto L6
        L12:
            if (r19 == r3) goto L17;
            if (r19 != r4) goto L16;
            r10 = r0.d0(r1, r4);
            r16 = r16 | 16;
            goto L6
        L16:
            throw new UnknownFieldException(r19);
        L17:
            z1 r112 = z1.a;
            r14 = r0.z(r1, r3, new t0(r112, r112), r14);
            r16 = r16 | 8;
            goto L6
        L20:
            r8 = null;
            r15 = r0.l(r1, 1, com.vungle.ads.internal.model.e.a.INSTANCE, r15);
            r16 = r16 | 2;
            goto L22
        L21:
            r8 = null;
            r2 = r0.l(r1, 0, new kotlinx.serialization.internal.f(f.C0686a.INSTANCE), r2);
            r16 = r16 | 1;
            goto L22
        L24:
            r6 = r14;
            r7 = r16;
            r9 = r15;
            goto L25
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

        public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            a.write$Self(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            serialize(r1, (a) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    @Metadata
    @Serializable
    public static final class b {

        @NotNull
        public static final C0683b Companion = null;

        @Nullable
        private final Integer height;

        @Nullable
        private final Integer width;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$b$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0682a implements g0<b> {

            @NotNull
            public static final C0682a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                C0682a r0 = new C0682a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.AdSizeInfo", r0, 2);
                r1.l("w", true);
                r1.l("h", true);
                descriptor = r1;
            }

            private C0682a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                p0 r1 = p0.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public b deserialize(@NotNull kotlinx.serialization.encoding.e r11) {
                Intrinsics.checkNotNullParameter(r11, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r12 = r11.b(r0);
                u1 r2 = null;
                if (r12.m() == false) goto L5;
                p0 r1 = p0.a;
                Object r3 = r12.l(r0, 0, r1, null);
                Object r4 = r12.l(r0, 1, r1, null);
                int r5 = 3;
            L17:
                r12.c(r0);
                return new b(r5, (Integer) r3, (Integer) r4, r2);
            L5:
                r4 = null;
                Object r6 = null;
                int r7 = 0;
                boolean r8 = true;
            L6:
                if (r8 == false) goto L16;
                int r9 = r12.S(r0);
                if (r9 != (-1)) goto L9;
                r8 = false;
                goto L6
            L9:
                if (r9 != 0) goto L10;
                r6 = r12.l(r0, 0, p0.a, r6);
                r7 = r7 | 1;
                goto L6
            L10:
                if (r9 != 1) goto L13;
                r4 = r12.l(r0, 1, p0.a, r4);
                r7 = r7 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r9);
            L16:
                r3 = r6;
                r5 = r7;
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

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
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

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0683b {
            private C0683b() {
            }

            public /* synthetic */ C0683b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<b> serializer() {
                return C0682a.INSTANCE;
            }
        }

        static {
            Companion = new C0683b(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ b(int r3, @SerialName Integer r4, @SerialName Integer r5, u1 r6) {
            if ((r3 & 0) == 0) goto L6;
            k1.a(r3, 0, C0682a.INSTANCE.getDescriptor());
        L6:
            if ((r3 & 1) != 0) goto L8;
            this.width = 0;
        L10:
            if ((r3 & 2) != 0) goto L12;
            this.height = 0;
            return;
        L12:
            this.height = r5;
            return;
        L8:
            this.width = r4;
            goto L10
        }

        public b(@Nullable Integer r1, @Nullable Integer r2) {
            this.width = r1;
            this.height = r2;
        }

        public /* synthetic */ b(Integer r2, Integer r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = 0;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = 0;
        L8:
            this(r2, r3);
        }

        public static /* synthetic */ b copy$default(b r0, Integer r1, Integer r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.width;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.height;
        L9:
            return r0.copy(r1, r2);
        }

        @SerialName
        public static /* synthetic */ void getHeight$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getWidth$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull b r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
            Intrinsics.checkNotNullParameter(r4, "self");
            Intrinsics.checkNotNullParameter(r5, "output");
            Intrinsics.checkNotNullParameter(r6, "serialDesc");
            boolean r0 = false;
            if (r5.E(r6, 0) == false) goto L5;
        L4:
            boolean r1 = true;
        L12:
            if (r1 == false) goto L15;
            r5.N(r6, 0, p0.a, r4.width);
        L15:
            if (r5.E(r6, 1) == false) goto L17;
        L16:
            r0 = true;
        L23:
            if (r0 == false) goto L26;
            r5.N(r6, 1, p0.a, r4.height);
            return;
        L26:
            return;
        L17:
            Integer r2 = r4.height;
            if (r2 == null) goto L16;
            if (r2.intValue() == 0) goto L23;
        L5:
            Integer r3 = r4.width;
            if (r3 == null) goto L4;
            if (r3.intValue() != 0) goto L4;
            r1 = false;
            goto L12
        }

        @Nullable
        public final Integer component1() {
            return this.width;
        }

        @Nullable
        public final Integer component2() {
            return this.height;
        }

        @NotNull
        public final b copy(@Nullable Integer r2, @Nullable Integer r3) {
            return new b(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.width, r6.width) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.height, r6.height) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final Integer getHeight() {
            return this.height;
        }

        @Nullable
        public final Integer getWidth() {
            return this.width;
        }

        public int hashCode() {
            Integer r0 = this.width;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            Integer r4 = this.height;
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
            return "AdSizeInfo(width=" + this.width + ", height=" + this.height + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class c {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final Boolean adLoadOptimizationEnabled;

        @Nullable
        private final String adMarketId;

        @Nullable
        private final b adSizeInfo;

        @Nullable
        private final String adSource;

        @Nullable
        private final String adType;

        @Nullable
        private final String advAppId;

        @Nullable
        private final Boolean clickCoordinatesEnabled;

        @Nullable
        private final String creativeId;

        @Nullable
        private final String deeplinkUrl;

        @Nullable
        private final Integer errorCode;

        @Nullable
        private final Integer expiry;

        @Nullable
        private final String id;

        @Nullable
        private final String info;

        @Nullable
        private final List<String> loadAdUrls;

        @Nullable
        private final List<String> notification;

        @Nullable
        private final Integer showClose;

        @Nullable
        private final Integer showCloseIncentivized;

        @Nullable
        private final Integer sleep;

        @Nullable
        private final Boolean templateHeartbeatCheck;

        @Nullable
        private final g templateSettings;

        @Nullable
        private final String templateType;

        @Nullable
        private final String templateURL;

        @Nullable
        private final Map<String, List<String>> tpat;

        @Nullable
        private final i viewAbility;

        @Nullable
        private final String vmURL;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$c$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0684a implements g0<c> {

            @NotNull
            public static final C0684a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                C0684a r0 = new C0684a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.AdUnit", r0, 25);
                r1.l("id", true);
                r1.l("ad_type", true);
                r1.l("ad_source", true);
                r1.l("expiry", true);
                r1.l("deeplink_url", true);
                r1.l("click_coordinates_enabled", true);
                r1.l("ad_load_optimization", true);
                r1.l("template_heartbeat_check", true);
                r1.l("info", true);
                r1.l("sleep", true);
                r1.l("error_code", true);
                r1.l("tpat", true);
                r1.l("vm_url", true);
                r1.l("ad_market_id", true);
                r1.l(RemoteMessageConst.NOTIFICATION, true);
                r1.l("load_ad", true);
                r1.l("viewability", true);
                r1.l("template_url", true);
                r1.l("template_type", true);
                r1.l("template_settings", true);
                r1.l("creative_id", true);
                r1.l(HiAnalyticsConstant.BI_KEY_APP_ID, true);
                r1.l("show_close", true);
                r1.l("show_close_incentivized", true);
                r1.l("ad_size", true);
                descriptor = r1;
            }

            private C0684a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                p0 r2 = p0.a;
                kotlinx.serialization.internal.i r3 = kotlinx.serialization.internal.i.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r3), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(h.INSTANCE), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(r1)), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(r1)), kotlinx.serialization.builtins.a.t(i.C0688a.INSTANCE), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(g.C0687a.INSTANCE), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(b.C0682a.INSTANCE)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public c deserialize(@NotNull kotlinx.serialization.encoding.e r64) {
                Intrinsics.checkNotNullParameter(r64, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r64.b(r1);
                if (r0.m() == false) goto L5;
                z1 r2 = z1.a;
                Object r8 = r0.l(r1, 0, r2, null);
                Object r9 = r0.l(r1, 1, r2, null);
                Object r7 = r0.l(r1, 2, r2, null);
                p0 r11 = p0.a;
                Object r4 = r0.l(r1, 3, r11, null);
                Object r5 = r0.l(r1, 4, r2, null);
                kotlinx.serialization.internal.i r12 = kotlinx.serialization.internal.i.a;
                Object r3 = r0.l(r1, 5, r12, null);
                Object r15 = r0.l(r1, 6, r12, null);
                Object r13 = r0.l(r1, 7, r12, null);
                Object r6 = r0.l(r1, 8, r2, null);
                Object r14 = r0.l(r1, 9, r11, null);
                Object r16 = r0.l(r1, 10, r11, null);
                Object r26 = r4;
                Object r10 = r0.l(r1, 11, h.INSTANCE, null);
                Object r17 = r0.l(r1, 12, r2, null);
                Object r23 = r10;
                Object r22 = r0.l(r1, 13, r2, null);
                Object r24 = r17;
                Object r21 = r0.l(r1, 14, new kotlinx.serialization.internal.f(r2), null);
                Object r20 = r0.l(r1, 15, new kotlinx.serialization.internal.f(r2), null);
                Object r18 = r0.l(r1, 16, i.C0688a.INSTANCE, null);
                Object r19 = r0.l(r1, 17, r2, null);
                Object r110 = r18;
                Object r111 = r0.l(r1, 18, r2, null);
                Object r112 = r19;
                Object r25 = r0.l(r1, 19, g.C0687a.INSTANCE, null);
                Object r27 = r0.l(r1, 20, r2, null);
                Object r28 = r0.l(r1, 21, r2, null);
                Object r29 = r0.l(r1, 22, r11, null);
                Object r210 = r5;
                Object r33 = r6;
                Object r113 = r16;
                Object r31 = r15;
                Object r114 = r0.l(r1, 23, r11, null);
                int r35 = 33554431;
                Object r30 = r0.l(r1, 24, b.C0682a.INSTANCE, null);
                Object r115 = r29;
                Object r32 = r27;
                Object r34 = r28;
                Object r36 = r3;
                Object r37 = r25;
            L43:
                r0.c(r1);
                return new c(r35, (String) r8, (String) r9, (String) r7, (Integer) r26, (String) r210, (Boolean) r36, (Boolean) r31, (Boolean) r13, (String) r33, (Integer) r14, (Integer) r113, (Map) r23, (String) r24, (String) r22, (List) r21, (List) r20, (i) r110, (String) r112, (String) r111, (g) r37, (String) r32, (String) r34, (Integer) r115, (Integer) r114, (b) r30, null);
            L5:
                Object r38 = null;
                Object r39 = null;
                Object r40 = null;
                r32 = null;
                r30 = null;
                Object r41 = null;
                Object r42 = null;
                Object r43 = null;
                Object r116 = null;
                Object r117 = null;
                Object r118 = null;
                r114 = null;
                r115 = null;
                Object r310 = null;
                Object r311 = null;
                Object r312 = null;
                Object r313 = null;
                Object r44 = null;
                Object r45 = null;
                Object r46 = null;
                Object r47 = null;
                Object r48 = null;
                Object r49 = null;
                Object r410 = null;
                Object r411 = null;
                int r119 = 0;
                boolean r412 = true;
            L6:
                if (r412 == false) goto L42;
                Object r413 = r118;
                int r120 = r0.S(r1);
                switch(r120) {
                    case -1: goto L40;
                    case 0: goto L39;
                    case 1: goto L38;
                    case 2: goto L37;
                    case 3: goto L36;
                    case 4: goto L35;
                    case 5: goto L34;
                    case 6: goto L33;
                    case 7: goto L32;
                    case 8: goto L31;
                    case 9: goto L30;
                    case 10: goto L29;
                    case 11: goto L28;
                    case 12: goto L27;
                    case 13: goto L26;
                    case 14: goto L23;
                    case 15: goto L21;
                    case 16: goto L20;
                    case 17: goto L19;
                    case 18: goto L18;
                    case 19: goto L17;
                    case 20: goto L15;
                    case 21: goto L14;
                    case 22: goto L13;
                    case 23: goto L12;
                    case 24: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r120);
            L26:
                r38 = r0.l(r1, 13, z1.a, r38);
                r119 = r119 | Segment.SIZE;
                r39 = r39;
                r40 = r40;
                r118 = r413;
                goto L6
            L27:
                Object r65 = r39;
                r119 = r119 | 4096;
                r39 = r65;
                r118 = r0.l(r1, 12, z1.a, r413);
                r40 = r40;
                r38 = r38;
                goto L6
            L28:
                r411 = r0.l(r1, 11, h.INSTANCE, r411);
                r119 = r119 | 2048;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                goto L6
            L29:
                r410 = r0.l(r1, 10, p0.a, r410);
                r119 = r119 | Segment.SHARE_MINIMUM;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r411 = r411;
                goto L6
            L30:
                r49 = r0.l(r1, 9, p0.a, r49);
                r119 = r119 | 512;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r410 = r410;
                goto L6
            L31:
                r48 = r0.l(r1, 8, z1.a, r48);
                r119 = r119 | 256;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r49 = r49;
                goto L6
            L32:
                r47 = r0.l(r1, 7, kotlinx.serialization.internal.i.a, r47);
                r119 = r119 | TJ.FLAG_FORCESSE3;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r48 = r48;
                goto L6
            L33:
                r46 = r0.l(r1, 6, kotlinx.serialization.internal.i.a, r46);
                r119 = r119 | 64;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r47 = r47;
                goto L6
            L34:
                r45 = r0.l(r1, 5, kotlinx.serialization.internal.i.a, r45);
                r119 = r119 | 32;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r46 = r46;
                goto L6
            L35:
                r44 = r0.l(r1, 4, z1.a, r44);
                r119 = r119 | 16;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r45 = r45;
                goto L6
            L36:
                r313 = r0.l(r1, 3, p0.a, r313);
                r119 = r119 | 8;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r44 = r44;
                goto L6
            L37:
                r312 = r0.l(r1, 2, z1.a, r312);
                r119 = r119 | 4;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r313 = r313;
                goto L6
            L38:
                r311 = r0.l(r1, 1, z1.a, r311);
                r119 = r119 | 2;
                r39 = r39;
                r40 = r40;
                r38 = r38;
                r118 = r413;
                r312 = r312;
                goto L6
            L39:
                r310 = r0.l(r1, 0, z1.a, r310);
                r119 = r119 | 1;
                r40 = r40;
                r38 = r38;
                r118 = r413;
            L41:
                r39 = r39;
                goto L6
            L40:
                r40 = r40;
                r118 = r413;
                r412 = false;
                goto L41
            L11:
                r30 = r0.l(r1, 24, b.C0682a.INSTANCE, r30);
                int r50 = 16777216;
            L16:
                r119 = r119 | r50;
            L25:
                r118 = r413;
                r38 = r38;
                goto L6
            L12:
                r114 = r0.l(r1, 23, p0.a, r114);
                r50 = 8388608;
                goto L16
            L13:
                r115 = r0.l(r1, 22, p0.a, r115);
                r50 = 4194304;
                goto L16
            L14:
                r39 = r0.l(r1, 21, z1.a, r39);
                r50 = 2097152;
                goto L16
            L15:
                r32 = r0.l(r1, 20, z1.a, r32);
                r50 = 1048576;
                goto L16
            L17:
                r40 = r0.l(r1, 19, g.C0687a.INSTANCE, r40);
                int r51 = 524288;
            L22:
                r119 = r119 | r51;
            L24:
                r39 = r39;
                goto L25
            L18:
                r41 = r0.l(r1, 18, z1.a, r41);
                r51 = 262144;
                goto L22
            L19:
                r43 = r0.l(r1, 17, z1.a, r43);
                r51 = 131072;
                goto L22
            L20:
                r42 = r0.l(r1, 16, i.C0688a.INSTANCE, r42);
                r51 = 65536;
                goto L22
            L21:
                r117 = r0.l(r1, 15, new kotlinx.serialization.internal.f(z1.a), r117);
                r51 = 32768;
                goto L22
            L23:
                r38 = r38;
                r39 = r39;
                r116 = r0.l(r1, 14, new kotlinx.serialization.internal.f(z1.a), r116);
                r119 = r119 | 16384;
                goto L24
            L42:
                Object r211 = r38;
                r24 = r118;
                r210 = r44;
                r31 = r46;
                r33 = r48;
                r34 = r39;
                r111 = r41;
                r110 = r42;
                r112 = r43;
                r21 = r116;
                r20 = r117;
                r7 = r312;
                r26 = r313;
                r13 = r47;
                r14 = r49;
                r9 = r311;
                r8 = r310;
                r37 = r40;
                r22 = r211;
                r23 = r411;
                r36 = r45;
                r35 = r119;
                r113 = r410;
                goto L43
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
                return C0684a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        public c() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431, null);
        }

        @Deprecated
        public /* synthetic */ c(int r6, @SerialName String r7, @SerialName String r8, @SerialName String r9, @SerialName Integer r10, @SerialName String r11, @SerialName Boolean r12, @SerialName Boolean r13, @SerialName Boolean r14, @SerialName String r15, @SerialName Integer r16, @SerialName Integer r17, @Serializable(with = h.class) Map r18, @SerialName String r19, @SerialName String r20, @SerialName List r21, @SerialName List r22, @SerialName i r23, @SerialName String r24, @SerialName String r25, @SerialName g r26, @SerialName String r27, @SerialName String r28, @SerialName Integer r29, @SerialName Integer r30, @SerialName b r31, u1 r32) {
            if ((r6 & 0) == 0) goto L6;
            k1.a(r6, 0, C0684a.INSTANCE.getDescriptor());
        L6:
            if ((r6 & 1) != 0) goto L8;
            this.id = null;
        L10:
            if ((r6 & 2) != 0) goto L12;
            this.adType = null;
        L14:
            if ((r6 & 4) != 0) goto L16;
            this.adSource = null;
        L18:
            if ((r6 & 8) != 0) goto L20;
            this.expiry = null;
        L22:
            if ((r6 & 16) != 0) goto L24;
            this.deeplinkUrl = null;
        L26:
            if ((r6 & 32) != 0) goto L28;
            this.clickCoordinatesEnabled = null;
        L30:
            if ((r6 & 64) != 0) goto L32;
            this.adLoadOptimizationEnabled = null;
        L34:
            if ((r6 & TJ.FLAG_FORCESSE3) != 0) goto L36;
            this.templateHeartbeatCheck = null;
        L38:
            if ((r6 & 256) != 0) goto L40;
            this.info = null;
        L42:
            if ((r6 & 512) != 0) goto L44;
            this.sleep = null;
        L46:
            if ((r6 & Segment.SHARE_MINIMUM) != 0) goto L48;
            this.errorCode = null;
        L50:
            if ((r6 & 2048) != 0) goto L52;
            this.tpat = null;
        L54:
            if ((r6 & 4096) != 0) goto L56;
            this.vmURL = null;
        L58:
            if ((r6 & Segment.SIZE) != 0) goto L60;
            this.adMarketId = null;
        L62:
            if ((r6 & 16384) != 0) goto L64;
            this.notification = null;
        L66:
            if ((32768 & r6) != 0) goto L68;
            this.loadAdUrls = null;
        L70:
            if ((65536 & r6) != 0) goto L72;
            this.viewAbility = null;
        L74:
            if ((131072 & r6) != 0) goto L76;
            this.templateURL = null;
        L78:
            if ((262144 & r6) != 0) goto L80;
            this.templateType = null;
        L82:
            if ((524288 & r6) != 0) goto L84;
            this.templateSettings = null;
        L86:
            if ((1048576 & r6) != 0) goto L88;
            this.creativeId = null;
        L90:
            if ((2097152 & r6) != 0) goto L92;
            this.advAppId = null;
        L94:
            if ((4194304 & r6) != 0) goto L96;
            this.showClose = 0;
        L98:
            if ((8388608 & r6) != 0) goto L100;
            this.showCloseIncentivized = 0;
        L102:
            if ((r6 & 16777216) != 0) goto L104;
            this.adSizeInfo = null;
            return;
        L104:
            this.adSizeInfo = r31;
            return;
        L100:
            this.showCloseIncentivized = r30;
            goto L102
        L96:
            this.showClose = r29;
            goto L98
        L92:
            this.advAppId = r28;
            goto L94
        L88:
            this.creativeId = r27;
            goto L90
        L84:
            this.templateSettings = r26;
            goto L86
        L80:
            this.templateType = r25;
            goto L82
        L76:
            this.templateURL = r24;
            goto L78
        L72:
            this.viewAbility = r23;
            goto L74
        L68:
            this.loadAdUrls = r22;
            goto L70
        L64:
            this.notification = r21;
            goto L66
        L60:
            this.adMarketId = r20;
            goto L62
        L56:
            this.vmURL = r19;
            goto L58
        L52:
            this.tpat = r18;
            goto L54
        L48:
            this.errorCode = r17;
            goto L50
        L44:
            this.sleep = r16;
            goto L46
        L40:
            this.info = r15;
            goto L42
        L36:
            this.templateHeartbeatCheck = r14;
            goto L38
        L32:
            this.adLoadOptimizationEnabled = r13;
            goto L34
        L28:
            this.clickCoordinatesEnabled = r12;
            goto L30
        L24:
            this.deeplinkUrl = r11;
            goto L26
        L20:
            this.expiry = r10;
            goto L22
        L16:
            this.adSource = r9;
            goto L18
        L12:
            this.adType = r8;
            goto L14
        L8:
            this.id = r7;
            goto L10
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable Integer r6, @Nullable String r7, @Nullable Boolean r8, @Nullable Boolean r9, @Nullable Boolean r10, @Nullable String r11, @Nullable Integer r12, @Nullable Integer r13, @Nullable Map<String, ? extends List<String>> r14, @Nullable String r15, @Nullable String r16, @Nullable List<String> r17, @Nullable List<String> r18, @Nullable i r19, @Nullable String r20, @Nullable String r21, @Nullable g r22, @Nullable String r23, @Nullable String r24, @Nullable Integer r25, @Nullable Integer r26, @Nullable b r27) {
            this.id = r3;
            this.adType = r4;
            this.adSource = r5;
            this.expiry = r6;
            this.deeplinkUrl = r7;
            this.clickCoordinatesEnabled = r8;
            this.adLoadOptimizationEnabled = r9;
            this.templateHeartbeatCheck = r10;
            this.info = r11;
            this.sleep = r12;
            this.errorCode = r13;
            this.tpat = r14;
            this.vmURL = r15;
            this.adMarketId = r16;
            this.notification = r17;
            this.loadAdUrls = r18;
            this.viewAbility = r19;
            this.templateURL = r20;
            this.templateType = r21;
            this.templateSettings = r22;
            this.creativeId = r23;
            this.advAppId = r24;
            this.showClose = r25;
            this.showCloseIncentivized = r26;
            this.adSizeInfo = r27;
        }

        public /* synthetic */ c(String r27, String r28, String r29, Integer r30, String r31, Boolean r32, Boolean r33, Boolean r34, String r35, Integer r36, Integer r37, Map r38, String r39, String r40, List r41, List r42, i r43, String r44, String r45, g r46, String r47, String r48, Integer r49, Integer r50, b r51, int r52, DefaultConstructorMarker r53) {
            if ((r52 & 1) == 0) goto L5;
            String r1 = null;
        L7:
            if ((r52 & 2) == 0) goto L9;
            String r3 = null;
        L11:
            if ((r52 & 4) == 0) goto L13;
            String r4 = null;
        L15:
            if ((r52 & 8) == 0) goto L17;
            Integer r5 = null;
        L19:
            if ((r52 & 16) == 0) goto L21;
            String r6 = null;
        L23:
            if ((r52 & 32) == 0) goto L25;
            Boolean r7 = null;
        L27:
            if ((r52 & 64) == 0) goto L29;
            Boolean r8 = null;
        L31:
            if ((r52 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            Boolean r9 = null;
        L35:
            if ((r52 & 256) == 0) goto L37;
            String r10 = null;
        L39:
            if ((r52 & 512) == 0) goto L41;
            Integer r11 = null;
        L43:
            if ((r52 & Segment.SHARE_MINIMUM) == 0) goto L45;
            Integer r12 = null;
        L47:
            if ((r52 & 2048) == 0) goto L49;
            Map r13 = null;
        L51:
            if ((r52 & 4096) == 0) goto L53;
            String r14 = null;
        L55:
            if ((r52 & Segment.SIZE) == 0) goto L57;
            String r15 = null;
        L59:
            if ((r52 & 16384) == 0) goto L61;
            List r2 = null;
        L63:
            if ((r52 & 32768) == 0) goto L65;
            List r16 = null;
        L67:
            if ((r52 & 65536) == 0) goto L69;
            i r17 = null;
        L71:
            if ((r52 & 131072) == 0) goto L73;
            String r18 = null;
        L75:
            if ((r52 & 262144) == 0) goto L77;
            String r19 = null;
        L79:
            if ((r52 & 524288) == 0) goto L81;
            g r20 = null;
        L83:
            if ((r52 & 1048576) == 0) goto L85;
            String r21 = null;
        L87:
            if ((r52 & 2097152) == 0) goto L89;
            String r22 = null;
        L91:
            if ((r52 & 4194304) == 0) goto L93;
            Integer r23 = 0;
        L95:
            if ((r52 & 8388608) == 0) goto L97;
            Integer r24 = 0;
        L99:
            if ((r52 & 16777216) == 0) goto L101;
            b r0 = null;
        L102:
            this(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r0);
            return;
        L101:
            r0 = r51;
            goto L102
        L97:
            r24 = r50;
            goto L99
        L93:
            r23 = r49;
            goto L95
        L89:
            r22 = r48;
            goto L91
        L85:
            r21 = r47;
            goto L87
        L81:
            r20 = r46;
            goto L83
        L77:
            r19 = r45;
            goto L79
        L73:
            r18 = r44;
            goto L75
        L69:
            r17 = r43;
            goto L71
        L65:
            r16 = r42;
            goto L67
        L61:
            r2 = r41;
            goto L63
        L57:
            r15 = r40;
            goto L59
        L53:
            r14 = r39;
            goto L55
        L49:
            r13 = r38;
            goto L51
        L45:
            r12 = r37;
            goto L47
        L41:
            r11 = r36;
            goto L43
        L37:
            r10 = r35;
            goto L39
        L33:
            r9 = r34;
            goto L35
        L29:
            r8 = r33;
            goto L31
        L25:
            r7 = r32;
            goto L27
        L21:
            r6 = r31;
            goto L23
        L17:
            r5 = r30;
            goto L19
        L13:
            r4 = r29;
            goto L15
        L9:
            r3 = r28;
            goto L11
        L5:
            r1 = r27;
            goto L7
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c copy$default(c r17, String r18, String r19, String r20, Integer r21, String r22, Boolean r23, Boolean r24, Boolean r25, String r26, Integer r27, Integer r28, Map r29, String r30, String r31, List r32, List r33, i r34, String r35, String r36, g r37, String r38, String r39, Integer r40, Integer r41, b r42, int r43, Object r44) {
            if ((r43 & 1) == 0) goto L5;
            String r2 = r17.id;
        L7:
            if ((r43 & 2) == 0) goto L9;
            String r3 = r17.adType;
        L11:
            if ((r43 & 4) == 0) goto L13;
            String r4 = r17.adSource;
        L15:
            if ((r43 & 8) == 0) goto L17;
            Integer r5 = r17.expiry;
        L19:
            if ((r43 & 16) == 0) goto L21;
            String r6 = r17.deeplinkUrl;
        L23:
            if ((r43 & 32) == 0) goto L25;
            Boolean r7 = r17.clickCoordinatesEnabled;
        L27:
            if ((r43 & 64) == 0) goto L29;
            Boolean r8 = r17.adLoadOptimizationEnabled;
        L31:
            if ((r43 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            Boolean r9 = r17.templateHeartbeatCheck;
        L35:
            if ((r43 & 256) == 0) goto L37;
            String r10 = r17.info;
        L39:
            if ((r43 & 512) == 0) goto L41;
            Integer r11 = r17.sleep;
        L43:
            if ((r43 & Segment.SHARE_MINIMUM) == 0) goto L45;
            Integer r12 = r17.errorCode;
        L47:
            if ((r43 & 2048) == 0) goto L49;
            Map r13 = r17.tpat;
        L51:
            if ((r43 & 4096) == 0) goto L53;
            String r14 = r17.vmURL;
        L55:
            if ((r43 & Segment.SIZE) == 0) goto L57;
            String r15 = r17.adMarketId;
        L58:
            String r310 = r15;
            if ((r43 & 16384) == 0) goto L61;
            List r16 = r17.notification;
        L62:
            List r311 = r16;
            if ((r43 & 32768) == 0) goto L65;
            List r110 = r17.loadAdUrls;
        L66:
            List r312 = r110;
            if ((r43 & 65536) == 0) goto L69;
            i r111 = r17.viewAbility;
        L70:
            i r313 = r111;
            if ((r43 & 131072) == 0) goto L73;
            String r112 = r17.templateURL;
        L74:
            String r314 = r112;
            if ((r43 & 262144) == 0) goto L77;
            String r113 = r17.templateType;
        L78:
            String r315 = r113;
            if ((r43 & 524288) == 0) goto L81;
            g r114 = r17.templateSettings;
        L82:
            g r316 = r114;
            if ((r43 & 1048576) == 0) goto L85;
            String r115 = r17.creativeId;
        L86:
            String r317 = r115;
            if ((r43 & 2097152) == 0) goto L89;
            String r116 = r17.advAppId;
        L90:
            String r318 = r116;
            if ((r43 & 4194304) == 0) goto L93;
            Integer r117 = r17.showClose;
        L94:
            Integer r45 = r117;
            if ((r43 & 8388608) == 0) goto L97;
            Integer r118 = r17.showCloseIncentivized;
        L99:
            if ((r43 & 16777216) == 0) goto L101;
            b r1 = r17.adSizeInfo;
        L103:
            return r17.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r310, r311, r312, r313, r314, r315, r316, r317, r318, r45, r118, r1);
        L101:
            r1 = r42;
            goto L103
        L97:
            r118 = r41;
            goto L99
        L93:
            r117 = r40;
            goto L94
        L89:
            r116 = r39;
            goto L90
        L85:
            r115 = r38;
            goto L86
        L81:
            r114 = r37;
            goto L82
        L77:
            r113 = r36;
            goto L78
        L73:
            r112 = r35;
            goto L74
        L69:
            r111 = r34;
            goto L70
        L65:
            r110 = r33;
            goto L66
        L61:
            r16 = r32;
            goto L62
        L57:
            r15 = r31;
            goto L58
        L53:
            r14 = r30;
            goto L55
        L49:
            r13 = r29;
            goto L51
        L45:
            r12 = r28;
            goto L47
        L41:
            r11 = r27;
            goto L43
        L37:
            r10 = r26;
            goto L39
        L33:
            r9 = r25;
            goto L35
        L29:
            r8 = r24;
            goto L31
        L25:
            r7 = r23;
            goto L27
        L21:
            r6 = r22;
            goto L23
        L17:
            r5 = r21;
            goto L19
        L13:
            r4 = r20;
            goto L15
        L9:
            r3 = r19;
            goto L11
        L5:
            r2 = r18;
            goto L7
        }

        @SerialName
        public static /* synthetic */ void getAdLoadOptimizationEnabled$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAdMarketId$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAdSizeInfo$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAdSource$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAdType$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getAdvAppId$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getClickCoordinatesEnabled$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getCreativeId$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getDeeplinkUrl$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getErrorCode$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getExpiry$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getId$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getInfo$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getLoadAdUrls$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getNotification$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getShowClose$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getShowCloseIncentivized$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getSleep$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getTemplateHeartbeatCheck$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getTemplateSettings$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getTemplateType$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getTemplateURL$annotations() {
        }

        @Serializable(with = h.class)
        public static /* synthetic */ void getTpat$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getViewAbility$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getVmURL$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull c r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            boolean r0 = false;
            if (r6.E(r7, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r6.N(r7, 0, z1.a, r5.id);
        L12:
            if (r6.E(r7, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r6.N(r7, 1, z1.a, r5.adType);
        L21:
            if (r6.E(r7, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r6.N(r7, 2, z1.a, r5.adSource);
        L30:
            if (r6.E(r7, 3) == false) goto L33;
        L31:
            boolean r4 = true;
        L36:
            if (r4 == false) goto L39;
            r6.N(r7, 3, p0.a, r5.expiry);
        L39:
            if (r6.E(r7, 4) == false) goto L42;
        L40:
            boolean r8 = true;
        L45:
            if (r8 == false) goto L48;
            r6.N(r7, 4, z1.a, r5.deeplinkUrl);
        L48:
            if (r6.E(r7, 5) == false) goto L51;
        L49:
            boolean r9 = true;
        L54:
            if (r9 == false) goto L57;
            r6.N(r7, 5, kotlinx.serialization.internal.i.a, r5.clickCoordinatesEnabled);
        L57:
            if (r6.E(r7, 6) == false) goto L60;
        L58:
            boolean r10 = true;
        L63:
            if (r10 == false) goto L66;
            r6.N(r7, 6, kotlinx.serialization.internal.i.a, r5.adLoadOptimizationEnabled);
        L66:
            if (r6.E(r7, 7) == false) goto L69;
        L67:
            boolean r11 = true;
        L72:
            if (r11 == false) goto L75;
            r6.N(r7, 7, kotlinx.serialization.internal.i.a, r5.templateHeartbeatCheck);
        L75:
            if (r6.E(r7, 8) == false) goto L78;
        L76:
            boolean r12 = true;
        L81:
            if (r12 == false) goto L84;
            r6.N(r7, 8, z1.a, r5.info);
        L84:
            if (r6.E(r7, 9) == false) goto L87;
        L85:
            boolean r13 = true;
        L90:
            if (r13 == false) goto L93;
            r6.N(r7, 9, p0.a, r5.sleep);
        L93:
            if (r6.E(r7, 10) == false) goto L96;
        L94:
            boolean r14 = true;
        L99:
            if (r14 == false) goto L102;
            r6.N(r7, 10, p0.a, r5.errorCode);
        L102:
            if (r6.E(r7, 11) == false) goto L105;
        L103:
            boolean r15 = true;
        L108:
            if (r15 == false) goto L111;
            r6.N(r7, 11, h.INSTANCE, r5.tpat);
        L111:
            if (r6.E(r7, 12) == false) goto L114;
        L112:
            boolean r16 = true;
        L117:
            if (r16 == false) goto L120;
            r6.N(r7, 12, z1.a, r5.vmURL);
        L120:
            if (r6.E(r7, 13) == false) goto L123;
        L121:
            boolean r17 = true;
        L126:
            if (r17 == false) goto L129;
            r6.N(r7, 13, z1.a, r5.adMarketId);
        L129:
            if (r6.E(r7, 14) == false) goto L132;
        L130:
            boolean r18 = true;
        L135:
            if (r18 == false) goto L138;
            r6.N(r7, 14, new kotlinx.serialization.internal.f(z1.a), r5.notification);
        L138:
            if (r6.E(r7, 15) == false) goto L141;
        L139:
            boolean r19 = true;
        L144:
            if (r19 == false) goto L147;
            r6.N(r7, 15, new kotlinx.serialization.internal.f(z1.a), r5.loadAdUrls);
        L147:
            if (r6.E(r7, 16) == false) goto L150;
        L148:
            boolean r20 = true;
        L153:
            if (r20 == false) goto L156;
            r6.N(r7, 16, i.C0688a.INSTANCE, r5.viewAbility);
        L156:
            if (r6.E(r7, 17) == false) goto L159;
        L157:
            boolean r21 = true;
        L162:
            if (r21 == false) goto L165;
            r6.N(r7, 17, z1.a, r5.templateURL);
        L165:
            if (r6.E(r7, 18) == false) goto L168;
        L166:
            boolean r22 = true;
        L171:
            if (r22 == false) goto L174;
            r6.N(r7, 18, z1.a, r5.templateType);
        L174:
            if (r6.E(r7, 19) == false) goto L177;
        L175:
            boolean r23 = true;
        L180:
            if (r23 == false) goto L183;
            r6.N(r7, 19, g.C0687a.INSTANCE, r5.templateSettings);
        L183:
            if (r6.E(r7, 20) == false) goto L186;
        L184:
            boolean r24 = true;
        L189:
            if (r24 == false) goto L192;
            r6.N(r7, 20, z1.a, r5.creativeId);
        L192:
            if (r6.E(r7, 21) == false) goto L195;
        L193:
            boolean r25 = true;
        L198:
            if (r25 == false) goto L201;
            r6.N(r7, 21, z1.a, r5.advAppId);
        L201:
            if (r6.E(r7, 22) == false) goto L203;
        L202:
            boolean r26 = true;
        L210:
            if (r26 == false) goto L213;
            r6.N(r7, 22, p0.a, r5.showClose);
        L213:
            if (r6.E(r7, 23) == false) goto L215;
        L214:
            boolean r27 = true;
        L222:
            if (r27 == false) goto L225;
            r6.N(r7, 23, p0.a, r5.showCloseIncentivized);
        L225:
            if (r6.E(r7, 24) == false) goto L228;
        L226:
            r0 = true;
        L230:
            if (r0 == false) goto L233;
            r6.N(r7, 24, b.C0682a.INSTANCE, r5.adSizeInfo);
            return;
        L233:
            return;
        L228:
            if (r5.adSizeInfo == null) goto L230;
        L215:
            Integer r28 = r5.showCloseIncentivized;
            if (r28 == null) goto L214;
            if (r28.intValue() != 0) goto L214;
            r27 = false;
            goto L222
        L203:
            Integer r29 = r5.showClose;
            if (r29 == null) goto L202;
            if (r29.intValue() != 0) goto L202;
            r26 = false;
            goto L210
        L195:
            if (r5.advAppId != null) goto L193;
            r25 = false;
            goto L198
        L186:
            if (r5.creativeId != null) goto L184;
            r24 = false;
            goto L189
        L177:
            if (r5.templateSettings != null) goto L175;
            r23 = false;
            goto L180
        L168:
            if (r5.templateType != null) goto L166;
            r22 = false;
            goto L171
        L159:
            if (r5.templateURL != null) goto L157;
            r21 = false;
            goto L162
        L150:
            if (r5.viewAbility != null) goto L148;
            r20 = false;
            goto L153
        L141:
            if (r5.loadAdUrls != null) goto L139;
            r19 = false;
            goto L144
        L132:
            if (r5.notification != null) goto L130;
            r18 = false;
            goto L135
        L123:
            if (r5.adMarketId != null) goto L121;
            r17 = false;
            goto L126
        L114:
            if (r5.vmURL != null) goto L112;
            r16 = false;
            goto L117
        L105:
            if (r5.tpat != null) goto L103;
            r15 = false;
            goto L108
        L96:
            if (r5.errorCode != null) goto L94;
            r14 = false;
            goto L99
        L87:
            if (r5.sleep != null) goto L85;
            r13 = false;
            goto L90
        L78:
            if (r5.info != null) goto L76;
            r12 = false;
            goto L81
        L69:
            if (r5.templateHeartbeatCheck != null) goto L67;
            r11 = false;
            goto L72
        L60:
            if (r5.adLoadOptimizationEnabled != null) goto L58;
            r10 = false;
            goto L63
        L51:
            if (r5.clickCoordinatesEnabled != null) goto L49;
            r9 = false;
            goto L54
        L42:
            if (r5.deeplinkUrl != null) goto L40;
            r8 = false;
            goto L45
        L33:
            if (r5.expiry != null) goto L31;
            r4 = false;
            goto L36
        L24:
            if (r5.adSource != null) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r5.adType != null) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r5.id != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final String component1() {
            return this.id;
        }

        @Nullable
        public final Integer component10() {
            return this.sleep;
        }

        @Nullable
        public final Integer component11() {
            return this.errorCode;
        }

        @Nullable
        public final Map<String, List<String>> component12() {
            return this.tpat;
        }

        @Nullable
        public final String component13() {
            return this.vmURL;
        }

        @Nullable
        public final String component14() {
            return this.adMarketId;
        }

        @Nullable
        public final List<String> component15() {
            return this.notification;
        }

        @Nullable
        public final List<String> component16() {
            return this.loadAdUrls;
        }

        @Nullable
        public final i component17() {
            return this.viewAbility;
        }

        @Nullable
        public final String component18() {
            return this.templateURL;
        }

        @Nullable
        public final String component19() {
            return this.templateType;
        }

        @Nullable
        public final String component2() {
            return this.adType;
        }

        @Nullable
        public final g component20() {
            return this.templateSettings;
        }

        @Nullable
        public final String component21() {
            return this.creativeId;
        }

        @Nullable
        public final String component22() {
            return this.advAppId;
        }

        @Nullable
        public final Integer component23() {
            return this.showClose;
        }

        @Nullable
        public final Integer component24() {
            return this.showCloseIncentivized;
        }

        @Nullable
        public final b component25() {
            return this.adSizeInfo;
        }

        @Nullable
        public final String component3() {
            return this.adSource;
        }

        @Nullable
        public final Integer component4() {
            return this.expiry;
        }

        @Nullable
        public final String component5() {
            return this.deeplinkUrl;
        }

        @Nullable
        public final Boolean component6() {
            return this.clickCoordinatesEnabled;
        }

        @Nullable
        public final Boolean component7() {
            return this.adLoadOptimizationEnabled;
        }

        @Nullable
        public final Boolean component8() {
            return this.templateHeartbeatCheck;
        }

        @Nullable
        public final String component9() {
            return this.info;
        }

        @NotNull
        public final c copy(@Nullable String r28, @Nullable String r29, @Nullable String r30, @Nullable Integer r31, @Nullable String r32, @Nullable Boolean r33, @Nullable Boolean r34, @Nullable Boolean r35, @Nullable String r36, @Nullable Integer r37, @Nullable Integer r38, @Nullable Map<String, ? extends List<String>> r39, @Nullable String r40, @Nullable String r41, @Nullable List<String> r42, @Nullable List<String> r43, @Nullable i r44, @Nullable String r45, @Nullable String r46, @Nullable g r47, @Nullable String r48, @Nullable String r49, @Nullable Integer r50, @Nullable Integer r51, @Nullable b r52) {
            return new c(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (Intrinsics.c(this.id, r6.id) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.adType, r6.adType) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.adSource, r6.adSource) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.expiry, r6.expiry) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.deeplinkUrl, r6.deeplinkUrl) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.clickCoordinatesEnabled, r6.clickCoordinatesEnabled) == true) goto L27;
            return false;
        L27:
            if (Intrinsics.c(this.adLoadOptimizationEnabled, r6.adLoadOptimizationEnabled) == true) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.templateHeartbeatCheck, r6.templateHeartbeatCheck) == true) goto L33;
            return false;
        L33:
            if (Intrinsics.c(this.info, r6.info) == true) goto L36;
            return false;
        L36:
            if (Intrinsics.c(this.sleep, r6.sleep) == true) goto L39;
            return false;
        L39:
            if (Intrinsics.c(this.errorCode, r6.errorCode) == true) goto L42;
            return false;
        L42:
            if (Intrinsics.c(this.tpat, r6.tpat) == true) goto L45;
            return false;
        L45:
            if (Intrinsics.c(this.vmURL, r6.vmURL) == true) goto L48;
            return false;
        L48:
            if (Intrinsics.c(this.adMarketId, r6.adMarketId) == true) goto L51;
            return false;
        L51:
            if (Intrinsics.c(this.notification, r6.notification) == true) goto L54;
            return false;
        L54:
            if (Intrinsics.c(this.loadAdUrls, r6.loadAdUrls) == true) goto L57;
            return false;
        L57:
            if (Intrinsics.c(this.viewAbility, r6.viewAbility) == true) goto L60;
            return false;
        L60:
            if (Intrinsics.c(this.templateURL, r6.templateURL) == true) goto L63;
            return false;
        L63:
            if (Intrinsics.c(this.templateType, r6.templateType) == true) goto L66;
            return false;
        L66:
            if (Intrinsics.c(this.templateSettings, r6.templateSettings) == true) goto L69;
            return false;
        L69:
            if (Intrinsics.c(this.creativeId, r6.creativeId) == true) goto L72;
            return false;
        L72:
            if (Intrinsics.c(this.advAppId, r6.advAppId) == true) goto L75;
            return false;
        L75:
            if (Intrinsics.c(this.showClose, r6.showClose) == true) goto L78;
            return false;
        L78:
            if (Intrinsics.c(this.showCloseIncentivized, r6.showCloseIncentivized) == true) goto L81;
            return false;
        L81:
            if (Intrinsics.c(this.adSizeInfo, r6.adSizeInfo) == true) goto L83;
            return false;
        L83:
            return true;
        }

        @Nullable
        public final Boolean getAdLoadOptimizationEnabled() {
            return this.adLoadOptimizationEnabled;
        }

        @Nullable
        public final String getAdMarketId() {
            return this.adMarketId;
        }

        @Nullable
        public final b getAdSizeInfo() {
            return this.adSizeInfo;
        }

        @Nullable
        public final String getAdSource() {
            return this.adSource;
        }

        @Nullable
        public final String getAdType() {
            return this.adType;
        }

        @Nullable
        public final String getAdvAppId() {
            return this.advAppId;
        }

        @Nullable
        public final Boolean getClickCoordinatesEnabled() {
            return this.clickCoordinatesEnabled;
        }

        @Nullable
        public final String getCreativeId() {
            return this.creativeId;
        }

        @Nullable
        public final String getDeeplinkUrl() {
            return this.deeplinkUrl;
        }

        @Nullable
        public final Integer getErrorCode() {
            return this.errorCode;
        }

        @Nullable
        public final Integer getExpiry() {
            return this.expiry;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getInfo() {
            return this.info;
        }

        @Nullable
        public final List<String> getLoadAdUrls() {
            return this.loadAdUrls;
        }

        @Nullable
        public final List<String> getNotification() {
            return this.notification;
        }

        @Nullable
        public final Integer getShowClose() {
            return this.showClose;
        }

        @Nullable
        public final Integer getShowCloseIncentivized() {
            return this.showCloseIncentivized;
        }

        @Nullable
        public final Integer getSleep() {
            return this.sleep;
        }

        @Nullable
        public final Boolean getTemplateHeartbeatCheck() {
            return this.templateHeartbeatCheck;
        }

        @Nullable
        public final g getTemplateSettings() {
            return this.templateSettings;
        }

        @Nullable
        public final String getTemplateType() {
            return this.templateType;
        }

        @Nullable
        public final String getTemplateURL() {
            return this.templateURL;
        }

        @Nullable
        public final Map<String, List<String>> getTpat() {
            return this.tpat;
        }

        @Nullable
        public final i getViewAbility() {
            return this.viewAbility;
        }

        @Nullable
        public final String getVmURL() {
            return this.vmURL;
        }

        public int hashCode() {
            String r0 = this.id;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.adType;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            String r7 = this.adSource;
            if (r7 != null) goto L13;
            int r8 = 0;
        L14:
            int r9 = (r6 + r8) * 31;
            Integer r10 = this.expiry;
            if (r10 != null) goto L17;
            int r11 = 0;
        L18:
            int r12 = (r9 + r11) * 31;
            String r13 = this.deeplinkUrl;
            if (r13 != null) goto L21;
            int r14 = 0;
        L22:
            int r15 = (r12 + r14) * 31;
            Boolean r16 = this.clickCoordinatesEnabled;
            if (r16 != null) goto L25;
            int r17 = 0;
        L26:
            int r18 = (r15 + r17) * 31;
            Boolean r19 = this.adLoadOptimizationEnabled;
            if (r19 != null) goto L29;
            int r20 = 0;
        L30:
            int r21 = (r18 + r20) * 31;
            Boolean r22 = this.templateHeartbeatCheck;
            if (r22 != null) goto L33;
            int r23 = 0;
        L34:
            int r24 = (r21 + r23) * 31;
            String r25 = this.info;
            if (r25 != null) goto L37;
            int r26 = 0;
        L38:
            int r27 = (r24 + r26) * 31;
            Integer r28 = this.sleep;
            if (r28 != null) goto L41;
            int r29 = 0;
        L42:
            int r30 = (r27 + r29) * 31;
            Integer r31 = this.errorCode;
            if (r31 != null) goto L45;
            int r32 = 0;
        L46:
            int r33 = (r30 + r32) * 31;
            Map<String, List<String>> r34 = this.tpat;
            if (r34 != null) goto L49;
            int r35 = 0;
        L50:
            int r36 = (r33 + r35) * 31;
            String r37 = this.vmURL;
            if (r37 != null) goto L53;
            int r38 = 0;
        L54:
            int r39 = (r36 + r38) * 31;
            String r40 = this.adMarketId;
            if (r40 != null) goto L57;
            int r41 = 0;
        L58:
            int r42 = (r39 + r41) * 31;
            List<String> r43 = this.notification;
            if (r43 != null) goto L61;
            int r44 = 0;
        L62:
            int r45 = (r42 + r44) * 31;
            List<String> r46 = this.loadAdUrls;
            if (r46 != null) goto L65;
            int r47 = 0;
        L66:
            int r48 = (r45 + r47) * 31;
            i r49 = this.viewAbility;
            if (r49 != null) goto L69;
            int r50 = 0;
        L70:
            int r51 = (r48 + r50) * 31;
            String r52 = this.templateURL;
            if (r52 != null) goto L73;
            int r53 = 0;
        L74:
            int r54 = (r51 + r53) * 31;
            String r55 = this.templateType;
            if (r55 != null) goto L77;
            int r56 = 0;
        L78:
            int r57 = (r54 + r56) * 31;
            g r58 = this.templateSettings;
            if (r58 != null) goto L81;
            int r59 = 0;
        L82:
            int r60 = (r57 + r59) * 31;
            String r61 = this.creativeId;
            if (r61 != null) goto L85;
            int r62 = 0;
        L86:
            int r63 = (r60 + r62) * 31;
            String r64 = this.advAppId;
            if (r64 != null) goto L89;
            int r65 = 0;
        L90:
            int r66 = (r63 + r65) * 31;
            Integer r67 = this.showClose;
            if (r67 != null) goto L93;
            int r68 = 0;
        L94:
            int r69 = (r66 + r68) * 31;
            Integer r70 = this.showCloseIncentivized;
            if (r70 != null) goto L97;
            int r71 = 0;
        L98:
            int r72 = (r69 + r71) * 31;
            b r73 = this.adSizeInfo;
            if (r73 == null) goto L103;
            r1 = r73.hashCode();
        L103:
            return r72 + r1;
        L97:
            r71 = r70.hashCode();
            goto L98
        L93:
            r68 = r67.hashCode();
            goto L94
        L89:
            r65 = r64.hashCode();
            goto L90
        L85:
            r62 = r61.hashCode();
            goto L86
        L81:
            r59 = r58.hashCode();
            goto L82
        L77:
            r56 = r55.hashCode();
            goto L78
        L73:
            r53 = r52.hashCode();
            goto L74
        L69:
            r50 = r49.hashCode();
            goto L70
        L65:
            r47 = r46.hashCode();
            goto L66
        L61:
            r44 = r43.hashCode();
            goto L62
        L57:
            r41 = r40.hashCode();
            goto L58
        L53:
            r38 = r37.hashCode();
            goto L54
        L49:
            r35 = r34.hashCode();
            goto L50
        L45:
            r32 = r31.hashCode();
            goto L46
        L41:
            r29 = r28.hashCode();
            goto L42
        L37:
            r26 = r25.hashCode();
            goto L38
        L33:
            r23 = r22.hashCode();
            goto L34
        L29:
            r20 = r19.hashCode();
            goto L30
        L25:
            r17 = r16.hashCode();
            goto L26
        L21:
            r14 = r13.hashCode();
            goto L22
        L17:
            r11 = r10.hashCode();
            goto L18
        L13:
            r8 = r7.hashCode();
            goto L14
        L9:
            r5 = r4.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "AdUnit(id=" + this.id + ", adType=" + this.adType + ", adSource=" + this.adSource + ", expiry=" + this.expiry + ", deeplinkUrl=" + this.deeplinkUrl + ", clickCoordinatesEnabled=" + this.clickCoordinatesEnabled + ", adLoadOptimizationEnabled=" + this.adLoadOptimizationEnabled + ", templateHeartbeatCheck=" + this.templateHeartbeatCheck + ", info=" + this.info + ", sleep=" + this.sleep + ", errorCode=" + this.errorCode + ", tpat=" + this.tpat + ", vmURL=" + this.vmURL + ", adMarketId=" + this.adMarketId + ", notification=" + this.notification + ", loadAdUrls=" + this.loadAdUrls + ", viewAbility=" + this.viewAbility + ", templateURL=" + this.templateURL + ", templateType=" + this.templateType + ", templateSettings=" + this.templateSettings + ", creativeId=" + this.creativeId + ", advAppId=" + this.advAppId + ", showClose=" + this.showClose + ", showCloseIncentivized=" + this.showCloseIncentivized + ", adSizeInfo=" + this.adSizeInfo + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final String extension;

        @Nullable
        private final Boolean required;

        @Nullable
        private final String url;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$d$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0685a implements g0<d> {

            @NotNull
            public static final C0685a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                C0685a r0 = new C0685a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.CacheableReplacement", r0, 3);
                r1.l(RemoteMessageConst.Notification.URL, true);
                r1.l("extension", true);
                r1.l("required", true);
                descriptor = r1;
            }

            private C0685a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(kotlinx.serialization.internal.i.a)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public d deserialize(@NotNull kotlinx.serialization.encoding.e r12) {
                Intrinsics.checkNotNullParameter(r12, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r13 = r12.b(r0);
                Object r2 = null;
                if (r13.m() == false) goto L5;
                z1 r1 = z1.a;
                Object r4 = r13.l(r0, 0, r1, null);
                Object r3 = r13.l(r0, 1, r1, null);
                Object r5 = r13.l(r0, 2, kotlinx.serialization.internal.i.a, null);
                Object r6 = r4;
                int r7 = 7;
            L19:
                r13.c(r0);
                return new d(r7, (String) r6, (String) r3, (Boolean) r5, null);
            L5:
                r3 = null;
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
                r2 = r13.l(r0, 0, z1.a, r2);
                r9 = r9 | 1;
                goto L6
            L10:
                if (r11 != 1) goto L11;
                r3 = r13.l(r0, 1, z1.a, r3);
                r9 = r9 | 2;
                goto L6
            L11:
                if (r11 != 2) goto L14;
                r8 = r13.l(r0, 2, kotlinx.serialization.internal.i.a, r8);
                r9 = r9 | 4;
                goto L6
            L14:
                throw new UnknownFieldException(r11);
            L18:
                r6 = r2;
                r5 = r8;
                r7 = r9;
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

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                d.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (d) r2);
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
            public final kotlinx.serialization.c<d> serializer() {
                return C0685a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        public d() {
            this(null, null, null, 7, null);
        }

        @Deprecated
        public /* synthetic */ d(int r2, String r3, String r4, Boolean r5, u1 r6) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, C0685a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.url = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.extension = null;
        L14:
            if ((r2 & 4) != 0) goto L16;
            this.required = null;
            return;
        L16:
            this.required = r5;
            return;
        L12:
            this.extension = r4;
            goto L14
        L8:
            this.url = r3;
            goto L10
        }

        public d(@Nullable String r1, @Nullable String r2, @Nullable Boolean r3) {
            this.url = r1;
            this.extension = r2;
            this.required = r3;
        }

        public /* synthetic */ d(String r2, String r3, Boolean r4, int r5, DefaultConstructorMarker r6) {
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

        public static /* synthetic */ d copy$default(d r0, String r1, String r2, Boolean r3, int r4, Object r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = r0.url;
        L6:
            if ((r4 & 2) == 0) goto L9;
            r2 = r0.extension;
        L9:
            if ((r4 & 4) == 0) goto L12;
            r3 = r0.required;
        L12:
            return r0.copy(r1, r2, r3);
        }

        @JvmStatic
        public static final void write$Self(@NotNull d r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
            Intrinsics.checkNotNullParameter(r4, "self");
            Intrinsics.checkNotNullParameter(r5, "output");
            Intrinsics.checkNotNullParameter(r6, "serialDesc");
            boolean r0 = false;
            if (r5.E(r6, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r5.N(r6, 0, z1.a, r4.url);
        L12:
            if (r5.E(r6, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r5.N(r6, 1, z1.a, r4.extension);
        L21:
            if (r5.E(r6, 2) == false) goto L24;
        L22:
            r0 = true;
        L26:
            if (r0 == false) goto L29;
            r5.N(r6, 2, kotlinx.serialization.internal.i.a, r4.required);
            return;
        L29:
            return;
        L24:
            if (r4.required == null) goto L26;
        L15:
            if (r4.extension != null) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r4.url != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final String component1() {
            return this.url;
        }

        @Nullable
        public final String component2() {
            return this.extension;
        }

        @Nullable
        public final Boolean component3() {
            return this.required;
        }

        @NotNull
        public final d copy(@Nullable String r2, @Nullable String r3, @Nullable Boolean r4) {
            return new d(r2, r3, r4);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof d) == true) goto L8;
            return false;
        L8:
            d r6 = (d) r5;
            if (Intrinsics.c(this.url, r6.url) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.extension, r6.extension) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.required, r6.required) == true) goto L17;
            return false;
        L17:
            return true;
        }

        @Nullable
        public final String getExtension() {
            return this.extension;
        }

        @Nullable
        public final Boolean getRequired() {
            return this.required;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String r0 = this.url;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.extension;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            Boolean r7 = this.required;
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
            return "CacheableReplacement(url=" + this.url + ", extension=" + this.extension + ", required=" + this.required + ')';
        }
    }

    @Metadata
    public static final class e {
        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<a> serializer() {
            return C0681a.INSTANCE;
        }
    }

    @Metadata
    @Serializable
    public static final class f {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final c adMarkup;

        @Nullable
        private final String placementReferenceId;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$f$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0686a implements g0<f> {

            @NotNull
            public static final C0686a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                C0686a r0 = new C0686a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.PlacementAdUnit", r0, 2);
                r1.l("placement_reference_id", true);
                r1.l("ad_markup", true);
                descriptor = r1;
            }

            private C0686a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(z1.a), kotlinx.serialization.builtins.a.t(c.C0684a.INSTANCE)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public f deserialize(@NotNull kotlinx.serialization.encoding.e r11) {
                Intrinsics.checkNotNullParameter(r11, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r12 = r11.b(r0);
                u1 r2 = null;
                if (r12.m() == false) goto L5;
                Object r1 = r12.l(r0, 0, z1.a, null);
                Object r3 = r12.l(r0, 1, c.C0684a.INSTANCE, null);
                int r4 = 3;
            L17:
                r12.c(r0);
                return new f(r4, (String) r1, (c) r3, r2);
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
                r1 = r12.l(r0, 0, z1.a, r1);
                r6 = r6 | 1;
                goto L6
            L10:
                if (r8 != 1) goto L13;
                r5 = r12.l(r0, 1, c.C0684a.INSTANCE, r5);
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

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull f r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                f.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (f) r2);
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
            public final kotlinx.serialization.c<f> serializer() {
                return C0686a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ f(int r2, @SerialName String r3, @SerialName c r4, u1 r5) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, C0686a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.placementReferenceId = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.adMarkup = null;
            return;
        L12:
            this.adMarkup = r4;
            return;
        L8:
            this.placementReferenceId = r3;
            goto L10
        }

        public f(@Nullable String r1, @Nullable c r2) {
            this.placementReferenceId = r1;
            this.adMarkup = r2;
        }

        public /* synthetic */ f(String r2, c r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = null;
        L8:
            this(r2, r3);
        }

        public static /* synthetic */ f copy$default(f r0, String r1, c r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.placementReferenceId;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.adMarkup;
        L9:
            return r0.copy(r1, r2);
        }

        @SerialName
        public static /* synthetic */ void getAdMarkup$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getPlacementReferenceId$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull f r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
            Intrinsics.checkNotNullParameter(r4, "self");
            Intrinsics.checkNotNullParameter(r5, "output");
            Intrinsics.checkNotNullParameter(r6, "serialDesc");
            boolean r0 = false;
            if (r5.E(r6, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r5.N(r6, 0, z1.a, r4.placementReferenceId);
        L12:
            if (r5.E(r6, 1) == false) goto L15;
        L13:
            r0 = true;
        L17:
            if (r0 == false) goto L20;
            r5.N(r6, 1, c.C0684a.INSTANCE, r4.adMarkup);
            return;
        L20:
            return;
        L15:
            if (r4.adMarkup == null) goto L17;
        L6:
            if (r4.placementReferenceId != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final String component1() {
            return this.placementReferenceId;
        }

        @Nullable
        public final c component2() {
            return this.adMarkup;
        }

        @NotNull
        public final f copy(@Nullable String r2, @Nullable c r3) {
            return new f(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof f) == true) goto L8;
            return false;
        L8:
            f r6 = (f) r5;
            if (Intrinsics.c(this.placementReferenceId, r6.placementReferenceId) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.adMarkup, r6.adMarkup) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final c getAdMarkup() {
            return this.adMarkup;
        }

        @Nullable
        public final String getPlacementReferenceId() {
            return this.placementReferenceId;
        }

        public int hashCode() {
            String r0 = this.placementReferenceId;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            c r4 = this.adMarkup;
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
            return "PlacementAdUnit(placementReferenceId=" + this.placementReferenceId + ", adMarkup=" + this.adMarkup + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class g {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final Map<String, d> cacheableReplacements;

        @Nullable
        private final Map<String, String> normalReplacements;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$g$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0687a implements g0<g> {

            @NotNull
            public static final C0687a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                C0687a r0 = new C0687a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.TemplateSettings", r0, 2);
                r1.l("normal_replacements", true);
                r1.l("cacheable_replacements", true);
                descriptor = r1;
            }

            private C0687a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r2 = z1.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(new t0(r2, r2)), kotlinx.serialization.builtins.a.t(new t0(r2, d.C0685a.INSTANCE))};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public g deserialize(@NotNull kotlinx.serialization.encoding.e r12) {
                Intrinsics.checkNotNullParameter(r12, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r13 = r12.b(r0);
                u1 r2 = null;
                if (r13.m() == false) goto L5;
                z1 r5 = z1.a;
                Object r1 = r13.l(r0, 0, new t0(r5, r5), null);
                Object r3 = r13.l(r0, 1, new t0(r5, d.C0685a.INSTANCE), null);
                int r4 = 3;
            L17:
                r13.c(r0);
                return new g(r4, (Map) r1, (Map) r3, r2);
            L5:
                r1 = null;
                Object r6 = null;
                int r7 = 0;
                boolean r8 = true;
            L6:
                if (r8 == false) goto L16;
                int r9 = r13.S(r0);
                if (r9 != (-1)) goto L9;
                r8 = false;
                goto L6
            L9:
                if (r9 != 0) goto L10;
                z1 r10 = z1.a;
                r1 = r13.l(r0, 0, new t0(r10, r10), r1);
                r7 = r7 | 1;
                goto L6
            L10:
                if (r9 != 1) goto L13;
                r6 = r13.l(r0, 1, new t0(z1.a, d.C0685a.INSTANCE), r6);
                r7 = r7 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r9);
            L16:
                r3 = r6;
                r4 = r7;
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

            public void serialize(@NotNull kotlinx.serialization.encoding.f r2, @NotNull g r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                g.write$Self(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                serialize(r1, (g) r2);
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
            public final kotlinx.serialization.c<g> serializer() {
                return C0687a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ g(int r2, @SerialName Map r3, @SerialName Map r4, u1 r5) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, C0687a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.normalReplacements = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.cacheableReplacements = null;
            return;
        L12:
            this.cacheableReplacements = r4;
            return;
        L8:
            this.normalReplacements = r3;
            goto L10
        }

        public g(@Nullable Map<String, String> r1, @Nullable Map<String, d> r2) {
            this.normalReplacements = r1;
            this.cacheableReplacements = r2;
        }

        public /* synthetic */ g(Map r2, Map r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = null;
        L8:
            this(r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ g copy$default(g r0, Map r1, Map r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.normalReplacements;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.cacheableReplacements;
        L9:
            return r0.copy(r1, r2);
        }

        @SerialName
        public static /* synthetic */ void getCacheableReplacements$annotations() {
        }

        @SerialName
        public static /* synthetic */ void getNormalReplacements$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull g r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
            Intrinsics.checkNotNullParameter(r4, "self");
            Intrinsics.checkNotNullParameter(r5, "output");
            Intrinsics.checkNotNullParameter(r6, "serialDesc");
            boolean r0 = false;
            if (r5.E(r6, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            z1 r3 = z1.a;
            r5.N(r6, 0, new t0(r3, r3), r4.normalReplacements);
        L12:
            if (r5.E(r6, 1) == false) goto L15;
        L13:
            r0 = true;
        L17:
            if (r0 == false) goto L20;
            r5.N(r6, 1, new t0(z1.a, d.C0685a.INSTANCE), r4.cacheableReplacements);
            return;
        L20:
            return;
        L15:
            if (r4.cacheableReplacements == null) goto L17;
        L6:
            if (r4.normalReplacements != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final Map<String, String> component1() {
            return this.normalReplacements;
        }

        @Nullable
        public final Map<String, d> component2() {
            return this.cacheableReplacements;
        }

        @NotNull
        public final g copy(@Nullable Map<String, String> r2, @Nullable Map<String, d> r3) {
            return new g(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof g) == true) goto L8;
            return false;
        L8:
            g r6 = (g) r5;
            if (Intrinsics.c(this.normalReplacements, r6.normalReplacements) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.cacheableReplacements, r6.cacheableReplacements) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final Map<String, d> getCacheableReplacements() {
            return this.cacheableReplacements;
        }

        @Nullable
        public final Map<String, String> getNormalReplacements() {
            return this.normalReplacements;
        }

        public int hashCode() {
            Map<String, String> r0 = this.normalReplacements;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            Map<String, d> r4 = this.cacheableReplacements;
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
            return "TemplateSettings(normalReplacements=" + this.normalReplacements + ", cacheableReplacements=" + this.cacheableReplacements + ')';
        }
    }

    @Metadata
    public static final class h extends v<Map<String, ? extends List<? extends String>>> {

        @NotNull
        public static final h INSTANCE = null;

        static {
            INSTANCE = new h();
        }

        private h() {
            d0 r0 = d0.a;
            super(kotlinx.serialization.builtins.a.k(kotlinx.serialization.builtins.a.H(r0), kotlinx.serialization.builtins.a.h(kotlinx.serialization.builtins.a.H(r0))));
        }

        @Override // kotlinx.serialization.json.v
        @NotNull
        protected kotlinx.serialization.json.g transformDeserialize(@NotNull kotlinx.serialization.json.g r5) {
            Intrinsics.checkNotNullParameter(r5, "element");
            JsonObject r6 = kotlinx.serialization.json.i.k(r5);
            LinkedHashMap r0 = new LinkedHashMap();
            Iterator<Map.Entry<String, kotlinx.serialization.json.g>> r7 = r6.entrySet().iterator();
        L4:
            if (r7.hasNext() == false) goto L9;
            Map.Entry<String, kotlinx.serialization.json.g> r1 = r7.next();
            if (Intrinsics.c(r1.getKey(), "moat") == true) goto L4;
            r0.put(r1.getKey(), r1.getValue());
            goto L4
        L9:
            return new JsonObject(r0);
        }
    }

    @Metadata
    @Serializable
    public static final class i {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final j om;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$i$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0688a implements g0<i> {

            @NotNull
            public static final C0688a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                C0688a r0 = new C0688a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.ViewAbility", r0, 1);
                r1.l("om", true);
                descriptor = r1;
            }

            private C0688a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(j.C0689a.INSTANCE)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public i deserialize(@NotNull kotlinx.serialization.encoding.e r9) {
                Intrinsics.checkNotNullParameter(r9, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r10 = r9.b(r0);
                u1 r2 = null;
                int r3 = 1;
                if (r10.m() == false) goto L5;
                Object r1 = r10.l(r0, 0, j.C0689a.INSTANCE, null);
            L15:
                r10.c(r0);
                return new i(r3, (j) r1, r2);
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
                r1 = r10.l(r0, 0, j.C0689a.INSTANCE, r1);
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
                return C0688a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ i(int r2, j r3, u1 r4) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, C0688a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.om = null;
            return;
        L8:
            this.om = r3;
        }

        public i(@Nullable j r1) {
            this.om = r1;
        }

        public /* synthetic */ i(j r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = null;
        L5:
            this(r1);
        }

        public static /* synthetic */ i copy$default(i r0, j r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.om;
        L6:
            return r0.copy(r1);
        }

        @JvmStatic
        public static final void write$Self(@NotNull i r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
            Intrinsics.checkNotNullParameter(r3, "self");
            Intrinsics.checkNotNullParameter(r4, "output");
            Intrinsics.checkNotNullParameter(r5, "serialDesc");
            boolean r2 = true;
            if (r4.E(r5, 0) == false) goto L6;
        L9:
            if (r2 == false) goto L12;
            r4.N(r5, 0, j.C0689a.INSTANCE, r3.om);
            return;
        L12:
            return;
        L6:
            if (r3.om != null) goto L9;
            r2 = false;
            goto L9
        }

        @Nullable
        public final j component1() {
            return this.om;
        }

        @NotNull
        public final i copy(@Nullable j r2) {
            return new i(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof i) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.om, ((i) r4).om) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @Nullable
        public final j getOm() {
            return this.om;
        }

        public int hashCode() {
            j r0 = this.om;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewAbility(om=" + this.om + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class j {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final String extraVast;

        @Nullable
        private final Boolean isEnabled;

        /* JADX INFO: renamed from: com.vungle.ads.internal.model.a$j$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0689a implements g0<j> {

            @NotNull
            public static final C0689a INSTANCE = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f descriptor = null;

            static {
                C0689a r0 = new C0689a();
                INSTANCE = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.ViewAbilityInfo", r0, 2);
                r1.l("is_enabled", true);
                r1.l("extra_vast", true);
                descriptor = r1;
            }

            private C0689a() {
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(kotlinx.serialization.internal.i.a), kotlinx.serialization.builtins.a.t(z1.a)};
            }

            @Override // kotlinx.serialization.b
            @NotNull
            public j deserialize(@NotNull kotlinx.serialization.encoding.e r11) {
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
                return new j(r4, (Boolean) r1, (String) r3, r2);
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
                return C0689a.INSTANCE;
            }
        }

        static {
            Companion = new b(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public j() {
            Object[] r0 = 0 == true ? 1 : 0;
            this(null, r0, 3, 0 == true ? 1 : 0);
        }

        @Deprecated
        public /* synthetic */ j(int r2, @SerialName Boolean r3, @SerialName String r4, u1 r5) {
            if ((r2 & 0) == 0) goto L6;
            k1.a(r2, 0, C0689a.INSTANCE.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            this.isEnabled = null;
        L10:
            if ((r2 & 2) != 0) goto L12;
            this.extraVast = null;
            return;
        L12:
            this.extraVast = r4;
            return;
        L8:
            this.isEnabled = r3;
            goto L10
        }

        public j(@Nullable Boolean r1, @Nullable String r2) {
            this.isEnabled = r1;
            this.extraVast = r2;
        }

        public /* synthetic */ j(Boolean r2, String r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = null;
        L8:
            this(r2, r3);
        }

        public static /* synthetic */ j copy$default(j r0, Boolean r1, String r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.isEnabled;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.extraVast;
        L9:
            return r0.copy(r1, r2);
        }

        @SerialName
        public static /* synthetic */ void getExtraVast$annotations() {
        }

        @SerialName
        public static /* synthetic */ void isEnabled$annotations() {
        }

        @JvmStatic
        public static final void write$Self(@NotNull j r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
            Intrinsics.checkNotNullParameter(r4, "self");
            Intrinsics.checkNotNullParameter(r5, "output");
            Intrinsics.checkNotNullParameter(r6, "serialDesc");
            boolean r0 = false;
            if (r5.E(r6, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r5.N(r6, 0, kotlinx.serialization.internal.i.a, r4.isEnabled);
        L12:
            if (r5.E(r6, 1) == false) goto L15;
        L13:
            r0 = true;
        L17:
            if (r0 == false) goto L20;
            r5.N(r6, 1, z1.a, r4.extraVast);
            return;
        L20:
            return;
        L15:
            if (r4.extraVast == null) goto L17;
        L6:
            if (r4.isEnabled != null) goto L4;
            r1 = false;
            goto L9
        }

        @Nullable
        public final Boolean component1() {
            return this.isEnabled;
        }

        @Nullable
        public final String component2() {
            return this.extraVast;
        }

        @NotNull
        public final j copy(@Nullable Boolean r2, @Nullable String r3) {
            return new j(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof j) == true) goto L8;
            return false;
        L8:
            j r6 = (j) r5;
            if (Intrinsics.c(this.isEnabled, r6.isEnabled) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.extraVast, r6.extraVast) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final String getExtraVast() {
            return this.extraVast;
        }

        public int hashCode() {
            Boolean r0 = this.isEnabled;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            String r4 = this.extraVast;
            if (r4 == null) goto L11;
            r1 = r4.hashCode();
        L11:
            return r3 + r1;
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @Nullable
        public final Boolean isEnabled() {
            return this.isEnabled;
        }

        @NotNull
        public String toString() {
            return "ViewAbilityInfo(isEnabled=" + this.isEnabled + ", extraVast=" + this.extraVast + ')';
        }
    }

    @Metadata
    public static final class k<T> implements Comparator {
        public k() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Boolean.valueOf(((AdAsset) r2).isRequired()), Boolean.valueOf(((AdAsset) r1).isRequired()));
        }
    }

    static {
        Companion = new e(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    @Deprecated
    public /* synthetic */ a(int r3, @SerialName List r4, @SerialName com.vungle.ads.internal.model.e r5, @Contextual ConcurrentHashMap r6, @VisibleForTesting Map r7, boolean r8, u1 r9) {
        if ((r3 & 0) == 0) goto L6;
        k1.a(r3, 0, C0681a.INSTANCE.getDescriptor());
    L6:
        if ((r3 & 1) != 0) goto L8;
        this.ads = null;
    L10:
        if ((r3 & 2) != 0) goto L12;
        this.config = null;
    L14:
        if ((r3 & 4) != 0) goto L16;
        this.mraidFiles = new ConcurrentHashMap();
    L18:
        if ((r3 & 8) != 0) goto L20;
        this.incentivizedTextSettings = new HashMap();
    L22:
        if ((r3 & 16) != 0) goto L24;
        this.assetsFullyDownloaded = false;
    L25:
        this.adConfig = null;
        this.assetDirectory = null;
        return;
    L24:
        this.assetsFullyDownloaded = r8;
        goto L25
    L20:
        this.incentivizedTextSettings = r7;
        goto L22
    L16:
        this.mraidFiles = r6;
        goto L18
    L12:
        this.config = r5;
        goto L14
    L8:
        this.ads = r4;
        goto L10
    }

    public a(@Nullable List<f> r1, @Nullable com.vungle.ads.internal.model.e r2) {
        this.ads = r1;
        this.config = r2;
        this.mraidFiles = new ConcurrentHashMap();
        this.incentivizedTextSettings = new HashMap();
    }

    public /* synthetic */ a(List r2, com.vungle.ads.internal.model.e r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3);
    }

    private final String complexReplace(String r2, String r3, String r4) {
        String r5 = Pattern.quote(r3);
        Intrinsics.checkNotNullExpressionValue(r5, "quote(oldValue)");
        return new Regex(r5).replace(r2, valueOrEmpty(r4));
    }

    private final f getAd() {
        List<f> r0 = this.ads;
        if (r0 != null) goto L5;
        return null;
    L5:
        if ((!r0.isEmpty()) == true) goto L7;
        return null;
    L7:
        return r0.get(0);
    }

    @Transient
    public static /* synthetic */ void getAdConfig$annotations() {
    }

    private final c getAdMarkup() {
        f r0 = getAd();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getAdMarkup();
    }

    @SerialName
    private static /* synthetic */ void getAds$annotations() {
    }

    @Transient
    public static /* synthetic */ void getAssetDirectory$annotations() {
    }

    @SerialName
    private static /* synthetic */ void getConfig$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getIncentivizedTextSettings$annotations() {
    }

    @Contextual
    private static /* synthetic */ void getMraidFiles$annotations() {
    }

    public static /* synthetic */ List getTpatUrls$default(a r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = null;
    L9:
        return r1.getTpatUrls(r2, r3, r4);
    }

    private final String valueOrEmpty(String r1) {
        if (r1 != null) goto L5;
        return "";
    L5:
        return r1;
    }

    @JvmStatic
    public static final void write$Self(@NotNull a r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.N(r10, 0, new kotlinx.serialization.internal.f(f.C0686a.INSTANCE), r8.ads);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.N(r10, 1, com.vungle.ads.internal.model.e.a.INSTANCE, r8.config);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        kotlin.reflect.c r4 = z.b(ConcurrentHashMap.class);
        z1 r7 = z1.a;
        r9.h0(r10, 2, new ContextualSerializer(r4, null, new kotlinx.serialization.c[]{r7, r7}), r8.mraidFiles);
    L30:
        if (r9.E(r10, 3) == false) goto L33;
    L31:
        boolean r5 = true;
    L36:
        if (r5 == false) goto L39;
        z1 r6 = z1.a;
        r9.h0(r10, 3, new t0(r6, r6), r8.incentivizedTextSettings);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        r0 = true;
    L44:
        if (r0 == false) goto L47;
        r9.B(r10, 4, r8.assetsFullyDownloaded);
        return;
    L47:
        return;
    L42:
        if (r8.assetsFullyDownloaded == false) goto L44;
    L33:
        if (Intrinsics.c(r8.incentivizedTextSettings, new HashMap()) == false) goto L31;
        r5 = false;
        goto L36
    L24:
        if (Intrinsics.c(r8.mraidFiles, new ConcurrentHashMap()) == false) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r8.config != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.ads != null) goto L4;
        r1 = false;
        goto L9
    }

    public final int adHeight() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L9;
        b r1 = r0.getAdSizeInfo();
        if (r1 == null) goto L9;
        Integer r2 = r1.getHeight();
        if (r2 == null) goto L9;
        return r2.intValue();
    L9:
        return 0;
    }

    public final boolean adLoadOptimizationEnabled() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L7;
        Boolean r1 = r0.getAdLoadOptimizationEnabled();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return true;
    }

    @Nullable
    public final c adUnit() {
        return getAdMarkup();
    }

    public final int adWidth() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L9;
        b r1 = r0.getAdSizeInfo();
        if (r1 == null) goto L9;
        Integer r2 = r1.getWidth();
        if (r2 == null) goto L9;
        return r2.intValue();
    L9:
        return 0;
    }

    @Nullable
    public final String advAppId() {
        c r0 = getAdMarkup();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getAdvAppId();
    }

    @Nullable
    public final com.vungle.ads.internal.model.e configExt() {
        return this.config;
    }

    @NotNull
    public final JsonObject createMRAIDArgs() {
        Map<String, String> r0 = getMRAIDArgsInMap();
        q r1 = new q();
        Iterator<Map.Entry<String, String>> r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L7;
        Map.Entry<String, String> r3 = r2.next();
        kotlinx.serialization.json.h.c(r1, r3.getKey(), r3.getValue());
        goto L4
    L7:
        return r1.a();
    }

    @Nullable
    public final String eventId() {
        c r0 = getAdMarkup();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getId();
    }

    @Nullable
    public final AdConfig getAdConfig() {
        return this.adConfig;
    }

    @Nullable
    public final File getAssetDirectory() {
        return this.assetDirectory;
    }

    public final boolean getAssetsFullyDownloaded() {
        return this.assetsFullyDownloaded;
    }

    @NotNull
    public final String getCreativeId() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L6;
        String r1 = r0.getCreativeId();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "unknown";
    }

    @NotNull
    public final List<AdAsset> getDownloadableAssets(@NotNull File r19) {
        Intrinsics.checkNotNullParameter(r19, "dir");
        this.assetDirectory = r19;
        ArrayList r2 = new ArrayList();
        if (isNativeTemplateType() == true) goto L19;
        c r3 = getAdMarkup();
        if (r3 == null) goto L12;
        String r7 = r3.getVmURL();
        if (r7 == null) goto L12;
        if (com.vungle.ads.internal.util.i.INSTANCE.isValidUrl(r7) == false) goto L19;
        String r8 = new File(r19, "index.html").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r8, "filePath");
        AdAsset r4 = new AdAsset("vmURL", r7, r8, AdAsset.FileType.ASSET, true);
    L11:
        r2.add(r4);
    L12:
        c r5 = getAdMarkup();
        if (r5 == null) goto L19;
        String r9 = r5.getTemplateURL();
        if (r9 == null) goto L19;
        if (com.vungle.ads.internal.util.i.INSTANCE.isValidUrl(r9) == false) goto L19;
        String r10 = new File(r19, "template").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r10, "filePath");
        r4 = new AdAsset("template", r9, r10, AdAsset.FileType.ZIP, true);
    L19:
        c r6 = getAdMarkup();
        if (r6 == null) goto L47;
        g r11 = r6.getTemplateSettings();
        if (r11 == null) goto L47;
        Map<String, d> r12 = r11.getCacheableReplacements();
        if (r12 == null) goto L47;
        Iterator<Map.Entry<String, d>> r13 = r12.entrySet().iterator();
    L27:
        if (r13.hasNext() == false) goto L47;
        Map.Entry<String, d> r14 = r13.next();
        d r15 = r14.getValue();
        if (r15.getUrl() == null) goto L27;
        com.vungle.ads.internal.util.i r16 = com.vungle.ads.internal.util.i.INSTANCE;
        if (r16.isValidUrl(r15.getUrl()) == false) goto L27;
        Boolean r17 = r15.getRequired();
        if (r17 == null) goto L35;
        boolean r18 = r17.booleanValue();
    L37:
        if (isNativeTemplateType() == false) goto L40;
    L38:
        boolean r110 = true;
    L45:
        String r111 = new File(r19, r16.guessFileName(r15.getUrl(), r15.getExtension())).getAbsolutePath();
        String r112 = r14.getKey();
        String r113 = r15.getUrl();
        Intrinsics.checkNotNullExpressionValue(r111, "filePath");
        r2.add(new AdAsset(r112, r113, r111, AdAsset.FileType.ASSET, r110));
        goto L27
    L40:
        if (adLoadOptimizationEnabled() == false) goto L38;
        if (ConfigManager.INSTANCE.isCacheableAssetsRequired() == true) goto L44;
        r110 = false;
        goto L45
    L44:
        r110 = r18;
        goto L45
    L35:
        r18 = false;
    L47:
        if (r2.size() <= 1) goto L49;
        r.z(r2, new k());
    L49:
        return r2;
    }

    @NotNull
    public final Map<String, String> getIncentivizedTextSettings() {
        return this.incentivizedTextSettings;
    }

    @NotNull
    public final Map<String, String> getMRAIDArgsInMap() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L5;
        g r1 = r0.getTemplateSettings();
    L6:
        if (r1 == null) goto L34;
        LinkedHashMap r2 = new LinkedHashMap();
        c r3 = getAdMarkup();
        if (r3 == null) goto L14;
        g r4 = r3.getTemplateSettings();
        if (r4 == null) goto L14;
        Map<String, String> r5 = r4.getNormalReplacements();
        if (r5 == null) goto L14;
        r2.putAll(r5);
    L14:
        c r6 = getAdMarkup();
        if (r6 == null) goto L27;
        g r7 = r6.getTemplateSettings();
        if (r7 == null) goto L27;
        Map<String, d> r8 = r7.getCacheableReplacements();
        if (r8 == null) goto L27;
        Iterator<Map.Entry<String, d>> r9 = r8.entrySet().iterator();
    L22:
        if (r9.hasNext() == false) goto L27;
        Map.Entry<String, d> r10 = r9.next();
        String r11 = r10.getValue().getUrl();
        if (r11 == null) goto L22;
        r2.put(r10.getKey(), r11);
    L27:
        if ((!this.mraidFiles.isEmpty()) == false) goto L30;
        r2.putAll(this.mraidFiles);
    L30:
        if ((!this.incentivizedTextSettings.isEmpty()) == false) goto L32;
        r2.putAll(this.incentivizedTextSettings);
    L32:
        return r2;
    L34:
        throw new IllegalArgumentException("Advertisement does not have MRAID Arguments!".toString());
    L5:
        r1 = null;
        goto L6
    }

    public final int getShowCloseDelay(@Nullable Boolean r2) {
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L10;
        c r3 = getAdMarkup();
        if (r3 == null) goto L16;
        Integer r4 = r3.getShowCloseIncentivized();
        if (r4 != null) goto L9;
        return 0;
    L9:
        return r4.intValue() * 1000;
    L16:
        return 0;
    L10:
        c r5 = getAdMarkup();
        if (r5 == null) goto L18;
        Integer r6 = r5.getShowClose();
        if (r6 != null) goto L15;
        return 0;
    L15:
        return r6.intValue() * 1000;
    L18:
        return 0;
    }

    @Nullable
    public final List<String> getTpatUrls(@NotNull String r11, @Nullable String r12, @Nullable String r13) {
        Intrinsics.checkNotNullParameter(r11, "event");
        c r0 = getAdMarkup();
        boolean r2 = false;
        if (r0 == null) goto L9;
        Map<String, List<String>> r1 = r0.getTpat();
        if (r1 == null) goto L9;
        if (r1.containsKey(r11) == true) goto L9;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L15;
        AnalyticsClient r4 = AnalyticsClient.INSTANCE;
        int r5 = TJ.FLAG_FORCESSE3;
        StringBuilder r14 = new StringBuilder();
        String r15 = "Arbitrary tpat key: ";
    L13:
        r14.append(r15);
        r14.append(r11);
        r4.logError$vungle_ads_release(r5, r14.toString(), placementId(), getCreativeId(), eventId());
        return null;
    L15:
        c r6 = getAdMarkup();
        if (r6 == null) goto L20;
        Map<String, List<String>> r7 = r6.getTpat();
        if (r7 == null) goto L20;
        List<String> r8 = r7.get(r11);
    L21:
        if (r8 != null) goto L23;
    L24:
        r2 = true;
    L25:
        if (r2 == false) goto L28;
        r4 = AnalyticsClient.INSTANCE;
        r5 = 129;
        r14 = new StringBuilder();
        r15 = "Empty tpat key: ";
        goto L13
    L28:
        switch(r11.hashCode()) {
            case -2125915830: goto L52;
            case -132489083: goto L45;
            case 1516630125: goto L38;
            case 1940309120: goto L31;
            default: goto L64;
        };
    L64:
        return r8;
    L31:
        if (r11.equals("deeplink.click") == false) goto L65;
        ArrayList r16 = new ArrayList(r.w(r8, 10));
        Iterator<T> r17 = r8.iterator();
    L35:
        if (r17.hasNext() == false) goto L59;
        r16.add(complexReplace((String) r17.next(), "{{{is_success}}}", r12));
    L59:
        return r16;
    L65:
        return r8;
    L38:
        if (r11.equals("ad.close") == false) goto L66;
        r16 = new ArrayList(r.w(r8, 10));
        Iterator<T> r9 = r8.iterator();
    L42:
        if (r9.hasNext() == false) goto L59;
        r16.add(complexReplace(complexReplace((String) r9.next(), "{{{dur}}}", r12), "{{{vol}}}", r13));
        goto L42
    L66:
        return r8;
    L45:
        if (r11.equals("ad.loadDuration") == false) goto L67;
        r16 = new ArrayList(r.w(r8, 10));
        Iterator<T> r18 = r8.iterator();
    L49:
        if (r18.hasNext() == false) goto L59;
        r16.add(complexReplace((String) r18.next(), "{{{time_dl}}}", r12));
        goto L49
    L67:
        return r8;
    L52:
        if (r11.equals("checkpoint.0") == false) goto L68;
        r16 = new ArrayList(r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L56:
        if (r10.hasNext() == false) goto L59;
        r16.add(complexReplace(complexReplace(complexReplace((String) r10.next(), "{{{remote_play}}}", String.valueOf(!this.assetsFullyDownloaded)), "{{{carrier}}}", r12), "{{{vol}}}", r13));
        goto L56
    L68:
        return r8;
    L23:
        if (r8.isEmpty() == false) goto L25;
    L20:
        r8 = null;
    L9:
        r3 = false;
        goto L11
    }

    @Nullable
    public final List<String> getWinNotifications() {
        c r0 = getAdMarkup();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getNotification();
    }

    public final boolean hasExpired() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L12;
        Integer r1 = r0.getExpiry();
        if (r1 == null) goto L12;
        if (r1.intValue() >= (System.currentTimeMillis() / 1000)) goto L9;
        boolean r2 = true;
    L10:
        if (r2 != true) goto L12;
        return true;
    L9:
        r2 = false;
    L12:
        return false;
    }

    public final boolean heartbeatEnabled() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L7;
        Boolean r1 = r0.getTemplateHeartbeatCheck();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return false;
    }

    public final boolean isClickCoordinatesTrackingEnabled() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L7;
        Boolean r1 = r0.getClickCoordinatesEnabled();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return false;
    }

    public final boolean isCriticalAsset(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "failingUrl");
        if (isNativeTemplateType() == true) goto L11;
        c r0 = getAdMarkup();
        if (r0 == null) goto L7;
        String r1 = r0.getTemplateURL();
    L9:
        if (Intrinsics.c(r1, r6) == false) goto L11;
        return true;
    L7:
        r1 = null;
    L11:
        c r2 = getAdMarkup();
        if (r2 == null) goto L24;
        g r3 = r2.getTemplateSettings();
        if (r3 == null) goto L24;
        Map<String, d> r4 = r3.getCacheableReplacements();
        if (r4 == null) goto L24;
        LinkedHashMap r5 = new LinkedHashMap();
        Iterator<Map.Entry<String, d>> r7 = r4.entrySet().iterator();
    L19:
        if (r7.hasNext() == false) goto L31;
        Map.Entry<String, d> r8 = r7.next();
        if (Intrinsics.c(r8.getValue().getUrl(), r6) == false) goto L19;
        r5.put(r8.getKey(), r8.getValue());
        goto L19
    L31:
        return !r5.isEmpty();
    L24:
        return false;
    }

    public final boolean isNativeTemplateType() {
        return Intrinsics.c(templateType(), "native");
    }

    public final boolean omEnabled() {
        c r0 = getAdMarkup();
        if (r0 == null) goto L11;
        i r1 = r0.getViewAbility();
        if (r1 == null) goto L11;
        j r2 = r1.getOm();
        if (r2 == null) goto L11;
        Boolean r3 = r2.isEnabled();
        if (r3 == null) goto L11;
        return r3.booleanValue();
    L11:
        return false;
    }

    @Nullable
    public final String placementId() {
        f r0 = getAd();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getPlacementReferenceId();
    }

    public final void setAdConfig(@Nullable AdConfig r1) {
        this.adConfig = r1;
    }

    public final void setAssetFullyDownloaded() {
        this.assetsFullyDownloaded = true;
    }

    public final void setAssetsFullyDownloaded(boolean r1) {
        this.assetsFullyDownloaded = r1;
    }

    public final void setIncentivizedText(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "title");
        Intrinsics.checkNotNullParameter(r6, "body");
        Intrinsics.checkNotNullParameter(r7, "keepWatching");
        Intrinsics.checkNotNullParameter(r8, "close");
        boolean r1 = true;
        if (r5.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.incentivizedTextSettings.put("INCENTIVIZED_TITLE_TEXT", r5);
    L9:
        if (r6.length() <= 0) goto L11;
        boolean r9 = true;
    L12:
        if (r9 == false) goto L15;
        this.incentivizedTextSettings.put("INCENTIVIZED_BODY_TEXT", r6);
    L15:
        if (r7.length() <= 0) goto L17;
        boolean r10 = true;
    L18:
        if (r10 == false) goto L21;
        this.incentivizedTextSettings.put("INCENTIVIZED_CONTINUE_TEXT", r7);
    L21:
        if (r8.length() > 0) goto L24;
        r1 = false;
    L24:
        if (r1 == false) goto L27;
        this.incentivizedTextSettings.put("INCENTIVIZED_CLOSE_TEXT", r8);
        return;
    L27:
        return;
    L17:
        r10 = false;
        goto L18
    L11:
        r9 = false;
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    public final void setIncentivizedTextSettings(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.incentivizedTextSettings = r2;
    }

    @Nullable
    public final String templateType() {
        c r0 = getAdMarkup();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getTemplateType();
    }

    public final synchronized void updateAdAssetPath(@Nullable AdAsset r5) {
        monitor-enter(this);
        if (r5 != null) goto L15;
    L13:
        monitor-exit(this);
        return;
    L15:
    L10:
        th = move-exception;
        throw th;
    L5:
        if (Intrinsics.c("template", r5.getAdIdentifier()) == true) goto L13;
        File r0 = new File(r5.getLocalPath());     // Catch: Throwable -> L10
        if (r0.exists() == false) goto L13;
        String r6 = r5.getAdIdentifier();     // Catch: Throwable -> L10
        String r7 = this.mraidFiles.put(r6, "file://" + r0.getPath());     // Catch: Throwable -> L10
        goto L13
    }
}
