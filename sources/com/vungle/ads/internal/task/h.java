package com.vungle.ads.internal.task;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.util.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class h implements com.vungle.ads.internal.task.c {

    @NotNull
    public static final a Companion = null;
    private static final String TAG = null;

    @NotNull
    private static final Handler handler = null;

    @NotNull
    private final com.vungle.ads.internal.task.a creator;

    @NotNull
    private final Executor executor;
    private long nextCheck;

    @NotNull
    private final List<b> pendingJobs;

    @NotNull
    private final Runnable pendingRunnable;

    @Nullable
    private final f threadPriorityHelper;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private static final class b {

        @Nullable
        private JobInfo info;
        private final long uptimeMillis;

        public b(long r1, @Nullable JobInfo r3) {
            this.uptimeMillis = r1;
            this.info = r3;
        }

        @Nullable
        public final JobInfo getInfo() {
            return this.info;
        }

        public final long getUptimeMillis() {
            return this.uptimeMillis;
        }

        public final void setInfo(@Nullable JobInfo r1) {
            this.info = r1;
        }
    }

    @Metadata
    private static final class c implements Runnable {

        @NotNull
        private WeakReference<h> runner;

        public c(@NotNull WeakReference<h> r2) {
            Intrinsics.checkNotNullParameter(r2, "runner");
            this.runner = r2;
        }

        @NotNull
        public final WeakReference<h> getRunner() {
            return this.runner;
        }

        @Override // java.lang.Runnable
        public void run() {
            h r0 = this.runner.get();
            if (r0 == null) goto L6;
            h.access$executePendingJobs(r0);
            return;
        }

        public final void setRunner(@NotNull WeakReference<h> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.runner = r2;
        }
    }

    static {
        Companion = new a(null);
        handler = new Handler(Looper.getMainLooper());
        TAG = h.class.getSimpleName();
    }

    public h(@NotNull com.vungle.ads.internal.task.a r2, @NotNull Executor r3, @Nullable f r4) {
        Intrinsics.checkNotNullParameter(r2, "creator");
        Intrinsics.checkNotNullParameter(r3, "executor");
        this.creator = r2;
        this.executor = r3;
        this.threadPriorityHelper = r4;
        this.nextCheck = Long.MAX_VALUE;
        this.pendingJobs = new CopyOnWriteArrayList();
        this.pendingRunnable = new c(new WeakReference(this));
    }

    public static final /* synthetic */ void access$executePendingJobs(h r0) {
        r0.executePendingJobs();
    }

    private final synchronized void executePendingJobs() {
        monitor-enter(this);
        long r0 = SystemClock.uptimeMillis();     // Catch: Throwable -> L20
        Iterator<b> r2 = this.pendingJobs.iterator();     // Catch: Throwable -> L20
        long r5 = Long.MAX_VALUE;
    L5:
        if (r2.hasNext() == false) goto L13;
        b r7 = r2.next();     // Catch: Throwable -> L20
        if (r0 >= r7.getUptimeMillis()) goto L8;
        r5 = Math.min(r5, r7.getUptimeMillis());     // Catch: Throwable -> L20
        goto L5
    L8:
        this.pendingJobs.remove(r7);     // Catch: Throwable -> L20
        JobInfo r8 = r7.getInfo();     // Catch: Throwable -> L20
        if (r8 == null) goto L5;
        this.executor.execute(new com.vungle.ads.internal.task.b(r8, this.creator, this, this.threadPriorityHelper));     // Catch: Throwable -> L20
        goto L5
    L13:
        if (r5 != Long.MAX_VALUE) goto L15;
    L17:
        this.nextCheck = r5;     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L15:
        if (r5 == this.nextCheck) goto L17;
        Handler r1 = handler;     // Catch: Throwable -> L20
        r1.removeCallbacks(this.pendingRunnable);     // Catch: Throwable -> L20
        r1.postAtTime(this.pendingRunnable, TAG, r5);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.vungle.ads.internal.task.c
    public synchronized void cancelPendingJob(@NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);     // Catch: Throwable -> L16
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L16
        Iterator<b> r1 = this.pendingJobs.iterator();     // Catch: Throwable -> L16
    L5:
        if (r1.hasNext() == false) goto L13;
        b r2 = r1.next();     // Catch: Throwable -> L16
        JobInfo r3 = r2.getInfo();     // Catch: Throwable -> L16
        if (r3 == null) goto L9;
        String r4 = r3.getJobTag();     // Catch: Throwable -> L16
    L11:
        if (Intrinsics.c(r4, r5) == false) goto L5;
        r0.add(r2);     // Catch: Throwable -> L16
        goto L5
    L9:
        r4 = null;
        goto L11
    L13:
        this.pendingJobs.removeAll(r0);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.vungle.ads.internal.task.c
    public synchronized void execute(@NotNull JobInfo r10) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r10, "jobInfo");     // Catch: Throwable -> L20
        JobInfo r11 = r10.copy();     // Catch: Throwable -> L20
        if (r11 == null) goto L18;
        String r0 = r11.getJobTag();     // Catch: Throwable -> L20
        long r1 = r11.getDelay();     // Catch: Throwable -> L20
        r11.setDelay(0);     // Catch: Throwable -> L20
        if (r11.getUpdateCurrent() == false) goto L17;
        Iterator<b> r3 = this.pendingJobs.iterator();     // Catch: Throwable -> L20
    L9:
        if (r3.hasNext() == false) goto L17;
        b r4 = r3.next();     // Catch: Throwable -> L20
        JobInfo r5 = r4.getInfo();     // Catch: Throwable -> L20
        if (r5 == null) goto L13;
        String r6 = r5.getJobTag();     // Catch: Throwable -> L20
    L15:
        if (Intrinsics.c(r6, r0) == false) goto L9;
        o.a r7 = o.Companion;     // Catch: Throwable -> L20
        String r8 = TAG;     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");     // Catch: Throwable -> L20
        r7.d(r8, "replacing pending job with new " + r0);     // Catch: Throwable -> L20
        this.pendingJobs.remove(r4);     // Catch: Throwable -> L20
        goto L9
    L13:
        r6 = null;
    L17:
        this.pendingJobs.add(new b(SystemClock.uptimeMillis() + r1, r11));     // Catch: Throwable -> L20
        executePendingJobs();     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    public final int getPendingJobSize$vungle_ads_release() {
        return this.pendingJobs.size();
    }
}
