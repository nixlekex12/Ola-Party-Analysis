package com.applovin.impl.communicator;

import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorMessagingService;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.yy.base.taskexecutor.hook.c;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class MessagingServiceImpl implements AppLovinCommunicatorMessagingService {
    private ScheduledThreadPoolExecutor a;
    private final Object b;

    public MessagingServiceImpl() {
        this.b = new Object();
    }

    private static /* synthetic */ Thread a(Runnable r4) {
        f r0 = new f(r4, "AppLovinSdk:communicator", "\u200bcom.applovin.impl.communicator.MessagingServiceImpl", "com.applovin.impl.communicator.MessagingServiceImpl#a");
        r0.setPriority(1);
        r0.setDaemon(true);
        return r0;
    }

    private ScheduledThreadPoolExecutor a() {
        Object r0 = this.b;
        monitor-enter(r0);
        ScheduledThreadPoolExecutor r1 = this.a;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L8:
        c r2 = new c(1, new a(), "\u200bcom.applovin.impl.communicator.MessagingServiceImpl", "com.applovin.impl.communicator.MessagingServiceImpl#a");     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ void a(AppLovinCommunicatorMessage r1) {
        AppLovinBroadcastManager.sendBroadcastSync(r1, null);
    }

    public static /* synthetic */ void b(AppLovinCommunicatorMessage r0) {
        a(r0);
    }

    public static /* synthetic */ Thread c(Runnable r0) {
        return a(r0);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorMessagingService
    public void publish(final AppLovinCommunicatorMessage r3) {
        ScheduledThreadPoolExecutor r0 = a();
        this.a = r0;
        r0.execute(new b(r3));
    }

    public String toString() {
        return "MessagingServiceImpl{}";
    }
}
