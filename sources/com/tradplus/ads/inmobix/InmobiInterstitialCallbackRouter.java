package com.tradplus.ads.inmobix;

import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InmobiInterstitialCallbackRouter {
    private static InmobiInterstitialCallbackRouter instance;
    private final Map<String, TPLoadAdapterListener> listeners;
    private final Map<String, TPShowAdapterListener> showlisteners;

    public InmobiInterstitialCallbackRouter() {
        this.listeners = new HashMap();
        this.showlisteners = new HashMap();
    }

    public static InmobiInterstitialCallbackRouter getInstance() {
        if (instance != null) goto L6;
        instance = new InmobiInterstitialCallbackRouter();
    L6:
        return instance;
    }

    public void addListener(String r2, TPLoadAdapterListener r3) {
        getListeners().put(r2, r3);
    }

    public void addShowListener(String r2, TPShowAdapterListener r3) {
        getShowListeners().put(r2, r3);
    }

    public TPLoadAdapterListener getListener(String r2) {
        return getListeners().get(r2);
    }

    public Map<String, TPLoadAdapterListener> getListeners() {
        return this.listeners;
    }

    public TPShowAdapterListener getShowListener(String r2) {
        return getShowListeners().get(r2);
    }

    public Map<String, TPShowAdapterListener> getShowListeners() {
        return this.showlisteners;
    }

    public void removeListeners(String r2) {
        this.listeners.remove(r2);
        this.showlisteners.remove(r2);
    }
}
