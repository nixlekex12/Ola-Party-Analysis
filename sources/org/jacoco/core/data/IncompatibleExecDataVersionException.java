package org.jacoco.core.data;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class IncompatibleExecDataVersionException extends IOException {
    private static final long serialVersionUID = 1;
    private final int actualVersion;

    public IncompatibleExecDataVersionException(int r4) {
        super(String.format("Cannot read execution data version 0x%x. This version of JaCoCo uses execution data version 0x%x.", new Object[]{Integer.valueOf(r4), Integer.valueOf(a.a)}));
        this.actualVersion = r4;
    }

    public int getActualVersion() {
        return this.actualVersion;
    }

    public int getExpectedVersion() {
        return a.a;
    }
}
