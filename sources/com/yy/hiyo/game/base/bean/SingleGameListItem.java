package com.yy.hiyo.game.base.bean;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.game.base.GameDataBean;
import com.yy.hiyo.game.base.SingleGameExtInfo;

/* JADX INFO: loaded from: classes8.dex */
public class SingleGameListItem {

    @SerializedName("gameVo")
    public GameDataBean dataItem;
    private GameInfo gameInfo;
    public GamePlayInfo playInfo;
    public int showType;

    public SingleGameListItem() {
    }

    @Nullable
    public GameInfo generateGameInfo() {
        GameInfo r0 = this.gameInfo;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.dataItem == null) goto L19;
        GameInfo.Builder r1 = GameInfo.newBuilder(GameInfoSource.SINGLE).gid(this.dataItem.getId()).gname(this.dataItem.getTitle()).desc(this.dataItem.getDesc()).iconUrl(this.dataItem.getIconUrl()).screenDire(this.dataItem.getScreenDire()).rootTemplate(this.dataItem.getRoomTemplate()).modulerUrl(this.dataItem.getModulerUrl()).modulerMd5(this.dataItem.getModulerMd5()).modulerVer(this.dataItem.getModulerVer()).modulerVerName(this.dataItem.getModulerVerName()).gameMode(this.dataItem.getGameMode()).gameType(this.dataItem.getGameType());
        SingleGameExtInfo r2 = this.dataItem.singleGameExt;
        String r3 = "";
        if (r2 == null) goto L11;
        String r4 = r2.shareBGUrl;
        if (r4 == null) goto L11;
    L12:
        GameInfo.Builder r5 = r1.singleGameShareUrl(r4);
        SingleGameExtInfo r6 = this.dataItem.singleGameExt;
        if (r6 == null) goto L18;
        String r7 = r6.imBannerUrl;
        if (r7 == null) goto L18;
        r3 = r7;
    L18:
        GameInfo r8 = r5.singleGameIMBanner(r3).fixing(this.dataItem.isFixing()).defLang(this.dataItem.getDefLang()).langList(this.dataItem.getLangList()).isFull(this.dataItem.isFull()).isWaitingOffline(this.dataItem.isWaitingOffline()).isBetaTest(this.dataItem.isBetaTest()).socketType(this.dataItem.getSocketType()).isSupportQuickJoin(this.dataItem.isSupportQuickJoin()).moduleGray(this.dataItem.isModuleGray()).build();
    L20:
        this.gameInfo = r8;
        return r8;
    L11:
        r4 = "";
        goto L12
    L19:
        r8 = null;
        goto L20
    }

    public String getGameId() {
        GameDataBean r0 = this.dataItem;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.getId();
    }
}
