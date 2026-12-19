package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class GlobalPerItemBean implements b {
    public String actI;
    public int actT;
    public int appRT;
    public int cTime;
    public int curWST;
    public String eCode;
    public String endW;
    public int firstO;
    public int foreG;
    public int foreT;

    @Id
    public long id;

    @Index
    public long index;
    public int isMT;
    public int isSUF;
    public int netType;
    public int perfType;
    public long queueSize;
    public int result;
    public int size;

    @Transient
    public long startUptimeM;
    public String startW;
    public int subPT;
    public String time;
    public long uid;

    public GlobalPerItemBean() {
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
        return Long.valueOf(this.index);
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public int getMaxStoreNum() {
        return 1000;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
