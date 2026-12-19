package com.yy.webservice.event;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;

/* JADX INFO: loaded from: classes10.dex */
public interface JsEvent {
    @MainThread
    void jsCall(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3);

    @NonNull
    JsMethod method();
}
