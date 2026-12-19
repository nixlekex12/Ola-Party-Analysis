package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class GamePlayInfoDBBean implements b {
    long endTs;
    String ext;
    int from;
    String gameId;
    int gameMode;
    long gamingTs;

    @Id
    long id;
    String lastVersion;

    @Index
    long startTs;
    long uid;

    public GamePlayInfoDBBean() {
    }

    public long a() {
        return this.endTs;
    }

    public String b() {
        return this.ext;
    }

    public String c() {
        return this.gameId;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public int d() {
        return this.gameMode;
    }

    public long e() {
        return this.gamingTs;
    }

    public String f() {
        return this.lastVersion;
    }

    public long g() {
        return this.startTs;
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

    public long h() {
        return this.uid;
    }

    public void i(long r1) {
        this.endTs = r1;
    }

    public void j(String r1) {
        this.ext = r1;
    }

    public void k(String r1) {
        this.gameId = r1;
    }

    public void l(int r1) {
        this.gameMode = r1;
    }

    public void m(long r1) {
        this.gamingTs = r1;
    }

    public void n(String r1) {
        this.lastVersion = r1;
    }

    public void o(long r1) {
        this.startTs = r1;
    }

    public void p(long r1) {
        this.uid = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
