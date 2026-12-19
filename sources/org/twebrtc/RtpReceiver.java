package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class RtpReceiver {

    @Nullable
    public MediaStreamTrack cachedTrack;
    public long nativeObserver;
    public long nativeRtpReceiver;

    public interface Observer {
        @CalledByNative("Observer")
        void onFirstPacketReceived(MediaStreamTrack.MediaType r1);
    }

    @CalledByNative
    public RtpReceiver(long r1) {
        this.nativeRtpReceiver = r1;
        this.cachedTrack = MediaStreamTrack.createMediaStreamTrack(nativeGetTrack(r1));
    }

    private void checkRtpReceiverExists() {
        if (this.nativeRtpReceiver == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("RtpReceiver has been disposed.");
    }

    public static native String nativeGetId(long r0);

    public static native RtpParameters nativeGetParameters(long r0);

    public static native long nativeGetTrack(long r0);

    public static native void nativeSetFrameDecryptor(long r0, long r2);

    public static native long nativeSetObserver(long r0, Observer r2);

    public static native void nativeUnsetObserver(long r0, long r2);

    public void SetObserver(Observer r6) {
        checkRtpReceiverExists();
        long r0 = this.nativeObserver;
        if (r0 == 0) goto L5;
        nativeUnsetObserver(this.nativeRtpReceiver, r0);
    L5:
        this.nativeObserver = nativeSetObserver(this.nativeRtpReceiver, r6);
    }

    @CalledByNative
    public void dispose() {
        checkRtpReceiverExists();
        this.cachedTrack.dispose();
        long r0 = this.nativeObserver;
        if (r0 == 0) goto L5;
        nativeUnsetObserver(this.nativeRtpReceiver, r0);
        this.nativeObserver = 0;
    L5:
        JniCommon.nativeReleaseRef(this.nativeRtpReceiver);
        this.nativeRtpReceiver = 0;
    }

    public long getNativeRtpReceiver() {
        checkRtpReceiverExists();
        return this.nativeRtpReceiver;
    }

    public RtpParameters getParameters() {
        checkRtpReceiverExists();
        return nativeGetParameters(this.nativeRtpReceiver);
    }

    public String id() {
        checkRtpReceiverExists();
        return nativeGetId(this.nativeRtpReceiver);
    }

    public void setFrameDecryptor(FrameDecryptor r5) {
        checkRtpReceiverExists();
        nativeSetFrameDecryptor(this.nativeRtpReceiver, r5.getNativeFrameDecryptor());
    }

    @Nullable
    public MediaStreamTrack track() {
        return this.cachedTrack;
    }
}
