package com.yy.hiyo.user.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.list.KvoPageList;
import net.ihago.base.api.accessrecords.AccessInfo;

/* JADX INFO: loaded from: classes9.dex */
public class UserModuleData extends e {
    public final KvoPageList<MyLikeUserInfo> myLikeUserList;
    public final KvoPageList<AccessInfo> myVisitUserList;

    @KvoFieldAnnotation(name = "unreadCount")
    public int unreadCount;

    public UserModuleData() {
        this.myLikeUserList = new KvoPageList();
        this.myVisitUserList = new KvoPageList();
        this.unreadCount = 0;
    }
}
