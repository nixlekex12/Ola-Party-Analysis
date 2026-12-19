package com.duowan.sword.plugin.javaoom.hprof;

import android.os.Debug;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class StandardHeapDumper extends HeapDumper {
    public StandardHeapDumper() {
    }

    @Override // com.duowan.sword.plugin.javaoom.hprof.HeapDumper
    public boolean dump(String r1) {
        Debug.dumpHprofData(r1);     // Catch: IOException -> L5
        return true;
    L5:
        e = move-exception;
        e.printStackTrace();
        return false;
    }
}
