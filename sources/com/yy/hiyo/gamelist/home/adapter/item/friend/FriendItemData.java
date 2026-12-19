package com.yy.hiyo.gamelist.home.adapter.item.friend;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.im.session.base.data.h;

/* JADX INFO: loaded from: classes8.dex */
public class FriendItemData extends AItemData {
    public String headIconUrl;
    public String nickname;
    public int sex;
    public h suggestFriendData;
    public int type;
    public long uid;

    public FriendItemData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20001;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
