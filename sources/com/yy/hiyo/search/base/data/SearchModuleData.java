package com.yy.hiyo.search.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.event.kvo.list.a;

/* JADX INFO: loaded from: classes9.dex */
public class SearchModuleData extends e {

    @KvoFieldAnnotation(name = "curSearchContent")
    public String curSearchContent;
    public final KvoPageList<Object> gameSearchResultList;

    @KvoFieldAnnotation(name = "gameModule")
    public a<Object> gamesModuleData;
    public final KvoPageList<Object> groupSearchResultList;

    @KvoFieldAnnotation(name = "groupsModule")
    public a<Object> groupsModuleData;
    public String lastEnterChannelId;
    public final KvoPageList<Object> roomSearchResultList;

    @KvoFieldAnnotation(name = "roomsModule")
    public a<Object> roomsModuleData;
    public final KvoPageList<Object> userSearchResultList;

    public SearchModuleData() {
        this.roomsModuleData = new a(this, "roomsModule");
        this.groupsModuleData = new a(this, "groupsModule");
        this.curSearchContent = "";
        this.gamesModuleData = new a(this, "gameModule");
        this.roomSearchResultList = new KvoPageList();
        this.userSearchResultList = new KvoPageList();
        this.groupSearchResultList = new KvoPageList();
        this.gameSearchResultList = new KvoPageList();
    }
}
