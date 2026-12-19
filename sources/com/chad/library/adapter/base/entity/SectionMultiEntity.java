package com.chad.library.adapter.base.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SectionMultiEntity<T> implements Serializable, MultiItemEntity {
    public String header;
    public boolean isHeader;
    public T t;

    public SectionMultiEntity(T r1) {
        this.t = r1;
    }

    public SectionMultiEntity(boolean r1, String r2) {
        this.isHeader = r1;
        this.header = r2;
    }
}
