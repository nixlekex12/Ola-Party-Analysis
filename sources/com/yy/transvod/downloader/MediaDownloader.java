package com.yy.transvod.downloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.yy.hiyo.aab.aop.a;
import com.yy.transvod.player.DataSource;
import com.yy.transvod.player.cronet.CronetInitializer;
import com.yy.transvod.player.log.TLog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes10.dex */
public class MediaDownloader {
    private Handler mHandler;
    private boolean mIsCronetInit;
    private long mNativeHandle;
    private WeakReference<OnDownloaderCompletionListener> mOnDownloaderCompletionListener;
    private WeakReference<OnDownloaderErrorListener> mOnDownloaderErrorListener;
    private WeakReference<OnDownloaderProgressUpdateListener> mOnDownloaderProgressUpdateListener;
    private WeakReference<OnDownloaderSpeedUpdateListener> mOnDownloaderSpeedUpdateListener;
    private WeakReference<OnDownloaderVideoInfoListener> mOnDownloaderVideoInfoListener;
    private MediaDownloaderOptions mOptions;
    private ExecutorService singleThreadExecutor;

    static {
        Log.i("DownloadManager", "loadLibrary: transvod");     // Catch: UnsatisfiedLinkError -> L5
        a.d("transvod");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        TLog.error("DownloadManager", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
    }

    public MediaDownloader(MediaDownloaderOptions r3) {
        this.singleThreadExecutor = com.yy.base.taskexecutor.hook.a.h("\u200bcom.yy.transvod.downloader.MediaDownloader", "com.yy.transvod.downloader.MediaDownloader#<init>");
        this.mOnDownloaderVideoInfoListener = new WeakReference(null);
        this.mOnDownloaderCompletionListener = new WeakReference(null);
        this.mOnDownloaderProgressUpdateListener = new WeakReference(null);
        this.mOnDownloaderErrorListener = new WeakReference(null);
        this.mOnDownloaderSpeedUpdateListener = new WeakReference(null);
        final Looper r1 = Looper.getMainLooper();
        this.mHandler = new AnonymousClass7(this, r1);
        TLog.info(this, "MediaDownloader init : options = " + r3.mCacheDir);
        this.mOptions = r3;
        long r0 = nativeClassInit();
        this.mNativeHandle = r0;
        nativeSetup(r0, r3.mCacheDir);
    }

    static /* synthetic */ long access$000(MediaDownloader r2) {
        return r2.mNativeHandle;
    }

    static /* synthetic */ long access$002(MediaDownloader r0, long r1) {
        r0.mNativeHandle = r1;
        return r1;
    }

    static /* synthetic */ void access$100(MediaDownloader r0, long r1, int r3) {
        r0.nativeSetNetState(r1, r3);
    }

    static /* synthetic */ WeakReference access$1000(MediaDownloader r0) {
        return r0.mOnDownloaderErrorListener;
    }

    static /* synthetic */ void access$200(MediaDownloader r0, long r1, String r3, long r4, long r6, int r8, int r9, int r10) {
        r0.nativeStartDownloadMedia(r1, r3, r4, r6, r8, r9, r10);
    }

    static /* synthetic */ void access$300(MediaDownloader r0, long r1, String r3) {
        r0.nativeStopDownloadMedia(r1, r3);
    }

    static /* synthetic */ void access$400(MediaDownloader r0, long r1, String r3, boolean r4) {
        r0.nativeRemoveCache(r1, r3, r4);
    }

    static /* synthetic */ void access$500(MediaDownloader r0, long r1) {
        r0.nativeRelease(r1);
    }

    static /* synthetic */ WeakReference access$600(MediaDownloader r0) {
        return r0.mOnDownloaderVideoInfoListener;
    }

    static /* synthetic */ WeakReference access$700(MediaDownloader r0) {
        return r0.mOnDownloaderProgressUpdateListener;
    }

    static /* synthetic */ WeakReference access$800(MediaDownloader r0) {
        return r0.mOnDownloaderSpeedUpdateListener;
    }

    static /* synthetic */ WeakReference access$900(MediaDownloader r0) {
        return r0.mOnDownloaderCompletionListener;
    }

    private native String nativeCheckVideoCachePath(long r1, String r3);

    private native long nativeClassInit();

    private native int nativeGetMaxQuality(long r1);

    private native void nativeRelease(long r1);

    private native void nativeRemoveCache(long r1, String r3, boolean r4);

    private native void nativeSetNetState(long r1, int r3);

    private native void nativeSetup(long r1, String r3);

    private native void nativeStartDownloadMedia(long r1, String r3, long r4, long r6, int r8, int r9, int r10);

    private native void nativeStopDownloadMedia(long r1, String r3);

    private void onNativeCallback(String r3, int r4, boolean r5, long r6, long r8) {
        Message r7 = null;
        if (r4 != 0) goto L5;
        Message.obtain(null, r4, (int) r6, (int) r8, r3);
    L15:
        r7 = Message.obtain(null, r4, (int) r6, (int) r8, r3);
    L16:
        this.mHandler.sendMessage(r7);
        return;
    L5:
        if (r4 == 1) goto L15;
        if (r4 != 2) goto L9;
        r7 = Message.obtain(null, r4, r3);
        goto L16
    L9:
        if (r4 == 3) goto L15;
        if (r4 == 4) goto L15;
        goto L15
    }

    public String checkVideoCachePath(String r3) {
        return nativeCheckVideoCachePath(this.mNativeHandle, r3);
    }

    public int getMaxQuality() {
        return nativeGetMaxQuality(this.mNativeHandle);
    }

    public void release() {
        TLog.info(this, "MediaDownloader release");
        this.singleThreadExecutor.execute(new AnonymousClass6(this));
    }

    public void removeAllCache() {
        TLog.info(this, "MediaDownloader removeAllCache");
        this.singleThreadExecutor.execute(new AnonymousClass5(this));
    }

    public void removeCache(DataSource r3) {
        if (r3 != null) goto L5;
        TLog.error(this, "removeCache url is null");
        return;
    L5:
        TLog.info(this, "MediaDownloader removeCache : source =  Url = " + r3.getUrl() + " UrlProtocol = " + r3.getUrlProtocol() + " SourceFormat = " + r3.getSourceFormat() + " Quality = " + r3.getQuality() + " LiveMode = " + r3.getLiveMode() + " CachePolicy = " + r3.getCachePolicy());
        final String r0 = new String(r3.getUrl());
        this.singleThreadExecutor.execute(new AnonymousClass4(this, r0));
    }

    public void setNetState(final int r3) {
        TLog.info(this, "MediaDownloader setNetState : netState = " + r3);
        this.singleThreadExecutor.execute(new AnonymousClass1(this, r3));
    }

    public void setOnDownloadErrorListener(OnDownloaderErrorListener r3) {
        TLog.info(this, "MediaDownloader setOnDownloadErrorListener : listener = " + r3);
        this.mOnDownloaderErrorListener = new WeakReference(r3);
    }

    public void setOnDownloadProgressListener(OnDownloaderProgressUpdateListener r3) {
        TLog.info(this, "MediaDownloader setOnDownloadProgressListener : listener = " + r3);
        this.mOnDownloaderProgressUpdateListener = new WeakReference(r3);
    }

    public void setOnDownloadSpeedListener(OnDownloaderSpeedUpdateListener r3) {
        TLog.info(this, "MediaDownloader setOnDownloadSpeedListener : listener = " + r3);
        this.mOnDownloaderSpeedUpdateListener = new WeakReference(r3);
    }

    public void setOnDownloaderCompletionListener(OnDownloaderCompletionListener r3) {
        TLog.info(this, "MediaDownloader setOnDownloaderCompletionListener : listener = " + r3);
        this.mOnDownloaderCompletionListener = new WeakReference(r3);
    }

    public void setOnDownloaderVideoInfoListener(OnDownloaderVideoInfoListener r3) {
        TLog.info(this, "MediaDownloader setOnDownloaderVideoInfoListener : listener = " + r3);
        this.mOnDownloaderVideoInfoListener = new WeakReference(r3);
    }

    public void startDownloadMedia(DataSource r7) {
        if (r7.getUrl() != null) goto L6;
        TLog.error(this, "MediaDownloader startDownloadMedia url is null");
        return;
    L6:
        startDownloadMedia(r7, 0, -1);
    }

    public void startDownloadMedia(final DataSource r10, final long r11, final long r13) {
        if (r10.getUrl() != null) goto L6;
        TLog.error(this, "MediaDownloader startDownloadMedia url is null");
        return;
    L6:
        TLog.info(this, "MediaDownloader startDownloadMedia : source =  Url = " + r10.getUrl() + " UrlProtocol = " + r10.getUrlProtocol() + " SourceFormat = " + r10.getSourceFormat() + " Quality = " + r10.getQuality() + " LiveMode = " + r10.getLiveMode() + " CachePolicy = " + r10.getCachePolicy() + " Offset = " + r11 + " len = " + r13);
        if (this.mIsCronetInit == true) goto L9;
        CronetInitializer.initial(this.mOptions.mApplicationContext);
    L9:
        this.singleThreadExecutor.execute(new AnonymousClass2(this, r10, r11, r13));
    }

    public void stopDownloadMedia(DataSource r3) {
        if (r3 != null) goto L5;
        TLog.error(this, "MediaDownloader stopDownloadMedia url is null");
        return;
    L5:
        TLog.info(this, "MediaDownloader stopDownloadMedia : source =  Url = " + r3.getUrl() + " UrlProtocol = " + r3.getUrlProtocol() + " SourceFormat = " + r3.getSourceFormat() + " Quality = " + r3.getQuality() + " LiveMode = " + r3.getLiveMode() + " CachePolicy = " + r3.getCachePolicy());
        final String r0 = new String(r3.getUrl());
        if (this.mIsCronetInit == true) goto L8;
        CronetInitializer.initial(this.mOptions.mApplicationContext);
    L8:
        this.singleThreadExecutor.execute(new AnonymousClass3(this, r0));
    }
}
