package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class IceCandidate {
    public final PeerConnection.AdapterType adapterType;
    public final String sdp;
    public final int sdpMLineIndex;
    public final String sdpMid;
    public final String serverUrl;

    public IceCandidate(String r1, int r2, String r3) {
        this.sdpMid = r1;
        this.sdpMLineIndex = r2;
        this.sdp = r3;
        this.serverUrl = "";
        this.adapterType = PeerConnection.AdapterType.UNKNOWN;
    }

    @CalledByNative
    public IceCandidate(String r1, int r2, String r3, String r4, PeerConnection.AdapterType r5) {
        this.sdpMid = r1;
        this.sdpMLineIndex = r2;
        this.sdp = r3;
        this.serverUrl = r4;
        this.adapterType = r5;
    }

    public static boolean objectEquals(Object r0, Object r1) {
        if (r0 != null) goto L8;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L8:
        return r0.equals(r1);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof IceCandidate) == true) goto L5;
        return false;
    L5:
        IceCandidate r5 = (IceCandidate) r4;
        if (objectEquals(this.sdpMid, r5.sdpMid) == true) goto L8;
        return false;
    L8:
        if (this.sdpMLineIndex == r5.sdpMLineIndex) goto L10;
        return false;
    L10:
        if (objectEquals(this.sdp, r5.sdp) == false) goto L15;
        return true;
    L15:
        return false;
    }

    @CalledByNative
    public String getSdp() {
        return this.sdp;
    }

    @CalledByNative
    public String getSdpMid() {
        return this.sdpMid;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sdpMid, Integer.valueOf(this.sdpMLineIndex), this.sdp});
    }

    public String toString() {
        return this.sdpMid + ":" + this.sdpMLineIndex + ":" + this.sdp + ":" + this.serverUrl + ":" + this.adapterType.toString();
    }
}
