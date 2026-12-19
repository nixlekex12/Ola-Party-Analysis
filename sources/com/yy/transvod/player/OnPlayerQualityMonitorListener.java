package com.yy.transvod.player;

/* JADX INFO: loaded from: classes10.dex */
public interface OnPlayerQualityMonitorListener {
    void onPlayerAudioStalls(VodPlayer r1, boolean r2, int r3);

    void onPlayerDecodeBitrate(VodPlayer r1, int r2, int r3);

    void onPlayerDecodeFps(VodPlayer r1, float r2);

    void onPlayerDecodeOuputSize(VodPlayer r1, int r2, int r3);

    void onPlayerDecodeType(VodPlayer r1, int r2);

    void onPlayerReceiveToRenderDelay(VodPlayer r1, int r2);

    void onPlayerRenderFramerate(VodPlayer r1, int r2);

    void onPlayerVideoStalls(VodPlayer r1, boolean r2, int r3);
}
