package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class GameIConNotifyDBBean implements b {
    String content;
    long endTs;
    String gameId;
    boolean hasRead;
    String iconUrl;

    @Id
    long id;
    int intervalLimit;
    String key;
    int limit;
    long notifySendTime;
    int priority;

    @Index
    String seq;
    long startTs;

    public GameIConNotifyDBBean() {
    }

    public long a() {
        return this.endTs;
    }

    public String b() {
        return this.gameId;
    }

    public int c() {
        return this.intervalLimit;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public String d() {
        return this.key;
    }

    public int e() {
        return this.limit;
    }

    public long f() {
        return this.notifySendTime;
    }

    public int g() {
        return this.priority;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.seq;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public long h() {
        return this.startTs;
    }

    public boolean i() {
        return this.hasRead;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
