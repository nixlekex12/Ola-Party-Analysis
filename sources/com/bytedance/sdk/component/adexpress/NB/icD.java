package com.bytedance.sdk.component.adexpress.NB;

/* JADX INFO: loaded from: classes.dex */
public interface icD {
    String adInfo();

    String appInfo();

    void changeVideoState(String r1);

    void chooseAdResult(String r1);

    void clickEvent(String r1);

    void dynamicTrack(String r1);

    String getCurrentVideoState();

    String getTemplateInfo();

    void initRenderFinish();

    void muteVideo(String r1);

    void pvs(String r1);

    void renderDidFinish(String r1);

    void skipVideo();
}
