package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class RecommendGameBannerDb implements b {

    @Index
    String gameId;

    @Id
    long id;
    String imgUrl;
    String jumpUri;
    int pushTimes;
    int recommendTimes;

    public RecommendGameBannerDb() {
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

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public String toString() {
        return "[gameId = " + this.gameId + "\nimgUrl = " + this.imgUrl + "\njumpUri = " + this.jumpUri + "\nrecommendTimes = " + this.recommendTimes + "]";
    }
}
