package com.huawei.hms.aaid.plugin;

/* JADX INFO: loaded from: classes4.dex */
public class ProxyCenter {
    public PushProxy proxy;

    private static class a {
        public static ProxyCenter a;

        static {
            a = new ProxyCenter();
        }

        public static /* synthetic */ ProxyCenter a() {
            return a;
        }
    }

    public ProxyCenter() {
    }

    public static ProxyCenter getInstance() {
        return a.a();
    }

    public static PushProxy getProxy() {
        return getInstance().proxy;
    }

    public static void register(PushProxy r1) {
        getInstance().proxy = r1;
    }
}
