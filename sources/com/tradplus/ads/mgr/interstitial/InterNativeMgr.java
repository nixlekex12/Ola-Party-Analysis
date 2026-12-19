package com.tradplus.ads.mgr.interstitial;

import com.tradplus.ads.mgr.interstitial.views.InterNativeInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InterNativeMgr {
    private Map<String, InterNativeInfo> a;

    static /* synthetic */ class a {
    }

    private static class b {
        private static final InterNativeMgr a = null;

        static {
            a = new InterNativeMgr(null);
        }

        static /* synthetic */ InterNativeMgr a() {
            return a;
        }
    }

    static {
    }

    private InterNativeMgr() {
        this.a = new HashMap(2);
    }

    /* synthetic */ InterNativeMgr(a r1) {
        this();
    }

    public static InterNativeMgr getInstance() {
        return b.a();
    }

    public InterNativeInfo getAdUnitId(String r2) {
        return this.a.get(r2);
    }

    public void setAdUnitId(String r2, InterNativeInfo r3) {
        this.a.put(r2, r3);
    }

    public void unRegister(String r2) {
        this.a.remove(r2);
    }
}
