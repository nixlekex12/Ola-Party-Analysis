package com.yy.appbase.db.orm.cache;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import com.yy.appbase.db.orm.f;
import com.yy.appbase.db.orm.g;
import io.objectbox.BoxStore;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes5.dex */
public class d<T extends KvoDbBean> extends g<T> {

    @NonNull
    public com.yy.base.cache.g.a<T> d;

    public d() {
    }

    @Override // com.yy.appbase.db.orm.g
    @NonNull
    public /* bridge */ /* synthetic */ f a() {
        return e();
    }

    @NonNull
    public c<T> e() {
        return new c(this);
    }

    @NonNull
    public d<T> f(@NonNull com.yy.base.cache.g.a<T> r1) {
        this.d = r1;
        return this;
    }

    @NonNull
    public d<T> g(@NonNull Class<T> r1) {
        super.b(r1);
        return this;
    }

    @NonNull
    public d<T> h(@NonNull Property<T> r1) {
        super.c(r1);
        return this;
    }

    @NonNull
    public d<T> i(@NonNull BoxStore r1) {
        super.d(r1);
        return this;
    }
}
