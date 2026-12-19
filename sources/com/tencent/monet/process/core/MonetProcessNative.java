package com.tencent.monet.process.core;

import androidx.annotation.Keep;
import com.tencent.monet.e.b;
import com.tencent.monet.process.common.MonetNativeLibraryLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MonetProcessNative {
    private static boolean mMonetLoadSuccess;

    @Keep
    private long mNativeMonetCallback;

    @Keep
    private long mNativeMonetContext;

    static {
        MonetNativeLibraryLoader.loadLibIfNeeded();     // Catch: UnsupportedOperationException -> L4
        mMonetLoadSuccess = true;     // Catch: UnsupportedOperationException -> L4
        return;
    L4:
        e = move-exception;
        b.c("MonetProcessNative", "load monet failed, ex=" + e.toString());
        mMonetLoadSuccess = false;
    }

    public MonetProcessNative() {
        this.mNativeMonetContext = 0;
        this.mNativeMonetCallback = 0;
        b.f("MonetProcessNative", "MonetProcessNative!");
    }

    @Keep
    public native void deInitMonetProcessor();

    public void deInitProcessor() {
    L10:
        th = move-exception;
        b.c("MonetProcessNative", "deInitMonetProcess failed" + th.toString());
        return;
    L4:
        if (mMonetLoadSuccess == false) goto L6;
        deInitMonetProcessor();     // Catch: Throwable -> L10
        return;
    L6:
        b.c("MonetProcessNative", "deInitProcess failed, so not load!");     // Catch: Throwable -> L10
    }

    @Keep
    public native boolean initMonetProcessor(Object r1, String r2);

    public boolean initProcessor(String r5) {
        b.f("MonetProcessNative", "initProcessor!");
    L10:
        th = move-exception;
        b.c("MonetProcessNative", "initMonetProcessor failed" + th.toString());
        return false;
    L4:
        if (mMonetLoadSuccess == true) goto L9;
        b.c("MonetProcessNative", "initProcessor failed, so not load!");     // Catch: Throwable -> L10
        return false;
    L9:
        return initMonetProcessor(new WeakReference(this), r5);
    }

    @Keep
    public native MonetProcessData processData(ArrayList<MonetProcessData> r1);

    @Keep
    public native void setParameter(String r1, String r2, String r3);

    @Keep
    public native boolean updateProcessProtocol(String r1);
}
