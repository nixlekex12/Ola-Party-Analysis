package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Backlink;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.relation.ToMany;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class ImSessionDBBean implements b {
    transient BoxStore __boxStore;

    @Id
    public long id;

    @Backlink
    public ToMany<ImMessageDBBean> message;

    @Index
    String sessionId;
    long toUserId;
    long uid;

    public ImSessionDBBean() {
        this.message = new ToMany(this, ImSessionDBBean_.message);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.sessionId;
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
        this.id = r1;
    }
}
