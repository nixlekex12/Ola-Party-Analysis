package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class LocalEffectItemBDBean implements b {
    transient BoxStore __boxStore;
    public String effectPath;

    @Id
    public long entityId;
    public int id;

    @Index
    long index;
    public ToOne<EffectItemDBBean> mEffectItem;
    public String unzipPath;
    public String zipPath;

    public LocalEffectItemBDBean() {
        this.mEffectItem = new ToOne(this, LocalEffectItemBDBean_.mEffectItem);
    }

    public EffectItemDBBean a() {
        return this.mEffectItem.getTarget();
    }

    public void b(EffectItemDBBean r2) {
        this.mEffectItem.setTarget(r2);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.entityId;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.index);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.entityId = r1;
    }
}
