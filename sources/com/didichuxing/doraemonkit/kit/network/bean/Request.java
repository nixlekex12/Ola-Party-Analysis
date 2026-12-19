package com.didichuxing.doraemonkit.kit.network.bean;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class Request implements Serializable {
    public String encode;
    public String headers;
    public String method;
    public String postData;
    public String url;

    public Request() {
    }

    public boolean filter(String r1) {
        return false;
    }

    public String toString() {
        return "";
    }
}
