package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class RecentMatchPeopleDBBean implements b {
    String avatar;
    private String extend;
    private String extendMap;
    private String extendTwo;
    String gameIcon;
    String gameId;

    @Id
    long id;
    String name;
    boolean online;
    int sex;
    long timestamp;

    @Index
    long uid;

    public RecentMatchPeopleDBBean() {
    }

    public String a() {
        return this.extend;
    }

    public String b() {
        return this.extendMap;
    }

    public String c() {
        return this.extendTwo;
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
        return Long.valueOf(this.uid);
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
