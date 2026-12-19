package com.yy.appbase.http.wrap;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface RequestCallback<RES> {
    void onFail(@NotNull HttpResultFail<RES> r1);

    void onSuccess(@NotNull HttpResultSuccess<RES> r1);
}
