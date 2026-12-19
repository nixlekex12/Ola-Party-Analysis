package com.tp.vast;

import android.os.AsyncTask;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.Preconditions;
import com.tp.adx.sdk.util.Streams;
import com.tp.common.CacheService;
import com.tp.common.TPHttpUrlConnection;
import com.tp.common.util.AsyncTasks;
import java.io.BufferedInputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class VideoDownloader {
    public static final Deque<WeakReference<b>> a = null;

    public interface a {
    }

    public static class b extends AsyncTask<String, Void, Boolean> {
        public final a a;
        public final WeakReference<b> b;

        public b(a r2) {
            this.a = r2;
            WeakReference<b> r3 = new WeakReference(this);
            this.b = r3;
            ((ArrayDeque) VideoDownloader.a()).add(r3);
        }

        @Override // android.os.AsyncTask
        public Boolean doInBackground(String[] r7) {
            String[] r8 = r7;
            if (r8 != null) goto L5;
        L50:
            InnerLog.v("VideoDownloader task tried to execute null or empty url.");
            return Boolean.FALSE;
        L5:
            if (r8.length == 0) goto L50;
            String r9 = r8[0];
            if (r9 == null) goto L50;
            BufferedInputStream r1 = null;
            HttpURLConnection r2 = TPHttpUrlConnection.getHttpUrlConnection(r9);     // Catch: Throwable -> L33 Exception -> L35
        L57:
            BufferedInputStream r3 = new BufferedInputStream(r2.getInputStream());     // Catch: Throwable -> L29 Exception -> L31
            int r4 = r2.getResponseCode();     // Catch: Throwable -> L25 Exception -> L27
            if (r4 >= 200) goto L15;
        L22:
            InnerLog.v("VideoDownloader encountered unexpected statusCode: " + r4);     // Catch: Throwable -> L25 Exception -> L27
        L20:
            Boolean r10 = Boolean.FALSE;     // Catch: Throwable -> L25 Exception -> L27
        L24:
            Streams.closeStream(r3);
            r2.disconnect();
            return r10;
        L15:
            if (r4 >= 300) goto L22;
            int r5 = r2.getContentLength();     // Catch: Throwable -> L25 Exception -> L27
            if (r5 <= 26214400) goto L21;
            InnerLog.v(String.format("VideoDownloader encountered video larger than disk cap. (%d bytes / %d maximum).", new Object[]{Integer.valueOf(r5), 26214400}));     // Catch: Throwable -> L25 Exception -> L27
            goto L20
        L21:
            r10 = Boolean.valueOf(CacheService.putToDiskCache(r9, r3));     // Catch: Throwable -> L25 Exception -> L27
        L27:
            e = e;
        L38:
            HttpURLConnection r6 = r2;
            InnerLog.v("VideoDownloader task threw an internal exception." + e);     // Catch: Throwable -> L43
            Boolean r11 = Boolean.FALSE;     // Catch: Throwable -> L43
            Streams.closeStream(r3);
            if (r6 == null) goto L60;
            r6.disconnect();
            return r11;
        L60:
            return r11;
        L43:
            th = th;
            r2 = r6;
            r1 = r3;
        L45:
            r3 = r1;
        L46:
            Streams.closeStream(r3);
            if (r2 == null) goto L49;
            r2.disconnect();
        L49:
            throw th;
        L25:
            th = th;
            goto L46
        L31:
            e = e;
        L37:
            r3 = null;
        L29:
            th = th;
        L35:
            e = e;
            r2 = null;
        L33:
            th = th;
            r2 = null;
            goto L45
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            InnerLog.v("VideoDownloader task was cancelled.");
            Deque<WeakReference<b>> r0 = VideoDownloader.a;
            ArrayDeque r1 = (ArrayDeque) r0;
            r1.remove(this.b);
            ((VastManager.a) this.a).a(false);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean r3) {
            Boolean r4 = r3;
            if (isCancelled() == false) goto L5;
            onCancelled();
            return;
        L5:
            Deque<WeakReference<b>> r0 = VideoDownloader.a;
            ArrayDeque r1 = (ArrayDeque) r0;
            r1.remove(this.b);
            if (r4 != null) goto L8;
            ((VastManager.a) this.a).a(false);
            return;
        L8:
            a r2 = this.a;
            VastManager.a r5 = (VastManager.a) r2;
            r5.a(r4.booleanValue());
        }
    }

    static {
        a = new ArrayDeque();
    }

    public VideoDownloader() {
    }

    public static /* synthetic */ Deque a() {
        return a;
    }

    public static boolean a(WeakReference<b> r1) {
        if (r1 != null) goto L5;
        return false;
    L5:
        b r2 = r1.get();
        if (r2 != null) goto L9;
        return false;
    L9:
        return r2.cancel(true);
    }

    public static void cache(String r4, a r5) {
        Preconditions.checkNotNull(r5);
        VastManager.a r0 = (VastManager.a) r5;
        VastManager.a(r0.b, true);
        r0.b.b.onVastVideoDownloadStart();
        if (r4 != null) goto L6;
        InnerLog.v("VideoDownloader attempted to cache video with null url.");
        r0.a(false);
        return;
    L6:
        b r3 = new b(r5);
        AsyncTasks.safeExecuteOnExecutor(r3, new String[]{r4});     // Catch: Exception -> L9
        return;
    L9:
        r0.a(false);
    }

    public static void cancelAllDownloaderTasks() {
        Iterator r0 = ((ArrayDeque) a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        a((WeakReference) r0.next());
        goto L4
    L6:
        ((ArrayDeque) a).clear();
    }

    public static void cancelLastDownloadTask() {
        ArrayDeque r0 = (ArrayDeque) a;
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        a((WeakReference) r0.peekLast());
        r0.removeLast();
    }

    @Deprecated
    public static void clearDownloaderTasks() {
        ((ArrayDeque) a).clear();
    }

    @Deprecated
    public static Deque<WeakReference<b>> getDownloaderTasks() {
        return a;
    }
}
