package com.vungle.ads;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Keep;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.VungleInternal;
import com.vungle.ads.internal.network.VungleApiClient;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VungleAds {

    @NotNull
    public static final a Companion = null;

    @JvmField
    @NotNull
    public static final com.vungle.ads.fpd.b firstPartyData = null;

    @NotNull
    private static VungleInitializer initializer;

    @NotNull
    private static VungleInternal vungleInternal;

    @Keep
    @Metadata
    public static final enum WrapperFramework extends Enum<WrapperFramework> {
        private static final /* synthetic */ WrapperFramework[] $VALUES = null;
        public static final WrapperFramework admob = null;
        public static final WrapperFramework adtoapp = null;
        public static final WrapperFramework aerserv = null;
        public static final WrapperFramework air = null;
        public static final WrapperFramework appodeal = null;
        public static final WrapperFramework cocos2dx = null;
        public static final WrapperFramework corona = null;
        public static final WrapperFramework dfp = null;
        public static final WrapperFramework fyber = null;
        public static final WrapperFramework heyzap = null;
        public static final WrapperFramework ironsource = null;
        public static final WrapperFramework marmalade = null;
        public static final WrapperFramework max = null;
        public static final WrapperFramework mopub = null;
        public static final WrapperFramework none = null;
        public static final WrapperFramework tapdaq = null;
        public static final WrapperFramework unity = null;
        public static final WrapperFramework upsight = null;
        public static final WrapperFramework vunglehbs = null;

        private static final /* synthetic */ WrapperFramework[] $values() {
            return new WrapperFramework[]{admob, air, cocos2dx, corona, dfp, heyzap, marmalade, mopub, unity, fyber, ironsource, upsight, appodeal, aerserv, adtoapp, tapdaq, vunglehbs, max, none};
        }

        static {
            admob = new WrapperFramework("admob", 0);
            air = new WrapperFramework("air", 1);
            cocos2dx = new WrapperFramework("cocos2dx", 2);
            corona = new WrapperFramework("corona", 3);
            dfp = new WrapperFramework("dfp", 4);
            heyzap = new WrapperFramework("heyzap", 5);
            marmalade = new WrapperFramework("marmalade", 6);
            mopub = new WrapperFramework("mopub", 7);
            unity = new WrapperFramework("unity", 8);
            fyber = new WrapperFramework("fyber", 9);
            ironsource = new WrapperFramework("ironsource", 10);
            upsight = new WrapperFramework("upsight", 11);
            appodeal = new WrapperFramework("appodeal", 12);
            aerserv = new WrapperFramework("aerserv", 13);
            adtoapp = new WrapperFramework("adtoapp", 14);
            tapdaq = new WrapperFramework("tapdaq", 15);
            vunglehbs = new WrapperFramework("vunglehbs", 16);
            max = new WrapperFramework("max", 17);
            none = new WrapperFramework("none", 18);
            $VALUES = $values();
        }

        private WrapperFramework(String r1, int r2) {
            super(r1, r2);
        }

        public static WrapperFramework valueOf(String r1) {
            return (WrapperFramework) Enum.valueOf(WrapperFramework.class, r1);
        }

        public static WrapperFramework[] values() {
            return (WrapperFramework[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void deInit$vungle_ads_release() {
            VungleAds.access$getInitializer$cp().deInit$vungle_ads_release();
        }

        @JvmStatic
        @Nullable
        public final String getBiddingToken(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return VungleAds.access$getVungleInternal$cp().getAvailableBidTokens(r2);
        }

        @JvmStatic
        @NotNull
        public final String getSdkVersion() {
            return VungleAds.access$getVungleInternal$cp().getSdkVersion();
        }

        @JvmStatic
        public final void init(@NotNull Context r3, @NotNull String r4, @NotNull e0 r5) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "appId");
            Intrinsics.checkNotNullParameter(r5, "callback");
            if ((r3 instanceof Application) == true) goto L5;
            r3 = r3.getApplicationContext();
        L5:
            VungleInitializer r0 = VungleAds.access$getInitializer$cp();
            Intrinsics.checkNotNullExpressionValue(r3, "appContext");
            r0.init(r4, r3, r5);
        }

        @JvmStatic
        public final boolean isInitialized() {
            return VungleAds.access$getInitializer$cp().isInitialized();
        }

        @JvmStatic
        public final boolean isInline(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "placementId");
            com.vungle.ads.internal.model.i r3 = ConfigManager.INSTANCE.getPlacement(r2);
            if (r3 != null) goto L7;
            return false;
        L7:
            return r3.isInline();
        }

        @JvmStatic
        public final void setIntegrationName(@NotNull WrapperFramework r10, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r10, "wrapperFramework");
            Intrinsics.checkNotNullParameter(r11, "wrapperFrameworkVersion");
            if (r10 == WrapperFramework.none) goto L14;
            VungleApiClient.a r0 = VungleApiClient.Companion;
            r0.setWRAPPER_FRAMEWORK_SELECTED$vungle_ads_release(r10);
            String r8 = r0.getHeaderUa();
            if (r11.length() <= 0) goto L7;
            boolean r2 = true;
        L8:
            if (r2 == false) goto L10;
            String r12 = '/' + r11;
        L11:
            String r13 = r10 + r12;
            if (new HashSet(kotlin.text.h.J0(r8, new String[]{";"}, false, 0, 6, null)).add(r13) == false) goto L16;
            r0.setHeaderUa(r8 + ';' + r13);
        L16:
            if (isInitialized() == false) goto L19;
            com.vungle.ads.internal.util.o.Companion.w("VungleAds", "VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
            return;
        L19:
            return;
        L10:
            r12 = "";
            goto L11
        L7:
            r2 = false;
            goto L8
        L14:
            com.vungle.ads.internal.util.o.Companion.e("VungleAds", "Wrapper is null or is none");
            goto L16
        }
    }

    static {
        Companion = new a(null);
        vungleInternal = new VungleInternal();
        initializer = new VungleInitializer();
        firstPartyData = new com.vungle.ads.fpd.b();
    }

    public VungleAds() {
    }

    public static final /* synthetic */ VungleInitializer access$getInitializer$cp() {
        return initializer;
    }

    public static final /* synthetic */ VungleInternal access$getVungleInternal$cp() {
        return vungleInternal;
    }

    @JvmStatic
    @Nullable
    public static final String getBiddingToken(@NotNull Context r1) {
        return Companion.getBiddingToken(r1);
    }

    @JvmStatic
    @NotNull
    public static final String getSdkVersion() {
        return Companion.getSdkVersion();
    }

    @JvmStatic
    public static final void init(@NotNull Context r1, @NotNull String r2, @NotNull e0 r3) {
        Companion.init(r1, r2, r3);
    }

    @JvmStatic
    public static final boolean isInitialized() {
        return Companion.isInitialized();
    }

    @JvmStatic
    public static final boolean isInline(@NotNull String r1) {
        return Companion.isInline(r1);
    }

    @JvmStatic
    public static final void setIntegrationName(@NotNull WrapperFramework r1, @NotNull String r2) {
        Companion.setIntegrationName(r1, r2);
    }
}
