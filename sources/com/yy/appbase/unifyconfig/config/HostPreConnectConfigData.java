package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class HostPreConnectConfigData {

    @SerializedName("channel")
    a channelHostPreConnectConfig;

    @SerializedName("login")
    a loginHostPreConnectConfig;

    @SerializedName("recharge")
    a rechargeHostPreConnectConfig;

    public static class a {

        @SerializedName("hosts")
        public ArrayList<b> a;
    }

    public static class b {

        @SerializedName("host")
        public String a;

        @SerializedName("group")
        public String b;

        @SerializedName("network")
        public String c;

        public b() {
        }
    }

    public HostPreConnectConfigData() {
    }
}
