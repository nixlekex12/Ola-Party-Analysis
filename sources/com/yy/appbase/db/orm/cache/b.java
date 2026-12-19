package com.yy.appbase.db.orm.cache;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import io.objectbox.query.Query;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class b<T extends KvoDbBean> extends com.yy.appbase.db.orm.wrapper.b<T> {
    private final c<T> b;

    public b(@NonNull Query<T> r1, @NonNull c<T> r2) {
        super(r1);
        this.b = r2;
    }

    @Override // com.yy.appbase.db.orm.wrapper.b
    @NonNull
    public List<T> b(long r1, long r3) {
        List<T> r2 = super.b(r1, r3);
        this.b.x(r2);
        return r2;
    }
}
