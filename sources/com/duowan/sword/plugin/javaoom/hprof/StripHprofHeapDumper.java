package com.duowan.sword.plugin.javaoom.hprof;

import android.os.Debug;
import com.duowan.sword.plugin.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class StripHprofHeapDumper extends HeapDumper {
    public StripHprofHeapDumper() {
        if (this.soLoaded == false) goto L6;
        initStripDump();
        return;
    }

    @Override // com.duowan.sword.plugin.javaoom.hprof.HeapDumper
    public boolean dump(String r5) {
        s.f("OOMMonitor_StripHprofHeapDumper", "dump " + r5, new Object[0]);
        if (this.soLoaded == true) goto L11;
        s.b("OOMMonitor_StripHprofHeapDumper", "dump failed caused by so not loaded!", new Object[0]);
        return false;
    L11:
        hprofName(r5);     // Catch: IOException -> L8
        Debug.dumpHprofData(r5);     // Catch: IOException -> L8
        return isStripSuccess();
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public native void hprofName(String r1);

    public native void initStripDump();

    public native boolean isStripSuccess();
}
