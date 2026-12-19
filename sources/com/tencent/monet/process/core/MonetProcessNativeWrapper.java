package com.tencent.monet.process.core;

import androidx.annotation.NonNull;
import com.tencent.monet.e.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MonetProcessNativeWrapper {
    private MonetProcessNative mMonetProcessNative;

    public MonetProcessNativeWrapper() {
        this.mMonetProcessNative = null;
        this.mMonetProcessNative = new MonetProcessNative();
    }

    public void deInitProcessor() {
        this.mMonetProcessNative.deInitProcessor();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        b.c("MonetProcessNativeWrapper", "deInitProcessor failed, ex=" + th.toString());
    }

    public boolean initProcessor(String r3) {
        return this.mMonetProcessNative.initProcessor(r3);
    L4:
        th = move-exception;
        b.c("MonetProcessNativeWrapper", "initProcessor failed, ex=" + th.toString());
        return false;
    }

    public MonetProcessData process(ArrayList<MonetProcessData> r3) {
        return this.mMonetProcessNative.processData(r3);
    L4:
        th = move-exception;
        b.c("MonetProcessNativeWrapper", "process failed, ex=" + th.toString());
        return null;
    }

    public void setParams(@NonNull MonetProcessParams r4) {
        this.mMonetProcessNative.setParameter(r4.getOpIdentifier(), r4.getParamsKey(), r4.getParamsValue());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        b.c("MonetProcessNativeWrapper", "setParams failed, ex=" + th.toString());
    }

    public boolean updateProcessProtocol(String r3) {
        return this.mMonetProcessNative.updateProcessProtocol(r3);
    L4:
        th = move-exception;
        b.c("MonetProcessNativeWrapper", "setProcessProtocol failed, ex=" + th.toString());
        return false;
    }
}
