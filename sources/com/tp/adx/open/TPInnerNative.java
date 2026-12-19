package com.tp.adx.open;

import android.view.View;
import android.view.ViewGroup;
import com.google.gson.e;
import com.tp.adx.sdk.InnerNativeMgr;
import com.tp.adx.sdk.common.InnerTaskManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TPInnerNative {
    private InnerNativeMgr innerNativeMgr;

    public TPInnerNative(String r2, String r3) {
        this.innerNativeMgr = new InnerNativeMgr(r2, r3);
    }

    public static /* synthetic */ InnerNativeMgr access$000(TPInnerNative r0) {
        return r0.innerNativeMgr;
    }

    public String getBidCn() {
        Object r0 = this.innerNativeMgr.getBidCn();
        if (r0 != null) goto L7;
        return null;
    L7:
        return new e().u(r0);
    }

    public TPInnerNativeAd getInnerNativeAd() {
        return this.innerNativeMgr.getNativeAd();
    }

    public void loadAd() {
        InnerTaskManager.getInstance().runNormalTask(new AnonymousClass1(this));
    }

    public void onDestroy() {
        this.innerNativeMgr.onDestroy();
    }

    public void onPause() {
        this.innerNativeMgr.onPause();
    }

    public void onResume() {
        this.innerNativeMgr.onResume();
    }

    public void registerView(ViewGroup r3, TPInnerNativeAd r4) {
        registerView(r3, null, r4, true);
    }

    public void registerView(ViewGroup r2, List<View> r3, TPInnerNativeAd r4, boolean r5) {
        this.innerNativeMgr.registerView(r2, r3, r4, r5);
    }

    public void setAdListener(TPInnerAdListener r2) {
        this.innerNativeMgr.setAdListener(r2);
    }

    public void setAdOptions(TPAdOptions r2) {
        this.innerNativeMgr.setAdOption(r2);
    }
}
