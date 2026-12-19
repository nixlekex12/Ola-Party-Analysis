package com.yy.appbase.permission.checker;

import android.os.Environment;
import com.yy.base.utils.b1;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
class u implements k {
    u() {
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        if (b1.c() == false) goto L6;
        return true;
    L6:
        File r0 = Environment.getExternalStorageDirectory();
        if (r0.exists() == true) goto L9;
        return false;
    L9:
        if (r0.canWrite() == false) goto L19;
        File r1 = new File(r0, "ANDROID.PERMISSION.TEST");
        if (r1.exists() == false) goto L16;
        return r1.delete();
    L16:
        return r1.createNewFile();
    L19:
        return false;
    }
}
