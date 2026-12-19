package com.bytedance.sdk.component.adexpress.NB;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private WeakReference<icD> pvs;

    public vG(icD r2) {
        this.pvs = new WeakReference(r2);
    }

    @JavascriptInterface
    public void adAnalysisData(String r1) {
        WeakReference<icD> r2 = this.pvs;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.get() == null) goto L9;
        this.pvs.get();
        return;
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.get() != null) goto L7;
        return "";
    L7:
        return this.pvs.get().adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.get() != null) goto L7;
        return "";
    L7:
        return this.pvs.get().appInfo();
    }

    @JavascriptInterface
    public void changeVideoState(String r2) {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().changeVideoState(r2);
        return;
    }

    @JavascriptInterface
    public void chooseAdResult(String r2) {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().chooseAdResult(r2);
        return;
    }

    @JavascriptInterface
    public void clickEvent(String r2) {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().clickEvent(r2);
        return;
    }

    @JavascriptInterface
    public void dynamicTrack(String r2) {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().dynamicTrack(r2);
        return;
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.get() != null) goto L7;
        return "";
    L7:
        return this.pvs.get().getCurrentVideoState();
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.get() != null) goto L7;
        return "";
    L7:
        return this.pvs.get().getTemplateInfo();
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().initRenderFinish();
        return;
    }

    @JavascriptInterface
    public void muteVideo(String r2) {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().muteVideo(r2);
        return;
    }

    public void pvs(icD r2) {
        this.pvs = new WeakReference(r2);
    }

    @JavascriptInterface
    public void renderDidFinish(String r2) {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().renderDidFinish(r2);
        return;
    }

    @JavascriptInterface
    public void requestPauseVideo(String r2) {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().pvs(r2);
        return;
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<icD> r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.pvs.get().skipVideo();
        return;
    }
}
