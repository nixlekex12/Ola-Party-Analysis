package com.yy.hiyo.gamelist.home.adapter.item.room;

import androidx.annotation.NonNull;
import com.yy.appbase.unifyconfig.config.VoiceRoomTagConfigData;
import com.yy.base.utils.p1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class RoomItemData extends AItemData {
    public String avatar;
    public List<String> avatarList;
    public String color;

    @NonNull
    public String entranceIconText;

    @NonNull
    public String entranceIconUrl;
    public boolean isFollow;
    public String name;
    public long ownerUid;
    public long playNum;
    public long pluginType;
    public String roomId;
    public VoiceRoomTagConfigData roomTagConfig;
    public String tagId;
    public boolean useNewStyle;

    public RoomItemData() {
        this.entranceIconText = "";
        this.entranceIconUrl = "";
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L61:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L61;
        RoomItemData r8 = (RoomItemData) r7;
        if (this.ownerUid == r8.ownerUid) goto L14;
        return false;
    L14:
        if (this.playNum == r8.playNum) goto L17;
        return false;
    L17:
        if (this.isFollow == r8.isFollow) goto L20;
        return false;
    L20:
        if (this.pluginType == r8.pluginType) goto L23;
        return false;
    L23:
        if (this.useNewStyle == r8.useNewStyle) goto L26;
        return false;
    L26:
        if (p1.k(this.roomId, r8.roomId) == true) goto L29;
        return false;
    L29:
        if (p1.k(this.avatar, r8.avatar) == true) goto L32;
        return false;
    L32:
        if (p1.k(this.name, r8.name) == true) goto L35;
        return false;
    L35:
        if (p1.k(this.tagId, r8.tagId) == true) goto L38;
        return false;
    L38:
        if (p1.k(this.color, r8.color) == true) goto L40;
        return false;
    L40:
        VoiceRoomTagConfigData r1 = this.roomTagConfig;
        if (r1 == null) goto L46;
        if (r1.equals(r8.roomTagConfig) == false) goto L47;
    L48:
        List<String> r2 = this.avatarList;
        if (r2 == null) goto L54;
        if (r2.equals(r8.avatarList) == true) goto L57;
    L55:
        return false;
    L57:
        if (this.entranceIconText.equals(r8.entranceIconText) == true) goto L60;
        return false;
    L60:
        return this.entranceIconUrl.equals(r8.entranceIconUrl);
    L54:
        if (r8.avatarList == null) goto L57;
    L47:
        return false;
    L46:
        if (r8.roomTagConfig == null) goto L48;
        goto L47
    }

    public int getRoomEntry() {
        return 1;
    }

    public int hashCode() {
        String r0 = this.roomId;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        long r3 = this.ownerUid;
        int r4 = ((r2 * 31) + ((int) (r3 ^ (r3 >>> 32)))) * 31;
        String r5 = this.avatar;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.name;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        String r11 = this.tagId;
        if (r11 == null) goto L17;
        int r12 = r11.hashCode();
    L18:
        int r13 = (r10 + r12) * 31;
        long r14 = this.playNum;
        int r15 = (r13 + ((int) (r14 ^ (r14 >>> 32)))) * 31;
        String r16 = this.color;
        if (r16 == null) goto L21;
        int r17 = r16.hashCode();
    L22:
        int r18 = (((r15 + r17) * 31) + (this.isFollow ? 1 : 0)) * 31;
        VoiceRoomTagConfigData r19 = this.roomTagConfig;
        if (r19 == null) goto L25;
        int r20 = r19.hashCode();
    L26:
        int r21 = (r18 + r20) * 31;
        List<String> r22 = this.avatarList;
        if (r22 == null) goto L29;
        r1 = r22.hashCode();
    L29:
        int r23 = (r21 + r1) * 31;
        long r24 = this.pluginType;
        return ((((((r23 + ((int) (r24 ^ (r24 >>> 32)))) * 31) + (this.useNewStyle ? 1 : 0)) * 31) + this.entranceIconText.hashCode()) * 31) + this.entranceIconUrl.hashCode();
    L25:
        r20 = 0;
        goto L26
    L21:
        r17 = 0;
        goto L22
    L17:
        r12 = 0;
        goto L18
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public boolean isBackToList() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public String toString() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        String r0 = this.roomId;
        if (r0 != null) goto L11;
        return "";
    L11:
        return r0;
    L5:
        return "RoomItemData{roomId='" + this.roomId + "', ownerUid=" + this.ownerUid + ", avatar='" + this.avatar + "', name='" + this.name + "', tagId='" + this.tagId + "', playNum=" + this.playNum + ", color='" + this.color + "', isFollow=" + this.isFollow + ", roomTagConfig=" + this.roomTagConfig + ", avatarList=" + this.avatarList + ", pluginType=" + this.pluginType + ", useNewStyle=" + this.useNewStyle + ", entranceIconText='" + this.entranceIconText + "', entranceIconUrl='" + this.entranceIconUrl + "'}";
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        if (this.useNewStyle == false) goto L5;
        return 20022;
    L5:
        return 20002;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
