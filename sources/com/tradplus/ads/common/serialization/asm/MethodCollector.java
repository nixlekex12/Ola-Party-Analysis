package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public class MethodCollector {
    private int currentParameter;
    protected boolean debugInfoPresent;
    private final int ignoreCount;
    private final int paramCount;
    private final StringBuilder result;

    protected MethodCollector(int r1, int r2) {
        this.ignoreCount = r1;
        this.paramCount = r2;
        this.result = new StringBuilder();
        boolean r3 = false;
        this.currentParameter = 0;
        if (r2 != 0) goto L5;
        r3 = true;
    L5:
        this.debugInfoPresent = r3;
    }

    protected String getResult() {
        if (this.result.length() != 0) goto L7;
        return "";
    L7:
        return this.result.substring(1);
    }

    protected void visitLocalVariable(String r3, int r4) {
        int r0 = this.ignoreCount;
        if (r4 >= r0) goto L5;
        return;
    L5:
        if (r4 < (r0 + this.paramCount)) goto L7;
        return;
    L7:
        if (r3.equals("arg" + this.currentParameter) == true) goto L9;
        this.debugInfoPresent = true;
    L9:
        this.result.append(',');
        this.result.append(r3);
        this.currentParameter++;
    }
}
