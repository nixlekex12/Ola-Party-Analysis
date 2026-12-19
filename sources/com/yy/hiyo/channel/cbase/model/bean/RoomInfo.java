package com.yy.hiyo.channel.cbase.model.bean;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.l;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RoomInfo extends e {
    private String desc;
    private String id;

    @KvoFieldAnnotation(name = "mode")
    private long mode;
    private String name;
    private long owner;
    private int roomShowType;
    private long showUid;
    private String tagId;
    private String tagName;
    private List<ChannelTagItem> tags;
    private String vid;

    public RoomInfo() {
        this.id = "";
    }

    public String getDesc() {
        return this.desc;
    }

    public String getId() {
        return this.id;
    }

    public long getMode() {
        return this.mode;
    }

    public String getName() {
        return this.name;
    }

    public long getOwner() {
        return this.owner;
    }

    public long getOwnerId() {
        return this.owner;
    }

    public String getRoomId() {
        return getId();
    }

    public long getShowUid() {
        return this.showUid;
    }

    public String getTagId() {
        return this.tagId + "";
    }

    public String getTagName() {
        return this.tagName + "";
    }

    public String getVid() {
        return this.vid;
    }

    public boolean isAnchor(long r4) {
        if (isGroupParty() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.showUid != r4) goto L7;
        return true;
    }

    public boolean isGroupParty() {
        if (this.roomShowType != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isMaster(long r3) {
        if (((l) ServiceManagerProxy.d().U(l.class)).tm(getRoomId()).t3().H1(r3) != 10) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isOwnerOrMaster(long r2) {
        if (isRoomOwner(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (isMaster(r2) == true) goto L8;
        return false;
    }

    public boolean isRoomOwner(long r4) {
        if (this.owner != r4) goto L5;
        return true;
    L5:
        return false;
    }

    public void setDesc(String r1) {
        this.desc = r1;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setOwner(long r1) {
        this.owner = r1;
    }

    public void setRoomShowType(int r1) {
        this.roomShowType = r1;
    }

    public void setShowUid(long r1) {
        this.showUid = r1;
    }

    public void setTags(List<ChannelTagItem> r3) {
        this.tags = r3;
        if (r.f(r3) == true) goto L6;
        this.tagId = r3.get(0).getTagId();
        this.tagName = r3.get(0).getName();
        return;
    }

    public void setVid(String r1) {
        this.vid = r1;
    }
}
