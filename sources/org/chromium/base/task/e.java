package org.chromium.base.task;

import android.os.Process;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
class e extends ThreadPoolExecutor {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private static final ThreadFactory d = null;
    private static final BlockingQueue<Runnable> f = null;

    class a implements ThreadFactory {
        private final AtomicInteger a;

        a() {
            this.a = new AtomicInteger(1);
        }

        public static /* synthetic */ void a(Runnable r0) {
            b(r0);
        }

        private static /* synthetic */ void b(Runnable r1) {
            Process.setThreadPriority(10);
            r1.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable r5) {
            return new com.yy.base.taskexecutor.hook.f(new d(r5), "CrAsyncTask #" + this.a.getAndIncrement(), "\u200borg.chromium.base.task.ChromeThreadPoolExecutor$1", "org.chromium.base.task.ChromeThreadPoolExecutor$1#newThread");
        }
    }

    static {
        int r0 = Runtime.getRuntime().availableProcessors();
        a = r0;
        b = Math.max(2, Math.min(r0 - 1, 4));
        c = (r0 * 2) + 1;
        d = new a();
        f = new ArrayBlockingQueue(TJ.FLAG_FORCESSE3);
    }

    e() {
        this(b, c, 30, TimeUnit.SECONDS, f, d);
    }

    @VisibleForTesting
    e(int r10, int r11, long r12, TimeUnit r14, BlockingQueue<Runnable> r15, ThreadFactory r16) {
        super(r10, r11, r12, r14, r15, com.yy.base.taskexecutor.threadpool.d.d(r16, "\u200borg.chromium.base.task.ChromeThreadPoolExecutor"));
        allowCoreThreadTimeOut(true);
    }

    private String a(Map<String, Integer> r5) {
        StringBuilder r0 = new StringBuilder();
        Iterator<Map.Entry<String, Integer>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        Map.Entry<String, Integer> r1 = r6.next();
        if (r1.getValue().intValue() <= 32) goto L4;
        r0.append(r1.getKey());
        r0.append(' ');
        goto L4
    L9:
        if (r0.length() != 0) goto L13;
        return "NO CLASSES FOUND";
    L13:
        return r0.toString();
    }

    private static String b(Runnable r3) {
        Class r0 = r3.getClass();
        if (r0 != AsyncTask.a.class) goto L8;
        Class r4 = ((AsyncTask.a) r3).a();     // Catch: IllegalAccessException -> L11 NoSuchFieldException -> L17
    L6:
        r0 = r4;
    L21:
        return r0.getName();
    L8:
        if (r0.getEnclosingClass() != android.os.AsyncTask.class) goto L21;
        Field r1 = r0.getDeclaredField("this$0");     // Catch: IllegalAccessException -> L11 NoSuchFieldException -> L17
        r1.setAccessible(true);     // Catch: IllegalAccessException -> L11 NoSuchFieldException -> L17
        r4 = r1.get(r3).getClass();     // Catch: IllegalAccessException -> L11 NoSuchFieldException -> L17
    L11:
        e = move-exception;
        if (org.chromium.build.a.a == false) goto L21;
        throw new RuntimeException(e);
    L17:
        e = move-exception;
        if (org.chromium.build.a.a == false) goto L21;
        throw new RuntimeException(e);
    }

    private Map<String, Integer> c() {
        HashMap r0 = new HashMap();
        Runnable[] r1 = (Runnable[]) getQueue().toArray(new Runnable[0]);
        int r3 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        String r5 = b(r1[r4]);
        if (r0.containsKey(r5) == false) goto L7;
        int r6 = ((Integer) r0.get(r5)).intValue();
    L8:
        r0.put(r5, Integer.valueOf(r6 + 1));
        r4 = r4 + 1;
        goto L3
    L7:
        r6 = 0;
        goto L8
    L9:
        return r0;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r5) {
        super.execute(r5);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        throw new RejectedExecutionException("Prominent classes in AsyncTask: " + a(c()), e);
    }
}
