package com.yy.appbase.db.orm.cache;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;

/* JADX INFO: loaded from: classes5.dex */
class a<T extends KvoDbBean> extends com.yy.appbase.db.orm.wrapper.a<T> {
    private final c<T> b;

    public a(@NonNull io.objectbox.a<T> r1, @NonNull c<T> r2) {
        super(r1);
        this.b = r2;
    }

    @Override // com.yy.appbase.db.orm.wrapper.a
    public com.yy.appbase.db.orm.wrapper.b<T> a() {
        return new b(this.a.b(), this.b);
    }
}
