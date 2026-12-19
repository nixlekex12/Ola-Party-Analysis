package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class ChannelPlayInfoBean implements b {
    String cid;
    long endTs;
    int enterCode;
    String extJson;

    @Id
    long id;
    int mode;
    long startOfDay;

    @Index
    long startTs;

    public ChannelPlayInfoBean() {
    }

    public String a() {
        return this.cid;
    }

    public long b() {
        return this.startOfDay;
    }

    public void c(String r1) {
        this.cid = r1;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public void d(long r1) {
        this.endTs = r1;
    }

    public void e(int r1) {
        this.mode = r1;
    }

    public void f(long r1) {
        this.startOfDay = r1;
    }

    public void g(long r1) {
        this.startTs = r1;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.startTs);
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
