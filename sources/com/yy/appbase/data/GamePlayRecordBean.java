package com.yy.appbase.data;

import io.objectbox.annotation.Convert;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class GamePlayRecordBean implements b {

    @Convert
    Map<String, String> fromPlayTimes;

    @Index
    String gameId;
    int goldPlaytimes;

    @Id
    long id;
    int playtimes;

    public GamePlayRecordBean() {
    }

    public GamePlayRecordBean(String r1, int r2) {
        this.gameId = r1;
        this.playtimes = r2;
    }

    public GamePlayRecordBean(String r1, int r2, int r3) {
        this.gameId = r1;
        this.playtimes = r2;
        this.goldPlaytimes = r3;
    }

    public Map<String, String> a() {
        return this.fromPlayTimes;
    }

    public String b() {
        return this.gameId;
    }

    public int c() {
        return this.goldPlaytimes;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public int d() {
        return this.playtimes;
    }

    public boolean e() {
        if (this.playtimes <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void f(Map<String, String> r1) {
        this.fromPlayTimes = r1;
    }

    public void g(int r1) {
        this.goldPlaytimes = r1;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.gameId;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public void h(int r1) {
        this.playtimes = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
