package com.vungle.ads.internal.load;

import android.content.Context;
import com.google.android.gms.location.LocationRequest;
import com.vungle.ads.AdFailedToDownloadError;
import com.vungle.ads.AdRetryActiveError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InternalError;
import com.vungle.ads.NoServeError;
import com.vungle.ads.VungleError;
import com.vungle.ads.b1;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.p;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class g extends BaseAdLoader {

    @Metadata
    public static final class a implements com.vungle.ads.internal.network.b<com.vungle.ads.internal.model.a> {
        final /* synthetic */ com.vungle.ads.internal.model.i $placement;
        final /* synthetic */ g this$0;

        a(g r1, com.vungle.ads.internal.model.i r2) {
            this.this$0 = r1;
            this.$placement = r2;
        }

        public static /* synthetic */ void a(g r0, com.vungle.ads.internal.model.i r1, com.vungle.ads.internal.network.d r2) {
            m116onResponse$lambda0(r0, r1, r2);
        }

        public static /* synthetic */ void b(g r0, Throwable r1, com.vungle.ads.internal.model.i r2) {
            m115onFailure$lambda1(r0, r1, r2);
        }

        /* JADX INFO: renamed from: onFailure$lambda-1, reason: not valid java name */
        private static final void m115onFailure$lambda1(g r17, Throwable r18, com.vungle.ads.internal.model.i r19) {
            Intrinsics.checkNotNullParameter(r17, "this$0");
            Intrinsics.checkNotNullParameter(r19, "$placement");
            VungleError r1 = g.access$retrofitToVungleError(r17, r18);
            r17.onAdLoadFailed(r1);
            int r2 = r1.getCode();
            String r4 = null;
            if (r2 != 10020) goto L5;
            AnalyticsClient r3 = AnalyticsClient.INSTANCE;
            String r5 = r19.getReferenceId();
            com.vungle.ads.internal.model.a r6 = r17.getAdvertisement$vungle_ads_release();
            if (r6 == null) goto L25;
            String r7 = r6.getCreativeId();
        L26:
            com.vungle.ads.internal.model.a r0 = r17.getAdvertisement$vungle_ads_release();
            if (r0 == null) goto L29;
            r4 = r0.eventId();
        L29:
            r3.logError$vungle_ads_release(101, "Ads request error.", r5, r7, r4);
            return;
        L25:
            r7 = null;
            goto L26
        L5:
            if (r2 == 10047) goto L14;
            AnalyticsClient r8 = AnalyticsClient.INSTANCE;
            String r9 = r19.getReferenceId();
            com.vungle.ads.internal.model.a r10 = r17.getAdvertisement$vungle_ads_release();
            if (r10 == null) goto L9;
            String r11 = r10.getCreativeId();
        L10:
            com.vungle.ads.internal.model.a r12 = r17.getAdvertisement$vungle_ads_release();
            if (r12 == null) goto L13;
            r4 = r12.eventId();
        L13:
            r8.logError$vungle_ads_release(103, "Unable to decode ads response.", r9, r11, r4);
            return;
        L9:
            r11 = null;
            goto L10
        L14:
            AnalyticsClient r13 = AnalyticsClient.INSTANCE;
            String r14 = r19.getReferenceId();
            com.vungle.ads.internal.model.a r15 = r17.getAdvertisement$vungle_ads_release();
            if (r15 == null) goto L17;
            String r16 = r15.getCreativeId();
        L18:
            com.vungle.ads.internal.model.a r20 = r17.getAdvertisement$vungle_ads_release();
            if (r20 == null) goto L21;
            r4 = r20.eventId();
        L21:
            r13.logError$vungle_ads_release(217, "Timeout for ads call.", r14, r16, r4);
            return;
        L17:
            r16 = null;
            goto L18
        }

        /* JADX INFO: renamed from: onResponse$lambda-0, reason: not valid java name */
        private static final void m116onResponse$lambda0(g r9, com.vungle.ads.internal.model.i r10, com.vungle.ads.internal.network.d r11) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            Intrinsics.checkNotNullParameter(r10, "$placement");
            if (r9.getVungleApiClient().getRetryAfterHeaderValue(r10.getReferenceId()) <= 0) goto L7;
            VungleError r12 = new AdRetryError().logError$vungle_ads_release();
        L5:
            r9.onAdLoadFailed(r12);
            return;
        L7:
            boolean r0 = false;
            if (r11 != null) goto L10;
        L12:
            if (r0 == false) goto L14;
            AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, LocationRequest.PRIORITY_LOW_POWER, "Failed to get a successful response from the API call", r10.getReferenceId(), null, null, 24, null);
            r12 = new NoServeError();
            goto L5
        L14:
            com.vungle.ads.internal.model.a.c r1 = null;
            if (r11 == null) goto L17;
            com.vungle.ads.internal.model.a r13 = (com.vungle.ads.internal.model.a) r11.body();
        L18:
            if (r13 == null) goto L20;
            r1 = r13.adUnit();
        L20:
            if (r1 != null) goto L22;
            AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 215, "Ad response is empty.", r10.getReferenceId(), null, null, 24, null);
            r12 = new NoServeError();
            goto L5
        L22:
            r9.handleAdMetaData(r13);
            return;
        L17:
            r13 = null;
            goto L18
        L10:
            if (r11.isSuccessful() == true) goto L12;
            r0 = true;
            goto L12
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(@Nullable com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> r4, @Nullable final Throwable r5) {
            VungleThreadPoolExecutor r6 = this.this$0.getSdkExecutors().getBackgroundExecutor();
            final g r0 = this.this$0;
            final com.vungle.ads.internal.model.i r1 = this.$placement;
            r6.execute(new f(r0, r5, r1));
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(@Nullable com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> r4, @Nullable final com.vungle.ads.internal.network.d<com.vungle.ads.internal.model.a> r5) {
            VungleThreadPoolExecutor r6 = this.this$0.getSdkExecutors().getBackgroundExecutor();
            final g r0 = this.this$0;
            final com.vungle.ads.internal.model.i r1 = this.$placement;
            r6.execute(new e(r0, r1, r5));
        }
    }

    public g(@NotNull Context r2, @NotNull VungleApiClient r3, @NotNull com.vungle.ads.internal.executor.a r4, @NotNull com.vungle.ads.internal.omsdk.b r5, @NotNull Downloader r6, @NotNull p r7, @NotNull AdRequest r8) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "vungleApiClient");
        Intrinsics.checkNotNullParameter(r4, "sdkExecutors");
        Intrinsics.checkNotNullParameter(r5, "omInjector");
        Intrinsics.checkNotNullParameter(r6, "downloader");
        Intrinsics.checkNotNullParameter(r7, "pathProvider");
        Intrinsics.checkNotNullParameter(r8, "adRequest");
        super(r2, r3, r4, r5, r6, r7, r8);
    }

    public static final /* synthetic */ VungleError access$retrofitToVungleError(g r0, Throwable r1) {
        return r0.retrofitToVungleError(r1);
    }

    private final void fetchAdMetadata(b1 r3, com.vungle.ads.internal.model.i r4) {
        if (getVungleApiClient().checkIsRetryAfterActive(r4.getReferenceId()) == false) goto L6;
        onAdLoadFailed(new AdRetryActiveError().logError$vungle_ads_release());
        return;
    L6:
        com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> r5 = getVungleApiClient().requestAd(r4.getReferenceId(), r3);
        if (r5 != null) goto L10;
        onAdLoadFailed(new AdFailedToDownloadError());
        return;
    L10:
        r5.enqueue(new a(this, r4));
    }

    private final VungleError retrofitToVungleError(Throwable r4) {
        if ((r4 instanceof UnknownHostException) == false) goto L6;
        return new AdFailedToDownloadError();
    L6:
        if ((r4 instanceof SocketTimeoutException) == false) goto L9;
        return new InternalError(10047, null, 2, null);
    L9:
        if ((r4 instanceof IOException) == false) goto L12;
        return new InternalError(10020, null, 2, null);
    L12:
        return new AdFailedToDownloadError();
    }

    @Override // com.vungle.ads.internal.load.BaseAdLoader
    public void onAdLoadReady() {
    }

    @Override // com.vungle.ads.internal.load.BaseAdLoader
    protected void requestAd() {
        fetchAdMetadata(getAdRequest().getRequestAdSize(), getAdRequest().getPlacement());
    }
}
