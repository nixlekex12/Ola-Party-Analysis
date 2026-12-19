package com.vungle.ads.internal.bidding;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.d;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.ActivityManager;
import com.vungle.ads.internal.util.o;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlinx.serialization.c;
import kotlinx.serialization.h;
import kotlinx.serialization.json.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class BidTokenEncoder {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final Context context;
    private long enterBackgroundTime;

    @NotNull
    private final kotlinx.serialization.json.a json;
    private int ordinalView;

    @Metadata
    public static final class a extends ActivityManager.c {
        final /* synthetic */ BidTokenEncoder this$0;

        a(BidTokenEncoder r1) {
            this.this$0 = r1;
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onPause() {
            super.onPause();
            this.this$0.onPause$vungle_ads_release();
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onResume() {
            super.onResume();
            this.this$0.onResume$vungle_ads_release();
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new b(null);
    }

    public BidTokenEncoder(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.context = r3;
        this.json = m.b(null, BidTokenEncoder$json$1.INSTANCE, 1, null);
        ActivityManager.Companion.addLifecycleListener(new a(this));
    }

    /* JADX INFO: renamed from: constructV6Token$lambda-0, reason: not valid java name */
    private static final VungleApiClient m101constructV6Token$lambda0(j<VungleApiClient> r0) {
        return r0.getValue();
    }

    private final String generateBidToken() {
        String r1 = constructV6Token$vungle_ads_release();     // Catch: Exception -> L5
        o.a r2 = o.Companion;     // Catch: Exception -> L5
        r2.d("BidTokenEncoder", "BidToken: " + r1);     // Catch: Exception -> L5
        String r3 = com.vungle.ads.internal.util.m.INSTANCE.convertForSending(r1);     // Catch: Exception -> L5
        r2.d("BidTokenEncoder", "After conversion: 6:" + r3);     // Catch: Exception -> L5
        return "6:" + r3;
    L5:
        e = move-exception;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 116, "Fail to gzip bidtoken " + e.getLocalizedMessage(), null, null, null, 28, null);
        return null;
    }

    @VisibleForTesting
    public static /* synthetic */ void getEnterBackgroundTime$vungle_ads_release$annotations() {
    }

    private static /* synthetic */ void getJson$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getOrdinalView$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    @NotNull
    public final String constructV6Token$vungle_ads_release() {
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        final Context r1 = this.context;
        VungleApiClient r2 = m101constructV6Token$lambda0(k.a(LazyThreadSafetyMode.SYNCHRONIZED, new BidTokenEncoder$constructV6Token$$inlined$inject$1(r1)));
        ConfigManager r3 = ConfigManager.INSTANCE;
        d r4 = r2.requestBody(!r3.signalsDisabled(), r3.fpdEnabled());
        com.vungle.ads.internal.model.k r7 = new com.vungle.ads.internal.model.k(r4.getDevice(), r4.getUser(), r4.getExt(), new com.vungle.ads.internal.model.j(VungleApiClient.Companion.getHeaderUa()), this.ordinalView);
        kotlinx.serialization.json.a r5 = this.json;
        c<Object> r6 = h.b(r5.a(), z.m(com.vungle.ads.internal.model.k.class));
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return r5.c(r6, r7);
    }

    @Nullable
    public final String encode() {
        this.ordinalView++;
        return generateBidToken();
    }

    public final long getEnterBackgroundTime$vungle_ads_release() {
        return this.enterBackgroundTime;
    }

    public final int getOrdinalView$vungle_ads_release() {
        return this.ordinalView;
    }

    @VisibleForTesting
    public final void onPause$vungle_ads_release() {
        this.enterBackgroundTime = System.currentTimeMillis();
    }

    @VisibleForTesting
    public final void onResume$vungle_ads_release() {
        if (this.enterBackgroundTime != 0) goto L6;
        o.Companion.d("BidTokenEncoder", "BidTokenEncoder#onResume skipped");
        return;
    L6:
        long r0 = System.currentTimeMillis();
        long r4 = ConfigManager.INSTANCE.getSessionTimeout();
        if (r0 <= (this.enterBackgroundTime + r4)) goto L10;
        this.ordinalView = 0;
        this.enterBackgroundTime = 0;
        return;
    }

    public final void setEnterBackgroundTime$vungle_ads_release(long r1) {
        this.enterBackgroundTime = r1;
    }

    public final void setOrdinalView$vungle_ads_release(int r1) {
        this.ordinalView = r1;
    }
}
