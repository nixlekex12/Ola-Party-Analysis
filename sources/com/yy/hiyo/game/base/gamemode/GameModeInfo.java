package com.yy.hiyo.game.base.gamemode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes8.dex */
public class GameModeInfo implements Parcelable {
    public static final Parcelable.Creator<GameModeInfo> CREATOR = null;

    @SerializedName("backgroundUrl")
    private String backgroundUrl;

    @SerializedName("cardImgUrl")
    private String cardImgUrl;

    @SerializedName("cardType")
    private int cardType;

    @SerializedName("desc")
    private String desc;

    @SerializedName("guideType")
    private int guideType;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    private String iconUrl;

    @SerializedName("template")
    private int id;

    @SerializedName("isShow")
    private boolean isShow;

    @SerializedName("name")
    private String name;

    @SerializedName("playerCount")
    private int playerCount;

    @SerializedName("status")
    private int status;

    @SerializedName("tagUrl")
    private String tagUrl;

    static {
        CREATOR = new AnonymousClass1();
    }

    public GameModeInfo() {
        this.isShow = true;
        this.cardType = 1;
    }

    protected GameModeInfo(Parcel r3) {
        boolean r0 = true;
        this.isShow = true;
        this.cardType = 1;
        this.id = r3.readInt();
        this.playerCount = r3.readInt();
        this.name = r3.readString();
        this.desc = r3.readString();
        this.cardImgUrl = r3.readString();
        this.guideType = r3.readInt();
        this.status = r3.readInt();
        this.tagUrl = r3.readString();
        if (r3.readByte() != 0) goto L6;
        r0 = false;
    L6:
        this.isShow = r0;
        this.cardType = r3.readInt();
        this.backgroundUrl = r3.readString();
        this.iconUrl = r3.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if ((r3 instanceof GameModeInfo) == true) goto L7;
        return false;
    L7:
        if (((GameModeInfo) r3).id != this.id) goto L12;
        return true;
    L12:
        return false;
    }

    public String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public String getCardImgUrl() {
        return this.cardImgUrl;
    }

    public int getCardType() {
        return this.cardType;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getGuideType() {
        return this.guideType;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getPlayerCount() {
        return this.playerCount;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTagUrl() {
        return this.tagUrl;
    }

    public boolean isAvail() {
        int r0 = this.status;
        if (r0 != 1) goto L5;
    L11:
        return false;
    L5:
        if (r0 == 2) goto L11;
        if (this.isShow == true) goto L10;
        return false;
    L10:
        return true;
    }

    public boolean isShow() {
        return this.isShow;
    }

    public void setBackgroundUrl(String r1) {
        this.backgroundUrl = r1;
    }

    public void setCardImgUrl(String r1) {
        this.cardImgUrl = r1;
    }

    public void setCardType(int r1) {
        this.cardType = r1;
    }

    public void setDesc(String r1) {
        this.desc = r1;
    }

    public void setGuideType(int r1) {
        this.guideType = r1;
    }

    public void setIconUrl(String r1) {
        this.iconUrl = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setPlayerCount(int r1) {
        this.playerCount = r1;
    }

    public void setShow(boolean r1) {
        this.isShow = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }

    public void setTagUrl(String r1) {
        this.tagUrl = r1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.id);
        r1.writeInt(this.playerCount);
        r1.writeString(this.name);
        r1.writeString(this.desc);
        r1.writeString(this.cardImgUrl);
        r1.writeInt(this.guideType);
        r1.writeInt(this.status);
        r1.writeString(this.tagUrl);
        r1.writeByte(this.isShow ? 1 : 0);
        r1.writeInt(this.cardType);
        r1.writeString(this.backgroundUrl);
        r1.writeString(this.iconUrl);
    }
}
