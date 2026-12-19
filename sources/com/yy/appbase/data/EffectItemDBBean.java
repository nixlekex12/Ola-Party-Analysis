package com.yy.appbase.data;

import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class EffectItemDBBean implements b {
    public String dynamicThumb;

    @Id
    public long entityId;
    public String expandJson;
    public String extend;
    public int id;

    @Index
    long index;
    public boolean isDefault;
    public String md5;
    public String name;
    public String operationType;
    public String thumb;
    public String tip;
    public String url;

    public EffectItemDBBean() {
        this.operationType = "";
        this.extend = "";
        this.name = "";
        this.md5 = "";
        this.thumb = "";
        this.tip = "";
        this.url = "";
        this.dynamicThumb = "";
        this.expandJson = "";
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public String getDynamicThumb() {
        return this.dynamicThumb;
    }

    public String getExpandJson() {
        return this.expandJson;
    }

    public String getExtend() {
        return this.extend;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.entityId;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.index);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public String getMd5() {
        return this.md5;
    }

    public String getName() {
        return this.name;
    }

    public String getOperationType() {
        return this.operationType;
    }

    public String getThumb() {
        return this.thumb;
    }

    public String getTip() {
        return this.tip;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public void setDefault(boolean r1) {
        this.isDefault = r1;
    }

    public void setDynamicThumb(String r1) {
        this.dynamicThumb = r1;
    }

    public void setExpandJson(String r1) {
        this.expandJson = r1;
    }

    public void setExtend(String r1) {
        this.extend = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.entityId = r1;
    }

    public void setMd5(String r1) {
        this.md5 = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setOperationType(String r1) {
        this.operationType = r1;
    }

    public void setThumb(String r1) {
        this.thumb = r1;
    }

    public void setTip(String r1) {
        this.tip = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }

    public String toString() {
        return "EffectItem{entityId=" + this.entityId + ", id=" + this.id + ", operationType='" + this.operationType + "', extend='" + this.extend + "', name='" + this.name + "', md5='" + this.md5 + "', thumb='" + this.thumb + "', tip='" + this.tip + "', url='" + this.url + "', dynamicThumb='" + this.dynamicThumb + "', expandJson='" + this.expandJson + "', isDefault='" + this.isDefault + "'}";
    }
}
