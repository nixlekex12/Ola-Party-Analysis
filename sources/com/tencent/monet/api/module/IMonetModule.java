package com.tencent.monet.api.module;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetModule {

    @Retention(RetentionPolicy.SOURCE)
    public @interface MonetModuleType {
    }

    String getModuleType();
}
