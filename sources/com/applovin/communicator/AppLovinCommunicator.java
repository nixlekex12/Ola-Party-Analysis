package com.applovin.communicator;

import android.content.Context;
import com.applovin.impl.communicator.MessagingServiceImpl;
import com.applovin.impl.il;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AppLovinCommunicator {
    private static AppLovinCommunicator e;
    private static final Object f = null;
    private k a;
    private t b;
    private final il c;
    private final MessagingServiceImpl d;

    static {
        f = new Object();
    }

    public AppLovinCommunicator() {
        this.c = new il();
        this.d = new MessagingServiceImpl();
    }

    private void a(String r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (t.a() == false) goto L9;
        this.b.a("AppLovinCommunicator", r3);
        return;
    }

    public static AppLovinCommunicator getInstance(Context r1) {
        Object r2 = f;
        monitor-enter(r2);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (e != null) goto L7;
        e = new AppLovinCommunicator();     // Catch: Throwable -> L10
    L7:
        monitor-exit(r2);     // Catch: Throwable -> L10
        return e;
    }

    public void a(k r3) {
        this.a = r3;
        this.b = r3.L();
        a("Attached SDK instance: " + r3 + "...");
    }

    public AppLovinCommunicatorMessagingService getMessagingService() {
        return this.d;
    }

    public boolean hasSubscriber(String r2) {
        return this.c.a(r2);
    }

    public boolean respondsToTopic(String r2) {
        return this.a.o().a(r2);
    }

    public void subscribe(AppLovinCommunicatorSubscriber r1, String r2) {
        subscribe(r1, Collections.singletonList(r2));
    }

    public void subscribe(AppLovinCommunicatorSubscriber r4, List<String> r5) {
        Iterator<String> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        String r0 = r6.next();
        if (this.c.a(r4, r0) == true) goto L4;
        a("Unable to subscribe " + r4 + " to topic: " + r0);
        goto L4
    }

    public String toString() {
        return "AppLovinCommunicator{sdk=" + this.a + '}';
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber r1, String r2) {
        unsubscribe(r1, Collections.singletonList(r2));
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber r4, List<String> r5) {
        Iterator<String> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        String r0 = r6.next();
        a("Unsubscribing " + r4 + " from topic: " + r0);
        this.c.b(r4, r0);
        goto L4
    }
}
