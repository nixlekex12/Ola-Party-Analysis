package com.yy.hiyo.channel.base.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;

/* JADX INFO: loaded from: classes6.dex */
public class o0 extends MyJoinChannelItem implements Cloneable {
    public String a;
    public long b;
    public int c;
    public String d;

    public o0(MyJoinChannelItem r4) {
        this.a = "";
        this.d = "";
        if (r4 == null) goto L8;
        this.cid = r4.cid;
        this.name = r4.name;
        this.ownerUid = r4.ownerUid;
        this.roomType = r4.roomType;
        long r0 = r4.unreadMsgNum;
        this.b = r0;
        this.unreadMsgNum = r0;
        this.myRoleData = r4.myRoleData;
        this.cvid = r4.cvid;
        this.tag = r4.tag;
        this.channelAvatar = r4.channelAvatar;
        this.isPrivate = r4.isPrivate;
        this.source = r4.source;
        this.carouselType = r4.carouselType;
        this.videoAnchors = r4.videoAnchors;
        UserInfoKS r5 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r4.ownerUid);
        if (r5 == null) goto L9;
        this.a = com.yy.base.utils.p1.I(r5.avatar);
        this.c = r5.sex;
        return;
    L9:
        return;
    }

    public o0 b() {
        return (o0) super.clone();
    L4:
        e = move-exception;
        System.out.println(e.toString());
        return null;
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return b();
    }
}
