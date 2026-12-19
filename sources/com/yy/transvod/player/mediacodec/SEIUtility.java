package com.yy.transvod.player.mediacodec;

import com.yy.transvod.player.common.MixAudioExtraInfo;
import com.yy.transvod.player.common.MixVideoExtraInfo;
import com.yy.transvod.player.common.VideoExtraInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class SEIUtility {
    public SEIUtility() {
    }

    public static native int decodeDSEPayLoadV1(byte[] r0, ArrayList<MixAudioExtraInfo> r1, ArrayList<Long> r2);

    public static native int decodeSEIPayload(String r0, byte[] r1, ArrayList<VideoExtraInfo> r2, ArrayList<MixVideoExtraInfo> r3);

    public static native void nativeClassInit();
}
