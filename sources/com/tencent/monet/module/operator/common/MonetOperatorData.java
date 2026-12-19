package com.tencent.monet.module.operator.common;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MonetOperatorData {
    private int mDataFormat;
    private String mInputName;

    public MonetOperatorData(@NonNull String r1, int r2) {
        this.mInputName = r1;
        this.mDataFormat = r2;
    }

    public int getDataFormat() {
        return this.mDataFormat;
    }

    @NonNull
    public String getDataName() {
        return this.mInputName;
    }
}
