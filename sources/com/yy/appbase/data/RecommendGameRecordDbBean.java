package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class RecommendGameRecordDbBean implements b {
    boolean clicked;

    @Index
    String gid;

    @Id
    long id;
    int showTimes;

    public RecommendGameRecordDbBean() {
    }

    public RecommendGameRecordDbBean(String r1, int r2, boolean r3) {
        this.gid = r1;
        this.showTimes = r2;
        this.clicked = r3;
    }

    public String a() {
        return this.gid;
    }

    public int b() {
        return this.showTimes;
    }

    public boolean c() {
        return this.clicked;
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
        return this.gid;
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
