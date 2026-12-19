package com.huawei.hms.common.internal;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public class BindResolveClients {
    private static final Object LOCK_INST = null;
    private ArrayList<ResolveClientBean> mClientList;

    /* JADX INFO: renamed from: com.huawei.hms.common.internal.BindResolveClients$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class SingletonManager {
        private static final BindResolveClients INSTANCE = null;

        static {
            INSTANCE = new BindResolveClients(null);
        }

        private SingletonManager() {
        }

        static /* synthetic */ BindResolveClients access$100() {
            return INSTANCE;
        }
    }

    static {
        LOCK_INST = new Object();
    }

    private BindResolveClients() {
        this.mClientList = new ArrayList();
    }

    /* synthetic */ BindResolveClients(AnonymousClass1 r1) {
        this();
    }

    public static BindResolveClients getInstance() {
        return SingletonManager.access$100();
    }

    public boolean isClientRegistered(ResolveClientBean r3) {
        Object r0 = LOCK_INST;
        monitor-enter(r0);
        boolean r4 = this.mClientList.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void notifyClientReconnect() {
        Object r0 = LOCK_INST;
        monitor-enter(r0);
        ListIterator<ResolveClientBean> r1 = this.mClientList.listIterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().clientReconnect();     // Catch: Throwable -> L11
        goto L6
    L8:
        this.mClientList.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void register(ResolveClientBean r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Object r0 = LOCK_INST;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.mClientList.contains(r3) == true) goto L9;
        this.mClientList.add(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public void unRegister(ResolveClientBean r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Object r0 = LOCK_INST;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.mClientList.contains(r4) == false) goto L14;
        ListIterator<ResolveClientBean> r1 = this.mClientList.listIterator();     // Catch: Throwable -> L16
    L10:
        if (r1.hasNext() == false) goto L14;
        if (r4.equals(r1.next()) == false) goto L10;
        r1.remove();     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    public void unRegisterAll() {
        Object r0 = LOCK_INST;
        monitor-enter(r0);
        this.mClientList.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
