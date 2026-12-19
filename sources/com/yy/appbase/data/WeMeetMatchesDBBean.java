package com.yy.appbase.data;

import androidx.annotation.NonNull;
import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class WeMeetMatchesDBBean implements b, Comparable<WeMeetMatchesDBBean> {
    String avatar;

    @Id
    public long id;
    boolean isOnline;
    boolean isRead;
    boolean isSendToMsg;
    String nick;
    int sex;
    long time;

    @Index
    long uid;

    public WeMeetMatchesDBBean() {
    }

    public WeMeetMatchesDBBean(long r1, String r3, String r4, int r5, boolean r6, boolean r7, boolean r8, long r9) {
        this.uid = r1;
        this.avatar = r3;
        this.nick = r4;
        this.sex = r5;
        this.isOnline = r6;
        this.isRead = r7;
        this.isSendToMsg = r8;
        this.time = r9;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull WeMeetMatchesDBBean r5) {
        if ((getTime() - r5.getTime()) <= 0) goto L5;
        return -1;
    L5:
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull WeMeetMatchesDBBean r1) {
        return compareTo2(r1);
    }

    public String getAvatar() {
        return this.avatar;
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
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public String getNick() {
        return this.nick;
    }

    public int getSex() {
        return this.sex;
    }

    public long getTime() {
        return this.time;
    }

    public long getUid() {
        return this.uid;
    }

    public boolean isOnline() {
        return this.isOnline;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public boolean isSendToMsg() {
        return this.isSendToMsg;
    }

    public void setAvatar(String r1) {
        this.avatar = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setNick(String r1) {
        this.nick = r1;
    }

    public void setOnline(boolean r1) {
        this.isOnline = r1;
    }

    public void setRead(boolean r1) {
        this.isRead = r1;
    }

    public void setSendToMsg(boolean r1) {
        this.isSendToMsg = r1;
    }

    public void setSex(int r1) {
        this.sex = r1;
    }

    public void setTime(long r1) {
        this.time = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
