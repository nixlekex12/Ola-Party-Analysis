package com.yy.hiyo.game.base.gamemode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class MultiModeInfo implements Parcelable {
    public static final Parcelable.Creator<MultiModeInfo> CREATOR = null;

    @SerializedName("bgColor")
    private String bgColor;

    @SerializedName("imBgUrl")
    private String imBgUrl;

    @SerializedName("matchBgUrl")
    private String matchBgUrl;

    @SerializedName("modeList")
    private List<GameModeInfo> modeList;

    static {
        CREATOR = new AnonymousClass1();
    }

    public MultiModeInfo() {
    }

    protected MultiModeInfo(Parcel r2) {
        this.imBgUrl = r2.readString();
        this.matchBgUrl = r2.readString();
        this.bgColor = r2.readString();
        this.modeList = r2.createTypedArrayList(GameModeInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GameModeInfo findAvailModeById(int r6) {
        List<GameModeInfo> r0 = this.modeList;
        GameModeInfo r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        Iterator<GameModeInfo> r2 = r0.iterator();
        GameModeInfo r3 = null;
    L7:
        if (r2.hasNext() == false) goto L20;
        GameModeInfo r4 = r2.next();
        if (r4 != null) goto L11;
    L15:
        if (r4 == null) goto L7;
        if (r3 != null) goto L7;
        if (r4.isAvail() == false) goto L7;
        r3 = r4;
        goto L7
    L11:
        if (r4.getId() != r6) goto L15;
        if (r4.isAvail() == false) goto L15;
        r1 = r4;
    L20:
        if (r1 != null) goto L22;
        return r3;
    L22:
        return r1;
    }

    public GameModeInfo findModeById(int r5) {
        List<GameModeInfo> r0 = this.modeList;
        if (r0 != null) goto L5;
        return null;
    L5:
        Iterator<GameModeInfo> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L13;
        GameModeInfo r2 = r1.next();
        if (r2 == null) goto L7;
        if (r2.getId() != r5) goto L7;
        return r2;
    L13:
        return null;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getImBgUrl() {
        return this.imBgUrl;
    }

    public String getMatchBgUrl() {
        return this.matchBgUrl;
    }

    public List<GameModeInfo> getModeList() {
        return this.modeList;
    }

    public void setBgColor(String r1) {
        this.bgColor = r1;
    }

    public void setImBgUrl(String r1) {
        this.imBgUrl = r1;
    }

    public void setMatchBgUrl(String r1) {
        this.matchBgUrl = r1;
    }

    public void setModeList(List<GameModeInfo> r1) {
        this.modeList = r1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.imBgUrl);
        r1.writeString(this.matchBgUrl);
        r1.writeString(this.bgColor);
        r1.writeTypedList(this.modeList);
    }
}
