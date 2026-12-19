package com.facebook.ads.internal.dynamicloading;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.AudienceNetworkAdsApi;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.common.ANActivityLifecycleCallbacksListener;
import com.facebook.ads.internal.util.common.Preconditions;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.yy.base.taskexecutor.hook.f;
import dalvik.system.DexClassLoader;
import dalvik.system.InMemoryDexClassLoader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class DynamicLoaderFactory {
    private static final String AUDIENCE_NETWORK_CODE_PATH = "audience_network";
    public static final String AUDIENCE_NETWORK_DEX = "audience_network.dex";
    private static final String CODE_CACHE_DIR = "code_cache";
    static final String DEX_LOADING_ERROR_MESSAGE = "Can't load Audience Network Dex. Please, check that audience_network.dex is inside of assets folder.";
    private static final int DEX_LOAD_RETRY_COUNT = 3;
    private static final int DEX_LOAD_RETRY_DELAY_MS = 200;
    private static final String DYNAMIC_LOADING_BUILD_TYPE = "releaseDL";
    public static final boolean LOAD_FROM_ASSETS = true;
    private static final String OPTIMIZED_DEX_PATH = "optimized";
    private static final AtomicReference<DynamicLoader> sDynamicLoader = null;
    private static boolean sFallbackMode;
    private static final AtomicBoolean sInitializing = null;
    private static boolean sUseLegacyClassLoader;

    public interface RemoteClassLoaderFactory {
        @Nullable
        ClassLoader create(Context r1);
    }

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ boolean b;
        final /* synthetic */ MultithreadedBundleWrapper c;
        final /* synthetic */ AudienceNetworkAds.InitListener d;

        a(Context r1, boolean r2, MultithreadedBundleWrapper r3, AudienceNetworkAds.InitListener r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"CatchGeneralException"})
        public void run() {
            ANActivityLifecycleCallbacksListener.registerActivityCallbacks(this.a);
            monitor-enter(DynamicLoaderFactory.class);
            DynamicLoader r1 = null;
            Throwable r6 = null;
            int r3 = 0;
        L6:
            if (r3 >= 3) goto L18;
            r1 = DynamicLoaderFactory.access$000(this.a, false);     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            if (r3 == 2) goto L27;
            SystemClock.sleep(200);     // Catch: Throwable -> L22
        L17:
            r3 = r3 + 1;     // Catch: Throwable -> L22
            goto L6
        L27:
            if (this.b == true) goto L15;
            DexLoadErrorReporter.reportDexLoadingIssue(this.a, DynamicLoaderFactory.access$100(th), 0.1d);     // Catch: Throwable -> L22
            DynamicLoaderFactory.setFallbackMode(true);     // Catch: Throwable -> L22
        L15:
            r6 = th;
        L22:
            th = move-exception;
            throw th;
        L18:
            DynamicLoader r5 = r1;
            monitor-exit(DynamicLoaderFactory.class);     // Catch: Throwable -> L22
            DynamicLoaderFactory.access$200(this.a, r5, r6, this.b, this.c, this.d);
            DynamicLoaderFactory.access$300().set(false);
        }
    }

    class b implements Runnable {
        final /* synthetic */ AudienceNetworkAds.InitListener a;
        final /* synthetic */ Throwable b;

        b(AudienceNetworkAds.InitListener r1, Throwable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onInitialized(DynamicLoaderFactory.access$400(this.b));
        }
    }

    class c implements AudienceNetworkAds.InitResult {
        final /* synthetic */ Throwable a;

        c(Throwable r1) {
            this.a = r1;
        }

        @Override // com.facebook.ads.AudienceNetworkAds.InitResult
        public String getMessage() {
            return DynamicLoaderFactory.access$100(this.a);
        }

        @Override // com.facebook.ads.AudienceNetworkAds.InitResult
        public boolean isSuccess() {
            return false;
        }
    }

    static {
        sDynamicLoader = new AtomicReference();
        sInitializing = new AtomicBoolean();
        sUseLegacyClassLoader = true;
    }

    public DynamicLoaderFactory() {
    }

    static /* synthetic */ DynamicLoader access$000(Context r0, boolean r1) throws Exception {
        return doMakeLoader(r0, r1);
    }

    static /* synthetic */ String access$100(Throwable r0) {
        return createErrorMessage(r0);
    }

    static /* synthetic */ void access$200(Context r0, DynamicLoader r1, Throwable r2, boolean r3, MultithreadedBundleWrapper r4, AudienceNetworkAds.InitListener r5) {
        doCallInitialize(r0, r1, r2, r3, r4, r5);
    }

    static /* synthetic */ AtomicBoolean access$300() {
        return sInitializing;
    }

    static /* synthetic */ AudienceNetworkAds.InitResult access$400(Throwable r0) {
        return createErrorInitResult(r0);
    }

    private static AudienceNetworkAds.InitResult createErrorInitResult(Throwable r1) {
        return new c(r1);
    }

    private static String createErrorMessage(Throwable r2) {
        return "Can't load Audience Network Dex. Please, check that audience_network.dex is inside of assets folder.\n" + stackTraceToString(r2);
    }

    @SuppressLint({"CatchGeneralException"})
    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static ClassLoader createInMemoryClassLoader(Context r4) throws IOException {
        ClassLoader r1 = ((RemoteClassLoaderFactory) r4.getClassLoader().loadClass("com.facebook.ads.internal.dynamicloading.RemoteClassLoaderFactoryImpl").getDeclaredConstructor(new Class[0]).newInstance(new Object[0])).create(r4);     // Catch: Exception -> L12
        if (r1 == null) goto L6;
        return r1;
    L6:
        InputStream r5 = r4.getAssets().open(AUDIENCE_NETWORK_DEX);
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();
        byte[] r3 = new byte[Segment.SHARE_MINIMUM];
    L7:
        int r6 = r5.read(r3);
        if (r6 <= 0) goto L10;
        r2.write(r3, 0, r6);
        goto L7
    L10:
        r5.close();
        r2.flush();
        r2.close();
        return new InMemoryDexClassLoader(ByteBuffer.wrap(r2.toByteArray()), DynamicLoaderFactory.class.getClassLoader());
    }

    private static void doCallInitialize(Context r0, @Nullable DynamicLoader r1, @Nullable Throwable r2, boolean r3, @Nullable MultithreadedBundleWrapper r4, @Nullable AudienceNetworkAds.InitListener r5) {
        if (r2 == null) goto L6;
        if (r5 == null) goto L5;
        new Handler(Looper.getMainLooper()).postDelayed(new b(r5, r2), 100);
        return;
    L5:
        Log.e(AudienceNetworkAds.TAG, DEX_LOADING_ERROR_MESSAGE, r2);
        return;
    L6:
        if (r1 == null) goto L14;
        AudienceNetworkAdsApi r6 = r1.createAudienceNetworkAdsApi();
        if (r3 == false) goto L10;
        r6.onContentProviderCreated(r0);
        return;
    L10:
        r6.initialize(r0, r4, r5);
        return;
    }

    private static DynamicLoader doMakeLoader(Context r3, boolean r4) throws Exception {
        AtomicReference<DynamicLoader> r0 = sDynamicLoader;
        DynamicLoader r1 = r0.get();
        if (r1 == null) goto L5;
    L11:
        return r1;
    L5:
        if (LOAD_FROM_ASSETS == true) goto L7;
        r1 = (DynamicLoader) Class.forName("com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl").newInstance();
    L8:
        if (r4 == false) goto L10;
        r1.maybeInitInternally(r3);
    L10:
        r0.set(r1);
        goto L11
    L7:
        System.currentTimeMillis();
        r1 = (DynamicLoader) makeAdsSdkClassLoader(r3.getApplicationContext()).loadClass("com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl").newInstance();
        System.currentTimeMillis();
        goto L8
    }

    @Nullable
    @SuppressLint({"PrivateApi", "CatchGeneralException"})
    private static Context getApplicationContextViaReflection() {
        return (Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
    L5:
        th = move-exception;
        Log.e(AudienceNetworkAds.TAG, "Failed to fetch Context from  ActivityThread. Audience Network SDK won't work unless you call AudienceNetworkAds.buildInitSettings().withListener(InitListener).initialize().", th);
        return null;
    }

    private static File getCacheCodeDirLegacy(Context r2, File r3) throws IOException {
        File r0 = new File(r3, CODE_CACHE_DIR);
        mkdirChecked(r0);     // Catch: IOException -> L5
        return r0;
    L5:
        File r1 = r2.getDir(CODE_CACHE_DIR, 0);
        mkdirChecked(r1);
        return r1;
    }

    private static File getCodeCacheDir(Context r0, File r1) throws IOException {
        return r0.getCodeCacheDir();
    }

    @Nullable
    public static DynamicLoader getDynamicLoader() {
        return sDynamicLoader.get();
    }

    private static File getSecondaryDir(File r2) throws IOException {
        File r0 = new File(r2, AUDIENCE_NETWORK_CODE_PATH);
        mkdirChecked(r0);
        return r0;
    }

    public static void initialize(Context r2, @Nullable MultithreadedBundleWrapper r3, @Nullable AudienceNetworkAds.InitListener r4, boolean r5) {
        if (r5 == false) goto L4;
    L5:
        f.h(new f(new a(r2, r5, r3, r4), "\u200bcom.facebook.ads.internal.dynamicloading.DynamicLoaderFactory", "com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory#initialize"), "\u200bcom.facebook.ads.internal.dynamicloading.DynamicLoaderFactory").start();
        return;
    L4:
        if (sInitializing.getAndSet(true) == false) goto L5;
    }

    public static synchronized boolean isFallbackMode() {
        monitor-enter(DynamicLoaderFactory.class);
        boolean r1 = sFallbackMode;     // Catch: Throwable -> L7
        monitor-exit(DynamicLoaderFactory.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static ClassLoader makeAdsSdkClassLoader(Context r7) throws Exception {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        return createInMemoryClassLoader(r7);
    L7:
        if (sUseLegacyClassLoader == true) goto L9;
        File r0 = getSecondaryDir(getCodeCacheDir(r7, new File(r7.getApplicationInfo().dataDir)));
        String r1 = r0.getPath() + File.separator + AUDIENCE_NETWORK_DEX;
        InputStream r2 = r7.getAssets().open(AUDIENCE_NETWORK_DEX);
        FileOutputStream r3 = new FileOutputStream(r1);
        byte[] r4 = new byte[Segment.SHARE_MINIMUM];
    L11:
        int r5 = r2.read(r4);
        if (r5 <= 0) goto L14;
        r3.write(r4, 0, r5);
        goto L11
    L14:
        r2.close();
        r3.flush();
        r3.close();
        File r6 = new File(r0.getPath() + File.separator + OPTIMIZED_DEX_PATH);
        mkdirChecked(r6);
        return new DexClassLoader(r1, r6.getPath(), null, r7.getClassLoader());
    L9:
        return makeLegacyAdsSdkClassLoader(r7);
    }

    private static DexClassLoader makeLegacyAdsSdkClassLoader(Context r6) throws Exception {
        String r0 = r6.getFilesDir().getPath() + File.separator + AUDIENCE_NETWORK_DEX;
        InputStream r1 = r6.getAssets().open(AUDIENCE_NETWORK_DEX);
        FileOutputStream r2 = new FileOutputStream(r0);
        byte[] r3 = new byte[Segment.SHARE_MINIMUM];
    L3:
        int r4 = r1.read(r3);
        if (r4 <= 0) goto L6;
        r2.write(r3, 0, r4);
        goto L3
    L6:
        r1.close();
        r2.flush();
        r2.close();
        return new DexClassLoader(r0, r6.getDir(OPTIMIZED_DEX_PATH, 0).getPath(), null, DynamicLoaderFactory.class.getClassLoader());
    }

    public static synchronized DynamicLoader makeLoader(Context r2) {
        monitor-enter(DynamicLoaderFactory.class);
        DynamicLoader r3 = makeLoader(r2, true);     // Catch: Throwable -> L8
        monitor-exit(DynamicLoaderFactory.class);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"CatchGeneralException"})
    public static synchronized DynamicLoader makeLoader(Context r3, boolean r4) {
        monitor-enter(DynamicLoaderFactory.class);
        Preconditions.checkNotNull(r3, "Context can not be null.");     // Catch: Throwable -> L12
        DynamicLoader r5 = doMakeLoader(r3, r4);     // Catch: Throwable -> L8
        monitor-exit(DynamicLoaderFactory.class);
        return r5;
    L8:
        th = move-exception;
        Log.e(AudienceNetworkAds.TAG, DEX_LOADING_ERROR_MESSAGE, th);     // Catch: Throwable -> L12
        DexLoadErrorReporter.reportDexLoadingIssue(r3, createErrorMessage(th), 0.1d);     // Catch: Throwable -> L12
        DynamicLoader r6 = DynamicLoaderFallback.makeFallbackLoader();     // Catch: Throwable -> L12
        sDynamicLoader.set(r6);     // Catch: Throwable -> L12
        sFallbackMode = true;     // Catch: Throwable -> L12
        return r6;
    L12:
        th = move-exception;
        throw th;
    }

    @SuppressLint({"CatchGeneralException"})
    public static synchronized DynamicLoader makeLoaderUnsafe() {
        monitor-enter(DynamicLoaderFactory.class);
        AtomicReference<DynamicLoader> r1 = sDynamicLoader;     // Catch: Throwable -> L16
        if (r1.get() != null) goto L13;
        Context r2 = getApplicationContextViaReflection();     // Catch: Throwable -> L16
        if (r2 == null) goto L12;
        DynamicLoader r3 = makeLoader(r2, true);     // Catch: Throwable -> L16
        monitor-exit(DynamicLoaderFactory.class);
        return r3;
    L12:
        throw new RuntimeException("You must call AudienceNetworkAds.buildInitSettings(Context).initialize() before you can use Audience Network SDK.");     // Catch: Throwable -> L16
    L13:
        DynamicLoader r4 = r1.get();     // Catch: Throwable -> L16
        monitor-exit(DynamicLoaderFactory.class);
        return r4;
    L16:
        th = move-exception;
        throw th;
    }

    private static void mkdirChecked(File r4) throws IOException {
        r4.mkdir();
        if (r4.isDirectory() == true) goto L10;
        File r0 = r4.getParentFile();
        if (r0 != null) goto L7;
        String r1 = "Failed to create dir " + r4.getPath() + ". Parent file is null.";
    L8:
        Log.e(AudienceNetworkAds.TAG, r1);
        throw new IOException("Failed to create directory " + r4.getPath() + ", detailed message: " + r1);
    L7:
        r1 = "Failed to create dir " + r4.getPath() + ". parent file is a dir " + r0.isDirectory() + ", a file " + r0.isFile() + ", exists " + r0.exists() + ", readable " + r0.canRead() + ", writable " + r0.canWrite();
        goto L8
    }

    public static synchronized void setFallbackMode(boolean r2) {
        monitor-enter(DynamicLoaderFactory.class);
        if (r2 == false) goto L6;
        sDynamicLoader.set(DynamicLoaderFallback.makeFallbackLoader());     // Catch: Throwable -> L9
        sFallbackMode = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(DynamicLoaderFactory.class);
        return;
    L6:
        sDynamicLoader.set(null);     // Catch: Throwable -> L9
        sFallbackMode = false;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public static void setUseLegacyClassLoader(boolean r0) {
        sUseLegacyClassLoader = r0;
    }

    private static String stackTraceToString(Throwable r0) {
        return Log.getStackTraceString(r0);
    }
}
