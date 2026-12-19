package com.yy.appbase.unifyconfig.config.opt.crash.protect;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class CrashProtectCodeLine {
    public String declaringClass;
    public String fileName;
    public int lineNumber;
    public String methodName;

    public CrashProtectCodeLine() {
    }

    public boolean equalFileName(String r2) {
        if (p1.E(r2) == false) goto L6;
        r2 = "Unknown Source";
    L6:
        return p1.k(this.fileName, r2);
    }

    public boolean isValid() {
        if (p1.E(this.declaringClass) == false) goto L5;
        return false;
    L5:
        if (p1.E(this.methodName) == false) goto L7;
        return false;
    L7:
        if (p1.E(this.fileName) == true) goto L14;
        return true;
    L14:
        return false;
    }

    public String toString() {
        return this.declaringClass + ';' + this.methodName + ';' + this.fileName + ';' + this.lineNumber;
    }
}
