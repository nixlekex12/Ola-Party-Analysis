package com.yy.hiyo.gamelist.home.adapter.module.banner;

import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class BannerItemData extends AItemData {
    public String bannerUrl;
    public long flagId;
    public String gameUrl;
    public String jumpUri;
    public String name;

    public BannerItemData() {
    }

    @Nullable
    public GameInfo buildGameInfo() {
        if (p1.E(this.itemId) == false) goto L5;
    L17:
        return null;
    L5:
        if (p1.E(this.name) == true) goto L17;
        if (p1.E(this.jumpUri) == true) goto L17;
        if (p1.E(this.gameUrl) == true) goto L11;
    L18:
        ConcurrentHashMap r0 = new ConcurrentHashMap(1);     // Catch: Exception -> L15
        r0.put("jumpUri", this.jumpUri);     // Catch: Exception -> L15
        return GameInfo.newBuilder(GameInfoSource.HOME).gid(this.itemId).iconUrl(this.gameUrl).imIconUrl(this.bannerUrl).desc(this.name).ext(r0).gname(this.name).gameType(2).build();
    L15:
        e = move-exception;
        m.c("BannerItemData", "buildGameInfo error", e, new Object[0]);
        goto L17
    L11:
        if (p1.E(this.bannerUrl) == false) goto L18;
        goto L17
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20000;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
