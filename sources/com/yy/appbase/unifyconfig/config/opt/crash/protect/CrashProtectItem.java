package com.yy.appbase.unifyconfig.config.opt.crash.protect;

import android.text.TextUtils;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class CrashProtectItem {
    public int catchTimes;
    public String crashContainInfo;
    public String crashEqualInfo;
    public String lineInfo;
    public int lineNumInStack;
    public CrashProtectCodeLine lineOne;
    public CrashProtectCodeLine lineSpecify;
    public CrashProtectCodeLine lineTwo;
    public int matchCause;

    public CrashProtectItem() {
        this.catchTimes = 4;
    }

    public int getCatchTimes() {
        int r0 = this.catchTimes;
        if (r0 > 0) goto L6;
        return 4;
    L6:
        return r0;
    }

    public boolean isCodeLineValid() {
        CrashProtectCodeLine r0 = this.lineOne;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isValid();
    }

    public boolean isCrashInfoValid() {
        if (p1.G(this.crashContainInfo) == false) goto L5;
    L8:
        return true;
    L5:
        if (p1.G(this.crashEqualInfo) == true) goto L8;
        return false;
    }

    public boolean isSpecifyCodeLineValid() {
        if (this.lineNumInStack > 0) goto L6;
        return false;
    L6:
        if (this.lineSpecify == null) goto L8;
    L10:
        CrashProtectCodeLine r0 = this.lineSpecify;
        if (r0 == null) goto L15;
        if (r0.isValid() == false) goto L15;
    L16:
        return true;
    L15:
        if (TextUtils.isEmpty(this.lineInfo) == false) goto L16;
        return false;
    L8:
        if (TextUtils.isEmpty(this.lineInfo) == false) goto L10;
        return false;
    }
}
