package com.huawei.agconnect.core.service.auth;

import com.huawei.hmf.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public interface AuthProvider {
    void addTokenListener(OnTokenListener r1);

    Task<Token> getTokens();

    Task<Token> getTokens(boolean r1);

    String getUid();

    void removeTokenListener(OnTokenListener r1);
}
