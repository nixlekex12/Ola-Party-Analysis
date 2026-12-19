package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class SystemManager {
    public static SystemManager a;
    public static final Object b = null;
    public static SystemNotifier c;

    public static class a implements SystemNotifier {
        public final List<SystemObserver> a;

        public a() {
            this.a = new ArrayList();
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyNoticeObservers(int r4) {
            Object r0 = SystemManager.a();
            monitor-enter(r0);
            Iterator<SystemObserver> r1 = this.a.iterator();     // Catch: Throwable -> L12
        L6:
            if (r1.hasNext() == false) goto L10;
            if (r1.next().onNoticeResult(r4) == false) goto L6;
            r1.remove();     // Catch: Throwable -> L12
            goto L6
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L12
            return;
        L12:
            th = move-exception;
            throw th;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(int r4) {
            Object r0 = SystemManager.a();
            monitor-enter(r0);
            Iterator<SystemObserver> r1 = this.a.iterator();     // Catch: Throwable -> L12
        L6:
            if (r1.hasNext() == false) goto L10;
            if (r1.next().onUpdateResult(r4) == false) goto L6;
            r1.remove();     // Catch: Throwable -> L12
            goto L6
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L12
            return;
        L12:
            th = move-exception;
            throw th;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(Intent r4, String r5) {
            Object r0 = SystemManager.a();
            monitor-enter(r0);
            Iterator<SystemObserver> r1 = this.a.iterator();     // Catch: Throwable -> L12
        L6:
            if (r1.hasNext() == false) goto L10;
            if (r1.next().onSolutionResult(r4, r5) == false) goto L6;
            r1.remove();     // Catch: Throwable -> L12
            goto L6
        L10:
            monitor-exit(r0);     // Catch: Throwable -> L12
            return;
        L12:
            th = move-exception;
            throw th;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void registerObserver(SystemObserver r3) {
            if (r3 != null) goto L5;
            return;
        L5:
            if (this.a.contains(r3) == true) goto L14;
            Object r0 = SystemManager.a();
            monitor-enter(r0);
            this.a.add(r3);     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void unRegisterObserver(SystemObserver r3) {
            Object r0 = SystemManager.a();
            monitor-enter(r0);
            this.a.remove(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static {
        a = new SystemManager();
        b = new Object();
        c = new a();
    }

    public SystemManager() {
    }

    public static /* synthetic */ Object a() {
        return b;
    }

    public static SystemManager getInstance() {
        return a;
    }

    public static SystemNotifier getSystemNotifier() {
        return c;
    }

    public void notifyNoticeResult(int r2) {
        c.notifyNoticeObservers(r2);
    }

    public void notifyResolutionResult(Intent r2, String r3) {
        c.notifyObservers(r2, r3);
    }

    public void notifyUpdateResult(int r2) {
        c.notifyObservers(r2);
    }
}
