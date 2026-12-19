package org.twebrtc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class MediaStream {
    public final List<AudioTrack> audioTracks;
    public long nativeStream;
    public final List<VideoTrack> preservedVideoTracks;
    public final List<VideoTrack> videoTracks;

    @CalledByNative
    public MediaStream(long r2) {
        this.audioTracks = new ArrayList();
        this.videoTracks = new ArrayList();
        this.preservedVideoTracks = new ArrayList();
        this.nativeStream = r2;
    }

    private void checkMediaStreamExists() {
        if (this.nativeStream == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("MediaStream has been disposed.");
    }

    public static native boolean nativeAddAudioTrackToNativeStream(long r0, long r2);

    public static native boolean nativeAddVideoTrackToNativeStream(long r0, long r2);

    public static native String nativeGetId(long r0);

    public static native boolean nativeRemoveAudioTrack(long r0, long r2);

    public static native boolean nativeRemoveVideoTrack(long r0, long r2);

    public static void removeMediaStreamTrack(List<? extends MediaStreamTrack> r4, long r5) {
        Iterator<? extends MediaStreamTrack> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        MediaStreamTrack r0 = r6.next();
        if (r0.getNativeMediaStreamTrack() != r5) goto L4;
        r0.dispose();
        r6.remove();
        return;
    L9:
        Logging.e("MediaStream", "Couldn't not find track");
    }

    @CalledByNative
    public void addNativeAudioTrack(long r3) {
        this.audioTracks.add(new AudioTrack(r3));
    }

    @CalledByNative
    public void addNativeVideoTrack(long r3) {
        this.videoTracks.add(new VideoTrack(r3));
    }

    public boolean addPreservedTrack(VideoTrack r5) {
        checkMediaStreamExists();
        if (nativeAddVideoTrackToNativeStream(this.nativeStream, r5.getNativeVideoTrack()) == false) goto L6;
        this.preservedVideoTracks.add(r5);
        return true;
    L6:
        return false;
    }

    public boolean addTrack(AudioTrack r5) {
        checkMediaStreamExists();
        if (nativeAddAudioTrackToNativeStream(this.nativeStream, r5.getNativeAudioTrack()) == false) goto L6;
        this.audioTracks.add(r5);
        return true;
    L6:
        return false;
    }

    public boolean addTrack(VideoTrack r5) {
        checkMediaStreamExists();
        if (nativeAddVideoTrackToNativeStream(this.nativeStream, r5.getNativeVideoTrack()) == false) goto L6;
        this.videoTracks.add(r5);
        return true;
    L6:
        return false;
    }

    @CalledByNative
    public void dispose() {
        checkMediaStreamExists();
    L4:
        if (this.audioTracks.isEmpty() == true) goto L7;
        AudioTrack r0 = this.audioTracks.get(0);
        removeTrack(r0);
        r0.dispose();
    L7:
        if (this.videoTracks.isEmpty() == true) goto L10;
        VideoTrack r1 = this.videoTracks.get(0);
        removeTrack(r1);
        r1.dispose();
    L10:
        if (this.preservedVideoTracks.isEmpty() == true) goto L12;
        removeTrack(this.preservedVideoTracks.get(0));
        goto L10
    L12:
        JniCommon.nativeReleaseRef(this.nativeStream);
        this.nativeStream = 0;
    }

    public String getId() {
        checkMediaStreamExists();
        return nativeGetId(this.nativeStream);
    }

    public long getNativeMediaStream() {
        checkMediaStreamExists();
        return this.nativeStream;
    }

    @CalledByNative
    public void removeAudioTrack(long r2) {
        removeMediaStreamTrack(this.audioTracks, r2);
    }

    public boolean removeTrack(AudioTrack r5) {
        checkMediaStreamExists();
        this.audioTracks.remove(r5);
        return nativeRemoveAudioTrack(this.nativeStream, r5.getNativeAudioTrack());
    }

    public boolean removeTrack(VideoTrack r5) {
        checkMediaStreamExists();
        this.videoTracks.remove(r5);
        this.preservedVideoTracks.remove(r5);
        return nativeRemoveVideoTrack(this.nativeStream, r5.getNativeVideoTrack());
    }

    @CalledByNative
    public void removeVideoTrack(long r2) {
        removeMediaStreamTrack(this.videoTracks, r2);
    }

    public String toString() {
        StringBuilder r0 = com.android.tools.r8.a.a("[");
        r0.append(getId());
        r0.append(":A=");
        r0.append(this.audioTracks.size());
        r0.append(":V=");
        r0.append(this.videoTracks.size());
        r0.append("]");
        return r0.toString();
    }
}
