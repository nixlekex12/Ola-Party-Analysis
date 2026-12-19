package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class StreamerReminderRecordDBBean implements b {

    @Id
    public long id;

    @Index
    String recordCode;
    String recordDate;
    long uid;

    public StreamerReminderRecordDBBean() {
    }

    public StreamerReminderRecordDBBean(long r2, String r4) {
        this.recordDate = r4;
        this.uid = r2;
        this.recordCode = r2 + "" + r4;
    }

    public String a() {
        return this.recordDate;
    }

    public long b() {
        return this.uid;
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
        return this.recordCode;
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
