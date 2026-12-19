package com.vungle.ads.internal.task;

import android.os.Bundle;
import android.os.Process;
import com.vungle.ads.internal.util.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b extends e {

    @NotNull
    public static final a Companion = null;
    private static final String TAG = null;

    @NotNull
    private final com.vungle.ads.internal.task.a creator;

    @NotNull
    private final c jobRunner;

    @NotNull
    private final JobInfo jobinfo;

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

    static {
        Companion = new a(null);
        TAG = b.class.getSimpleName();
    }

    public b(@NotNull JobInfo r2, @NotNull com.vungle.ads.internal.task.a r3, @NotNull c r4, @Nullable f r5) {
        Intrinsics.checkNotNullParameter(r2, "jobinfo");
        Intrinsics.checkNotNullParameter(r3, "creator");
        Intrinsics.checkNotNullParameter(r4, "jobRunner");
        this.jobinfo = r2;
        this.creator = r3;
        this.jobRunner = r4;
        this.threadPriorityHelper = r5;
    }

    public static /* synthetic */ void getPriority$annotations() {
    }

    @Override // com.vungle.ads.internal.task.e
    public int getPriority() {
        return this.jobinfo.getPriority();
    }

    @Override // java.lang.Runnable
    public void run() {
        f r0 = this.threadPriorityHelper;
        if (r0 == null) goto L18;
        int r1 = r0.makeAndroidThreadPriority(this.jobinfo);     // Catch: Throwable -> L6
        Process.setThreadPriority(r1);     // Catch: Throwable -> L6
        o.a r2 = o.Companion;     // Catch: Throwable -> L6
        String r3 = TAG;     // Catch: Throwable -> L6
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: Throwable -> L6
        r2.d(r3, "Setting process thread prio = " + r1 + " for " + this.jobinfo.getJobTag());     // Catch: Throwable -> L6
    L6:
        o.a r4 = o.Companion;
        String r5 = TAG;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.e(r5, "Error on setting process thread priority");
    L18:
        String r6 = this.jobinfo.getJobTag();     // Catch: Exception -> L13
        Bundle r7 = this.jobinfo.getExtras();     // Catch: Exception -> L13
        o.a r8 = o.Companion;     // Catch: Exception -> L13
        String r9 = TAG;     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");     // Catch: Exception -> L13
        r8.d(r9, "Start job " + r6 + "Thread " + Thread.currentThread().getName());     // Catch: Exception -> L13
        int r10 = this.creator.create(r6).onRunJob(r7, this.jobRunner);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");     // Catch: Exception -> L13
        r8.d(r9, "On job finished " + r6 + " with result " + r10);     // Catch: Exception -> L13
        if (r10 != 2) goto L20;
        long r11 = this.jobinfo.makeNextRescedule();     // Catch: Exception -> L13
        if (r11 <= 0) goto L21;
        this.jobinfo.setDelay(r11);     // Catch: Exception -> L13
        this.jobRunner.execute(this.jobinfo);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");     // Catch: Exception -> L13
        r8.d(r9, "Rescheduling " + r6 + " in " + r11);     // Catch: Exception -> L13
        return;
    L21:
        return;
    L20:
        return;
    L13:
        e = move-exception;
        o.a r12 = o.Companion;
        String r13 = TAG;
        Intrinsics.checkNotNullExpressionValue(r13, "TAG");
        r12.e(r13, "Cannot create job" + e.getLocalizedMessage());
    }
}
