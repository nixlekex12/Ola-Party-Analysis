package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public interface AddIceObserver {
    @CalledByNative
    void onAddFailure(String r1);

    @CalledByNative
    void onAddSuccess();
}
