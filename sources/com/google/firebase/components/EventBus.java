package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class EventBus implements Subscriber, Publisher {
    private final Executor defaultExecutor;

    @GuardedBy
    private final Map<Class<?>, ConcurrentHashMap<EventHandler<Object>, Executor>> handlerMap;

    @GuardedBy
    private Queue<Event<?>> pendingEvents;

    EventBus(Executor r2) {
        this.handlerMap = new HashMap();
        this.pendingEvents = new ArrayDeque();
        this.defaultExecutor = r2;
    }

    public static /* synthetic */ void a(Map.Entry r0, Event r1) {
        lambda$publish$0(r0, r1);
    }

    private synchronized Set<Map.Entry<EventHandler<Object>, Executor>> getHandlers(Event<?> r2) {
        monitor-enter(this);
        ConcurrentHashMap<EventHandler<Object>, Executor> r3 = this.handlerMap.get(r2.getType());     // Catch: Throwable -> L9
        if (r3 != null) goto L6;
        Set<Map.Entry<EventHandler<Object>, Executor>> r4 = Collections.emptySet();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r4;
    L6:
        r4 = r3.entrySet();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ void lambda$publish$0(Map.Entry r0, Event r1) {
        ((EventHandler) r0.getKey()).handle(r1);
    }

    void enablePublishingAndFlushPending() {
        monitor-enter(this);
        Queue<Event<?>> r0 = this.pendingEvents;     // Catch: Throwable -> L14
        if (r0 == null) goto L6;
        this.pendingEvents = null;     // Catch: Throwable -> L14
    L7:
        monitor-exit(this);     // Catch: Throwable -> L14
        if (r0 == null) goto L13;
        Iterator<Event<?>> r1 = r0.iterator();
    L11:
        if (r1.hasNext() == false) goto L20;
        publish(r1.next());
        goto L11
    L20:
        return;
    L13:
        return;
    L6:
        r0 = null;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.events.Publisher
    public void publish(final Event<?> r5) {
        Preconditions.checkNotNull(r5);
        monitor-enter(this);
        Queue<Event<?>> r0 = this.pendingEvents;     // Catch: Throwable -> L15
        if (r0 == null) goto L9;
        r0.add(r5);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L15
        Iterator<Map.Entry<EventHandler<Object>, Executor>> r1 = getHandlers(r5).iterator();
    L12:
        if (r1.hasNext() == false) goto L14;
        final Map.Entry<EventHandler<Object>, Executor> r2 = r1.next();
        r2.getValue().execute(new o(r2, r5));
        goto L12
    L14:
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.events.Subscriber
    public <T> void subscribe(Class<T> r2, EventHandler<? super T> r3) {
        subscribe(r2, this.defaultExecutor, r3);
    }

    @Override // com.google.firebase.events.Subscriber
    public synchronized <T> void subscribe(Class<T> r3, Executor r4, EventHandler<? super T> r5) {
        monitor-enter(this);
        Preconditions.checkNotNull(r3);     // Catch: Throwable -> L9
        Preconditions.checkNotNull(r5);     // Catch: Throwable -> L9
        Preconditions.checkNotNull(r4);     // Catch: Throwable -> L9
        if (this.handlerMap.containsKey(r3) == true) goto L6;
        this.handlerMap.put(r3, new ConcurrentHashMap());     // Catch: Throwable -> L9
    L6:
        this.handlerMap.get(r3).put(r5, r4);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.events.Subscriber
    public synchronized <T> void unsubscribe(Class<T> r2, EventHandler<? super T> r3) {
        monitor-enter(this);
        Preconditions.checkNotNull(r2);     // Catch: Throwable -> L12
        Preconditions.checkNotNull(r3);     // Catch: Throwable -> L12
        if (this.handlerMap.containsKey(r2) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        ConcurrentHashMap<EventHandler<Object>, Executor> r0 = this.handlerMap.get(r2);     // Catch: Throwable -> L12
        r0.remove(r3);     // Catch: Throwable -> L12
        if (r0.isEmpty() == false) goto L10;
        this.handlerMap.remove(r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
