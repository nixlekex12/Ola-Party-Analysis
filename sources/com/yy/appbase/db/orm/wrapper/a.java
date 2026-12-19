package com.yy.appbase.db.orm.wrapper;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import io.objectbox.Property;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes5.dex */
public class a<T extends KvoDbBean> {
    protected QueryBuilder<T> a;

    public a(@NonNull io.objectbox.a<T> r1) {
        this.a = r1.q();
    }

    public b<T> a() {
        return new b(this.a.b());
    }

    public a<T> b(@NonNull Property<T> r3, @NonNull Object r4) {
        QueryFunction.getFunction(r4.getClass()).equal(this.a, r3, r4);
        return this;
    }

    public a<T> c(@NonNull Property<T> r3, @NonNull Object r4) {
        QueryFunction.getFunction(r4.getClass()).notEqual(this.a, r3, r4);
        return this;
    }
}
