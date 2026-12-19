package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public interface RefCounted {
    @CalledByNative
    void release();

    @CalledByNative
    void retain();
}
