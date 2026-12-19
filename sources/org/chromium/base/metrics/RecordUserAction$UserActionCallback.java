package org.chromium.base.metrics;

import org.chromium.base.annotations.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
public interface RecordUserAction$UserActionCallback {
    @CalledByNative
    void onActionRecorded(String r1);
}
