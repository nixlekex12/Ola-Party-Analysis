package com.yy.base.taskexecutor.threadpool;

import android.text.TextUtils;
import com.yy.base.taskexecutor.tmp.NewYYTaskExecutor;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class ThreadPoolManager {
    private static volatile ThreadPoolManager i;
    private static final Map<String, AtomicLong> j = null;
    private static volatile ScheduledThreadPoolExecutor k;
    private static volatile r l;
    private static volatile r m;
    private ThreadPoolConfigs a;
    private volatile boolean b;
    private volatile boolean c;
    private com.yy.base.taskexecutor.monitor.a d;
    private com.yy.base.taskexecutor.threadpool.a e;
    private boolean f;
    private Map<ThreadPoolExecutor, String> g;
    private final Map<String, ThreadPoolExecutor> h;

    private static final class YYLinkedBlockingQueue extends ResizableCapacityLinkedBlockIngQueue<Runnable> {
        private volatile r poolExecutor;

        private YYLinkedBlockingQueue() {
        }

        /* synthetic */ YYLinkedBlockingQueue(j r1) {
            this();
        }

        static /* bridge */ /* synthetic */ void a(YYLinkedBlockingQueue r0, r r1) {
            r0.poolExecutor = r1;
        }

        @Override // com.yy.base.taskexecutor.threadpool.ResizableCapacityLinkedBlockIngQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        public /* bridge */ /* synthetic */ boolean offer(Object r1) {
            return offer((Runnable) r1);
        }

        public boolean offer(Runnable r3) {
            if (isEmpty() == false) goto L7;
            return super.offer(r3);
        L7:
            if (this.poolExecutor == null) goto L13;
            if (this.poolExecutor.getActiveCount() >= this.poolExecutor.getPoolSize()) goto L13;
            return super.offer(r3);
        L13:
            if (this.poolExecutor == null) goto L19;
            if (this.poolExecutor.getPoolSize() >= this.poolExecutor.getMaximumPoolSize()) goto L19;
            return false;
        L19:
            return super.offer(r3);
        }
    }

    class a implements Runnable {
        final /* synthetic */ ThreadPoolManager a;

        a(ThreadPoolManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThreadPoolManager.u();
        }
    }

    static class b implements RejectedExecutionHandler {
        private String a;

        class a implements Runnable {
            final /* synthetic */ ThreadPoolExecutor a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ b c;

            a(b r1, ThreadPoolExecutor r2, Runnable r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.execute(this.b);
            }
        }

        public b(String r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r10, ThreadPoolExecutor r11) {
            AtomicLong r0 = (AtomicLong) ThreadPoolManager.b().get(this.a);
            if (r0 != null) goto L5;
            r0 = (AtomicLong) ThreadPoolManager.b().put(this.a, new AtomicLong(1));
        L5:
            long r1 = 0;
            if (r0 == null) goto L8;
            r1 = r0.incrementAndGet();
        L8:
            Runnable r2 = ThreadPoolManager.s(r10);
            if (ThreadPoolManager.a(ThreadPoolManager.m()) == null) goto L11;
            ThreadPoolManager.a(ThreadPoolManager.m()).a(this.a, r2, r11, r1);
        L11:
            com.yy.base.a.q("ThreadPoolManager", "rejected: " + r1 + ", 线程池 " + this.a + " 拒绝任务 " + r2.toString() + " from " + r11.toString(), new Object[0]);
        L28:
            th = move-exception;
            com.yy.base.a.c("ThreadPoolManager", "task is rejected retry error:%s" + th.toString() + "!", new Object[0]);
            return;
        L13:
            if (TextUtils.equals(this.a, "YYGuaranteeTask") == true) goto L24;
            if (TextUtils.equals(this.a, "YYHPGuaranteeTask") == true) goto L24;
            if (TextUtils.equals(this.a, f.b) == false) goto L21;
            r r12 = ThreadPoolManager.d();     // Catch: Throwable -> L28
        L20:
            r12.execute(r10);     // Catch: Throwable -> L28
            return;
        L21:
            r12 = ThreadPoolManager.c();     // Catch: Throwable -> L28
        L24:
            if (com.yy.base.g.f == true) goto L27;
            com.yy.base.a.c("ThreadPoolManager", "这里理论上不应该能走进来 ！！！", new Object[0]);     // Catch: Throwable -> L28
            u.W(new a(this, r11, r10));     // Catch: Throwable -> L28
            return;
        L27:
            throw new RuntimeException("这里理论上不应该能走进来 ！！！");     // Catch: Throwable -> L28
        }
    }

    static {
        j = new ConcurrentHashMap();
        k = null;
    }

    public ThreadPoolManager(ThreadPoolConfigs r3) {
        this.g = new ConcurrentHashMap();
        this.h = new HashMap();
        this.a = r3;
        g();
        u.r(new a(this), 5000);
    }

    static /* bridge */ /* synthetic */ com.yy.base.taskexecutor.monitor.a a(ThreadPoolManager r0) {
        return r0.d;
    }

    static /* bridge */ /* synthetic */ Map b() {
        return j;
    }

    static /* bridge */ /* synthetic */ r c() {
        return k();
    }

    static /* bridge */ /* synthetic */ r d() {
        return l();
    }

    private void g() {
        if (this.c == false) goto L5;
        return;
    L5:
        this.c = true;
        com.yy.base.a.l("ThreadPoolManager", "createThreadPoolExecutor", new Object[0]);
        Iterator<ThreadPoolConfig> r1 = this.a.a().iterator();
    L7:
        if (r1.hasNext() == false) goto L28;
        ThreadPoolConfig r3 = r1.next();
        if (this.h.containsKey(r3.threadPoolName) == true) goto L7;
        com.yy.base.a.l("ThreadPoolManager", "createThreadPoolExecutor " + r3.threadPoolName, new Object[0]);
        if (ExecutorTypeEnum.NORMAL_SCHEDULE.getType().equals(r3.threadPoolName) == false) goto L13;
    L18:
        int r5 = r3.corePoolSize;
        if (r5 > 0) goto L23;
        r5 = 4;
    L23:
        if (com.yy.base.g.f == false) goto L25;
        YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy r6 = YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy.THROW;
    L26:
        Object r4 = new YYNormalScheduledThreadPoolExecutor(r5, r6, r3.threadPoolName);
    L27:
        this.h.put(r3.threadPoolName, (ThreadPoolExecutor) r4);
        goto L7
    L25:
        r6 = YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy.LOG;
        goto L26
    L13:
        if (ExecutorTypeEnum.LOW_SCHEDULE.getType().equals(r3.threadPoolName) == true) goto L18;
        r r7 = new r(h(r3), i(r3), r3.keepAliveTime, TimeUnit.SECONDS, j(r3.queueType, r3.queueCapacity), new d(r3.threadPoolName, r3.threadPriority), o(r3.rejectedExecutionType, r3.threadPoolName), r3.threadPoolName);
        r4 = r7;
        if (this.f == false) goto L27;
        r7.a(this.e);
        r4 = r7;
        goto L27
    }

    private int h(ThreadPoolConfig r3) {
        if (r3.threadPoolName.equals(f.a) == false) goto L9;
        if (com.yy.base.g.c() == true) goto L9;
        return r3.corePoolSize * 2;
    L9:
        return r3.corePoolSize;
    }

    private int i(ThreadPoolConfig r3) {
        if (r3.threadPoolName.equals(f.a) == false) goto L9;
        if (com.yy.base.g.c() == false) goto L9;
    L7:
        return r3.maximumPoolSize / 2;
    L9:
        if (r3.threadPoolName.equals(f.b) == false) goto L16;
        if (r3.queueType.equals(QueueTypeEnum.SYNCHRONOUS_QUEUE.getType()) == false) goto L16;
        if (com.yy.base.g.c() == true) goto L7;
    L16:
        return r3.maximumPoolSize;
    }

    private BlockingQueue j(String r4, int r5) {
        com.yy.base.a.l("ThreadPoolManager", "getBlockingQueue " + r4 + " " + r5, new Object[0]);
        if (QueueTypeEnum.exists(r4) == false) goto L31;
        if (QueueTypeEnum.ARRAY_BLOCKING_QUEUE.getType().equals(r4) == false) goto L9;
        return new ArrayBlockingQueue(r5);
    L9:
        if (QueueTypeEnum.SYNCHRONOUS_QUEUE.getType().equals(r4) == false) goto L13;
        return new SynchronousQueue();
    L13:
        if (QueueTypeEnum.PRIORITY_BLOCKING_QUEUE.getType().equals(r4) == false) goto L17;
        return new PriorityBlockingQueue(r5);
    L17:
        if (QueueTypeEnum.DELAY_QUEUE.getType().equals(r4) == false) goto L21;
        return new DelayQueue();
    L21:
        if (QueueTypeEnum.LINKED_BLOCKING_DEQUE.getType().equals(r4) == false) goto L25;
        return new LinkedBlockingDeque(r5);
    L25:
        if (QueueTypeEnum.LINKED_TRANSFER_DEQUE.getType().equals(r4) == false) goto L29;
        return new LinkedTransferQueue();
    L29:
        return new ResizableCapacityLinkedBlockIngQueue(r5);
    L31:
        throw new RuntimeException("队列不存在 " + r4);
    }

    private static r k() {
        com.yy.base.a.q("ThreadPoolManager", "getGuaranteeThreadPoolExecutor", new Object[0]);
        if (l != null) goto L9;
        ThreadPoolConfig r1 = g.e();
        com.yy.base.a.l("ThreadPoolManager", "createGuaranteeThreadPoolExecutor", new Object[0]);
        YYLinkedBlockingQueue r0 = new YYLinkedBlockingQueue(null);
        int r2 = r1.maximumPoolSize;
        if (com.yy.base.g.c() == false) goto L7;
        r2 = r2 / 2;
    L7:
        int r5 = r1.corePoolSize;
        l = new r(r5, r2, r1.keepAliveTime, TimeUnit.SECONDS, r0, new d(r1.threadPoolName, r1.threadPriority), new b(r1.threadPoolName), r1.threadPoolName);
        YYLinkedBlockingQueue.a(r0, l);
        m().e(l, r1.threadPoolName);
    L9:
        return l;
    }

    private static r l() {
        com.yy.base.a.q("ThreadPoolManager", "getHPGuaranteeThreadPoolExecutor", new Object[0]);
        if (m != null) goto L9;
        ThreadPoolConfig r1 = g.f();
        com.yy.base.a.l("ThreadPoolManager", "getHPGuaranteeThreadPoolExecutor", new Object[0]);
        YYLinkedBlockingQueue r0 = new YYLinkedBlockingQueue(null);
        int r2 = r1.maximumPoolSize;
        if (com.yy.base.g.c() == false) goto L7;
        r2 = r2 / 2;
    L7:
        int r5 = r1.corePoolSize;
        m = new r(r5, r2, r1.keepAliveTime, TimeUnit.SECONDS, r0, new d(r1.threadPoolName, r1.threadPriority), new b(r1.threadPoolName), r1.threadPoolName);
        m.allowCoreThreadTimeOut(true);
        YYLinkedBlockingQueue.a(r0, m);
        m().e(m, r1.threadPoolName);
    L9:
        return m;
    }

    public static ThreadPoolManager m() {
        if (i != null) goto L15;
        monitor-enter(ThreadPoolManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (i != null) goto L9;
        i = new ThreadPoolManager(new ThreadPoolConfigs());     // Catch: Throwable -> L11
    L9:
        monitor-exit(ThreadPoolManager.class);     // Catch: Throwable -> L11
    L15:
        return i;
    }

    private RejectedExecutionHandler o(String r4, String r5) {
        com.yy.base.a.l("ThreadPoolManager", "getRejectedExecutionHandler " + r4 + " " + r5, new Object[0]);
        if (RejectedExecutionHandlerEnum.CALLER_RUNS_POLICY.getType().equals(r4) == false) goto L7;
        return new ThreadPoolExecutor.CallerRunsPolicy();
    L7:
        if (RejectedExecutionHandlerEnum.DISCARD_OLDEST_POLICY.getType().equals(r4) == false) goto L11;
        return new ThreadPoolExecutor.DiscardOldestPolicy();
    L11:
        if (RejectedExecutionHandlerEnum.DISCARD_POLICY.getType().equals(r4) == false) goto L15;
        return new ThreadPoolExecutor.DiscardPolicy();
    L15:
        return new b(r5);
    }

    public static Runnable s(Runnable r2) {
        if ((r2 instanceof com.yy.base.taskexecutor.b) == false) goto L6;
        Runnable r0 = ((com.yy.base.taskexecutor.b) r2).d();
    L13:
        if ((r0 instanceof com.yy.base.taskexecutor.b) == false) goto L16;
        r0 = ((com.yy.base.taskexecutor.b) r0).d();
    L22:
        if ((r0 instanceof com.yy.base.taskexecutor.b) == false) goto L25;
        r0 = ((com.yy.base.taskexecutor.b) r0).d();
    L30:
        if (r0 != null) goto L33;
        return r2;
    L33:
        return r0;
    L25:
        if ((r0 instanceof NewYYTaskExecutor.b) == false) goto L28;
        r0 = ((NewYYTaskExecutor.b) r0).e();
        goto L30
    L28:
        if ((r0 instanceof com.yy.base.taskexecutor.p.a) == false) goto L30;
        r0 = ((com.yy.base.taskexecutor.p.a) r0).c();
        goto L30
    L16:
        if ((r0 instanceof NewYYTaskExecutor.b) == false) goto L19;
        r0 = ((NewYYTaskExecutor.b) r0).e();
        goto L22
    L19:
        if ((r0 instanceof com.yy.base.taskexecutor.p.a) == false) goto L22;
        r0 = ((com.yy.base.taskexecutor.p.a) r0).c();
        goto L22
    L6:
        if ((r2 instanceof NewYYTaskExecutor.b) == false) goto L9;
        r0 = ((NewYYTaskExecutor.b) r2).e();
        goto L13
    L9:
        if ((r2 instanceof com.yy.base.taskexecutor.p.a) == false) goto L11;
        r0 = ((com.yy.base.taskexecutor.p.a) r2).c();
        goto L13
    L11:
        r0 = r2;
        goto L13
    }

    private void t() {
        List<ThreadPoolConfig> r2 = this.a.executors;     // Catch: Exception -> L18
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.isEmpty() == true) goto L30;
        Iterator<ThreadPoolConfig> r3 = this.a.executors.iterator();     // Catch: Exception -> L18
    L10:
        if (r3.hasNext() == false) goto L31;
        ThreadPoolConfig r4 = r3.next();     // Catch: Exception -> L18
        ThreadPoolExecutor r5 = this.h.get(r4.threadPoolName);     // Catch: Exception -> L18
        if (r5 == null) goto L10;
        com.yy.base.a.l("ThreadPoolManager", "refreshThreadPoolExecutor " + r4.threadPoolName, new Object[0]);     // Catch: Exception -> L18
        r5.setCorePoolSize(h(r4));     // Catch: Exception -> L18
        r5.setMaximumPoolSize(i(r4));     // Catch: Exception -> L18
        r5.setKeepAliveTime(r4.keepAliveTime, TimeUnit.SECONDS);     // Catch: Exception -> L18
        r5.setRejectedExecutionHandler(o(r4.rejectedExecutionType, r4.threadPoolName));     // Catch: Exception -> L18
        BlockingQueue<Runnable> r6 = r5.getQueue();     // Catch: Exception -> L18
        if ((r6 instanceof ResizableCapacityLinkedBlockIngQueue) == false) goto L10;
        ((ResizableCapacityLinkedBlockIngQueue) r6).setCapacity(r4.queueCapacity);     // Catch: Exception -> L18
        goto L10
    L31:
        return;
    L30:
        return;
    L18:
        e = move-exception;
        com.yy.base.a.c("ThreadPoolManager", "刷新线程池异常", new Object[]{e});
    }

    public static void u() {
        com.yy.base.a.l("ThreadPoolManager", "refreshThreadPoolExecutorFromConfig", new Object[0]);
        if (d1.g("ThreadPoolConfigValid", false) == true) goto L5;
        return;
    L5:
        if (d1.g("need_refresh_thread_pool_config", false) == false) goto L11;
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, "ThreadPoolConfig");
        if (p1.G(r0) == false) goto L12;
        ThreadPoolConfigs r1 = (ThreadPoolConfigs) com.yy.base.utils.json.a.l(r0, ThreadPoolConfigs.class);
        m().v(r1);
        return;
    L12:
        return;
    }

    public void e(ThreadPoolExecutor r4, String r5) {
        com.yy.base.taskexecutor.monitor.a r0 = this.d;
        if (r0 != null) goto L6;
        com.yy.base.a.c("ThreadPoolManager", "addTodMonitor: sThreadLoadMonitor is null, name: " + r5, new Object[0]);
        this.g.put(r4, r5);
        return;
    L6:
        r0.c(r4, r5);
    }

    public void f(String r2) {
        j.remove(r2);
    }

    public AtomicLong n(String r2) {
        return j.get(r2);
    }

    public ThreadPoolExecutor p(String r4) {
        ThreadPoolExecutor r0 = this.h.get(r4);
        if (r0 == null) goto L5;
    L9:
        e(r0, r4);
        return r0;
    L5:
        if (com.yy.base.g.f == false) goto L9;
        throw new NullPointerException("找不到线程池 " + r4);
    }

    public com.yy.base.taskexecutor.monitor.a q() {
        return this.d;
    }

    public boolean r(String r8) {
        ThreadPoolExecutor r0 = this.h.get(r8);
        if (r0 == null) goto L5;
        Iterator<ThreadPoolConfig> r3 = this.a.a().iterator();
    L21:
        if (r3.hasNext() == false) goto L31;
        ThreadPoolConfig r4 = r3.next();
        if (r4.threadPoolName.equals(r8) == false) goto L21;
        BlockingQueue<Runnable> r5 = r0.getQueue();
        if ((r5 instanceof ResizableCapacityLinkedBlockIngQueue) == false) goto L21;
        if (r5.size() >= r4.queueCapacityThreshold) goto L40;
        return false;
    L40:
        return true;
    L31:
        return false;
    L5:
        if ("YYGuaranteeTask".equals(r8) == false) goto L12;
        if (k().getQueue().size() >= 50) goto L38;
        return false;
    L38:
        return true;
    L12:
        if ("YYHPGuaranteeTask".equals(r8) == true) goto L14;
        return false;
    L14:
        if (l().getQueue().size() >= 20) goto L39;
        return false;
    L39:
        return true;
    }

    public void v(ThreadPoolConfigs r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.c == true) goto L9;
        com.yy.base.a.c("ThreadPoolManager", "DynamicThreadPoolManager is not init", new Object[0]);
        return;
    L9:
        if (this.b == false) goto L12;
        com.yy.base.a.c("ThreadPoolManager", "DynamicThreadPoolManager is refreshed", new Object[0]);
        return;
    L12:
        this.b = true;
        this.a = r4;
        t();
    }

    public void w(com.yy.base.taskexecutor.threadpool.a r4) {
        this.e = r4;
        this.f = true;
        if (this.h.size() <= 0) goto L12;
        Iterator<ThreadPoolConfig> r0 = this.a.a().iterator();
    L6:
        if (r0.hasNext() == false) goto L20;
        ThreadPoolConfig r1 = r0.next();
        if (r1.setTaskInterceptor == false) goto L6;
        ThreadPoolExecutor r2 = this.h.get(r1.threadPoolName);
        if ((r2 instanceof r) == false) goto L6;
        ((r) r2).a(r4);
        goto L6
    L20:
        return;
    }

    public void x(com.yy.base.taskexecutor.monitor.a r4) {
        this.d = r4;
        if (this.g.size() <= 0) goto L11;
        Iterator<Map.Entry<ThreadPoolExecutor, String>> r5 = this.g.entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        Map.Entry<ThreadPoolExecutor, String> r0 = r5.next();
        this.d.c(r0.getKey(), r0.getValue());
        goto L6
    L8:
        this.g.clear();
        return;
    }
}
