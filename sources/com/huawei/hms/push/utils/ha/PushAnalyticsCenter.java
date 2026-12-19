package com.huawei.hms.push.utils.ha;

/* JADX INFO: loaded from: classes4.dex */
public class PushAnalyticsCenter {
    public PushBaseAnalytics a;

    private static class a {
        public static PushAnalyticsCenter a;

        static {
            a = new PushAnalyticsCenter();
        }

        public static /* synthetic */ PushAnalyticsCenter a() {
            return a;
        }
    }

    public PushAnalyticsCenter() {
    }

    public static PushAnalyticsCenter getInstance() {
        return a.a();
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.a;
    }

    public void register(PushBaseAnalytics r1) {
        this.a = r1;
    }
}
