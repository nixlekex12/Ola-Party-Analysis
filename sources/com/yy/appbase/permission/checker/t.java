package com.yy.appbase.permission.checker;

import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
class t implements k {
    t() {
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        File r0 = Environment.getExternalStorageDirectory();
        if (r0.exists() == true) goto L5;
        return false;
    L5:
        if (r0.canRead() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
