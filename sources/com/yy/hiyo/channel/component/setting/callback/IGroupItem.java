package com.yy.hiyo.channel.component.setting.callback;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public interface IGroupItem<T> {

    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention
    public @interface Type {
    }

    T a();

    @Type
    int type();
}
