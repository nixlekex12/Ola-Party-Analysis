package com.yy.webservice.webwindow.webview.webviewclient;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes10.dex */
@DontProguardClass
public class ClientParams {
    public String actId;
    public int[] filterIdList;
    public String pkgName;
    public String scheme;

    public ClientParams() {
        this.actId = "";
        this.pkgName = "";
        this.scheme = "";
        this.filterIdList = new int[0];
    }
}
