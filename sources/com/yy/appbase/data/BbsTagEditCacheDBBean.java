package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class BbsTagEditCacheDBBean implements b {

    @Id
    public long id;
    String tagCover;
    String tagDesc;
    String tagName;

    @Index
    String tid;

    public BbsTagEditCacheDBBean() {
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ Object getIndex() {
        return getIndex();
    }

    @Override // com.yy.appbase.data.b
    public String getIndex() {
        return this.tid;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public String getTagCover() {
        return this.tagCover;
    }

    public String getTagDesc() {
        return this.tagDesc;
    }

    public String getTagName() {
        return this.tagName;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setIndex(String r1) {
        this.tid = r1;
    }

    public void setTagCover(String r1) {
        this.tagCover = r1;
    }

    public void setTagDesc(String r1) {
        this.tagDesc = r1;
    }

    public void setTagName(String r1) {
        this.tagName = r1;
    }
}
