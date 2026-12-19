package com.yy.appbase.db.orm;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import io.objectbox.BoxStore;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes5.dex */
public class g<T extends KvoDbBean> {

    @NonNull
    public BoxStore a;

    @NonNull
    public Class<T> b;

    @Nullable
    public Property<T> c;

    public g() {
    }

    @NonNull
    public f<T> a() {
        return new f(this);
    }

    @NonNull
    public g<T> b(@NonNull Class<T> r1) {
        this.b = r1;
        return this;
    }

    @NonNull
    public g<T> c(@Nullable Property<T> r1) {
        this.c = r1;
        return this;
    }

    @NonNull
    public g<T> d(@NonNull BoxStore r1) {
        this.a = r1;
        return this;
    }
}
