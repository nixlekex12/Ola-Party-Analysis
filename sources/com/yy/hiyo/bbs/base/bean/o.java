package com.yy.hiyo.bbs.base.bean;

import com.yy.appbase.kvo.UserInfoKS;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface o {
    @NotNull
    UserInfoKS a();

    boolean b();

    boolean c();

    @NotNull
    String getReason();

    @NotNull
    String getToken();

    long getType();
}
