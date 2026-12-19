package com.vungle.ads.internal.load;

import android.content.Context;
import android.webkit.URLUtil;
import androidx.annotation.WorkerThread;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.AssetDownloadError;
import com.vungle.ads.InternalError;
import com.vungle.ads.MraidJsError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.a1;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.UnzipUtility;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import com.vungle.ads.z0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class BaseAdLoader {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final List<AdAsset> adAssets;

    @Nullable
    private com.vungle.ads.internal.load.a adLoaderCallback;

    @NotNull
    private final AdRequest adRequest;

    @Nullable
    private com.vungle.ads.internal.model.a advertisement;

    @NotNull
    private a1 assetDownloadDurationMetric;

    @NotNull
    private final Context context;

    @NotNull
    private final AtomicLong downloadCount;

    @NotNull
    private final AtomicLong downloadRequiredCount;

    /* JADX INFO: renamed from: downloader, reason: collision with root package name */
    @NotNull
    private final Downloader f858downloader;

    @NotNull
    private AtomicBoolean fullyDownloaded;

    @NotNull
    private z0 mainVideoSizeMetric;

    @NotNull
    private AtomicBoolean notifyFailed;

    @NotNull
    private AtomicBoolean notifySuccess;

    @NotNull
    private final com.vungle.ads.internal.omsdk.b omInjector;

    @NotNull
    private final p pathProvider;

    @NotNull
    private AtomicBoolean requiredAssetDownloaded;

    @NotNull
    private final com.vungle.ads.internal.executor.a sdkExecutors;

    @NotNull
    private z0 templateHtmlSizeMetric;

    @NotNull
    private z0 templateSizeMetric;

    @NotNull
    private final VungleApiClient vungleApiClient;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        private final String description;

        @NotNull
        private final String descriptionExternal;
        private final boolean errorIsTerminal;
        private final int reason;

        public b(int r2, @NotNull String r3, @NotNull String r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r3, "description");
            Intrinsics.checkNotNullParameter(r4, "descriptionExternal");
            this.reason = r2;
            this.description = r3;
            this.descriptionExternal = r4;
            this.errorIsTerminal = r5;
        }

        public /* synthetic */ b(int r1, String r2, String r3, boolean r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 4) == 0) goto L6;
            r3 = r2;
        L6:
            if ((r5 & 8) == 0) goto L8;
            r4 = false;
        L8:
            this(r1, r2, r3, r4);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getDescriptionExternal() {
            return this.descriptionExternal;
        }

        public final boolean getErrorIsTerminal() {
            return this.errorIsTerminal;
        }

        public final int getReason() {
            return this.reason;
        }
    }

    @Metadata
    public static final class c implements AssetDownloadListener {
        final /* synthetic */ BaseAdLoader this$0;

        c(BaseAdLoader r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(File r0, c r1, DownloadRequest r2, BaseAdLoader r3) {
            m112onSuccess$lambda1(r0, r1, r2, r3);
        }

        public static /* synthetic */ void b(BaseAdLoader r0, DownloadRequest r1) {
            m111onError$lambda0(r0, r1);
        }

        /* JADX INFO: renamed from: onError$lambda-0, reason: not valid java name */
        private static final void m111onError$lambda0(BaseAdLoader r4, DownloadRequest r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$downloadRequest");
            BaseAdLoader.access$getFullyDownloaded$p(r4).set(false);
            if (r5.getAsset().isRequired() == false) goto L6;
            BaseAdLoader.access$getRequiredAssetDownloaded$p(r4).set(false);
        L6:
            if (r5.getAsset().isRequired() == false) goto L12;
            if (BaseAdLoader.access$getDownloadRequiredCount$p(r4).decrementAndGet() > 0) goto L12;
            r4.onAdLoadFailed(new AssetDownloadError());
            r4.cancel();
            return;
        L12:
            if (BaseAdLoader.access$getDownloadCount$p(r4).decrementAndGet() > 0) goto L15;
            r4.onAdLoadFailed(new AssetDownloadError());
            return;
        }

        /* JADX INFO: renamed from: onSuccess$lambda-1, reason: not valid java name */
        private static final void m112onSuccess$lambda1(File r8, c r9, DownloadRequest r10, BaseAdLoader r11) {
            Intrinsics.checkNotNullParameter(r8, "$file");
            Intrinsics.checkNotNullParameter(r9, "this$0");
            Intrinsics.checkNotNullParameter(r10, "$downloadRequest");
            Intrinsics.checkNotNullParameter(r11, "this$1");
            if (r8.exists() == true) goto L6;
            r9.onError(new AssetDownloadListener.DownloadError(-1, new IOException("Downloaded file not found!"), AssetDownloadListener.DownloadError.ErrorReason.Companion.getFILE_NOT_FOUND_ERROR()), r10);
            return;
        L6:
            AdAsset r12 = r10.getAsset();
            r12.setFileSize(r8.length());
            r12.setStatus(AdAsset.Status.DOWNLOAD_SUCCESS);
            String r1 = null;
            if (r10.isTemplate() == false) goto L20;
            r10.stopRecord();
            if (r10.isHtmlTemplate() == false) goto L11;
            z0 r0 = BaseAdLoader.access$getTemplateHtmlSizeMetric$p(r11);
        L12:
            z0 r3 = r0;
            r3.setValue(Long.valueOf(r8.length()));
            AnalyticsClient r2 = AnalyticsClient.INSTANCE;
            String r4 = r11.getAdRequest().getPlacement().getReferenceId();
            com.vungle.ads.internal.model.a r13 = r11.getAdvertisement$vungle_ads_release();
            if (r13 == null) goto L15;
            String r5 = r13.getCreativeId();
        L16:
            com.vungle.ads.internal.model.a r14 = r11.getAdvertisement$vungle_ads_release();
            if (r14 != null) goto L27;
        L28:
            String r6 = null;
        L29:
            r2.logMetric$vungle_ads_release(r3, r4, r5, r6, r12.getServerPath());
        L30:
            com.vungle.ads.internal.model.a r15 = r11.getAdvertisement$vungle_ads_release();
            if (r15 == null) goto L34;
            r15.updateAdAssetPath(r12);
        L34:
            if (r10.isTemplate() == false) goto L41;
            if (BaseAdLoader.access$processVmTemplate(r11, r12, r11.getAdvertisement$vungle_ads_release()) == true) goto L41;
            BaseAdLoader.access$getFullyDownloaded$p(r11).set(false);
            if (r12.isRequired() == false) goto L41;
            BaseAdLoader.access$getRequiredAssetDownloaded$p(r11).set(false);
        L41:
            if (r12.isRequired() == false) goto L50;
            if (BaseAdLoader.access$getDownloadRequiredCount$p(r11).decrementAndGet() > 0) goto L50;
            if (BaseAdLoader.access$getRequiredAssetDownloaded$p(r11).get() == false) goto L47;
            BaseAdLoader.access$onAdReady(r11);
            goto L50
        L47:
            r11.onAdLoadFailed(new AssetDownloadError());
            r11.cancel();
            return;
        L50:
            if (BaseAdLoader.access$getDownloadCount$p(r11).decrementAndGet() <= 0) goto L52;
            return;
        L52:
            if (BaseAdLoader.access$getFullyDownloaded$p(r11).get() == false) goto L57;
            AdRequest r16 = r11.getAdRequest();
            com.vungle.ads.internal.model.a r17 = r11.getAdvertisement$vungle_ads_release();
            if (r17 == null) goto L56;
            r1 = r17.eventId();
        L56:
            r11.onDownloadCompleted(r16, r1);
            return;
        L57:
            r11.onAdLoadFailed(new AssetDownloadError());
            return;
        L27:
            r6 = r14.eventId();
            goto L29
        L15:
            r5 = null;
            goto L16
        L11:
            r0 = BaseAdLoader.access$getTemplateSizeMetric$p(r11);
            goto L12
        L20:
            if (r10.isMainVideo() == false) goto L30;
            BaseAdLoader.access$getMainVideoSizeMetric$p(r11).setValue(Long.valueOf(r8.length()));
            r2 = AnalyticsClient.INSTANCE;
            r3 = BaseAdLoader.access$getMainVideoSizeMetric$p(r11);
            r4 = r11.getAdRequest().getPlacement().getReferenceId();
            com.vungle.ads.internal.model.a r18 = r11.getAdvertisement$vungle_ads_release();
            if (r18 == null) goto L24;
            r5 = r18.getCreativeId();
        L25:
            r14 = r11.getAdvertisement$vungle_ads_release();
            if (r14 == null) goto L28;
        L24:
            r5 = null;
            goto L25
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onError(@Nullable AssetDownloadListener.DownloadError r5, @NotNull final DownloadRequest r6) {
            Intrinsics.checkNotNullParameter(r6, "downloadRequest");
            o.a r0 = o.Companion;
            StringBuilder r1 = new StringBuilder();
            r1.append("onError called: reason ");
            Throwable r2 = null;
            if (r5 == null) goto L5;
            Integer r3 = Integer.valueOf(r5.getReason());
        L6:
            r1.append(r3);
            r1.append("; cause ");
            if (r5 == null) goto L9;
            r2 = r5.getCause();
        L9:
            r1.append(r2);
            r0.e("BaseAdLoader", r1.toString());
            VungleThreadPoolExecutor r7 = this.this$0.getSdkExecutors().getBackgroundExecutor();
            final BaseAdLoader r4 = this.this$0;
            r7.execute(new com.vungle.ads.internal.load.c(r4, r6));
            return;
        L5:
            r3 = null;
            goto L6
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onSuccess(@NotNull final File r4, @NotNull final DownloadRequest r5) {
            Intrinsics.checkNotNullParameter(r4, "file");
            Intrinsics.checkNotNullParameter(r5, "downloadRequest");
            VungleThreadPoolExecutor r0 = this.this$0.getSdkExecutors().getBackgroundExecutor();
            final BaseAdLoader r1 = this.this$0;
            r0.execute(new com.vungle.ads.internal.load.d(r4, this, r5, r1));
        }
    }

    @Metadata
    public static final class d implements i.a {
        final /* synthetic */ com.vungle.ads.internal.load.a $adLoaderCallback;
        final /* synthetic */ BaseAdLoader this$0;

        d(BaseAdLoader r1, com.vungle.ads.internal.load.a r2) {
            this.this$0 = r1;
            this.$adLoaderCallback = r2;
        }

        @Override // com.vungle.ads.internal.load.i.a
        public void onDownloadResult(int r14) {
            if (r14 != 10) goto L5;
        L7:
            if (r14 != 10) goto L9;
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk$SDKMetric.SDKMetricType.MRAID_DOWNLOAD_JS_RETRY_SUCCESS, 0, this.this$0.getAdRequest().getPlacement().getReferenceId(), null, null, null, 58, null);
        L9:
            this.this$0.requestAd();
            return;
        L5:
            if (r14 == 13) goto L7;
            this.$adLoaderCallback.onFailure(new MraidJsError(null, 1, null));
        }
    }

    @Metadata
    public static final class e implements UnzipUtility.a {
        final /* synthetic */ List<String> $existingPaths;

        e(List<String> r1) {
            this.$existingPaths = r1;
        }

        @Override // com.vungle.ads.internal.util.UnzipUtility.a
        public boolean matches(@Nullable String r8) {
            if (r8 != null) goto L5;
        L8:
            boolean r2 = true;
        L9:
            if (r2 == false) goto L11;
            return true;
        L11:
            File r3 = new File(r8);
            Iterator<String> r9 = this.$existingPaths.iterator();
        L13:
            if (r9.hasNext() == false) goto L20;
            File r4 = new File(r9.next());
            if (Intrinsics.c(r4, r3) == true) goto L16;
            String r5 = r3.getPath();
            Intrinsics.checkNotNullExpressionValue(r5, "toExtract.path");
            if (kotlin.text.h.P(r5, r4.getPath() + File.separator, false, 2, null) == false) goto L13;
            return false;
        L16:
            return false;
        L20:
            return true;
        L5:
            if (r8.length() == 0) goto L8;
            r2 = false;
            goto L9
        }
    }

    static {
        Companion = new a(null);
    }

    public BaseAdLoader(@NotNull Context r2, @NotNull VungleApiClient r3, @NotNull com.vungle.ads.internal.executor.a r4, @NotNull com.vungle.ads.internal.omsdk.b r5, @NotNull Downloader r6, @NotNull p r7, @NotNull AdRequest r8) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "vungleApiClient");
        Intrinsics.checkNotNullParameter(r4, "sdkExecutors");
        Intrinsics.checkNotNullParameter(r5, "omInjector");
        Intrinsics.checkNotNullParameter(r6, "downloader");
        Intrinsics.checkNotNullParameter(r7, "pathProvider");
        Intrinsics.checkNotNullParameter(r8, "adRequest");
        this.context = r2;
        this.vungleApiClient = r3;
        this.sdkExecutors = r4;
        this.omInjector = r5;
        this.f858downloader = r6;
        this.pathProvider = r7;
        this.adRequest = r8;
        this.downloadCount = new AtomicLong(0);
        this.downloadRequiredCount = new AtomicLong(0);
        this.notifySuccess = new AtomicBoolean(false);
        this.notifyFailed = new AtomicBoolean(false);
        this.adAssets = new ArrayList();
        this.fullyDownloaded = new AtomicBoolean(true);
        this.requiredAssetDownloaded = new AtomicBoolean(true);
        this.mainVideoSizeMetric = new z0(Sdk$SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.templateSizeMetric = new z0(Sdk$SDKMetric.SDKMetricType.TEMPLATE_ZIP_SIZE);
        this.templateHtmlSizeMetric = new z0(Sdk$SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.assetDownloadDurationMetric = new a1(Sdk$SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
    }

    public static /* synthetic */ void a(BaseAdLoader r0, com.vungle.ads.internal.load.a r1) {
        m110loadAd$lambda0(r0, r1);
    }

    public static final /* synthetic */ AtomicLong access$getDownloadCount$p(BaseAdLoader r0) {
        return r0.downloadCount;
    }

    public static final /* synthetic */ AtomicLong access$getDownloadRequiredCount$p(BaseAdLoader r0) {
        return r0.downloadRequiredCount;
    }

    public static final /* synthetic */ AtomicBoolean access$getFullyDownloaded$p(BaseAdLoader r0) {
        return r0.fullyDownloaded;
    }

    public static final /* synthetic */ z0 access$getMainVideoSizeMetric$p(BaseAdLoader r0) {
        return r0.mainVideoSizeMetric;
    }

    public static final /* synthetic */ AtomicBoolean access$getRequiredAssetDownloaded$p(BaseAdLoader r0) {
        return r0.requiredAssetDownloaded;
    }

    public static final /* synthetic */ z0 access$getTemplateHtmlSizeMetric$p(BaseAdLoader r0) {
        return r0.templateHtmlSizeMetric;
    }

    public static final /* synthetic */ z0 access$getTemplateSizeMetric$p(BaseAdLoader r0) {
        return r0.templateSizeMetric;
    }

    public static final /* synthetic */ void access$onAdReady(BaseAdLoader r0) {
        r0.onAdReady();
    }

    public static final /* synthetic */ boolean access$processVmTemplate(BaseAdLoader r0, AdAsset r1, com.vungle.ads.internal.model.a r2) {
        return r0.processVmTemplate(r1, r2);
    }

    private final void downloadAssets(com.vungle.ads.internal.model.a r9) {
        this.assetDownloadDurationMetric.markStart();
        this.downloadCount.set(this.adAssets.size());
        AtomicLong r0 = this.downloadRequiredCount;
        List<AdAsset> r1 = this.adAssets;
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Object r4 = r3.next();
        if (((AdAsset) r4).isRequired() == false) goto L4;
        r2.add(r4);
        goto L4
    L8:
        r0.set(r2.size());
        Iterator<AdAsset> r5 = this.adAssets.iterator();
    L10:
        if (r5.hasNext() == false) goto L15;
        AdAsset r6 = r5.next();
        DownloadRequest r7 = new DownloadRequest(getAssetPriority(r6), r6, this.adRequest.getPlacement().getReferenceId(), r9.getCreativeId(), r9.eventId());
        if (r7.isTemplate() == false) goto L14;
        r7.startRecord();
    L14:
        this.f858downloader.download(r7, getAssetDownloadListener());
        goto L10
    }

    private final boolean fileIsValid(File r4, AdAsset r5) {
        if (r4.exists() == true) goto L5;
    L7:
        return false;
    L5:
        if (r4.length() != r5.getFileSize()) goto L7;
        return true;
    }

    private final AssetDownloadListener getAssetDownloadListener() {
        return new c(this);
    }

    private final DownloadRequest.Priority getAssetPriority(AdAsset r1) {
        if (r1.isRequired() == false) goto L6;
        return DownloadRequest.Priority.CRITICAL;
    L6:
        return DownloadRequest.Priority.HIGHEST;
    }

    private final File getDestinationDir(com.vungle.ads.internal.model.a r2) {
        return this.pathProvider.getDownloadsDirForAd(r2.eventId());
    }

    private final b getErrorInfo(com.vungle.ads.internal.model.a r12) {
        com.vungle.ads.internal.model.a.c r0 = r12.adUnit();
        if (r0 == null) goto L7;
        Integer r1 = r0.getErrorCode();
        if (r1 == null) goto L7;
        int r2 = r1.intValue();
    L8:
        com.vungle.ads.internal.model.a.c r3 = r12.adUnit();
        String r4 = null;
        if (r3 == null) goto L11;
        Integer r5 = r3.getSleep();
    L12:
        com.vungle.ads.internal.model.a.c r13 = r12.adUnit();
        if (r13 == null) goto L16;
        r4 = r13.getInfo();
    L16:
        if (r2 == 10001) goto L28;
        if (r2 == 10002) goto L28;
        if (r2 == 20001) goto L28;
        if (r2 == 30001) goto L28;
        if (r2 == 30002) goto L28;
        return new b(212, "Response error: " + r5, "Request failed with error: 212, " + r4, false, 8, null);
    L28:
        return new b(r2, "Response error: " + r5, "Request failed with error: " + r2 + ", " + r4, false, 8, null);
    L11:
        r5 = null;
    L7:
        r2 = 212;
        goto L8
    }

    /* JADX INFO: renamed from: handleAdMetaData$lambda-5, reason: not valid java name */
    private static final SignalManager m109handleAdMetaData$lambda5(kotlin.j<SignalManager> r0) {
        return r0.getValue();
    }

    private final boolean injectMraidJS(File r7) {
        File r1 = new File(r7.getPath(), "mraid.js");     // Catch: Exception -> L7
        File r0 = new File(this.pathProvider.getJsAssetDir(ConfigManager.INSTANCE.getMraidJsVersion()), "mraid.min.js");     // Catch: Exception -> L7
        if (r0.exists() == false) goto L12;
        kotlin.io.g.v(r0, r1, true, 0, 4, null);     // Catch: Exception -> L7
        return true;
    L12:
        return true;
    L7:
        e = move-exception;
        o.Companion.e("BaseAdLoader", "Failed to inject mraid.js: " + e.getMessage());
        return false;
    }

    private final boolean isUrlValid(String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return false;
    L11:
        if (URLUtil.isHttpsUrl(r4) == false) goto L13;
    L14:
        return true;
    L13:
        if (URLUtil.isHttpUrl(r4) == true) goto L14;
        return false;
    L5:
        if (r4.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    /* JADX INFO: renamed from: loadAd$lambda-0, reason: not valid java name */
    private static final void m110loadAd$lambda0(BaseAdLoader r11, com.vungle.ads.internal.load.a r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$adLoaderCallback");
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk$SDKMetric.SDKMetricType.LOAD_AD_API, 0, r11.adRequest.getPlacement().getReferenceId(), null, null, null, 58, null);
        i.INSTANCE.downloadJs(r11.pathProvider, r11.f858downloader, r11.sdkExecutors.getBackgroundExecutor(), new d(r11, r12));
    }

    private final void onAdReady() {
        com.vungle.ads.internal.model.a r0 = this.advertisement;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.notifyFailed.get() == false) goto L7;
        return;
    L7:
        if (this.notifySuccess.compareAndSet(false, true) == false) goto L14;
        onAdLoadReady();
        com.vungle.ads.internal.load.a r1 = this.adLoaderCallback;
        if (r1 == null) goto L15;
        r1.onSuccess(r0);
        return;
    L15:
        return;
    }

    private final boolean processVmTemplate(AdAsset r6, com.vungle.ads.internal.model.a r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (r6.getStatus() == AdAsset.Status.DOWNLOAD_SUCCESS) goto L9;
        return false;
    L9:
        if (r6.getLocalPath().length() != 0) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L14;
        return false;
    L14:
        File r2 = new File(r6.getLocalPath());
        if (fileIsValid(r2, r6) == true) goto L17;
        return false;
    L17:
        File r3 = getDestinationDir(r7);
        if (r3 != null) goto L20;
    L36:
        o.Companion.e("BaseAdLoader", "Unable to access Destination Directory");
        return false;
    L20:
        if (r3.isDirectory() == false) goto L36;
        if (r6.getFileType() != AdAsset.FileType.ZIP) goto L28;
        if (unzipFile(r7, r2, r3) == true) goto L28;
        return false;
    L28:
        if (r7.omEnabled() == true) goto L38;
    L34:
        boolean r8 = injectMraidJS(r3);
        com.vungle.ads.internal.util.i.printDirectoryTree(r3);
        return r8;
    L38:
        this.omInjector.injectJsFiles(r3);     // Catch: Exception -> L31
    L31:
        e = move-exception;
        o.Companion.e("BaseAdLoader", "Failed to inject OMSDK: " + e.getMessage());
        return false;
    L11:
        r1 = false;
        goto L12
    }

    private final boolean unzipFile(com.vungle.ads.internal.model.a r9, File r10, File r11) {
        ArrayList r0 = new ArrayList();
        Iterator<AdAsset> r1 = this.adAssets.iterator();
    L4:
        if (r1.hasNext() == false) goto L18;
        AdAsset r2 = r1.next();
        if (r2.getFileType() != AdAsset.FileType.ASSET) goto L4;
        r0.add(r2.getLocalPath());
        goto L4
    L18:
        UnzipUtility r3 = UnzipUtility.INSTANCE;     // Catch: Exception -> L15
        String r4 = r10.getPath();     // Catch: Exception -> L15
        String r5 = r11.getPath();     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r5, "destinationDir.path");     // Catch: Exception -> L15
        r3.unzip(r4, r5, new e(r0));     // Catch: Exception -> L15
        if (new File(r11.getPath(), "index.html").exists() == true) goto L13;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(115, "Failed to retrieve indexFileUrl from the Ad.", this.adRequest.getPlacement().getReferenceId(), r9.getCreativeId(), r9.eventId());     // Catch: Exception -> L15
        return false;
    L13:
        com.vungle.ads.internal.util.i.delete(r10);
        return true;
    L15:
        e = move-exception;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(109, "Unzip failed: " + e.getMessage(), this.adRequest.getPlacement().getReferenceId(), r9.getCreativeId(), r9.eventId());
        return false;
    }

    private final b validateAdMetadata(com.vungle.ads.internal.model.a r15) {
        com.vungle.ads.internal.model.a.c r0 = r15.adUnit();
        if (r0 == null) goto L5;
        Integer r1 = r0.getSleep();
    L6:
        if (r1 != null) goto L8;
        String r2 = this.adRequest.getPlacement().getReferenceId();
        com.vungle.ads.internal.model.a r3 = this.advertisement;
        if (r3 == null) goto L12;
        String r4 = r3.placementId();
    L14:
        if (Intrinsics.c(r2, r4) == false) goto L16;
        com.vungle.ads.internal.model.a.c r5 = r15.adUnit();
        if (r5 == null) goto L20;
        com.vungle.ads.internal.model.a.g r6 = r5.getTemplateSettings();
    L21:
        if (r6 == null) goto L23;
        Map<String, com.vungle.ads.internal.model.a.d> r7 = r6.getCacheableReplacements();
        if (r15.isNativeTemplateType() == false) goto L41;
        if (r7 == null) goto L88;
        com.vungle.ads.internal.model.a.d r8 = r7.get("MAIN_IMAGE");
        if (r8 == null) goto L30;
        String r9 = r8.getUrl();
    L31:
        if (r9 == null) goto L33;
        com.vungle.ads.internal.model.a.d r10 = r7.get("VUNGLE_PRIVACY_ICON_URL");
        if (r10 == null) goto L37;
        String r11 = r10.getUrl();
    L38:
        if (r11 != null) goto L88;
        return new b(600, "Unable to load privacy image.", null, false, 12, null);
    L37:
        r11 = null;
        goto L38
    L33:
        return new b(600, "Unable to load main image.", null, false, 12, null);
    L30:
        r9 = null;
    L88:
        if (r15.hasExpired() == true) goto L90;
        String r16 = r15.eventId();
        if (r16 != null) goto L94;
    L97:
        boolean r17 = true;
    L98:
        if (r17 == true) goto L100;
        if (r7 == null) goto L120;
        Iterator<Map.Entry<String, com.vungle.ads.internal.model.a.d>> r18 = r7.entrySet().iterator();
    L104:
        if (r18.hasNext() == false) goto L120;
        String r12 = r18.next().getValue().getUrl();
        if (r12 != null) goto L108;
    L111:
        boolean r13 = true;
    L113:
        if (r13 == true) goto L115;
        if (isUrlValid(r12) == true) goto L104;
        return new b(112, "Invalid asset URL " + r12, null, false, 12, null);
    L115:
        return new b(111, "Invalid asset URL " + r12, null, false, 12, null);
    L108:
        if (r12.length() == 0) goto L111;
        r13 = false;
    L120:
        return null;
    L100:
        return new b(CrashConfig.DEFAULT_MAX_NO_OF_LINES, "Event id is invalid.", null, false, 12, null);
    L94:
        if (r16.length() == 0) goto L97;
        r17 = false;
        goto L98
    L90:
        return new b(304, "The ad markup has expired for playback.", null, false, 12, null);
    L41:
        com.vungle.ads.internal.model.a.c r14 = r15.adUnit();
        if (r14 == null) goto L44;
        String r19 = r14.getTemplateURL();
    L45:
        com.vungle.ads.internal.model.a.c r20 = r15.adUnit();
        if (r20 == null) goto L48;
        String r21 = r20.getVmURL();
    L49:
        if (r19 != null) goto L51;
    L54:
        boolean r22 = true;
    L55:
        if (r22 == false) goto L65;
        if (r21 != null) goto L58;
    L61:
        boolean r23 = true;
    L62:
        if (r23 == false) goto L65;
        return new b(LocationRequest.PRIORITY_NO_POWER, "Failed to prepare vmURL or templateURL for downloading.", null, false, 12, null);
    L58:
        if (r21.length() == 0) goto L61;
        r23 = false;
    L65:
        if (r19 != null) goto L67;
    L70:
        boolean r24 = true;
    L71:
        if (r24 == false) goto L73;
    L76:
        if (r21 != null) goto L78;
    L81:
        boolean r25 = true;
    L82:
        if (r25 == true) goto L88;
        if (isUrlValid(r21) == true) goto L88;
        return new b(112, "Failed to load vm url asset.", null, false, 12, null);
    L78:
        if (r21.length() == 0) goto L81;
        r25 = false;
        goto L82
    L73:
        if (isUrlValid(r19) == true) goto L76;
        return new b(112, "Failed to load template asset.", null, false, 12, null);
    L67:
        if (r19.length() == 0) goto L70;
        r24 = false;
        goto L71
    L51:
        if (r19.length() == 0) goto L54;
        r22 = false;
        goto L55
    L48:
        r21 = null;
        goto L49
    L44:
        r19 = null;
        goto L45
    L23:
        return new b(113, "Missing template settings", null, false, 12, null);
    L20:
        r6 = null;
        goto L21
    L16:
        return new b(215, "Requests and responses don't match the placement Id.", null, false, 12, null);
    L12:
        r4 = null;
        goto L14
    L8:
        return getErrorInfo(r15);
    L5:
        r1 = null;
        goto L6
    }

    public final void cancel() {
        this.f858downloader.cancelAll();
    }

    @NotNull
    public final AdRequest getAdRequest() {
        return this.adRequest;
    }

    @Nullable
    public final com.vungle.ads.internal.model.a getAdvertisement$vungle_ads_release() {
        return this.advertisement;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final p getPathProvider() {
        return this.pathProvider;
    }

    @NotNull
    public final com.vungle.ads.internal.executor.a getSdkExecutors() {
        return this.sdkExecutors;
    }

    @NotNull
    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    public final void handleAdMetaData(@NotNull com.vungle.ads.internal.model.a r13) {
        Intrinsics.checkNotNullParameter(r13, "advertisement");
        this.advertisement = r13;
        com.vungle.ads.internal.model.e r0 = r13.configExt();
        if (r0 == null) goto L5;
        ConfigManager.INSTANCE.onConfigExtensionReceived$vungle_ads_release(this.context, r0);
    L5:
        b r1 = validateAdMetadata(r13);
        if (r1 == null) goto L10;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(r1.getReason(), r1.getDescription(), this.adRequest.getPlacement().getReferenceId(), r13.getCreativeId(), r13.eventId());
        VungleError r14 = new InternalError(r1.getReason(), r1.getDescriptionExternal());
    L8:
        onAdLoadFailed(r14);
        return;
    L10:
        File r2 = getDestinationDir(r13);
        if (r2 != null) goto L13;
    L33:
        r14 = new AssetDownloadError();
        goto L8
    L13:
        if (r2.isDirectory() == false) goto L33;
        if (r2.exists() == false) goto L33;
        ServiceLocator.Companion r3 = ServiceLocator.Companion;
        final Context r4 = this.context;
        kotlin.j r5 = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, new BaseAdLoader$handleAdMetaData$$inlined$inject$1(r4));
        com.vungle.ads.internal.model.a.c r6 = r13.adUnit();
        if (r6 == null) goto L26;
        List<String> r7 = r6.getLoadAdUrls();
        if (r7 == null) goto L26;
        com.vungle.ads.internal.network.g r11 = new com.vungle.ads.internal.network.g(this.vungleApiClient, r13.placementId(), r13.getCreativeId(), r13.eventId(), this.sdkExecutors.getIoExecutor(), this.pathProvider, m109handleAdMetaData$lambda5(r5));
        Iterator<T> r8 = r7.iterator();
    L23:
        if (r8.hasNext() == false) goto L26;
        r11.sendTpat((String) r8.next(), this.sdkExecutors.getJobExecutor());
    L26:
        if ((!this.adAssets.isEmpty()) == false) goto L28;
        this.adAssets.clear();
    L28:
        this.adAssets.addAll(r13.getDownloadableAssets(r2));
        if (this.adAssets.isEmpty() == false) goto L31;
        r14 = new AssetDownloadError();
        goto L8
    L31:
        downloadAssets(r13);
    }

    public final void loadAd(@NotNull final com.vungle.ads.internal.load.a r3) {
        Intrinsics.checkNotNullParameter(r3, "adLoaderCallback");
        this.adLoaderCallback = r3;
        this.sdkExecutors.getBackgroundExecutor().execute(new com.vungle.ads.internal.load.b(this, r3));
    }

    public final void onAdLoadFailed(@NotNull VungleError r4) {
        Intrinsics.checkNotNullParameter(r4, "error");
        if (this.notifySuccess.get() == false) goto L5;
        return;
    L5:
        if (this.notifyFailed.compareAndSet(false, true) == false) goto L11;
        com.vungle.ads.internal.load.a r0 = this.adLoaderCallback;
        if (r0 == null) goto L12;
        r0.onFailure(r4);
        return;
    L12:
        return;
    }

    public abstract void onAdLoadReady();

    @WorkerThread
    public void onDownloadCompleted(@NotNull AdRequest r9, @Nullable String r10) {
        Intrinsics.checkNotNullParameter(r9, "request");
        o.Companion.d("BaseAdLoader", "download completed " + r9);
        com.vungle.ads.internal.model.a r11 = this.advertisement;
        if (r11 == null) goto L5;
        r11.setAssetFullyDownloaded();
    L5:
        onAdReady();
        this.assetDownloadDurationMetric.markEnd();
        com.vungle.ads.internal.model.a r12 = this.advertisement;
        String r13 = null;
        if (r12 == null) goto L8;
        String r2 = r12.placementId();
    L9:
        com.vungle.ads.internal.model.a r14 = this.advertisement;
        if (r14 == null) goto L12;
        String r3 = r14.getCreativeId();
    L13:
        com.vungle.ads.internal.model.a r15 = this.advertisement;
        if (r15 == null) goto L16;
        r13 = r15.eventId();
    L16:
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.assetDownloadDurationMetric, r2, r3, r13, null, 16, null);
        return;
    L12:
        r3 = null;
        goto L13
    L8:
        r2 = null;
        goto L9
    }

    protected abstract void requestAd();

    public final void setAdvertisement$vungle_ads_release(@Nullable com.vungle.ads.internal.model.a r1) {
        this.advertisement = r1;
    }
}
