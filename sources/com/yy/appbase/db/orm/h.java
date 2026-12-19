package com.yy.appbase.db.orm;

import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import io.objectbox.BoxStore;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class h extends b {
    public h(@NonNull BoxStore r1) {
        super(r1);
    }

    @Override // com.yy.appbase.db.orm.b
    @NonNull
    protected ConcurrentHashMap<Class<? extends KvoDbBean>, g<? extends KvoDbBean>> a(@NonNull BoxStore r2) {
        return new ConcurrentHashMap(2);
    }
}
