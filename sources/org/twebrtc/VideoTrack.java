package org.twebrtc;

import java.util.IdentityHashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class VideoTrack extends MediaStreamTrack {
    public final IdentityHashMap<VideoSink, Long> sinks;

    public VideoTrack(long r1) {
        super(r1);
        this.sinks = new IdentityHashMap();
    }

    public static native void nativeAddSink(long r0, long r2);

    public static native void nativeFreeSink(long r0);

    public static native void nativeRemoveSink(long r0, long r2);

    public static native long nativeWrapSink(VideoSink r0);

    public void addSink(VideoSink r5) {
        if (r5 == null) goto L8;
        if (this.sinks.containsKey(r5) == true) goto L9;
        long r0 = nativeWrapSink(r5);
        this.sinks.put(r5, Long.valueOf(r0));
        nativeAddSink(getNativeMediaStreamTrack(), r0);
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("The VideoSink is not allowed to be null");
    }

    @Override // org.twebrtc.MediaStreamTrack
    public void dispose() {
        Iterator<Long> r0 = this.sinks.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        long r1 = r0.next().longValue();
        nativeRemoveSink(getNativeMediaStreamTrack(), r1);
        nativeFreeSink(r1);
        goto L4
    L6:
        this.sinks.clear();
        super.dispose();
    }

    public long getNativeVideoTrack() {
        return getNativeMediaStreamTrack();
    }

    public void removeSink(VideoSink r5) {
        Long r6 = this.sinks.remove(r5);
        if (r6 == null) goto L6;
        nativeRemoveSink(getNativeMediaStreamTrack(), r6.longValue());
        nativeFreeSink(r6.longValue());
        return;
    }
}
