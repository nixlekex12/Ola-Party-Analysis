package com.yy.base.utils.filestorage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
abstract class e implements IFileStorage {
    e() {
    }

    @Deprecated
    public File c(boolean r4, String r5) {
        com.yy.base.a.b("OldFileStorageUtils", String.format("getDir,  internal =  %s , uniqueDirName= %s", new Object[]{Boolean.valueOf(r4), r5}), new Object[0]);
        if (r4 == false) goto L7;
        return a(r5);
    L7:
        return b(r5);
    }

    @Deprecated
    public File d(boolean r3, String r4) {
        File r5 = c(r3, r4);
        if (r5 != null) goto L5;
    L9:
        return r5;
    L5:
        if (r5.exists() == true) goto L9;
        if (r5.mkdirs() == false) goto L9;
        com.yy.base.a.c("OldFileStorageUtils", "Can't create dir: " + r5.getAbsolutePath(), new Object[0]);
        goto L9
    }
}
