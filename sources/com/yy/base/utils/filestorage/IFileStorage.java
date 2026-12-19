package com.yy.base.utils.filestorage;

import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public interface IFileStorage {

    @Retention(RetentionPolicy.SOURCE)
    public @interface DirType {
    }

    File a(String r1);

    File b(String r1);
}
