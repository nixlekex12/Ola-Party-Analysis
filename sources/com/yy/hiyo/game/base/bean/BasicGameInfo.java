package com.yy.hiyo.game.base.bean;

import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BasicGameInfo {

    @NonNull
    public final GameDownloadInfo downloadInfo;
    public final GameInfoSource fromSource;
    public String gid;
    public long id;
    protected long minCompatibleVer;
    protected boolean moduleGray;
    protected String modulerMd5;
    protected String modulerUrl;
    protected String modulerVer;
    protected String modulerVerName;
    public final GamePatchInfo patchInfo;
    public int waitDownloadGames;

    public BasicGameInfo(GameInfoSource r2) {
        this.downloadInfo = new GameDownloadInfo();
        this.patchInfo = new GamePatchInfo();
        this.waitDownloadGames = -1;
        this.fromSource = r2;
    }

    public String getGid() {
        return this.gid;
    }

    public long getId() {
        return this.id;
    }

    public long getMinCompatibleVer() {
        return this.minCompatibleVer;
    }

    public String getModulerMd5() {
        return this.modulerMd5;
    }

    public String getModulerUrl() {
        return this.modulerUrl;
    }

    public String getModulerVer() {
        return this.modulerVer;
    }

    public String getModulerVerName() {
        return this.modulerVerName;
    }

    public boolean isModuleGray() {
        return this.moduleGray;
    }

    @Deprecated
    public void setModulerVer(String r4) {
        if (p1.k(r4, this.modulerVer) == false) goto L5;
        return;
    L5:
        m.l("GameInfo", "setModulerVer gameId: %s,  change version: %s, old version: %s", new Object[]{this.gid, r4, this.modulerVer});
        if (p1.C(r4) == false) goto L9;
        this.modulerVer = r4;
        return;
    }
}
