package com.tradplus.ads.mgr.interstitial.views;

import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.core.track.LoadLifecycleCallback;

/* JADX INFO: loaded from: classes4.dex */
public class InterNativeInfo {
    private String a;
    private String b;
    private TPBaseAdapter c;
    private AdCache d;
    private int e;
    private LoadLifecycleCallback f;

    public InterNativeInfo() {
    }

    public AdCache getAdCache() {
        return this.d;
    }

    public String getAdSceneId() {
        return this.b;
    }

    public String getAdUnitId() {
        return this.a;
    }

    public TPBaseAdapter getAdapter() {
        return this.c;
    }

    public LoadLifecycleCallback getCallback() {
        return this.f;
    }

    public int getFullScreen() {
        return this.e;
    }

    public void setAdCache(AdCache r1) {
        this.d = r1;
    }

    public void setAdSceneId(String r1) {
        this.b = r1;
    }

    public void setAdUnitId(String r1) {
        this.a = r1;
    }

    public void setAdapter(TPBaseAdapter r1) {
        this.c = r1;
    }

    public void setCallback(LoadLifecycleCallback r1) {
        this.f = r1;
    }

    public void setFullScreen(int r1) {
        this.e = r1;
    }
}
