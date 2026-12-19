package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1xSDK implements Runnable {
    public Executor AFInAppEventParameterName;
    final Set<AFd1tSDK> AFInAppEventType;
    public final List<AFd1vSDK> AFKeystoreWrapper;
    final List<AFd1wSDK<?>> AFLogger;
    final Set<AFd1wSDK<?>> afDebugLog;
    private Timer afErrorLog;
    final NavigableSet<AFd1wSDK<?>> afInfoLog;
    final NavigableSet<AFd1wSDK<?>> afRDLog;
    final ExecutorService valueOf;
    final Set<AFd1tSDK> values;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1xSDK$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        private /* synthetic */ AFd1wSDK AFInAppEventType;
        private /* synthetic */ AFd1xSDK AFKeystoreWrapper;

        public AnonymousClass2(AFd1xSDK r1, AFd1wSDK r2) {
            this.AFKeystoreWrapper = r1;
            this.AFInAppEventType = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NavigableSet<AFd1wSDK<?>> r0 = this.AFKeystoreWrapper.afInfoLog;
            monitor-enter(r0);
        L66:
            th = move-exception;
            throw th;
        L5:
            if (this.AFKeystoreWrapper.afDebugLog.contains(this.AFInAppEventType) == false) goto L10;
            StringBuilder r1 = new StringBuilder("QUEUE: tried to add already running task: ");     // Catch: Throwable -> L66
            r1.append(this.AFInAppEventType);     // Catch: Throwable -> L66
            AFLogger.afDebugLog(r1.toString());     // Catch: Throwable -> L66
            monitor-exit(r0);     // Catch: Throwable -> L66
            return;
        L10:
            if (this.AFKeystoreWrapper.afInfoLog.contains(this.AFInAppEventType) == false) goto L12;
        L63:
            StringBuilder r2 = new StringBuilder("QUEUE: tried to add already scheduled task: ");     // Catch: Throwable -> L66
            r2.append(this.AFInAppEventType);     // Catch: Throwable -> L66
            AFLogger.afDebugLog(r2.toString());     // Catch: Throwable -> L66
            monitor-exit(r0);     // Catch: Throwable -> L66
            return;
        L12:
            if (this.AFKeystoreWrapper.afRDLog.contains(this.AFInAppEventType) == true) goto L63;
            AFd1xSDK r3 = this.AFKeystoreWrapper;     // Catch: Throwable -> L66
            AFd1wSDK r4 = this.AFInAppEventType;     // Catch: Throwable -> L66
            Iterator<AFd1tSDK> r5 = r4.values.iterator();     // Catch: Throwable -> L66
        L16:
            if (r5.hasNext() == false) goto L21;
            AFd1tSDK r6 = r5.next();     // Catch: Throwable -> L66
            if (r3.values.contains(r6) == false) goto L16;
            r4.AFInAppEventType.add(r6);     // Catch: Throwable -> L66
            goto L16
        L21:
            if (AFd1xSDK.values(this.AFKeystoreWrapper, this.AFInAppEventType) == false) goto L23;
            boolean r7 = this.AFKeystoreWrapper.afInfoLog.add(this.AFInAppEventType);     // Catch: Throwable -> L66
        L26:
            if (r7 == false) goto L28;
            AFd1xSDK r8 = this.AFKeystoreWrapper;     // Catch: Throwable -> L66
            r8.afInfoLog.addAll(r8.AFLogger);     // Catch: Throwable -> L66
            this.AFKeystoreWrapper.AFLogger.clear();     // Catch: Throwable -> L66
        L29:
            monitor-exit(r0);     // Catch: Throwable -> L66
            if (r7 == false) goto L61;
            this.AFKeystoreWrapper.values.add(this.AFInAppEventType.valueOf);
            StringBuilder r9 = new StringBuilder("QUEUE: new task added: ");
            r9.append(this.AFInAppEventType);
            AFLogger.afDebugLog(r9.toString());
            Iterator<AFd1vSDK> r10 = this.AFKeystoreWrapper.AFKeystoreWrapper.iterator();
        L33:
            if (r10.hasNext() == false) goto L35;
            AFd1vSDK r11 = r10.next();
            goto L33
        L35:
            AFd1xSDK r12 = this.AFKeystoreWrapper;
            r12.valueOf.submit(r12);
            AFd1xSDK r13 = this.AFKeystoreWrapper;
            NavigableSet<AFd1wSDK<?>> r14 = r13.afInfoLog;
            monitor-enter(r14);
            int r15 = (r13.afInfoLog.size() + r13.afRDLog.size()) - 40;     // Catch: Throwable -> L58
        L38:
            if (r15 <= 0) goto L56;
            if (r13.afRDLog.isEmpty() == true) goto L42;
            boolean r16 = true;
        L43:
            boolean r17 = true ^ r13.afInfoLog.isEmpty();     // Catch: Throwable -> L58
            if (r17 == false) goto L51;
            if (r16 == false) goto L51;
            if (r13.afInfoLog.first().values(r13.afRDLog.first()) <= 0) goto L50;
            NavigableSet<AFd1wSDK<?>> r18 = r13.afInfoLog;     // Catch: Throwable -> L58
        L49:
            r13.valueOf(r18);     // Catch: Throwable -> L58
        L55:
            r15 = r15 - 1;     // Catch: Throwable -> L58
            goto L38
        L50:
            r18 = r13.afRDLog;     // Catch: Throwable -> L58
        L51:
            if (r17 == false) goto L53;
            r18 = r13.afInfoLog;     // Catch: Throwable -> L58
            goto L49
        L53:
            if (r16 == false) goto L55;
            r18 = r13.afRDLog;     // Catch: Throwable -> L58
            goto L49
        L42:
            r16 = false;
            goto L43
        L56:
            monitor-exit(r14);     // Catch: Throwable -> L58
            return;
        L58:
            th = move-exception;
            throw th;
        L61:
            StringBuilder r19 = new StringBuilder("QUEUE: tried to add already pending task: ");
            r19.append(this.AFInAppEventType);
            AFLogger.afWarnLog(r19.toString());
            return;
        L28:
            StringBuilder r20 = new StringBuilder("QUEUE: task not added, it's already in the queue: ");     // Catch: Throwable -> L66
            r20.append(this.AFInAppEventType);     // Catch: Throwable -> L66
            AFLogger.afDebugLog(r20.toString());     // Catch: Throwable -> L66
            goto L29
        L23:
            r7 = this.AFKeystoreWrapper.afRDLog.add(this.AFInAppEventType);     // Catch: Throwable -> L66
            if (r7 == false) goto L26;
            StringBuilder r21 = new StringBuilder("QUEUE: new task was blocked: ");     // Catch: Throwable -> L66
            r21.append(this.AFInAppEventType);     // Catch: Throwable -> L66
            AFLogger.afDebugLog(r21.toString());     // Catch: Throwable -> L66
            this.AFInAppEventType.values();     // Catch: Throwable -> L66
            goto L26
        }
    }

    public AFd1xSDK(ExecutorService r5) {
        this.AFInAppEventParameterName = com.yy.base.taskexecutor.hook.a.h("\u200bcom.appsflyer.internal.AFd1xSDK", "com.appsflyer.internal.AFd1xSDK#<init>");
        this.afErrorLog = new com.yy.base.taskexecutor.hook.h(true, "\u200bcom.appsflyer.internal.AFd1xSDK", "com.appsflyer.internal.AFd1xSDK#<init>");
        this.AFKeystoreWrapper = new CopyOnWriteArrayList();
        this.AFInAppEventType = new CopyOnWriteArraySet();
        this.values = Collections.newSetFromMap(new ConcurrentHashMap());
        this.afInfoLog = new ConcurrentSkipListSet();
        this.afRDLog = new ConcurrentSkipListSet();
        this.AFLogger = new ArrayList();
        this.afDebugLog = Collections.newSetFromMap(new ConcurrentHashMap());
        this.valueOf = r5;
    }

    private boolean AFInAppEventType(AFd1wSDK<?> r2) {
        return this.AFInAppEventType.containsAll(r2.AFInAppEventType);
    }

    static /* synthetic */ void AFKeystoreWrapper(AFd1xSDK r5) {
        NavigableSet<AFd1wSDK<?>> r0 = r5.afInfoLog;
        monitor-enter(r0);
        Iterator<AFd1wSDK<?>> r1 = r5.afRDLog.iterator();     // Catch: Throwable -> L14
        boolean r2 = false;
    L6:
        if (r1.hasNext() == false) goto L10;
        AFd1wSDK<?> r3 = r1.next();     // Catch: Throwable -> L14
        if (r5.AFInAppEventType(r3) == false) goto L6;
        r1.remove();     // Catch: Throwable -> L14
        r5.afInfoLog.add(r3);     // Catch: Throwable -> L14
        r2 = true;
        goto L6
    L10:
        if (r2 == false) goto L12;
        r5.valueOf.submit(r5);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean values(AFd1xSDK r0, AFd1wSDK r1) {
        return r0.AFInAppEventType(r1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NavigableSet<AFd1wSDK<?>> r0 = this.afInfoLog;
        monitor-enter(r0);
        final AFd1wSDK<?> r1 = this.afInfoLog.pollFirst();     // Catch: Throwable -> L22
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L8:
        this.afDebugLog.add(r1);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        long r2 = r1.AFInAppEventType();
        AFd1uSDK r3 = new AFd1uSDK(Thread.currentThread());
        if (r2 <= 0) goto L13;
        this.afErrorLog.schedule(r3, r2);
    L13:
        this.AFInAppEventParameterName.execute(new AnonymousClass3(this, r1));
        if (this.afInfoLog.isEmpty() == true) goto L26;
        this.valueOf.submit(this);
    L26:
        AFLogger.afDebugLog("QUEUE: starting task execution: ".concat(String.valueOf(r1)));     // Catch: Throwable -> L18 Throwable -> L21
        final AFc1bSDK r4 = r1.afInfoLog();     // Catch: Throwable -> L18 Throwable -> L21
        r3.cancel();     // Catch: Throwable -> L18 Throwable -> L21
        this.AFInAppEventParameterName.execute(new AnonymousClass4(this, r1, r4));     // Catch: Throwable -> L18 Throwable -> L21
        return;
    L21:
        AFLogger.afDebugLog("QUEUE: task was interrupted: ".concat(String.valueOf(r1)));
        final AFc1bSDK r5 = AFc1bSDK.AFKeystoreWrapper;
        r1.AFKeystoreWrapper = r5;
        Executor r6 = this.AFInAppEventParameterName;
        Runnable r7 = new AnonymousClass4(this, r1, r5);
    L19:
        r6.execute(r7);
        return;
    L18:
        r3.cancel();
        final AFc1bSDK r8 = AFc1bSDK.values;
        r6 = this.AFInAppEventParameterName;
        r7 = new AnonymousClass4(this, r1, r8);
    L22:
        th = move-exception;
        throw th;
    }

    final void valueOf(NavigableSet<AFd1wSDK<?>> r3) {
        AFd1wSDK<?> r4 = r3.pollFirst();
        this.AFInAppEventType.add(r4.valueOf);
        Iterator<AFd1vSDK> r0 = this.AFKeystoreWrapper.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().AFInAppEventParameterName(r4);
        goto L4
    }
}
