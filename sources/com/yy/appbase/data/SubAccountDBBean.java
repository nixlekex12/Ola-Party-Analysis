package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.base.api.subaccount.SubAccountInfo;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class SubAccountDBBean implements b {
    public String bulletin;
    public long createdTime;
    public String iconUrl;

    @Id
    public long id;
    public String name;
    public String ownerId;
    public int status;

    @Index
    public String subAccountId;
    public int subAccountType;

    public SubAccountDBBean() {
    }

    public static SubAccountDBBean a(SubAccountDBBean r3) {
        SubAccountDBBean r0 = new SubAccountDBBean();
        r0.subAccountId = r3.subAccountId;
        r0.subAccountType = r3.subAccountType;
        r0.ownerId = r3.ownerId;
        r0.name = r3.name;
        r0.bulletin = r3.bulletin;
        r0.iconUrl = r3.iconUrl;
        r0.createdTime = r3.createdTime;
        r0.status = r3.status;
        return r0;
    }

    public static SubAccountDBBean b(SubAccountInfo r3) {
        SubAccountDBBean r0 = new SubAccountDBBean();
        r0.subAccountId = r3.sub_account_id;
        r0.subAccountType = r3.sub_account_type.intValue();
        r0.ownerId = r3.owner_id;
        r0.name = r3.name;
        r0.bulletin = r3.bulletin;
        r0.iconUrl = r3.icon_url;
        r0.createdTime = r3.created_time.longValue();
        r0.status = r3.status.intValue();
        return r0;
    }

    public static List<SubAccountDBBean> c(List<SubAccountInfo> r2) {
        ArrayList r0 = new ArrayList(r2.size());
        Iterator<SubAccountInfo> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        SubAccountInfo r1 = r3.next();
        if (r1 == null) goto L4;
        r0.add(b(r1));
        goto L4
    L8:
        return r0;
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
        return this.subAccountId;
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
