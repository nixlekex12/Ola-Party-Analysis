package com.vungle.ads.internal.load;

import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class i {

    @NotNull
    public static final i INSTANCE = null;

    @NotNull
    private static final AtomicBoolean isDownloading = null;

    @NotNull
    private static final CopyOnWriteArrayList<a> listeners = null;

    @Metadata
    public interface a {
        void onDownloadResult(int r1);
    }

    @Metadata
    public static final class b implements AssetDownloadListener {
        final /* synthetic */ VungleThreadPoolExecutor $executor;
        final /* synthetic */ File $jsPath;
        final /* synthetic */ File $mraidJsFile;

        b(VungleThreadPoolExecutor r1, File r2, File r3) {
            this.$executor = r1;
            this.$jsPath = r2;
            this.$mraidJsFile = r3;
        }

        public static /* synthetic */ void a(AssetDownloadListener.DownloadError r0, DownloadRequest r1, File r2) {
            m118onError$lambda0(r0, r1, r2);
        }

        public static /* synthetic */ void b(File r0, File r1, File r2) {
            m119onSuccess$lambda1(r0, r1, r2);
        }

        /* JADX INFO: renamed from: onError$lambda-0, reason: not valid java name */
        private static final void m118onError$lambda0(AssetDownloadListener.DownloadError r4, DownloadRequest r5, File r6) {
            Intrinsics.checkNotNullParameter(r5, "$downloadRequest");
            Intrinsics.checkNotNullParameter(r6, "$jsPath");
            StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L9 Exception -> L11
            r2.append("download mraid js error: ");     // Catch: Throwable -> L9 Exception -> L11
            if (r4 == null) goto L6;
            Integer r7 = Integer.valueOf(r4.getServerCode());     // Catch: Throwable -> L9 Exception -> L11
        L7:
            r2.append(r7);     // Catch: Throwable -> L9 Exception -> L11
            r2.append(". Failed to load asset ");     // Catch: Throwable -> L9 Exception -> L11
            r2.append(r5.getAsset().getServerPath());     // Catch: Throwable -> L9 Exception -> L11
            String r8 = r2.toString();     // Catch: Throwable -> L9 Exception -> L11
            o.Companion.d("MraidJsLoader", r8);     // Catch: Throwable -> L9 Exception -> L11
            new MraidJsError(r8).logErrorNoReturnValue$vungle_ads_release();     // Catch: Throwable -> L9 Exception -> L11
            com.vungle.ads.internal.util.i.deleteContents(r6);     // Catch: Throwable -> L9 Exception -> L11
        L13:
            i.access$notifyListeners(i.INSTANCE, 12);
            return;
        L6:
            r7 = null;
        L11:
            e = move-exception;
            o.Companion.e("MraidJsLoader", "Failed to delete js assets", e);     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            i.access$notifyListeners(i.INSTANCE, 12);
            throw th;
        }

        /* JADX INFO: renamed from: onSuccess$lambda-1, reason: not valid java name */
        private static final void m119onSuccess$lambda1(File r9, File r10, File r11) {
            Intrinsics.checkNotNullParameter(r9, "$file");
            Intrinsics.checkNotNullParameter(r10, "$mraidJsFile");
            Intrinsics.checkNotNullParameter(r11, "$jsPath");
        L10:
            e = move-exception;
            o.Companion.e("MraidJsLoader", "Failed to delete js assets", e);
            i.access$notifyListeners(i.INSTANCE, 12);
            return;
        L4:
            if (r9.exists() == true) goto L6;
        L8:
            AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 131, "Mraid js downloaded but write failure: " + r10.getAbsolutePath(), null, null, null, 28, null);     // Catch: Exception -> L10
            com.vungle.ads.internal.util.i.deleteContents(r11);     // Catch: Exception -> L10
            i.access$notifyListeners(i.INSTANCE, 12);     // Catch: Exception -> L10
        L13:
            return;
        L6:
            if (r9.length() <= 0) goto L8;
            i.access$notifyListeners(i.INSTANCE, 10);     // Catch: Exception -> L10
            goto L13
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onError(@Nullable final AssetDownloadListener.DownloadError r4, @NotNull final DownloadRequest r5) {
            Intrinsics.checkNotNullParameter(r5, "downloadRequest");
            VungleThreadPoolExecutor r0 = this.$executor;
            final File r1 = this.$jsPath;
            r0.execute(new j(r4, r5, r1));
        }

        @Override // com.vungle.ads.internal.downloader.AssetDownloadListener
        public void onSuccess(@NotNull final File r4, @NotNull DownloadRequest r5) {
            Intrinsics.checkNotNullParameter(r4, "file");
            Intrinsics.checkNotNullParameter(r5, "downloadRequest");
            VungleThreadPoolExecutor r6 = this.$executor;
            final File r0 = this.$mraidJsFile;
            final File r1 = this.$jsPath;
            r6.execute(new k(r4, r0, r1));
        }
    }

    static {
        INSTANCE = new i();
        isDownloading = new AtomicBoolean(false);
        listeners = new CopyOnWriteArrayList();
    }

    private i() {
    }

    public static /* synthetic */ void a(a r0, p r1, Downloader r2, VungleThreadPoolExecutor r3) {
        m117downloadJs$lambda1(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void access$notifyListeners(i r0, int r1) {
        r0.notifyListeners(r1);
    }

    public static /* synthetic */ void downloadJs$default(i r0, p r1, Downloader r2, VungleThreadPoolExecutor r3, a r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        r0.downloadJs(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: downloadJs$lambda-1, reason: not valid java name */
    private static final void m117downloadJs$lambda1(a r11, p r12, Downloader r13, VungleThreadPoolExecutor r14) {
        Intrinsics.checkNotNullParameter(r12, "$pathProvider");
        Intrinsics.checkNotNullParameter(r13, "$downloader");
        Intrinsics.checkNotNullParameter(r14, "$executor");
        if (r11 == null) goto L5;
        listeners.add(r11);
    L5:
        boolean r0 = true;
        if (isDownloading.getAndSet(true) == false) goto L9;
        o.Companion.w("MraidJsLoader", "mraid js is downloading, waiting for the previous request.");
        return;
    L9:
        ConfigManager r15 = ConfigManager.INSTANCE;
        String r2 = r15.getMraidEndpoint();
        if (r2 != null) goto L12;
    L15:
        if (r0 == false) goto L18;
        INSTANCE.notifyListeners(11);
        return;
    L18:
        File r1 = new File(r12.getJsAssetDir(r15.getMraidJsVersion()), "mraid.min.js");
        if (r1.exists() == false) goto L22;
        o.Companion.w("MraidJsLoader", "mraid js already downloaded");
        INSTANCE.notifyListeners(13);
        return;
    L22:
        File r16 = r12.getJsDir();
        com.vungle.ads.internal.util.i.deleteContents(r16);
        String r6 = r1.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r6, "mraidJsFile.absolutePath");
        r13.download(new DownloadRequest(DownloadRequest.Priority.HIGH, new AdAsset("mraid.min.js", r2 + "/mraid.min.js", r6, AdAsset.FileType.ASSET, true), null, null, null, 28, null), new b(r14, r16, r1));
        return;
    L12:
        if (r2.length() == 0) goto L15;
        r0 = false;
        goto L15
    }

    private final void notifyListeners(int r3) {
        Iterator<T> r0 = listeners.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((a) r0.next()).onDownloadResult(r3);
        goto L4
    L6:
        listeners.clear();
        isDownloading.set(false);
    }

    public final void downloadJs(@NotNull final p r2, @NotNull final Downloader r3, @NotNull final VungleThreadPoolExecutor r4, @Nullable final a r5) {
        Intrinsics.checkNotNullParameter(r2, "pathProvider");
        Intrinsics.checkNotNullParameter(r3, "downloader");
        Intrinsics.checkNotNullParameter(r4, "executor");
        r4.execute(new h(r5, r2, r3, r4));
    }
}
