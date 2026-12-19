package com.tencent.monet.process.core;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MonetProcessParams {
    private String mOpIdentifier;
    private String mParamsKey;
    private String mParamsValue;

    private MonetProcessParams() {
    }

    @Keep
    public MonetProcessParams(String r1, String r2, String r3) {
        this.mOpIdentifier = r1;
        this.mParamsKey = r2;
        this.mParamsValue = r3;
    }

    @Keep
    public String getOpIdentifier() {
        return this.mOpIdentifier;
    }

    @Keep
    public String getParamsKey() {
        return this.mParamsKey;
    }

    @Keep
    public String getParamsValue() {
        return this.mParamsValue;
    }
}
