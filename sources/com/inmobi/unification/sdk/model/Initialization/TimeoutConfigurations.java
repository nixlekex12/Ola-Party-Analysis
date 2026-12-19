package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.media.s6;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@s6
public final class TimeoutConfigurations implements Serializable {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private static final JSONObject defaultABAudioMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABAudioRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABAudioloadTimeout = null;

    @NotNull
    private static final JSONObject defaultABBannerMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABBannerRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABBannerloadTimeout = null;

    @NotNull
    private static final JSONObject defaultABIntMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABIntRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABIntloadTimeout = null;

    @NotNull
    private static final JSONObject defaultABNativeMaxRetries = null;

    @NotNull
    private static final JSONObject defaultABNativeRetryInterval = null;

    @NotNull
    private static final JSONObject defaultABNativeloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABAudioMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABAudioMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABAudioRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABAudioloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABBannerMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABBannerMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABBannerRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABBannerloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABIntMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABIntMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABIntRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABIntloadTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABNativeMaxRetries = null;

    @NotNull
    private static final JSONObject defaultNonABNativeMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultNonABNativeRetryInterval = null;

    @NotNull
    private static final JSONObject defaultNonABNativeloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioPreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadAudioloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerLoadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerPreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadBannerRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadIntMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadIntMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadIntPreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadIntRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadIntloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeMaxRetries = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeMuttTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadNativePreloadTimeout = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeRetryInterval = null;

    @NotNull
    private static final JSONObject defaultPreloadNativeloadTimeout = null;

    @NotNull
    private static final Function2<JSONObject, Integer, Boolean> validator = null;

    @NotNull
    private MediationConfig mediationConfig;
    private int step4s;

    @Keep
    @Metadata
    public static final class ABConfig {

        @NotNull
        private AdABConfig audio;

        @NotNull
        private AdABConfig banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private AdABConfig f2int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdABConfig f3native;

        public ABConfig() {
            b r1 = TimeoutConfigurations.Companion;
            this.banner = new AdABConfig(r1.g(), r1.f(), r1.e());
            this.f2int = new AdABConfig(r1.j(), r1.i(), r1.h());
            this.f3native = new AdABConfig(r1.m(), r1.l(), r1.k());
            this.audio = new AdABConfig(r1.d(), r1.c(), r1.b());
        }

        @NotNull
        public final AdABConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdABConfig getBanner() {
            return this.banner;
        }

        @NotNull
        public final AdABConfig getInterstitial() {
            return this.f2int;
        }

        @NotNull
        public final AdABConfig getNative() {
            return this.f3native;
        }

        public final boolean isValid() {
            if (this.banner.isValid() == true) goto L5;
        L11:
            return false;
        L5:
            if (this.f2int.isValid() == false) goto L11;
            if (this.f3native.isValid() == false) goto L11;
            if (this.audio.isValid() == false) goto L11;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class AdABConfig {

        @NotNull
        private JSONObject loadRetryInterval;

        @NotNull
        private JSONObject loadTimeout;

        @NotNull
        private JSONObject maxLoadRetries;

        public AdABConfig() {
            this.loadTimeout = new JSONObject();
            this.loadRetryInterval = new JSONObject();
            this.maxLoadRetries = new JSONObject();
        }

        public AdABConfig(@NotNull JSONObject r2, @NotNull JSONObject r3, @NotNull JSONObject r4) {
            Intrinsics.checkNotNullParameter(r2, "loadTimeout");
            Intrinsics.checkNotNullParameter(r3, "retryInterval");
            Intrinsics.checkNotNullParameter(r4, "maxRetries");
            this();
            this.loadTimeout = r2;
            this.loadRetryInterval = r3;
            this.maxLoadRetries = r4;
        }

        @NotNull
        public final JSONObject getLoadTimeout() {
            return this.loadTimeout;
        }

        @NotNull
        public final JSONObject getMaxRetries() {
            return this.maxLoadRetries;
        }

        @NotNull
        public final JSONObject getRetryInterval() {
            return this.loadRetryInterval;
        }

        public final boolean isValid() {
            TimeoutConfigurations.Companion.getClass();
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadTimeout, 0)).booleanValue() == true) goto L5;
            return false;
        L5:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadRetryInterval, 1)).booleanValue() == true) goto L7;
            return false;
        L7:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.maxLoadRetries, 1)).booleanValue() == false) goto L12;
            return true;
        L12:
            return false;
        }
    }

    @Keep
    @Metadata
    public static final class AdNonABConfig {

        @NotNull
        private JSONObject loadRetryInterval;

        @NotNull
        private JSONObject loadTimeout;

        @NotNull
        private JSONObject maxLoadRetries;

        @NotNull
        private JSONObject muttTimeout;

        public AdNonABConfig() {
            this.loadTimeout = new JSONObject();
            this.muttTimeout = new JSONObject();
            this.loadRetryInterval = new JSONObject();
            this.maxLoadRetries = new JSONObject();
        }

        public AdNonABConfig(@NotNull JSONObject r2, @NotNull JSONObject r3, @NotNull JSONObject r4, @NotNull JSONObject r5) {
            Intrinsics.checkNotNullParameter(r2, "loadTimeout");
            Intrinsics.checkNotNullParameter(r3, "muttTimeout");
            Intrinsics.checkNotNullParameter(r4, "retryInterval");
            Intrinsics.checkNotNullParameter(r5, "maxRetries");
            this();
            this.loadTimeout = r2;
            this.muttTimeout = r3;
            this.loadRetryInterval = r4;
            this.maxLoadRetries = r5;
        }

        @NotNull
        public final JSONObject getLoadTimeout() {
            return this.loadTimeout;
        }

        @NotNull
        public final JSONObject getMaxRetries() {
            return this.maxLoadRetries;
        }

        @NotNull
        public final JSONObject getMuttTimeout() {
            return this.muttTimeout;
        }

        @NotNull
        public final JSONObject getRetryInterval() {
            return this.loadRetryInterval;
        }

        public final boolean isValid() {
            TimeoutConfigurations.Companion.getClass();
            if (((Boolean) TimeoutConfigurations.W().invoke(this.muttTimeout, 0)).booleanValue() == true) goto L5;
            return false;
        L5:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadTimeout, 0)).booleanValue() == true) goto L7;
            return false;
        L7:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadRetryInterval, 1)).booleanValue() == true) goto L9;
            return false;
        L9:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.maxLoadRetries, 1)).booleanValue() == false) goto L15;
            return true;
        L15:
            return false;
        }
    }

    @Keep
    @Metadata
    public static final class AdPreloadConfig {

        @NotNull
        private JSONObject loadRetryInterval;

        @NotNull
        private JSONObject loadTimeout;

        @NotNull
        private JSONObject maxLoadRetries;

        @NotNull
        private JSONObject muttTimeout;

        @NotNull
        private JSONObject preloadTimeout;

        public AdPreloadConfig() {
            this.preloadTimeout = new JSONObject();
            this.muttTimeout = new JSONObject();
            this.loadTimeout = new JSONObject();
            this.loadRetryInterval = new JSONObject();
            this.maxLoadRetries = new JSONObject();
        }

        public AdPreloadConfig(@NotNull JSONObject r2, @NotNull JSONObject r3, @NotNull JSONObject r4, @NotNull JSONObject r5, @NotNull JSONObject r6) {
            Intrinsics.checkNotNullParameter(r2, "preloadTimeout");
            Intrinsics.checkNotNullParameter(r3, "muttTimeout");
            Intrinsics.checkNotNullParameter(r4, "loadTimeout");
            Intrinsics.checkNotNullParameter(r5, "retryInterval");
            Intrinsics.checkNotNullParameter(r6, "maxRetries");
            this();
            this.preloadTimeout = r2;
            this.muttTimeout = r3;
            this.loadTimeout = r4;
            this.loadRetryInterval = r5;
            this.maxLoadRetries = r6;
        }

        @NotNull
        public final JSONObject getLoadTimeout() {
            return this.loadTimeout;
        }

        @NotNull
        public final JSONObject getMaxRetries() {
            return this.maxLoadRetries;
        }

        @NotNull
        public final JSONObject getMuttTimeout() {
            return this.muttTimeout;
        }

        @NotNull
        public final JSONObject getPreloadTimeout() {
            return this.preloadTimeout;
        }

        @NotNull
        public final JSONObject getRetryInterval() {
            return this.loadRetryInterval;
        }

        public final boolean isValid() {
            TimeoutConfigurations.Companion.getClass();
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadTimeout, 0)).booleanValue() == true) goto L5;
            return false;
        L5:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.loadRetryInterval, 1)).booleanValue() == true) goto L7;
            return false;
        L7:
            if (((Boolean) TimeoutConfigurations.W().invoke(this.maxLoadRetries, 1)).booleanValue() == false) goto L12;
            return true;
        L12:
            return false;
        }
    }

    @Keep
    @Metadata
    public static final class MediationConfig {

        @NotNull
        private ABConfig ab;

        @NotNull
        private NonABConfig nonAb;

        @NotNull
        private PreloadConfig preload;

        public MediationConfig() {
            this.ab = new ABConfig();
            this.nonAb = new NonABConfig();
            this.preload = new PreloadConfig();
        }

        @NotNull
        public final ABConfig getABConfig() {
            return this.ab;
        }

        @NotNull
        public final NonABConfig getNonABConfig() {
            return this.nonAb;
        }

        @NotNull
        public final PreloadConfig getPreloadConfig() {
            return this.preload;
        }

        public final boolean isValid() {
            if (this.ab.isValid() == true) goto L5;
        L9:
            return false;
        L5:
            if (this.nonAb.isValid() == false) goto L9;
            if (this.preload.isValid() == false) goto L9;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class NonABConfig {

        @NotNull
        private AdNonABConfig audio;

        @NotNull
        private AdNonABConfig banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private AdNonABConfig f4int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdNonABConfig f5native;

        public NonABConfig() {
            b r1 = TimeoutConfigurations.Companion;
            this.banner = new AdNonABConfig(r1.u(), r1.s(), r1.t(), r1.r());
            this.f4int = new AdNonABConfig(r1.y(), r1.w(), r1.x(), r1.v());
            this.f5native = new AdNonABConfig(r1.C(), r1.A(), r1.B(), r1.z());
            this.audio = new AdNonABConfig(r1.q(), r1.o(), r1.p(), r1.n());
        }

        @NotNull
        public final AdNonABConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdNonABConfig getBanner() {
            return this.banner;
        }

        @NotNull
        public final AdNonABConfig getInterstitial() {
            return this.f4int;
        }

        @NotNull
        public final AdNonABConfig getNative() {
            return this.f5native;
        }

        public final boolean isValid() {
            if (this.banner.isValid() == true) goto L5;
        L11:
            return false;
        L5:
            if (this.f4int.isValid() == false) goto L11;
            if (this.f5native.isValid() == false) goto L11;
            if (this.audio.isValid() == false) goto L11;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class PreloadConfig {

        @NotNull
        private AdPreloadConfig audio;

        @NotNull
        private AdPreloadConfig banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        @NotNull
        private AdPreloadConfig f6int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        @NotNull
        private AdPreloadConfig f7native;

        public PreloadConfig() {
            b r7 = TimeoutConfigurations.Companion;
            this.banner = new AdPreloadConfig(r7.L(), r7.K(), r7.I(), r7.M(), r7.J());
            this.f6int = new AdPreloadConfig(r7.P(), r7.O(), r7.R(), r7.Q(), r7.N());
            this.f7native = new AdPreloadConfig(r7.U(), r7.T(), r7.W(), r7.V(), r7.S());
            this.audio = new AdPreloadConfig(r7.F(), r7.E(), r7.H(), r7.G(), r7.D());
        }

        @NotNull
        public final AdPreloadConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdPreloadConfig getBanner() {
            return this.banner;
        }

        @NotNull
        public final AdPreloadConfig getInterstitial() {
            return this.f6int;
        }

        @NotNull
        public final AdPreloadConfig getNative() {
            return this.f7native;
        }

        public final boolean isValid() {
            if (this.banner.isValid() == true) goto L5;
        L11:
            return false;
        L5:
            if (this.f6int.isValid() == false) goto L11;
            if (this.f7native.isValid() == false) goto L11;
            if (this.audio.isValid() == false) goto L11;
            return true;
        }
    }

    @Keep
    @Metadata
    public static final class RenderTimeoutByType {

        @NotNull
        public static final a Companion = null;
        private int audio;
        private int banner;

        /* JADX INFO: renamed from: int, reason: not valid java name */
        private int f8int;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private int f9native;

        public static final class a {
            public a() {
            }
        }

        static {
            Companion = new a();
        }

        private RenderTimeoutByType() {
        }

        public /* synthetic */ RenderTimeoutByType(DefaultConstructorMarker r1) {
            this();
        }

        public final int getAudio$media_release() {
            return this.audio;
        }

        public final int getBanner$media_release() {
            return this.banner;
        }

        public final int getInt$media_release() {
            return this.f8int;
        }

        public final int getNative$media_release() {
            return this.f9native;
        }

        public final int getTimeoutByType$media_release(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "adType");
            int r0 = r3.hashCode();
            if (r0 == (-1396342996)) goto L30;
            if (r0 == (-1052618729)) goto L24;
            if (r0 == 104431) goto L18;
            if (r0 == 93166550) goto L12;
        L35:
            return r4;
        L12:
            if (r3.equals("audio") == false) goto L35;
            int r5 = this.audio;
            if (r5 <= 0) goto L35;
            return r5;
        L18:
            if (r3.equals("int") == false) goto L35;
            int r6 = this.f8int;
            if (r6 <= 0) goto L35;
            return r6;
        L24:
            if (r3.equals("native") == false) goto L35;
            int r7 = this.f9native;
            if (r7 <= 0) goto L35;
            return r7;
        L30:
            if (r3.equals("banner") == false) goto L35;
            int r8 = this.banner;
            if (r8 <= 0) goto L35;
            return r8;
        }

        public final void setAudio$media_release(int r1) {
            this.audio = r1;
        }

        public final void setBanner$media_release(int r1) {
            this.banner = r1;
        }

        public final void setInt$media_release(int r1) {
            this.f8int = r1;
        }

        public final void setNative$media_release(int r1) {
            this.f9native = r1;
        }

        @VisibleForTesting
        public final void setTimeoutByType(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "adType");
            int r0 = r3.hashCode();
            if (r0 == (-1396342996)) goto L24;
            if (r0 == (-1052618729)) goto L20;
            if (r0 == 104431) goto L16;
            if (r0 == 93166550) goto L12;
            return;
        L12:
            if (r3.equals("audio") == false) goto L32;
            this.audio = r4;
            return;
        L32:
            return;
        L16:
            if (r3.equals("int") == false) goto L33;
            this.f8int = r4;
            return;
        L33:
            return;
        L20:
            if (r3.equals("native") == false) goto L34;
            this.f9native = r4;
            return;
        L34:
            return;
        L24:
            if (r3.equals("banner") == false) goto L35;
            this.banner = r4;
            return;
        }
    }

    public static final class a extends Lambda implements Function2<JSONObject, Integer, Boolean> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public Boolean invoke(JSONObject r4, Integer r5) {
            JSONObject r6 = r4;
            int r7 = r5.intValue();
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
            Iterator<String> r0 = r6.keys();
            Intrinsics.checkNotNullExpressionValue(r0, "param.keys()");
            boolean r1 = true;
        L4:
            if (r0.hasNext() == false) goto L9;
            if (r6.getInt(r0.next()) >= r7) goto L4;
            r1 = false;
            goto L4
        L9:
            return Boolean.valueOf(r1);
        }
    }

    public static final class b {
        public b() {
        }

        @NotNull
        public final JSONObject A() {
            return TimeoutConfigurations.z();
        }

        @NotNull
        public final JSONObject B() {
            return TimeoutConfigurations.A();
        }

        @NotNull
        public final JSONObject C() {
            return TimeoutConfigurations.B();
        }

        @NotNull
        public final JSONObject D() {
            return TimeoutConfigurations.C();
        }

        @NotNull
        public final JSONObject E() {
            return TimeoutConfigurations.D();
        }

        @NotNull
        public final JSONObject F() {
            return TimeoutConfigurations.E();
        }

        @NotNull
        public final JSONObject G() {
            return TimeoutConfigurations.F();
        }

        @NotNull
        public final JSONObject H() {
            return TimeoutConfigurations.G();
        }

        @NotNull
        public final JSONObject I() {
            return TimeoutConfigurations.H();
        }

        @NotNull
        public final JSONObject J() {
            return TimeoutConfigurations.I();
        }

        @NotNull
        public final JSONObject K() {
            return TimeoutConfigurations.J();
        }

        @NotNull
        public final JSONObject L() {
            return TimeoutConfigurations.K();
        }

        @NotNull
        public final JSONObject M() {
            return TimeoutConfigurations.L();
        }

        @NotNull
        public final JSONObject N() {
            return TimeoutConfigurations.M();
        }

        @NotNull
        public final JSONObject O() {
            return TimeoutConfigurations.N();
        }

        @NotNull
        public final JSONObject P() {
            return TimeoutConfigurations.O();
        }

        @NotNull
        public final JSONObject Q() {
            return TimeoutConfigurations.P();
        }

        @NotNull
        public final JSONObject R() {
            return TimeoutConfigurations.Q();
        }

        @NotNull
        public final JSONObject S() {
            return TimeoutConfigurations.R();
        }

        @NotNull
        public final JSONObject T() {
            return TimeoutConfigurations.S();
        }

        @NotNull
        public final JSONObject U() {
            return TimeoutConfigurations.T();
        }

        @NotNull
        public final JSONObject V() {
            return TimeoutConfigurations.U();
        }

        @NotNull
        public final JSONObject W() {
            return TimeoutConfigurations.V();
        }

        @NotNull
        public final TimeoutConfigurations a() {
            TimeoutConfigurations r0 = new TimeoutConfigurations();
            r0.a0();
            return r0;
        }

        @NotNull
        public final JSONObject b() {
            return TimeoutConfigurations.a();
        }

        @NotNull
        public final JSONObject c() {
            return TimeoutConfigurations.b();
        }

        @NotNull
        public final JSONObject d() {
            return TimeoutConfigurations.c();
        }

        @NotNull
        public final JSONObject e() {
            return TimeoutConfigurations.d();
        }

        @NotNull
        public final JSONObject f() {
            return TimeoutConfigurations.e();
        }

        @NotNull
        public final JSONObject g() {
            return TimeoutConfigurations.f();
        }

        @NotNull
        public final JSONObject h() {
            return TimeoutConfigurations.g();
        }

        @NotNull
        public final JSONObject i() {
            return TimeoutConfigurations.h();
        }

        @NotNull
        public final JSONObject j() {
            return TimeoutConfigurations.i();
        }

        @NotNull
        public final JSONObject k() {
            return TimeoutConfigurations.j();
        }

        @NotNull
        public final JSONObject l() {
            return TimeoutConfigurations.k();
        }

        @NotNull
        public final JSONObject m() {
            return TimeoutConfigurations.l();
        }

        @NotNull
        public final JSONObject n() {
            return TimeoutConfigurations.m();
        }

        @NotNull
        public final JSONObject o() {
            return TimeoutConfigurations.n();
        }

        @NotNull
        public final JSONObject p() {
            return TimeoutConfigurations.o();
        }

        @NotNull
        public final JSONObject q() {
            return TimeoutConfigurations.p();
        }

        @NotNull
        public final JSONObject r() {
            return TimeoutConfigurations.q();
        }

        @NotNull
        public final JSONObject s() {
            return TimeoutConfigurations.r();
        }

        @NotNull
        public final JSONObject t() {
            return TimeoutConfigurations.s();
        }

        @NotNull
        public final JSONObject u() {
            return TimeoutConfigurations.t();
        }

        @NotNull
        public final JSONObject v() {
            return TimeoutConfigurations.u();
        }

        @NotNull
        public final JSONObject w() {
            return TimeoutConfigurations.v();
        }

        @NotNull
        public final JSONObject x() {
            return TimeoutConfigurations.w();
        }

        @NotNull
        public final JSONObject y() {
            return TimeoutConfigurations.x();
        }

        @NotNull
        public final JSONObject z() {
            return TimeoutConfigurations.y();
        }
    }

    static {
        Companion = new b();
        JSONObject r0 = new JSONObject();
        r0.put("default", 29500);
        r0.put("c_applovin", 9500);
        defaultNonABBannerloadTimeout = r0;
        JSONObject r1 = new JSONObject();
        r1.put("default", 29500);
        r1.put("c_applovin", 9500);
        defaultNonABBannerMuttTimeout = r1;
        JSONObject r2 = new JSONObject();
        r2.put("default", 3);
        r2.put("c_applovin", 3);
        defaultNonABBannerMaxRetries = r2;
        JSONObject r3 = new JSONObject();
        r3.put("default", 1000);
        r3.put("c_applovin", 1000);
        defaultNonABBannerRetryInterval = r3;
        JSONObject r4 = new JSONObject();
        r4.put("default", 29500);
        r4.put("c_applovin", 14500);
        defaultNonABIntloadTimeout = r4;
        JSONObject r5 = new JSONObject();
        r5.put("default", 29500);
        r5.put("c_applovin", 14500);
        defaultNonABIntMuttTimeout = r5;
        JSONObject r6 = new JSONObject();
        r6.put("default", 3);
        r6.put("c_applovin", 3);
        defaultNonABIntMaxRetries = r6;
        JSONObject r7 = new JSONObject();
        r7.put("default", 1000);
        r7.put("c_applovin", 1000);
        defaultNonABIntRetryInterval = r7;
        JSONObject r8 = new JSONObject();
        r8.put("default", 29500);
        r8.put("c_applovin", 14500);
        defaultNonABNativeloadTimeout = r8;
        JSONObject r9 = new JSONObject();
        r9.put("default", 29500);
        r9.put("c_applovin", 14500);
        defaultNonABNativeMuttTimeout = r9;
        JSONObject r10 = new JSONObject();
        r10.put("default", 3);
        r10.put("c_applovin", 3);
        defaultNonABNativeMaxRetries = r10;
        JSONObject r11 = new JSONObject();
        r11.put("default", 1000);
        r11.put("c_applovin", 1000);
        defaultNonABNativeRetryInterval = r11;
        JSONObject r12 = new JSONObject();
        r12.put("default", 29500);
        r12.put("c_applovin", 9500);
        defaultNonABAudioloadTimeout = r12;
        JSONObject r13 = new JSONObject();
        r13.put("default", 29500);
        r13.put("c_applovin", 9500);
        defaultNonABAudioMuttTimeout = r13;
        JSONObject r14 = new JSONObject();
        r14.put("default", 3);
        r14.put("c_applovin", 3);
        defaultNonABAudioMaxRetries = r14;
        JSONObject r15 = new JSONObject();
        r15.put("default", 1000);
        r15.put("c_applovin", 1000);
        defaultNonABAudioRetryInterval = r15;
        JSONObject r16 = new JSONObject();
        r16.put("default", 14500);
        r16.put("c_applovin", 9500);
        defaultABBannerloadTimeout = r16;
        JSONObject r17 = new JSONObject();
        r17.put("default", 3);
        r17.put("c_applovin", 3);
        defaultABBannerMaxRetries = r17;
        JSONObject r18 = new JSONObject();
        r18.put("default", 1000);
        r18.put("c_applovin", 1000);
        defaultABBannerRetryInterval = r18;
        JSONObject r19 = new JSONObject();
        r19.put("default", 29500);
        r19.put("c_applovin", 29500);
        defaultABIntloadTimeout = r19;
        JSONObject r20 = new JSONObject();
        r20.put("default", 3);
        r20.put("c_applovin", 3);
        defaultABIntMaxRetries = r20;
        JSONObject r21 = new JSONObject();
        r21.put("default", 1000);
        r21.put("c_applovin", 1000);
        defaultABIntRetryInterval = r21;
        JSONObject r22 = new JSONObject();
        r22.put("default", 14500);
        r22.put("c_applovin", 14500);
        defaultABNativeloadTimeout = r22;
        JSONObject r23 = new JSONObject();
        r23.put("default", 3);
        r23.put("c_applovin", 3);
        defaultABNativeMaxRetries = r23;
        JSONObject r24 = new JSONObject();
        r24.put("default", 1000);
        r24.put("c_applovin", 1000);
        defaultABNativeRetryInterval = r24;
        JSONObject r25 = new JSONObject();
        r25.put("default", 14500);
        r25.put("c_applovin", 9500);
        defaultABAudioloadTimeout = r25;
        JSONObject r26 = new JSONObject();
        r26.put("default", 3);
        r26.put("c_applovin", 3);
        defaultABAudioMaxRetries = r26;
        JSONObject r27 = new JSONObject();
        r27.put("default", 1000);
        r27.put("c_applovin", 1000);
        defaultABAudioRetryInterval = r27;
        JSONObject r28 = new JSONObject();
        r28.put("default", 29500);
        defaultPreloadBannerPreloadTimeout = r28;
        JSONObject r29 = new JSONObject();
        r29.put("default", 29500);
        defaultPreloadBannerMuttTimeout = r29;
        JSONObject r30 = new JSONObject();
        r30.put("default", 14500);
        defaultPreloadBannerLoadTimeout = r30;
        JSONObject r31 = new JSONObject();
        r31.put("default", 3);
        defaultPreloadBannerMaxRetries = r31;
        JSONObject r32 = new JSONObject();
        r32.put("default", 1000);
        defaultPreloadBannerRetryInterval = r32;
        JSONObject r33 = new JSONObject();
        r33.put("default", 29500);
        defaultPreloadIntPreloadTimeout = r33;
        JSONObject r34 = new JSONObject();
        r34.put("default", 29500);
        defaultPreloadIntMuttTimeout = r34;
        JSONObject r35 = new JSONObject();
        r35.put("default", 29500);
        defaultPreloadIntloadTimeout = r35;
        JSONObject r36 = new JSONObject();
        r36.put("default", 3);
        defaultPreloadIntMaxRetries = r36;
        JSONObject r37 = new JSONObject();
        r37.put("default", 1000);
        defaultPreloadIntRetryInterval = r37;
        JSONObject r38 = new JSONObject();
        r38.put("default", 29500);
        defaultPreloadNativePreloadTimeout = r38;
        JSONObject r39 = new JSONObject();
        r39.put("default", 29500);
        defaultPreloadNativeMuttTimeout = r39;
        JSONObject r40 = new JSONObject();
        r40.put("default", 14500);
        defaultPreloadNativeloadTimeout = r40;
        JSONObject r41 = new JSONObject();
        r41.put("default", 3);
        defaultPreloadNativeMaxRetries = r41;
        JSONObject r42 = new JSONObject();
        r42.put("default", 1000);
        defaultPreloadNativeRetryInterval = r42;
        JSONObject r43 = new JSONObject();
        r43.put("default", 29500);
        defaultPreloadAudioPreloadTimeout = r43;
        JSONObject r44 = new JSONObject();
        r44.put("default", 29500);
        defaultPreloadAudioMuttTimeout = r44;
        JSONObject r45 = new JSONObject();
        r45.put("default", 14500);
        defaultPreloadAudioloadTimeout = r45;
        JSONObject r46 = new JSONObject();
        r46.put("default", 3);
        defaultPreloadAudioMaxRetries = r46;
        JSONObject r47 = new JSONObject();
        r47.put("default", 1000);
        defaultPreloadAudioRetryInterval = r47;
        validator = a.a;
    }

    public TimeoutConfigurations() {
        this.step4s = 15000;
        this.mediationConfig = new MediationConfig();
    }

    public static final /* synthetic */ JSONObject A() {
        return defaultNonABNativeRetryInterval;
    }

    public static final /* synthetic */ JSONObject B() {
        return defaultNonABNativeloadTimeout;
    }

    public static final /* synthetic */ JSONObject C() {
        return defaultPreloadAudioMaxRetries;
    }

    public static final /* synthetic */ JSONObject D() {
        return defaultPreloadAudioMuttTimeout;
    }

    public static final /* synthetic */ JSONObject E() {
        return defaultPreloadAudioPreloadTimeout;
    }

    public static final /* synthetic */ JSONObject F() {
        return defaultPreloadAudioRetryInterval;
    }

    public static final /* synthetic */ JSONObject G() {
        return defaultPreloadAudioloadTimeout;
    }

    public static final /* synthetic */ JSONObject H() {
        return defaultPreloadBannerLoadTimeout;
    }

    public static final /* synthetic */ JSONObject I() {
        return defaultPreloadBannerMaxRetries;
    }

    public static final /* synthetic */ JSONObject J() {
        return defaultPreloadBannerMuttTimeout;
    }

    public static final /* synthetic */ JSONObject K() {
        return defaultPreloadBannerPreloadTimeout;
    }

    public static final /* synthetic */ JSONObject L() {
        return defaultPreloadBannerRetryInterval;
    }

    public static final /* synthetic */ JSONObject M() {
        return defaultPreloadIntMaxRetries;
    }

    public static final /* synthetic */ JSONObject N() {
        return defaultPreloadIntMuttTimeout;
    }

    public static final /* synthetic */ JSONObject O() {
        return defaultPreloadIntPreloadTimeout;
    }

    public static final /* synthetic */ JSONObject P() {
        return defaultPreloadIntRetryInterval;
    }

    public static final /* synthetic */ JSONObject Q() {
        return defaultPreloadIntloadTimeout;
    }

    public static final /* synthetic */ JSONObject R() {
        return defaultPreloadNativeMaxRetries;
    }

    public static final /* synthetic */ JSONObject S() {
        return defaultPreloadNativeMuttTimeout;
    }

    public static final /* synthetic */ JSONObject T() {
        return defaultPreloadNativePreloadTimeout;
    }

    public static final /* synthetic */ JSONObject U() {
        return defaultPreloadNativeRetryInterval;
    }

    public static final /* synthetic */ JSONObject V() {
        return defaultPreloadNativeloadTimeout;
    }

    public static final /* synthetic */ Function2 W() {
        return validator;
    }

    public static final /* synthetic */ JSONObject a() {
        return defaultABAudioMaxRetries;
    }

    public static final /* synthetic */ JSONObject b() {
        return defaultABAudioRetryInterval;
    }

    public static final /* synthetic */ JSONObject c() {
        return defaultABAudioloadTimeout;
    }

    public static final /* synthetic */ JSONObject d() {
        return defaultABBannerMaxRetries;
    }

    public static final /* synthetic */ JSONObject e() {
        return defaultABBannerRetryInterval;
    }

    public static final /* synthetic */ JSONObject f() {
        return defaultABBannerloadTimeout;
    }

    public static final /* synthetic */ JSONObject g() {
        return defaultABIntMaxRetries;
    }

    public static final /* synthetic */ JSONObject h() {
        return defaultABIntRetryInterval;
    }

    public static final /* synthetic */ JSONObject i() {
        return defaultABIntloadTimeout;
    }

    public static final /* synthetic */ JSONObject j() {
        return defaultABNativeMaxRetries;
    }

    public static final /* synthetic */ JSONObject k() {
        return defaultABNativeRetryInterval;
    }

    public static final /* synthetic */ JSONObject l() {
        return defaultABNativeloadTimeout;
    }

    public static final /* synthetic */ JSONObject m() {
        return defaultNonABAudioMaxRetries;
    }

    public static final /* synthetic */ JSONObject n() {
        return defaultNonABAudioMuttTimeout;
    }

    public static final /* synthetic */ JSONObject o() {
        return defaultNonABAudioRetryInterval;
    }

    public static final /* synthetic */ JSONObject p() {
        return defaultNonABAudioloadTimeout;
    }

    public static final /* synthetic */ JSONObject q() {
        return defaultNonABBannerMaxRetries;
    }

    public static final /* synthetic */ JSONObject r() {
        return defaultNonABBannerMuttTimeout;
    }

    public static final /* synthetic */ JSONObject s() {
        return defaultNonABBannerRetryInterval;
    }

    public static final /* synthetic */ JSONObject t() {
        return defaultNonABBannerloadTimeout;
    }

    public static final /* synthetic */ JSONObject u() {
        return defaultNonABIntMaxRetries;
    }

    public static final /* synthetic */ JSONObject v() {
        return defaultNonABIntMuttTimeout;
    }

    public static final /* synthetic */ JSONObject w() {
        return defaultNonABIntRetryInterval;
    }

    public static final /* synthetic */ JSONObject x() {
        return defaultNonABIntloadTimeout;
    }

    public static final /* synthetic */ JSONObject y() {
        return defaultNonABNativeMaxRetries;
    }

    public static final /* synthetic */ JSONObject z() {
        return defaultNonABNativeMuttTimeout;
    }

    @NotNull
    public final MediationConfig X() {
        return this.mediationConfig;
    }

    public final int Y() {
        return this.step4s;
    }

    public final boolean Z() {
        if (Y() >= 0) goto L5;
    L7:
        return false;
    L5:
        if (this.mediationConfig.isValid() == false) goto L7;
        return true;
    }

    public final void a0() {
        int r0 = this.step4s;
        if (r0 > 0) goto L6;
        r0 = 15000;
    L6:
        this.step4s = r0;
    }
}
