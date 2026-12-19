package com.yy.hiyo.relation.base.friend.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes9.dex */
public class NewFriendsData extends e {

    @KvoFieldAnnotation(name = "mNewFriendsUids")
    public final com.yy.base.event.kvo.list.a<Long> mNewFriendsUids;

    public NewFriendsData() {
        this.mNewFriendsUids = new com.yy.base.event.kvo.list.a(this, "mNewFriendsUids");
    }
}
