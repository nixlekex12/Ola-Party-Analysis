package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.NameInDb;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class ChannelPushStatDBBean implements b {
    String cid;
    int clickCount;
    int date;

    @Id
    long id;

    @Index
    @NameInDb
    String itemId;
    int recCount;

    public ChannelPushStatDBBean() {
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public String getCid() {
        return this.cid;
    }

    public int getClickCount() {
        return this.clickCount;
    }

    public int getDate() {
        return this.date;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.itemId;
    }

    public String getItemId() {
        return this.itemId;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public int getRecCount() {
        return this.recCount;
    }

    public void setCid(String r1) {
        this.cid = r1;
    }

    public void setClickCount(int r1) {
        this.clickCount = r1;
    }

    public void setDate(int r1) {
        this.date = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setItemId(String r1) {
        this.itemId = r1;
    }

    public void setRecCount(int r1) {
        this.recCount = r1;
    }
}
