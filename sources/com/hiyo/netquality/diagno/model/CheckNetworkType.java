package com.hiyo.netquality.diagno.model;

/* JADX INFO: loaded from: classes2.dex */
public final enum CheckNetworkType extends Enum<CheckNetworkType> {
    private static final /* synthetic */ CheckNetworkType[] $VALUES = null;
    public static final CheckNetworkType CONNECT = null;
    public static final CheckNetworkType LOCAL_PROXY = null;
    public static final CheckNetworkType NS_LOOKUP = null;
    public static final CheckNetworkType PING = null;
    public static final CheckNetworkType TRACE_ROUTE = null;
    public static final CheckNetworkType VPN = null;
    public static final CheckNetworkType WIFI_AUTH = null;
    public static final CheckNetworkType WIFI_MOBILE_SWITCH = null;
    public String name;

    static {
        CheckNetworkType r0 = new CheckNetworkType("WIFI_MOBILE_SWITCH", 0, "wifi_mobile_switch");
        WIFI_MOBILE_SWITCH = r0;
        CheckNetworkType r1 = new CheckNetworkType("WIFI_AUTH", 1, "wifi_auth");
        WIFI_AUTH = r1;
        CheckNetworkType r3 = new CheckNetworkType("NS_LOOKUP", 2, "dns_lookup");
        NS_LOOKUP = r3;
        CheckNetworkType r5 = new CheckNetworkType("CONNECT", 3, "connect");
        CONNECT = r5;
        CheckNetworkType r7 = new CheckNetworkType("LOCAL_PROXY", 4, "local_proxy");
        LOCAL_PROXY = r7;
        CheckNetworkType r9 = new CheckNetworkType("PING", 5, "ping");
        PING = r9;
        CheckNetworkType r11 = new CheckNetworkType("TRACE_ROUTE", 6, "trace_route");
        TRACE_ROUTE = r11;
        CheckNetworkType r13 = new CheckNetworkType("VPN", 7, "VPN");
        VPN = r13;
        $VALUES = new CheckNetworkType[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    private CheckNetworkType(String r1, int r2, String r3) {
        super(r1, r2);
        this.name = r3;
    }

    public static CheckNetworkType valueOf(String r1) {
        return (CheckNetworkType) Enum.valueOf(CheckNetworkType.class, r1);
    }

    public static CheckNetworkType[] values() {
        return (CheckNetworkType[]) $VALUES.clone();
    }

    public String getName() {
        return this.name;
    }
}
