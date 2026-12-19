package com.thunder.livesdk.audio;

import com.thunder.livesdk.ExternalAudioSource;
import com.thunder.livesdk.ThunderAudioCapture;
import com.thunder.livesdk.ThunderPublisher;
import com.thunder.livesdk.d;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderAudioCaptureProxyImp {

    static class a implements ThunderPublisher.a {
        final /* synthetic */ long a;
        final /* synthetic */ long b;

        a(long r1, long r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.thunder.livesdk.ThunderPublisher.a
        public void a(byte[] r8, long r9) {
            ThunderAudioCaptureProxyImp.access$000(this.a, this.b, r8, r9);
        }
    }

    public ThunderAudioCaptureProxyImp() {
    }

    static /* synthetic */ void access$000(long r0, long r2, byte[] r4, long r5) {
        pushCaptureData(r0, r2, r4, r5);
    }

    static int getBitDepth(Object r0) {
        return ((ThunderAudioCapture) r0).getBitDepth();
    }

    static int getChannels(Object r0) {
        return ((ThunderAudioCapture) r0).getChannels();
    }

    static int getSampleRate(Object r0) {
        return ((ThunderAudioCapture) r0).getSampleRate();
    }

    static boolean isDefaultMic(Object r0) {
        return r0 instanceof d;
    }

    static boolean isExternalSource(Object r0) {
        return r0 instanceof ExternalAudioSource;
    }

    static boolean isNeedMicData(Object r1) {
        if (isDefaultMic(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (((d) r1).a() == null) goto L7;
        return true;
    }

    static void onCaptureData(Object r0, byte[] r1, int r2, boolean r3) {
        if (isDefaultMic(r0) == true) goto L5;
        return;
    L5:
        d.a r4 = ((d) r0).a();
        if (r4 == null) goto L9;
        r4.a(r1, r3);
        return;
    }

    private static native void pushCaptureData(long r0, long r2, byte[] r4, long r5);

    static void startCapture(long r1, long r3, Object r5) {
        ((ThunderAudioCapture) r5).startCapture(new a(r1, r3));
    }

    static void stopCapture(Object r0) {
        ((ThunderAudioCapture) r0).stopCapture();
    }
}
