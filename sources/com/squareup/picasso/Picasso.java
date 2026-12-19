package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class Picasso {
    static final Handler HANDLER = null;

    @SuppressLint({"StaticFieldLeak"})
    static volatile Picasso singleton;
    final Cache cache;
    private final CleanupThread cleanupThread;
    final Context context;
    final Bitmap.Config defaultBitmapConfig;
    final Dispatcher dispatcher;
    boolean indicatorsEnabled;
    private final Listener listener;
    volatile boolean loggingEnabled;
    final ReferenceQueue<Object> referenceQueue;
    private final List<RequestHandler> requestHandlers;
    private final RequestTransformer requestTransformer;
    boolean shutdown;
    final Stats stats;
    final Map<Object, Action> targetToAction;
    final Map<ImageView, DeferredRequestCreator> targetToDeferredRequestCreator;

    public static class Builder {
        private Cache cache;
        private final Context context;
        private Bitmap.Config defaultBitmapConfig;

        /* JADX INFO: renamed from: downloader, reason: collision with root package name */
        private Downloader f853downloader;
        private boolean indicatorsEnabled;
        private Listener listener;
        private boolean loggingEnabled;
        private List<RequestHandler> requestHandlers;
        private ExecutorService service;
        private RequestTransformer transformer;

        public Builder(@NonNull Context r2) {
            if (r2 == null) goto L7;
            this.context = r2.getApplicationContext();
            return;
        L7:
            throw new IllegalArgumentException("Context must not be null.");
        }

        public Builder addRequestHandler(@NonNull RequestHandler r2) {
            if (r2 == null) goto L13;
            if (this.requestHandlers != null) goto L7;
            this.requestHandlers = new ArrayList();
        L7:
            if (this.requestHandlers.contains(r2) == true) goto L11;
            this.requestHandlers.add(r2);
            return this;
        L11:
            throw new IllegalStateException("RequestHandler already registered.");
        L13:
            throw new IllegalArgumentException("RequestHandler must not be null.");
        }

        public Picasso build() {
            Context r7 = this.context;
            if (this.f853downloader != null) goto L6;
            this.f853downloader = new OkHttp3Downloader(r7);
        L6:
            if (this.cache != null) goto L9;
            this.cache = new LruCache(r7);
        L9:
            if (this.service != null) goto L12;
            this.service = new PicassoExecutorService();
        L12:
            if (this.transformer != null) goto L14;
            this.transformer = RequestTransformer.IDENTITY;
        L14:
            Stats r8 = new Stats(this.cache);
            return new Picasso(r7, new Dispatcher(r7, this.service, Picasso.HANDLER, this.f853downloader, this.cache, r8), this.cache, this.listener, this.transformer, this.requestHandlers, r8, this.defaultBitmapConfig, this.indicatorsEnabled, this.loggingEnabled);
        }

        public Builder defaultBitmapConfig(@NonNull Bitmap.Config r2) {
            if (r2 == null) goto L6;
            this.defaultBitmapConfig = r2;
            return this;
        L6:
            throw new IllegalArgumentException("Bitmap config must not be null.");
        }

        public Builder downloader(@NonNull Downloader r2) {
            if (r2 == null) goto L10;
            if (this.f853downloader != null) goto L8;
            this.f853downloader = r2;
            return this;
        L8:
            throw new IllegalStateException("Downloader already set.");
        L10:
            throw new IllegalArgumentException("Downloader must not be null.");
        }

        public Builder executor(@NonNull ExecutorService r2) {
            if (r2 == null) goto L10;
            if (this.service != null) goto L8;
            this.service = r2;
            return this;
        L8:
            throw new IllegalStateException("Executor service already set.");
        L10:
            throw new IllegalArgumentException("Executor service must not be null.");
        }

        public Builder indicatorsEnabled(boolean r1) {
            this.indicatorsEnabled = r1;
            return this;
        }

        public Builder listener(@NonNull Listener r2) {
            if (r2 == null) goto L10;
            if (this.listener != null) goto L8;
            this.listener = r2;
            return this;
        L8:
            throw new IllegalStateException("Listener already set.");
        L10:
            throw new IllegalArgumentException("Listener must not be null.");
        }

        public Builder loggingEnabled(boolean r1) {
            this.loggingEnabled = r1;
            return this;
        }

        public Builder memoryCache(@NonNull Cache r2) {
            if (r2 == null) goto L10;
            if (this.cache != null) goto L8;
            this.cache = r2;
            return this;
        L8:
            throw new IllegalStateException("Memory cache already set.");
        L10:
            throw new IllegalArgumentException("Memory cache must not be null.");
        }

        public Builder requestTransformer(@NonNull RequestTransformer r2) {
            if (r2 == null) goto L10;
            if (this.transformer != null) goto L8;
            this.transformer = r2;
            return this;
        L8:
            throw new IllegalStateException("Transformer already set.");
        L10:
            throw new IllegalArgumentException("Transformer must not be null.");
        }
    }

    private static class CleanupThread extends Thread {
        private final Handler handler;
        private final ReferenceQueue<Object> referenceQueue;

        CleanupThread(ReferenceQueue<Object> r2, Handler r3) {
            super("\u200bcom.squareup.picasso.Picasso$CleanupThread");
            this.referenceQueue = r2;
            this.handler = r3;
            setDaemon(true);
            setName(f.f("Picasso-refQueue", "\u200bcom.squareup.picasso.Picasso$CleanupThread"));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
        L12:
            Action.RequestWeakReference r0 = (Action.RequestWeakReference) this.referenceQueue.remove(1000);     // Catch: Exception -> L8 InterruptedException -> L11
            Message r1 = this.handler.obtainMessage();     // Catch: Exception -> L8 InterruptedException -> L11
            if (r0 != null) goto L5;
            r1.recycle();     // Catch: Exception -> L8 InterruptedException -> L11
            goto L12
        L5:
            r1.what = 3;     // Catch: Exception -> L8 InterruptedException -> L11
            r1.obj = r0.action;     // Catch: Exception -> L8 InterruptedException -> L11
            this.handler.sendMessage(r1);     // Catch: Exception -> L8 InterruptedException -> L11
            goto L12
        L8:
            e = move-exception;
            this.handler.post(new AnonymousClass1(this, e));
            return;
        }

        void shutdown() {
            interrupt();
        }
    }

    public interface Listener {
        void onImageLoadFailed(Picasso r1, Uri r2, Exception r3);
    }

    public static final enum LoadedFrom extends Enum<LoadedFrom> {
        private static final /* synthetic */ LoadedFrom[] $VALUES = null;
        public static final LoadedFrom DISK = null;
        public static final LoadedFrom MEMORY = null;
        public static final LoadedFrom NETWORK = null;
        final int debugColor;

        static {
            LoadedFrom r0 = new LoadedFrom("MEMORY", 0, -16711936);
            MEMORY = r0;
            LoadedFrom r1 = new LoadedFrom("DISK", 1, -16776961);
            DISK = r1;
            LoadedFrom r3 = new LoadedFrom("NETWORK", 2, -65536);
            NETWORK = r3;
            $VALUES = new LoadedFrom[]{r0, r1, r3};
        }

        private LoadedFrom(String r1, int r2, int r3) {
            super(r1, r2);
            this.debugColor = r3;
        }

        public static LoadedFrom valueOf(String r1) {
            return (LoadedFrom) Enum.valueOf(LoadedFrom.class, r1);
        }

        public static LoadedFrom[] values() {
            return (LoadedFrom[]) $VALUES.clone();
        }
    }

    public static final enum Priority extends Enum<Priority> {
        private static final /* synthetic */ Priority[] $VALUES = null;
        public static final Priority HIGH = null;
        public static final Priority LOW = null;
        public static final Priority NORMAL = null;

        static {
            Priority r0 = new Priority("LOW", 0);
            LOW = r0;
            Priority r1 = new Priority("NORMAL", 1);
            NORMAL = r1;
            Priority r3 = new Priority("HIGH", 2);
            HIGH = r3;
            $VALUES = new Priority[]{r0, r1, r3};
        }

        private Priority(String r1, int r2) {
            super(r1, r2);
        }

        public static Priority valueOf(String r1) {
            return (Priority) Enum.valueOf(Priority.class, r1);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }
    }

    public interface RequestTransformer {
        public static final RequestTransformer IDENTITY = null;

        static {
            IDENTITY = new AnonymousClass1();
        }

        Request transformRequest(Request r1);
    }

    static {
        final Looper r1 = Looper.getMainLooper();
        HANDLER = new AnonymousClass1(r1);
        singleton = null;
    }

    Picasso(Context r1, Dispatcher r2, Cache r3, Listener r4, RequestTransformer r5, List<RequestHandler> r6, Stats r7, Bitmap.Config r8, boolean r9, boolean r10) {
        this.context = r1;
        this.dispatcher = r2;
        this.cache = r3;
        this.listener = r4;
        this.requestTransformer = r5;
        this.defaultBitmapConfig = r8;
        if (r6 == null) goto L5;
        int r11 = r6.size();
    L6:
        ArrayList r12 = new ArrayList(r11 + 7);
        r12.add(new ResourceRequestHandler(r1));
        if (r6 == null) goto L9;
        r12.addAll(r6);
    L9:
        r12.add(new ContactsPhotoRequestHandler(r1));
        r12.add(new MediaStoreRequestHandler(r1));
        r12.add(new ContentStreamRequestHandler(r1));
        r12.add(new AssetRequestHandler(r1));
        r12.add(new FileRequestHandler(r1));
        r12.add(new NetworkRequestHandler(r2.f851downloader, r7));
        this.requestHandlers = Collections.unmodifiableList(r12);
        this.stats = r7;
        this.targetToAction = new WeakHashMap();
        this.targetToDeferredRequestCreator = new WeakHashMap();
        this.indicatorsEnabled = r9;
        this.loggingEnabled = r10;
        ReferenceQueue<Object> r13 = new ReferenceQueue();
        this.referenceQueue = r13;
        CleanupThread r14 = new CleanupThread(r13, HANDLER);
        this.cleanupThread = r14;
        f.h(r14, "\u200bcom.squareup.picasso.Picasso").start();
        return;
    L5:
        r11 = 0;
        goto L6
    }

    private void deliverAction(Bitmap r3, LoadedFrom r4, Action r5, Exception r6) {
        if (r5.isCancelled() == false) goto L6;
        return;
    L6:
        if (r5.willReplay() == true) goto L9;
        this.targetToAction.remove(r5.getTarget());
    L9:
        if (r3 == null) goto L16;
        if (r4 == null) goto L15;
        r5.complete(r3, r4);
        if (this.loggingEnabled == false) goto L21;
        String r7 = r5.request.logId();
        String r8 = "from " + r4;
        String r9 = "completed";
    L19:
        Utils.log("Main", r9, r7, r8);
        return;
    L21:
        return;
    L15:
        throw new AssertionError("LoadedFrom cannot be null.");
    L16:
        r5.error(r6);
        if (this.loggingEnabled == false) goto L22;
        r7 = r5.request.logId();
        r8 = r6.getMessage();
        r9 = "errored";
        goto L19
    }

    public static Picasso get() {
        if (singleton != null) goto L19;
        monitor-enter(Picasso.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (singleton != null) goto L13;
        Context r1 = PicassoProvider.context;     // Catch: Throwable -> L15
        if (r1 == null) goto L12;
        singleton = new Builder(r1).build();     // Catch: Throwable -> L15
        goto L13
    L12:
        throw new IllegalStateException("context == null");     // Catch: Throwable -> L15
    L13:
        monitor-exit(Picasso.class);     // Catch: Throwable -> L15
    L19:
        return singleton;
    }

    public static void setSingletonInstance(@NonNull Picasso r2) {
        if (r2 == null) goto L16;
        monitor-enter(Picasso.class);
    L12:
        th = move-exception;
        throw th;
    L6:
        if (singleton != null) goto L11;
        singleton = r2;     // Catch: Throwable -> L12
        monitor-exit(Picasso.class);     // Catch: Throwable -> L12
        return;
    L11:
        throw new IllegalStateException("Singleton instance already exists.");     // Catch: Throwable -> L12
    L16:
        throw new IllegalArgumentException("Picasso must not be null.");
    }

    public boolean areIndicatorsEnabled() {
        return this.indicatorsEnabled;
    }

    void cancelExistingRequest(Object r3) {
        Utils.checkMain();
        Action r0 = this.targetToAction.remove(r3);
        if (r0 == null) goto L6;
        r0.cancel();
        this.dispatcher.dispatchCancel(r0);
    L6:
        if ((r3 instanceof ImageView) == false) goto L11;
        Map<ImageView, DeferredRequestCreator> r1 = this.targetToDeferredRequestCreator;
        DeferredRequestCreator r4 = r1.remove((ImageView) r3);
        if (r4 == null) goto L12;
        r4.cancel();
        return;
    L12:
        return;
    }

    public void cancelRequest(@NonNull ImageView r2) {
        if (r2 == null) goto L6;
        cancelExistingRequest(r2);
        return;
    L6:
        throw new IllegalArgumentException("view cannot be null.");
    }

    public void cancelRequest(@NonNull RemoteViews r2, @IdRes int r3) {
        if (r2 == null) goto L6;
        cancelExistingRequest(new RemoteViewsAction.RemoteViewsTarget(r2, r3));
        return;
    L6:
        throw new IllegalArgumentException("remoteViews cannot be null.");
    }

    public void cancelRequest(@NonNull Target r2) {
        if (r2 == null) goto L6;
        cancelExistingRequest(r2);
        return;
    L6:
        throw new IllegalArgumentException("target cannot be null.");
    }

    public void cancelTag(@NonNull Object r7) {
        Utils.checkMain();
        if (r7 == null) goto L18;
        ArrayList r0 = new ArrayList(this.targetToAction.values());
        int r1 = r0.size();
        int r2 = 0;
        int r3 = 0;
    L5:
        if (r3 >= r1) goto L10;
        Action r4 = (Action) r0.get(r3);
        if (r7.equals(r4.getTag()) == false) goto L9;
        cancelExistingRequest(r4.getTarget());
    L9:
        r3 = r3 + 1;
        goto L5
    L10:
        ArrayList r5 = new ArrayList(this.targetToDeferredRequestCreator.values());
        int r6 = r5.size();
    L11:
        if (r2 >= r6) goto L16;
        DeferredRequestCreator r8 = (DeferredRequestCreator) r5.get(r2);
        if (r7.equals(r8.getTag()) == false) goto L15;
        r8.cancel();
    L15:
        r2 = r2 + 1;
        goto L11
    L16:
        return;
    L18:
        throw new IllegalArgumentException("Cannot cancel requests with null tag.");
    }

    void complete(BitmapHunter r8) {
        Action r0 = r8.getAction();
        List<Action> r1 = r8.getActions();
        boolean r2 = true;
        int r3 = 0;
        if (r1 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r0 != null) goto L12;
        if (r4 == true) goto L12;
        r2 = false;
    L12:
        if (r2 == true) goto L14;
        return;
    L14:
        Uri r5 = r8.getData().uri;
        Exception r6 = r8.getException();
        Bitmap r7 = r8.getResult();
        LoadedFrom r9 = r8.getLoadedFrom();
        if (r0 == null) goto L17;
        deliverAction(r7, r9, r0, r6);
    L17:
        if (r4 == false) goto L21;
        int r10 = r1.size();
    L19:
        if (r3 >= r10) goto L21;
        deliverAction(r7, r9, r1.get(r3), r6);
        r3 = r3 + 1;
    L21:
        Listener r11 = this.listener;
        if (r11 == null) goto L27;
        if (r6 == null) goto L28;
        r11.onImageLoadFailed(this, r5, r6);
        return;
    L28:
        return;
    L27:
        return;
    L5:
        if (r1.isEmpty() == true) goto L7;
        r4 = true;
        goto L8
    }

    void defer(ImageView r2, DeferredRequestCreator r3) {
        if (this.targetToDeferredRequestCreator.containsKey(r2) == false) goto L5;
        cancelExistingRequest(r2);
    L5:
        this.targetToDeferredRequestCreator.put(r2, r3);
    }

    void enqueueAndSubmit(Action r3) {
        Object r0 = r3.getTarget();
        if (r0 != null) goto L5;
    L7:
        submit(r3);
        return;
    L5:
        if (this.targetToAction.get(r0) == r3) goto L7;
        cancelExistingRequest(r0);
        this.targetToAction.put(r0, r3);
        goto L7
    }

    List<RequestHandler> getRequestHandlers() {
        return this.requestHandlers;
    }

    public StatsSnapshot getSnapshot() {
        return this.stats.createSnapshot();
    }

    public void invalidate(@Nullable Uri r2) {
        if (r2 == null) goto L5;
        this.cache.clearKeyUri(r2.toString());
        return;
    }

    public void invalidate(@NonNull File r2) {
        if (r2 == null) goto L6;
        invalidate(Uri.fromFile(r2));
        return;
    L6:
        throw new IllegalArgumentException("file == null");
    }

    public void invalidate(@Nullable String r1) {
        if (r1 == null) goto L5;
        invalidate(Uri.parse(r1));
        return;
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled;
    }

    public RequestCreator load(@DrawableRes int r3) {
        if (r3 == 0) goto L6;
        return new RequestCreator(this, null, r3);
    L6:
        throw new IllegalArgumentException("Resource ID must not be zero.");
    }

    public RequestCreator load(@Nullable Uri r3) {
        return new RequestCreator(this, r3, 0);
    }

    public RequestCreator load(@NonNull File r3) {
        if (r3 != null) goto L6;
        return new RequestCreator(this, null, 0);
    L6:
        return load(Uri.fromFile(r3));
    }

    public RequestCreator load(@Nullable String r3) {
        if (r3 != null) goto L6;
        return new RequestCreator(this, null, 0);
    L6:
        if (r3.trim().length() == 0) goto L10;
        return load(Uri.parse(r3));
    L10:
        throw new IllegalArgumentException("Path must not be empty.");
    }

    public void pauseTag(@NonNull Object r2) {
        if (r2 == null) goto L6;
        this.dispatcher.dispatchPauseTag(r2);
        return;
    L6:
        throw new IllegalArgumentException("tag == null");
    }

    Bitmap quickMemoryCacheCheck(String r2) {
        Bitmap r3 = this.cache.get(r2);
        Stats r0 = this.stats;
        if (r3 == null) goto L5;
        r0.dispatchCacheHit();
    L6:
        return r3;
    L5:
        r0.dispatchCacheMiss();
        goto L6
    }

    void resumeAction(Action r5) {
        if (MemoryPolicy.shouldReadFromMemoryCache(r5.memoryPolicy) == false) goto L5;
        Bitmap r0 = quickMemoryCacheCheck(r5.getKey());
    L7:
        if (r0 == null) goto L11;
        LoadedFrom r3 = LoadedFrom.MEMORY;
        deliverAction(r0, r3, r5, null);
        if (this.loggingEnabled == false) goto L15;
        Utils.log("Main", "completed", r5.request.logId(), "from " + r3);
        return;
    L15:
        return;
    L11:
        enqueueAndSubmit(r5);
        if (this.loggingEnabled == false) goto L17;
        Utils.log("Main", "resumed", r5.request.logId());
        return;
    L17:
        return;
    L5:
        r0 = null;
        goto L7
    }

    public void resumeTag(@NonNull Object r2) {
        if (r2 == null) goto L6;
        this.dispatcher.dispatchResumeTag(r2);
        return;
    L6:
        throw new IllegalArgumentException("tag == null");
    }

    public void setIndicatorsEnabled(boolean r1) {
        this.indicatorsEnabled = r1;
    }

    public void setLoggingEnabled(boolean r1) {
        this.loggingEnabled = r1;
    }

    public void shutdown() {
        if (this == singleton) goto L14;
        if (this.shutdown == false) goto L7;
        return;
    L7:
        this.cache.clear();
        this.cleanupThread.shutdown();
        this.stats.shutdown();
        this.dispatcher.shutdown();
        Iterator<DeferredRequestCreator> r0 = this.targetToDeferredRequestCreator.values().iterator();
    L9:
        if (r0.hasNext() == false) goto L11;
        r0.next().cancel();
        goto L9
    L11:
        this.targetToDeferredRequestCreator.clear();
        this.shutdown = true;
        return;
    L14:
        throw new UnsupportedOperationException("Default singleton instance cannot be shutdown.");
    }

    void submit(Action r2) {
        this.dispatcher.dispatchSubmit(r2);
    }

    Request transformRequest(Request r4) {
        Request r0 = this.requestTransformer.transformRequest(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Request transformer " + this.requestTransformer.getClass().getCanonicalName() + " returned null for " + r4);
    }
}
