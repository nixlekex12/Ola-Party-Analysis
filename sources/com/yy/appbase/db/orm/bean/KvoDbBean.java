package com.yy.appbase.db.orm.bean;

import com.yy.base.event.kvo.e;
import io.objectbox.annotation.BaseEntity;
import io.objectbox.annotation.Id;

/* JADX INFO: loaded from: classes5.dex */
@BaseEntity
public class KvoDbBean extends e {

    @Id
    public long id;

    public KvoDbBean() {
    }
}
