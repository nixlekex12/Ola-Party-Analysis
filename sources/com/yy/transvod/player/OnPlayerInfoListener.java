package com.yy.transvod.player;

/* JADX INFO: loaded from: classes10.dex */
public interface OnPlayerInfoListener {
    void onPlayerInfo(VodPlayer r1, int r2, long r3);

    void onPlayerVideoQualityChange(String r1);

    void onPlayerVideoSizeUpdate(VodPlayer r1, int r2, int r3);
}
