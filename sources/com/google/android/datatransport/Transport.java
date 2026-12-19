package com.google.android.datatransport;

/* JADX INFO: loaded from: classes2.dex */
public interface Transport<T> {
    void schedule(Event<T> r1, TransportScheduleCallback r2);

    void send(Event<T> r1);
}
