package com.hiyo.netquality.diagno.tester;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata
public class BaseTestResult {
    private boolean result;

    public BaseTestResult(boolean r1) {
        this.result = r1;
    }

    public boolean getResult() {
        return this.result;
    }

    public void setResult(boolean r1) {
        this.result = r1;
    }
}
