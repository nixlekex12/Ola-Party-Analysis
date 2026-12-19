package com.thunder.livesdk;

import com.thunder.livesdk.log.ThunderLog;

/* JADX INFO: loaded from: classes4.dex */
public class a extends ThunderVideoCapture {
    ThunderCustomVideoSource a;
    ThunderPublisher.b b;
    private int c;

    /* JADX INFO: renamed from: com.thunder.livesdk.a$a, reason: collision with other inner class name */
    class C0629a implements ThunderVideoFrameConsumer {
        final /* synthetic */ a a;

        C0629a(a r1) {
            this.a = r1;
        }

        @Override // com.thunder.livesdk.ThunderVideoFrameConsumer
        public void consumeByteArrayFrame(byte[] r11, int r12, int r13, int r14, int r15, long r16) {
            ThunderPublisher.b r2 = this.a.b;
            if (r2 == null) goto L6;
            r2.pushVideoData(r11, r12, r13, r14, r15, r16);
            return;
        }

        @Override // com.thunder.livesdk.ThunderVideoFrameConsumer
        public void consumeTextureFrame(int r12, int r13, int r14, int r15, int r16, long r17, float[] r19) {
            ThunderPublisher.b r2 = this.a.b;
            if (r2 == null) goto L6;
            r2.pushVideoTexture(r12, r13, r14, r15, r16, r17, r19);
            return;
        }

        @Override // com.thunder.livesdk.ThunderVideoFrameConsumer
        public void consumeVideoFrame(ThunderExternalVideoFrame r2) {
            ThunderPublisher.b r0 = this.a.b;
            if (r0 == null) goto L6;
            r0.pushVideoFrame(r2);
            return;
        }
    }

    public a(ThunderCustomVideoSource r2) {
        this.c = 1;
        this.a = r2;
    }

    public int a() {
        return this.c;
    }

    public void b(int r1) {
        this.c = r1;
    }

    @Override // com.thunder.livesdk.ThunderVideoCapture
    public ThunderVideoCaptureConfig getCaptureConfig() {
        return null;
    }

    @Override // com.thunder.livesdk.ThunderVideoCapture
    public void startCapture(ThunderPublisher.b r2) {
        this.b = r2;
        ThunderCustomVideoSource r3 = this.a;
        if (r3 == null) goto L6;
        r3.onInitialize(new C0629a(this));
        this.a.onStart();
        return;
    L6:
        if (ThunderLog.isInfoValid() == false) goto L10;
        ThunderLog.info("yrtc", "warning,  need set videoSource...");
        return;
    }

    @Override // com.thunder.livesdk.ThunderVideoCapture
    public void stopCapture() {
        ThunderCustomVideoSource r0 = this.a;
        if (r0 == null) goto L6;
        r0.onStop();
        this.a.onDispose();
        return;
    L6:
        if (ThunderLog.isInfoValid() == false) goto L10;
        ThunderLog.info("yrtc", "warning,  need set videoSource...");
        return;
    }
}
