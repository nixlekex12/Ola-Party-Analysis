package com.yy.appbase.db.orm.wrapper;

import android.util.Log;
import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import com.yy.base.logger.m;
import io.objectbox.Property;
import io.objectbox.query.Query;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b<T extends KvoDbBean> {
    private final Query<T> a;

    public b(@NonNull Query<T> r1) {
        this.a = r1;
    }

    public long a() {
        return this.a.count();
    L4:
        th = move-exception;
        m.d("QueryWrapper", "count error: " + Log.getStackTraceString(th), new Object[0]);
        return 0;
    }

    @NonNull
    public List<T> b(long r2, long r4) {
        return this.a.n(r2, r4);
    L4:
        th = move-exception;
        m.d("QueryWrapper", "find offset error: " + Log.getStackTraceString(th), new Object[0]);
        return new ArrayList();
    }

    public T c() {
        return this.a.p();
    L4:
        th = move-exception;
        m.d("QueryWrapper", "findPrimary error: " + Log.getStackTraceString(th), new Object[0]);
        return null;
    }

    public b<T> d(@NonNull QueryFunction r2, @NonNull Property<T> r3, @NonNull Object r4) {
        r2.setParameter(this.a, r3, r4);
        return this;
    }
}
