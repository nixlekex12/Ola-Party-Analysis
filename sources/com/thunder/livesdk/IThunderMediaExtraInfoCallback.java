package com.thunder.livesdk;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public interface IThunderMediaExtraInfoCallback {
    void onRecvMediaExtraInfo(String r1, ByteBuffer r2, int r3);

    void onRecvMixAudioInfo(String r1, ArrayList<ThunderEventHandler.MixAudioInfo> r2);

    void onRecvMixVideoInfo(String r1, ArrayList<ThunderEventHandler.MixVideoInfo> r2);

    void onSendMediaExtraInfoFailedStatus(int r1);
}
