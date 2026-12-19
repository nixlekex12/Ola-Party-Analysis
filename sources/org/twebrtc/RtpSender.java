package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class RtpSender {

    @Nullable
    public MediaStreamTrack cachedTrack;

    @Nullable
    public final DtmfSender dtmfSender;
    public long nativeRtpSender;
    public boolean ownsTrack;

    @CalledByNative
    public RtpSender(long r5) {
        this.ownsTrack = true;
        this.nativeRtpSender = r5;
        this.cachedTrack = MediaStreamTrack.createMediaStreamTrack(nativeGetTrack(r5));
        DtmfSender r1 = null;
        if (nativeGetMediaType(r5).equalsIgnoreCase("audio") == false) goto L7;
        long r6 = nativeGetDtmfSender(r5);
        if (r6 == 0) goto L7;
        r1 = new DtmfSender(r6);
    L7:
        this.dtmfSender = r1;
    }

    private void checkRtpSenderExists() {
        if (this.nativeRtpSender == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("RtpSender has been disposed.");
    }

    public static native long nativeGetDtmfSender(long r0);

    public static native String nativeGetId(long r0);

    public static native String nativeGetMediaType(long r0);

    public static native RtpParameters nativeGetParameters(long r0);

    public static native List<String> nativeGetStreams(long r0);

    public static native long nativeGetTrack(long r0);

    public static native void nativeSetFrameEncryptor(long r0, long r2);

    public static native boolean nativeSetParameters(long r0, RtpParameters r2);

    public static native void nativeSetStreams(long r0, List<String> r2);

    public static native boolean nativeSetTrack(long r0, long r2);

    public void dispose() {
        checkRtpSenderExists();
        DtmfSender r0 = this.dtmfSender;
        if (r0 == null) goto L5;
        r0.dispose();
    L5:
        MediaStreamTrack r1 = this.cachedTrack;
        if (r1 != null) goto L8;
    L10:
        JniCommon.nativeReleaseRef(this.nativeRtpSender);
        this.nativeRtpSender = 0;
        return;
    L8:
        if (this.ownsTrack == false) goto L10;
        r1.dispose();
        goto L10
    }

    @Nullable
    public DtmfSender dtmf() {
        return this.dtmfSender;
    }

    public long getNativeRtpSender() {
        checkRtpSenderExists();
        return this.nativeRtpSender;
    }

    public RtpParameters getParameters() {
        checkRtpSenderExists();
        return nativeGetParameters(this.nativeRtpSender);
    }

    public List<String> getStreams() {
        checkRtpSenderExists();
        return nativeGetStreams(this.nativeRtpSender);
    }

    public String id() {
        checkRtpSenderExists();
        return nativeGetId(this.nativeRtpSender);
    }

    public void setFrameEncryptor(FrameEncryptor r5) {
        checkRtpSenderExists();
        nativeSetFrameEncryptor(this.nativeRtpSender, r5.getNativeFrameEncryptor());
    }

    public boolean setParameters(RtpParameters r3) {
        checkRtpSenderExists();
        return nativeSetParameters(this.nativeRtpSender, r3);
    }

    public void setStreams(List<String> r3) {
        checkRtpSenderExists();
        nativeSetStreams(this.nativeRtpSender, r3);
    }

    public boolean setTrack(@Nullable MediaStreamTrack r5, boolean r6) {
        checkRtpSenderExists();
        long r0 = this.nativeRtpSender;
        if (r5 != null) goto L5;
        long r2 = 0;
    L7:
        if (nativeSetTrack(r0, r2) == true) goto L10;
        return false;
    L10:
        MediaStreamTrack r1 = this.cachedTrack;
        if (r1 != null) goto L13;
    L15:
        this.cachedTrack = r5;
        this.ownsTrack = r6;
        return true;
    L13:
        if (this.ownsTrack == false) goto L15;
        r1.dispose();
        goto L15
    L5:
        r2 = r5.getNativeMediaStreamTrack();
        goto L7
    }

    @Nullable
    public MediaStreamTrack track() {
        return this.cachedTrack;
    }
}
