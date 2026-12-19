package com.yy.hiyo.game.base.bean;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class SameScreenDataItem {

    @SerializedName("gameVo")
    public SameScreenGameBean gameBean;
    public int showType;

    public SameScreenDataItem() {
    }

    @Nullable
    public GameInfo generateGameInfo() {
        if (this.gameBean != null) goto L6;
        return null;
    L6:
        return GameInfo.newBuilder(GameInfoSource.SAMESCEEN).gid(this.gameBean.id).gname(this.gameBean.name).desc(this.gameBean.desc).iconUrl(this.gameBean.iconUrl).screenDire(this.gameBean.screenDire).modulerUrl(this.gameBean.modulerUrl).modulerMd5(this.gameBean.modulerMd5).modulerVer(this.gameBean.modulerVer).modulerVerName(this.gameBean.modulerVerName).gameMode(this.gameBean.gameMode).gameType(this.gameBean.gameType).fixing(this.gameBean.fixing).defLang(this.gameBean.defLang).langList(this.gameBean.langList).isFull(this.gameBean.isFull).isWaitingOffline(this.gameBean.isWaitingOffline).isBetaTest(this.gameBean.isBetaTest).minSupportAppVersion(this.gameBean.minSupportApp).socketType(this.gameBean.socketType).moduleGray(this.gameBean.moduleGray).build();
    }

    public String getGameId() {
        SameScreenGameBean r0 = this.gameBean;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.id;
    }
}
