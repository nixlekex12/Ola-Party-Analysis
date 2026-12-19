package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.EventInternal;

/* JADX INFO: loaded from: classes2.dex */
public interface TransportBackend {
    EventInternal decorate(EventInternal r1);

    BackendResponse send(BackendRequest r1);
}
