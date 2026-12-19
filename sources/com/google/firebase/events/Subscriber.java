package com.google.firebase.events;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public interface Subscriber {
    <T> void subscribe(Class<T> r1, EventHandler<? super T> r2);

    <T> void subscribe(Class<T> r1, Executor r2, EventHandler<? super T> r3);

    <T> void unsubscribe(Class<T> r1, EventHandler<? super T> r2);
}
