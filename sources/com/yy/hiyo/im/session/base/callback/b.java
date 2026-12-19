package com.yy.hiyo.im.session.base.callback;

import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    void a(@Nullable List<UserInfoKS> r1, @Nullable List<Long> r2);

    void onError(int r1, String r2);
}
