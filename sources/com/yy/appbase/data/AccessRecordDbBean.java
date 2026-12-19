package com.yy.appbase.data;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class AccessRecordDbBean implements b {
    int accessFrom;
    long accessTime;
    String avatar;
    String birthday;
    String hometown;

    @Id
    long id;
    String nick;

    @Transient
    UserOnlineDBBean onlineDBBean;
    long sex;

    @Index
    long uid;

    public AccessRecordDbBean() {
    }

    public AccessRecordDbBean(long r1, int r3, long r4, String r6, String r7, String r8, long r9, String r11) {
        this.uid = r1;
        this.accessFrom = r3;
        this.accessTime = r4;
        this.nick = r6;
        this.avatar = r7;
        this.birthday = r8;
        this.sex = r9;
        this.hometown = r11;
    }

    public int a() {
        return this.accessFrom;
    }

    public long b() {
        return this.accessTime;
    }

    public String c() {
        return this.avatar;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    public String d() {
        return this.birthday;
    }

    public String e() {
        return this.hometown;
    }

    public String f() {
        return this.nick;
    }

    public UserOnlineDBBean g() {
        return this.onlineDBBean;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return Long.valueOf(this.uid);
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
        return this.sex;
    }

    public long i() {
        return this.uid;
    }

    public void j(UserOnlineDBBean r1) {
        this.onlineDBBean = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }
}
