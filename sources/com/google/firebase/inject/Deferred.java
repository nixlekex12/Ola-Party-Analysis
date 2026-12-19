package com.google.firebase.inject;

import androidx.annotation.NonNull;
import com.google.firebase.annotations.DeferredApi;

/* JADX INFO: loaded from: classes2.dex */
public interface Deferred<T> {

    public interface DeferredHandler<T> {
        @DeferredApi
        void handle(Provider<T> r1);
    }

    void whenAvailable(@NonNull DeferredHandler<T> r1);
}
