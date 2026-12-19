package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class LocalEffectMaskBDBean implements b {
    transient BoxStore __boxStore;
    public int classify;
    public String effectPath;

    @Id
    public long entityId;

    @Index
    public int id;
    long index;
    public boolean isNew;
    public ToOne<EffectMaskDBBean> mEffectItem;
    public String unzipPath;
    public String zipPath;

    public LocalEffectMaskBDBean() {
        this.mEffectItem = new ToOne(this, LocalEffectMaskBDBean_.mEffectItem);
    }

    public EffectMaskDBBean a() {
        return this.mEffectItem.getTarget();
    L8:
        e = move-exception;
        e.printStackTrace();
        return null;
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public void b(EffectMaskDBBean r2) {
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
        return Integer.valueOf(this.id);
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
