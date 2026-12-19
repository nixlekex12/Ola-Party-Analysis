package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RealtimeAdLoader extends BaseAdLoader {
    public RealtimeAdLoader(@NotNull Context r2, @NotNull VungleApiClient r3, @NotNull com.vungle.ads.internal.executor.a r4, @NotNull com.vungle.ads.internal.omsdk.b r5, @NotNull Downloader r6, @NotNull p r7, @NotNull AdRequest r8) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "vungleApiClient");
        Intrinsics.checkNotNullParameter(r4, "sdkExecutors");
        Intrinsics.checkNotNullParameter(r5, "omInjector");
        Intrinsics.checkNotNullParameter(r6, "downloader");
        Intrinsics.checkNotNullParameter(r7, "pathProvider");
        Intrinsics.checkNotNullParameter(r8, "adRequest");
        super(r2, r3, r4, r5, r6, r7, r8);
    }

    /* JADX INFO: renamed from: requestAd$lambda-0, reason: not valid java name */
    private static final VungleApiClient m113requestAd$lambda0(kotlin.j<VungleApiClient> r0) {
        return r0.getValue();
    }

    private final void sendWinNotification(List<String> r11) {
        boolean r0 = true;
        if (r11 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        ServiceLocator.Companion r1 = ServiceLocator.Companion;
        final Context r2 = getContext();
        kotlin.j r3 = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, new RealtimeAdLoader$sendWinNotification$$inlined$inject$1(r2));
        VungleApiClient r4 = getVungleApiClient();
        String r5 = getAdRequest().getPlacement().getReferenceId();
        com.vungle.ads.internal.model.a r6 = getAdvertisement$vungle_ads_release();
        if (r6 == null) goto L13;
        String r7 = r6.getCreativeId();
    L14:
        com.vungle.ads.internal.model.a r8 = getAdvertisement$vungle_ads_release();
        if (r8 == null) goto L17;
        String r9 = r8.eventId();
    L18:
        com.vungle.ads.internal.network.g r10 = new com.vungle.ads.internal.network.g(r4, r5, r7, r9, getSdkExecutors().getIoExecutor(), getPathProvider(), m114sendWinNotification$lambda2(r3));
        if (r11 == null) goto L24;
        Iterator<T> r12 = r11.iterator();
    L22:
        if (r12.hasNext() == false) goto L26;
        r10.sendWinNotification((String) r12.next(), getSdkExecutors().getJobExecutor());
        goto L22
    L26:
        return;
    L24:
        return;
    L17:
        r9 = null;
        goto L18
    L13:
        r7 = null;
        goto L14
    L5:
        if (r11.isEmpty() != true) goto L7;
        goto L7
    }

    /* JADX INFO: renamed from: sendWinNotification$lambda-2, reason: not valid java name */
    private static final SignalManager m114sendWinNotification$lambda2(kotlin.j<SignalManager> r0) {
        return r0.getValue();
    }

    @Override // com.vungle.ads.internal.load.BaseAdLoader
    public void onAdLoadReady() {
        com.vungle.ads.internal.model.a r0 = getAdvertisement$vungle_ads_release();
        if (r0 == null) goto L5;
        List<String> r1 = r0.getWinNotifications();
    L6:
        sendWinNotification(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.vungle.ads.internal.load.BaseAdLoader
    protected void requestAd() {
        BidPayload r0 = getAdRequest().getAdMarkup();
        if (r0 != null) goto L8;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 208, "Unable to create data object from payload string.", getAdRequest().getPlacement().getReferenceId(), null, null, 24, null);
        AdMarkupInvalidError r1 = new AdMarkupInvalidError();
    L5:
        onAdLoadFailed(r1);
        return;
    L8:
        if (ConfigManager.INSTANCE.rtaDebuggingEnabled() == true) goto L24;
    L14:
        com.vungle.ads.internal.model.a r2 = r0.getAdPayload();
        Integer r3 = r0.getVersion();
        if (r3 != null) goto L18;
    L23:
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 213, "The ad response did not contain valid ad markup.", getAdRequest().getPlacement().getReferenceId(), null, r0.getEventId(), 8, null);
        r1 = new AdMarkupInvalidError();
        goto L5
    L18:
        if (r3.intValue() != 2) goto L23;
        if (r2 == null) goto L23;
        handleAdMetaData(r2);
        return;
    L24:
        String r4 = r0.getDecodedAdsResponse();     // Catch: Throwable -> L13
        o.Companion.d("RTA_DEBUGGER", String.valueOf(r4));     // Catch: Throwable -> L13
        ServiceLocator.Companion r5 = ServiceLocator.Companion;     // Catch: Throwable -> L13
        final Context r6 = getContext();     // Catch: Throwable -> L13
        kotlin.j r7 = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, new RealtimeAdLoader$requestAd$$inlined$inject$1(r6));     // Catch: Throwable -> L13
        if (r4 == null) goto L14;
        new l(m113requestAd$lambda0(r7)).reportAdMarkup(r4);     // Catch: Throwable -> L13
        goto L14
    }
}
