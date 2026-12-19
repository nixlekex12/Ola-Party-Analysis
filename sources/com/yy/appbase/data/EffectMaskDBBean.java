package com.yy.appbase.data;

import androidx.annotation.Nullable;
import com.yy.base.utils.s1;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.ihago.money.api.mask.MaskIconInfo;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class EffectMaskDBBean implements b {

    @Id
    public long entityId;
    public String expandJson;
    public long expireTime;
    public int id;

    @Index
    long index;
    public String md5;
    public String name;
    public String operationType;
    public int privilege;
    public String recommendPic;
    public String resourceType;
    public String thumb;
    public String tip;
    public String url;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MaskPrivilegeType {
    }

    public EffectMaskDBBean() {
    }

    @Nullable
    public static EffectMaskDBBean a(MaskIconInfo r12) {
        if (r12 != null) goto L5;
        return null;
    L5:
        EffectMaskDBBean r0 = new EffectMaskDBBean();
        r0.id = r12.id.intValue();
        r0.operationType = r12.operation_type;
        String r1 = r12.name;
        r0.name = r1;
        r0.md5 = r12.md5;
        r0.thumb = r12.thumb;
        r0.tip = r12.tip;
        r0.url = r12.url;
        r0.resourceType = r12.resource_type;
        r0.recommendPic = r12.recommend_pic;
        r0.expandJson = r12.expand_json;
        com.yy.base.logger.m.l("EffectMaskDBBean", "info.time_left=%s, %s", new Object[]{r12.time_left, r1});
        if (r12.time_left.intValue() <= 0) goto L8;
        long r6 = s1.k() + (((long) r12.time_left.intValue()) * 1000);
    L9:
        r0.expireTime = r6;
        com.yy.base.logger.m.l("EffectMaskDBBean", " bean.expireTime=%s, %s, %s", new Object[]{Long.valueOf(r0.expireTime), r12.name, Long.valueOf(s1.k())});
        r0.privilege = r12.privilege_type.getValue();
        return r0;
    L8:
        r6 = -1;
        goto L9
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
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
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.entityId = r1;
    }

    public String toString() {
        return "EffectBean{id=" + this.id + ", operationType='" + this.operationType + "', name='" + this.name + "', md5='" + this.md5 + "', thumb='" + this.thumb + "', tip='" + this.tip + "', url='" + this.url + "', resourceType='" + this.resourceType + "', recommendPic='" + this.recommendPic + "', expandJson='" + this.expandJson + "', expireTime='" + this.expireTime + "', privilege='" + this.privilege + "'}";
    }
}
