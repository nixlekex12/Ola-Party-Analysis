package com.yy.hiyo.app.web;

import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.preload.ILoadInterceptorCallBack;

/* JADX INFO: loaded from: classes5.dex */
public interface b extends IWebBusinessCallBack {
    boolean onLoadInterceptor(String r1, WebEnvSettings r2, ILoadInterceptorCallBack r3);

    void rx(String r1, WebEnvSettings r2);
}
