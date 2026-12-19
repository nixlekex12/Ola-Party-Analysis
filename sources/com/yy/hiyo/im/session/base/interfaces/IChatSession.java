package com.yy.hiyo.im.session.base.interfaces;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface IChatSession {

    public @interface PresentWeight {
    }

    UserInfoKS c();

    String d();

    List<String> e();

    int f();

    int g();

    String getSessionId();

    String getTitle();

    long getUid();
}
