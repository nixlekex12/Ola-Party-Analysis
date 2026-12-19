package com.yy.hiyo.channel.follow;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface a<T> {
    void onFail(int r1, String r2);

    void onSuccess(@NonNull T r1);
}
