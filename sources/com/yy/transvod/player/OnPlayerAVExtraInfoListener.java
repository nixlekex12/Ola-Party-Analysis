package com.yy.transvod.player;

import com.yy.transvod.player.common.MixAudioExtraInfo;
import com.yy.transvod.player.common.MixVideoExtraInfo;
import com.yy.transvod.player.common.VideoExtraInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public interface OnPlayerAVExtraInfoListener {
    void onDSEMixAudioExtraInfoV1(VodPlayer r1, int r2, ArrayList<MixAudioExtraInfo> r3);

    void onSEIAudioOriginalData(VodPlayer r1, byte[] r2, int r3);

    void onSEIMixVideoExtraInfoV1(VodPlayer r1, ArrayList<MixVideoExtraInfo> r2);

    void onSEIVideoExtraInfoV1(VodPlayer r1, ArrayList<VideoExtraInfo> r2);

    void onSEIVideoOriginalData(VodPlayer r1, byte[] r2, int r3);
}
