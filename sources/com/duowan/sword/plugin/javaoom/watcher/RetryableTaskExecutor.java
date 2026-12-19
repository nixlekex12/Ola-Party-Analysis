package com.duowan.sword.plugin.javaoom.watcher;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class RetryableTaskExecutor {
    private final Handler a;
    private final Handler b;
    private long c;

    public interface RetryableTask {

        public static final enum Status extends Enum<Status> {
            private static final /* synthetic */ Status[] $VALUES = null;
            public static final Status DONE = null;
            public static final Status RETRY = null;

            static {
                Status r0 = new Status("DONE", 0);
                DONE = r0;
                Status r1 = new Status("RETRY", 1);
                RETRY = r1;
                $VALUES = new Status[]{r0, r1};
            }

            private Status(String r1, int r2) {
                super(r1, r2);
            }

            public static Status valueOf(String r1) {
                return (Status) Enum.valueOf(Status.class, r1);
            }

            public static Status[] values() {
                return (Status[]) $VALUES.clone();
            }
        }

        Status execute();
    }

    class a implements Runnable {
        final /* synthetic */ RetryableTask a;
        final /* synthetic */ int b;
        final /* synthetic */ RetryableTaskExecutor c;

        a(RetryableTaskExecutor r1, RetryableTask r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.execute() != RetryableTask.Status.RETRY) goto L6;
            RetryableTaskExecutor.a(this.c, this.a, this.b + 1);
            return;
        }
    }

    public RetryableTaskExecutor(long r2, HandlerThread r4) {
        this.a = new Handler(r4.getLooper());
        this.b = new Handler(Looper.getMainLooper());
        this.c = r2;
    }

    static /* bridge */ /* synthetic */ void a(RetryableTaskExecutor r0, RetryableTask r1, int r2) {
        r0.d(r1, r2);
    }

    private void d(RetryableTask r3, int r4) {
        this.a.postDelayed(new a(this, r3, r4), this.c);
    }

    public void b() {
        this.a.removeCallbacksAndMessages(null);
        this.b.removeCallbacksAndMessages(null);
    }

    public void c(RetryableTask r2) {
        d(r2, 0);
    }

    public void e(long r1) {
        this.c = r1;
    }
}
