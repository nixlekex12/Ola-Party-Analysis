package com.yy.appbase.service;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;

/* JADX INFO: loaded from: classes5.dex */
public interface o extends com.hgrouter.service.b {
    void Oz();

    com.yy.appbase.data.j Pk(Class<? extends com.yy.appbase.data.b> r1);

    @NonNull
    <T extends KvoDbBean> com.yy.appbase.db.orm.f<T> q3(@NonNull Class<T> r1);

    void ty();

    com.yy.appbase.data.j uc(Class<? extends com.yy.appbase.data.b> r1);
}
