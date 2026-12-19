package com.yy.appbase.service.callback;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface t {
    @MainThread
    void a(String r1, long r2);

    @MainThread
    void b(@NonNull List<UserInfoKS> r1);
}
