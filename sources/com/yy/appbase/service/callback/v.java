package com.yy.appbase.service.callback;

import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.yy.appbase.kvo.UserInfoKS;

/* JADX INFO: loaded from: classes5.dex */
public interface v {
    @UiThread
    void a(String r1, long r2);

    @UiThread
    void b(@NonNull UserInfoKS r1);
}
