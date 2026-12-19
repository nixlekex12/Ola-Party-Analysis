package org.chromium.base.memory;

import android.os.Debug;
import java.io.IOException;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.h;

/* JADX INFO: loaded from: classes10.dex */
public final class JavaHeapDumpGenerator {
    private JavaHeapDumpGenerator() {
    }

    @CalledByNative
    public static boolean generateHprof(String r3) {
        Debug.dumpHprofData(r3);     // Catch: IOException -> L5
        return true;
    L5:
        e = move-exception;
        h.e("JavaHprofGenerator", "Error writing to file " + r3 + ". Error: " + e.getMessage(), new Object[0]);
        return false;
    }
}
