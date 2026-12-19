package com.yy.hiyo.main.base.startup;

import android.app.Application;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.framework.core.r;
import com.yy.hiyo.aab.IDFMService;
import com.yy.hiyo.login.base.f;
import com.yy.hiyo.main.base.b;
import com.yy.hiyo.main.base.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends b, c {
    @NotNull
    f createLoginController(@NotNull m r1);

    void fbAudieNetworkWrapperInit(@NotNull Application r1);

    void fbSdkInitialize(@NotNull Application r1);

    @NotNull
    com.yy.hiyo.gamelist.base.b getHomeMainModel();

    @NotNull
    String getPcid();

    void onAudienceInit();

    void onBeforeInitKvoModule();

    void onBeforeRegisterServices(@NotNull c0 r1);

    void onLiteAppAfterCreate(@NotNull Application r1, @NotNull com.yy.appbase.appsflyer.a r2);

    void onMainAppInitPushSdk(@NotNull Class<?> r1, boolean r2);

    void onModuleLoaderCreated(@NotNull IDFMService r1);

    void onPushAppInit(@NotNull Application r1);

    void onRegisterCoreControllers(@NotNull r r1);

    void onRequestHomepageData();
}
