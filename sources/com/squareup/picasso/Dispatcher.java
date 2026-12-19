package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
class Dispatcher {
    boolean airplaneMode;
    final List<BitmapHunter> batch;
    final Cache cache;
    final Context context;
    final DispatcherThread dispatcherThread;

    /* JADX INFO: renamed from: downloader, reason: collision with root package name */
    final Downloader f851downloader;
    final Map<Object, Action> failedActions;
    final Handler handler;
    final Map<String, BitmapHunter> hunterMap;
    final Handler mainThreadHandler;
    final Map<Object, Action> pausedActions;
    final Set<Object> pausedTags;
    final NetworkBroadcastReceiver receiver;
    final boolean scansNetworkChanges;
    final ExecutorService service;
    final Stats stats;

    private static class DispatcherHandler extends Handler {
        private final Dispatcher dispatcher;

        DispatcherHandler(Looper r1, Dispatcher r2) {
            super(r1);
            this.dispatcher = r2;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message r4) {
            boolean r1 = false;
            switch(r4.what) {
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L4;
                case 4: goto L15;
                case 5: goto L14;
                case 6: goto L13;
                case 7: goto L12;
                case 8: goto L4;
                case 9: goto L11;
                case 10: goto L7;
                case 11: goto L6;
                case 12: goto L5;
                default: goto L4;
            };
        L4:
            Picasso.HANDLER.post(new AnonymousClass1(this, r4));
            return;
        L5:
            Object r5 = r4.obj;
            this.dispatcher.performResumeTag(r5);
            return;
        L6:
            Object r6 = r4.obj;
            this.dispatcher.performPauseTag(r6);
            return;
        L7:
            Dispatcher r0 = this.dispatcher;
            if (r4.arg1 != 1) goto L10;
            r1 = true;
        L10:
            r0.performAirplaneModeChange(r1);
            return;
        L11:
            NetworkInfo r7 = (NetworkInfo) r4.obj;
            this.dispatcher.performNetworkStateChange(r7);
            return;
        L12:
            this.dispatcher.performBatchComplete();
            return;
        L13:
            BitmapHunter r8 = (BitmapHunter) r4.obj;
            this.dispatcher.performError(r8, false);
            return;
        L14:
            BitmapHunter r9 = (BitmapHunter) r4.obj;
            this.dispatcher.performRetry(r9);
            return;
        L15:
            BitmapHunter r10 = (BitmapHunter) r4.obj;
            this.dispatcher.performComplete(r10);
            return;
        L16:
            Action r11 = (Action) r4.obj;
            this.dispatcher.performCancel(r11);
            return;
        L17:
            Action r12 = (Action) r4.obj;
            this.dispatcher.performSubmit(r12);
        }
    }

    static class DispatcherThread extends HandlerThread {
        DispatcherThread() {
            super(f.f("Picasso-Dispatcher", "\u200bcom.squareup.picasso.Dispatcher$DispatcherThread"), 10);
        }
    }

    static class NetworkBroadcastReceiver extends BroadcastReceiver {
        private final Dispatcher dispatcher;

        NetworkBroadcastReceiver(Dispatcher r1) {
            this.dispatcher = r1;
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context r3, Intent r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            String r0 = r4.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(r0) == false) goto L11;
            if (r4.hasExtra("state") == true) goto L9;
            return;
        L9:
            this.dispatcher.dispatchAirplaneModeChange(r4.getBooleanExtra("state", false));
            return;
        L11:
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(r0) == false) goto L15;
            ConnectivityManager r5 = (ConnectivityManager) Utils.getService(r3, "connectivity");
            this.dispatcher.dispatchNetworkStateChange(r5.getActiveNetworkInfo());
            return;
        }

        void register() {
            IntentFilter r0 = new IntentFilter();
            r0.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.dispatcher.scansNetworkChanges == false) goto L5;
            r0.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        L5:
            this.dispatcher.context.registerReceiver(this, r0);
        }

        void unregister() {
            this.dispatcher.context.unregisterReceiver(this);
        }
    }

    Dispatcher(Context r3, ExecutorService r4, Handler r5, Downloader r6, Cache r7, Stats r8) {
        DispatcherThread r0 = new DispatcherThread();
        this.dispatcherThread = r0;
        f.h(r0, "\u200bcom.squareup.picasso.Dispatcher").start();
        Utils.flushStackLocalLeaks(r0.getLooper());
        this.context = r3;
        this.service = r4;
        this.hunterMap = new LinkedHashMap();
        this.failedActions = new WeakHashMap();
        this.pausedActions = new WeakHashMap();
        this.pausedTags = new LinkedHashSet();
        this.handler = new DispatcherHandler(r0.getLooper(), this);
        this.f851downloader = r6;
        this.mainThreadHandler = r5;
        this.cache = r7;
        this.stats = r8;
        this.batch = new ArrayList(4);
        this.airplaneMode = Utils.isAirplaneModeOn(r3);
        this.scansNetworkChanges = Utils.hasPermission(r3, "android.permission.ACCESS_NETWORK_STATE");
        NetworkBroadcastReceiver r9 = new NetworkBroadcastReceiver(this);
        this.receiver = r9;
        r9.register();
    }

    private void batch(BitmapHunter r4) {
        if (r4.isCancelled() == false) goto L5;
        return;
    L5:
        Bitmap r0 = r4.result;
        if (r0 == null) goto L8;
        r0.prepareToDraw();
    L8:
        this.batch.add(r4);
        if (this.handler.hasMessages(7) == true) goto L12;
        this.handler.sendEmptyMessageDelayed(7, 200);
        return;
    }

    private void flushFailedActions() {
        if (this.failedActions.isEmpty() == true) goto L11;
        Iterator<Action> r0 = this.failedActions.values().iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        Action r1 = r0.next();
        r0.remove();
        if (r1.getPicasso().loggingEnabled == false) goto L10;
        Utils.log("Dispatcher", "replaying", r1.getRequest().logId());
    L10:
        performSubmit(r1, false);
        goto L6
    L15:
        return;
    }

    private void logBatch(List<BitmapHunter> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == false) goto L7;
        return;
    L7:
        if (r4.get(0).getPicasso().loggingEnabled == false) goto L21;
        StringBuilder r0 = new StringBuilder();
        Iterator<BitmapHunter> r5 = r4.iterator();
    L10:
        if (r5.hasNext() == false) goto L15;
        BitmapHunter r1 = r5.next();
        if (r0.length() <= 0) goto L14;
        r0.append(", ");
    L14:
        r0.append(Utils.getLogIdsForHunter(r1));
        goto L10
    L15:
        Utils.log("Dispatcher", "delivered", r0.toString());
        return;
    }

    private void markForReplay(Action r3) {
        Object r0 = r3.getTarget();
        if (r0 == null) goto L6;
        r3.willReplay = true;
        this.failedActions.put(r0, r3);
        return;
    }

    private void markForReplay(BitmapHunter r4) {
        Action r0 = r4.getAction();
        if (r0 == null) goto L5;
        markForReplay(r0);
    L5:
        List<Action> r5 = r4.getActions();
        if (r5 == null) goto L10;
        int r1 = 0;
        int r2 = r5.size();
    L8:
        if (r1 >= r2) goto L12;
        markForReplay(r5.get(r1));
        r1 = r1 + 1;
        goto L8
    L12:
        return;
    }

    void dispatchAirplaneModeChange(boolean r4) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(10, r4 ? 1 : 0, 0));
    }

    void dispatchCancel(Action r3) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(2, r3));
    }

    void dispatchComplete(BitmapHunter r3) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(4, r3));
    }

    void dispatchFailed(BitmapHunter r3) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(6, r3));
    }

    void dispatchNetworkStateChange(NetworkInfo r3) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(9, r3));
    }

    void dispatchPauseTag(Object r3) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(11, r3));
    }

    void dispatchResumeTag(Object r3) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(12, r3));
    }

    void dispatchRetry(BitmapHunter r4) {
        Handler r0 = this.handler;
        r0.sendMessageDelayed(r0.obtainMessage(5, r4), 500);
    }

    void dispatchSubmit(Action r3) {
        Handler r0 = this.handler;
        r0.sendMessage(r0.obtainMessage(1, r3));
    }

    void performAirplaneModeChange(boolean r1) {
        this.airplaneMode = r1;
    }

    void performBatchComplete() {
        ArrayList r0 = new ArrayList(this.batch);
        this.batch.clear();
        Handler r1 = this.mainThreadHandler;
        r1.sendMessage(r1.obtainMessage(8, r0));
        logBatch(r0);
    }

    void performCancel(Action r5) {
        String r0 = r5.getKey();
        BitmapHunter r1 = this.hunterMap.get(r0);
        if (r1 == null) goto L10;
        r1.detach(r5);
        if (r1.cancel() == false) goto L10;
        this.hunterMap.remove(r0);
        if (r5.getPicasso().loggingEnabled == false) goto L10;
        Utils.log("Dispatcher", "canceled", r5.getRequest().logId());
    L10:
        if (this.pausedTags.contains(r5.getTag()) == false) goto L14;
        this.pausedActions.remove(r5.getTarget());
        if (r5.getPicasso().loggingEnabled == false) goto L14;
        Utils.log("Dispatcher", "canceled", r5.getRequest().logId(), "because paused request got canceled");
    L14:
        Action r6 = this.failedActions.remove(r5.getTarget());
        if (r6 != null) goto L17;
        return;
    L17:
        if (r6.getPicasso().loggingEnabled == false) goto L21;
        Utils.log("Dispatcher", "canceled", r6.getRequest().logId(), "from replaying");
        return;
    }

    void performComplete(BitmapHunter r4) {
        if (MemoryPolicy.shouldWriteToMemoryCache(r4.getMemoryPolicy()) == false) goto L5;
        this.cache.set(r4.getKey(), r4.getResult());
    L5:
        this.hunterMap.remove(r4.getKey());
        batch(r4);
        if (r4.getPicasso().loggingEnabled == false) goto L9;
        Utils.log("Dispatcher", "batched", Utils.getLogIdsForHunter(r4), "for completion");
        return;
    }

    void performError(BitmapHunter r4, boolean r5) {
        if (r4.getPicasso().loggingEnabled == false) goto L9;
        String r0 = Utils.getLogIdsForHunter(r4);
        StringBuilder r1 = new StringBuilder();
        r1.append("for error");
        if (r5 == false) goto L7;
        String r6 = " (will replay)";
    L8:
        r1.append(r6);
        Utils.log("Dispatcher", "batched", r0, r1.toString());
        goto L9
    L7:
        r6 = "";
    L9:
        this.hunterMap.remove(r4.getKey());
        batch(r4);
    }

    void performNetworkStateChange(NetworkInfo r3) {
        ExecutorService r0 = this.service;
        if ((r0 instanceof PicassoExecutorService) == false) goto L5;
        ((PicassoExecutorService) r0).adjustThreadCount(r3);
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isConnected() == false) goto L11;
        flushFailedActions();
        return;
    }

    void performPauseTag(Object r14) {
        if (this.pausedTags.add(r14) == true) goto L5;
        return;
    L5:
        Iterator<BitmapHunter> r0 = this.hunterMap.values().iterator();
    L7:
        if (r0.hasNext() == false) goto L39;
        BitmapHunter r1 = r0.next();
        boolean r2 = r1.getPicasso().loggingEnabled;
        Action r3 = r1.getAction();
        List<Action> r4 = r1.getActions();
        if (r4 != null) goto L11;
    L13:
        boolean r6 = false;
    L14:
        if (r3 != null) goto L18;
        if (r6 == false) goto L7;
    L18:
        if (r3 != null) goto L20;
    L24:
        if (r6 == false) goto L35;
        int r5 = r4.size() - 1;
    L26:
        if (r5 < 0) goto L35;
        Action r7 = r4.get(r5);
        if (r7.getTag().equals(r14) == false) goto L33;
        r1.detach(r7);
        this.pausedActions.put(r7.getTarget(), r7);
        if (r2 == false) goto L33;
        Utils.log("Dispatcher", "paused", r7.request.logId(), "because tag '" + r14 + "' was paused");
    L33:
        r5 = r5 - 1;
    L35:
        if (r1.cancel() == false) goto L7;
        r0.remove();
        if (r2 == false) goto L7;
        Utils.log("Dispatcher", "canceled", Utils.getLogIdsForHunter(r1), "all actions paused");
        goto L7
    L20:
        if (r3.getTag().equals(r14) == false) goto L24;
        r1.detach(r3);
        this.pausedActions.put(r3.getTarget(), r3);
        if (r2 == false) goto L24;
        Utils.log("Dispatcher", "paused", r3.request.logId(), "because tag '" + r14 + "' was paused");
        goto L24
    L11:
        if (r4.isEmpty() == true) goto L13;
        r6 = true;
        goto L14
    }

    void performResumeTag(Object r5) {
        if (this.pausedTags.remove(r5) == true) goto L5;
        return;
    L5:
        ArrayList r0 = null;
        Iterator<Action> r1 = this.pausedActions.values().iterator();
    L7:
        if (r1.hasNext() == false) goto L13;
        Action r2 = r1.next();
        if (r2.getTag().equals(r5) == false) goto L7;
        if (r0 != null) goto L12;
        r0 = new ArrayList();
    L12:
        r0.add(r2);
        r1.remove();
        goto L7
    L13:
        if (r0 == null) goto L21;
        Handler r6 = this.mainThreadHandler;
        r6.sendMessage(r6.obtainMessage(13, r0));
        return;
    }

    @SuppressLint({"MissingPermission"})
    void performRetry(BitmapHunter r4) {
        if (r4.isCancelled() == false) goto L5;
        return;
    L5:
        boolean r1 = false;
        if (this.service.isShutdown() == false) goto L9;
        performError(r4, false);
        return;
    L9:
        NetworkInfo r0 = null;
        if (this.scansNetworkChanges == false) goto L13;
        r0 = ((ConnectivityManager) Utils.getService(this.context, "connectivity")).getActiveNetworkInfo();
    L13:
        if (r4.shouldRetry(this.airplaneMode, r0) == false) goto L22;
        if (r4.getPicasso().loggingEnabled == false) goto L18;
        Utils.log("Dispatcher", "retrying", Utils.getLogIdsForHunter(r4));
    L18:
        if ((r4.getException() instanceof NetworkRequestHandler.ContentLengthException) == false) goto L20;
        r4.networkPolicy |= NetworkPolicy.NO_CACHE.index;
    L20:
        r4.future = this.service.submit(r4);
        return;
    L22:
        if (this.scansNetworkChanges == true) goto L24;
    L26:
        performError(r4, r1);
        if (r1 == false) goto L31;
        markForReplay(r4);
        return;
    L31:
        return;
    L24:
        if (r4.supportsReplay() == false) goto L26;
        r1 = true;
        goto L26
    }

    void performSubmit(Action r2) {
        performSubmit(r2, true);
    }

    void performSubmit(Action r5, boolean r6) {
        if (this.pausedTags.contains(r5.getTag()) == false) goto L8;
        this.pausedActions.put(r5.getTarget(), r5);
        if (r5.getPicasso().loggingEnabled == false) goto L25;
        Utils.log("Dispatcher", "paused", r5.request.logId(), "because tag '" + r5.getTag() + "' is paused");
        return;
    L25:
        return;
    L8:
        BitmapHunter r0 = this.hunterMap.get(r5.getKey());
        if (r0 == null) goto L13;
        r0.attach(r5);
        return;
    L13:
        if (this.service.isShutdown() == true) goto L15;
        BitmapHunter r1 = BitmapHunter.forRequest(r5.getPicasso(), this, this.cache, this.stats, r5);
        r1.future = this.service.submit(r1);
        this.hunterMap.put(r5.getKey(), r1);
        if (r6 == false) goto L22;
        this.failedActions.remove(r5.getTarget());
    L22:
        if (r5.getPicasso().loggingEnabled == false) goto L27;
        Utils.log("Dispatcher", "enqueued", r5.request.logId());
        return;
    L27:
        return;
    L15:
        if (r5.getPicasso().loggingEnabled == false) goto L26;
        Utils.log("Dispatcher", "ignored", r5.request.logId(), "because shut down");
        return;
    }

    void shutdown() {
        ExecutorService r0 = this.service;
        if ((r0 instanceof PicassoExecutorService) == false) goto L5;
        r0.shutdown();
    L5:
        this.f851downloader.shutdown();
        this.dispatcherThread.quit();
        Picasso.HANDLER.post(new AnonymousClass1(this));
    }
}
