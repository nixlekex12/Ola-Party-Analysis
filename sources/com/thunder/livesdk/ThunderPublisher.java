package com.thunder.livesdk;

import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderPublisher {
    private ThunderDefaultCamera mDefaultCamera;
    private d mDefaultMic;

    public interface a {
        void a(byte[] r1, long r2);
    }

    public interface b {
        void pushVideoData(byte[] r1, int r2, int r3, int r4, int r5, long r6);

        void pushVideoFrame(ThunderExternalVideoFrame r1);

        void pushVideoTexture(int r1, int r2, int r3, int r4, int r5, long r6, float[] r8);
    }

    ThunderPublisher() {
        this.mDefaultMic = new d();
        this.mDefaultCamera = new ThunderDefaultCamera();
        if (ThunderEngine.IsLoadVideo() == false) goto L6;
        YMFLog.registerLogger(com.thunder.livesdk.video.e.a());
        return;
    }

    public ThunderDefaultCamera getDefaluteCamera() {
        if (ThunderEngine.IsLoadVideo() == true) goto L7;
        return null;
    L7:
        return this.mDefaultCamera;
    }

    public d getDefaluteMic() {
        return this.mDefaultMic;
    }
}
