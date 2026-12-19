package org.chromium.base;

import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class EventLog {
    public EventLog() {
    }

    @CalledByNative
    public static void writeEvent(int r0, int r1) {
        android.util.EventLog.writeEvent(r0, r1);
    }
}
