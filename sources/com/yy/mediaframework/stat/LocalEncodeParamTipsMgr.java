package com.yy.mediaframework.stat;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class LocalEncodeParamTipsMgr {
    private String mBasicParam;
    private int mCodeRateKbps;
    private AtomicBoolean mHasBFrame;
    private WeakReference<IEncodeParamListener> mParamListenerRef;
    private volatile LocalEncodeParamTipsMgr singleton;

    public LocalEncodeParamTipsMgr() {
        this.mParamListenerRef = new WeakReference(null);
        this.mBasicParam = "";
        this.mHasBFrame = new AtomicBoolean(false);
        this.mCodeRateKbps = 0;
    }

    private void notifyParamChanged() {
        IEncodeParamListener r0 = this.mParamListenerRef.get();
        if (r0 == null) goto L6;
        r0.encodeParamChanged(getParam());
        return;
    }

    public String getParam() {
        StringBuilder r0 = new StringBuilder();
        monitor-enter(this);
        r0.append(this.mBasicParam);     // Catch: Throwable -> L13
        if (this.mHasBFrame.get() == false) goto L8;
        r0.append(":haveBFrame:true");     // Catch: Throwable -> L13
    L8:
        if (this.mCodeRateKbps == 0) goto L10;
        r0.append(":realCodeRate:");     // Catch: Throwable -> L13
        r0.append(this.mCodeRateKbps);     // Catch: Throwable -> L13
        r0.append("kbps");     // Catch: Throwable -> L13
    L10:
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0.toString();
    L13:
        th = move-exception;
        throw th;
    }

    public void setCodeRate(int r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.mCodeRateKbps == r2) goto L6;
        this.mCodeRateKbps = r2;     // Catch: Throwable -> L11
        boolean r3 = true;
    L7:
        monitor-exit(this);     // Catch: Throwable -> L11
        if (r3 == false) goto L16;
        notifyParamChanged();
        return;
    L16:
        return;
    L6:
        r3 = false;
        goto L7
    }

    public void setEncoderParam(String r2) {
        monitor-enter(this);
        this.mBasicParam = r2;     // Catch: Throwable -> L7
        this.mHasBFrame.set(false);     // Catch: Throwable -> L7
        this.mCodeRateKbps = 0;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        notifyParamChanged();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setHasBFrame(boolean r2) {
        if (this.mHasBFrame.getAndSet(r2) == r2) goto L6;
        notifyParamChanged();
        return;
    }

    public void setNoEncoder() {
        monitor-enter(this);
        this.mBasicParam = "no encode";     // Catch: Throwable -> L6
        this.mHasBFrame.set(false);     // Catch: Throwable -> L6
        this.mCodeRateKbps = 0;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void setParamListener(IEncodeParamListener r2) {
        this.mParamListenerRef = new WeakReference(r2);
    }
}
