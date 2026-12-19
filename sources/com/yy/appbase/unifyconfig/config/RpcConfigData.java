package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class RpcConfigData {

    @SerializedName("rpc_callback_timeout")
    public long callbackTimeout;

    @SerializedName("http")
    public List<String> http;

    @SerializedName("use_old_online")
    public boolean useOldOnline;

    @SerializedName("ws")
    public List<String> ws;

    @SerializedName("ws_to_http_ratio")
    public float ws2HttpRatio;

    @SerializedName("ws_threshold")
    public int wsThreshold;

    public RpcConfigData() {
        this.callbackTimeout = 10000;
        this.ws = new ArrayList(0);
        this.http = new ArrayList(0);
        this.wsThreshold = 5;
        this.ws2HttpRatio = 1.5f;
    }
}
