package com.yy.game.gamemodule.teamgame.teammatch.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.TeamMatchGameGroupThemeConfig;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.group.i;
import com.yy.hiyo.game.base.ITeamMatchWindow;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbsTeamMatchWindow extends DefaultWindow implements ITeamMatchWindow {
    com.yy.game.gamemodule.teamgame.teammatch.module.b a;
    protected TeamMatchGameGroupThemeConfig b;

    public AbsTeamMatchWindow(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super(r1, r2, r3, r4);
        if ((r2 instanceof com.yy.game.gamemodule.teamgame.teammatch.module.b) == false) goto L5;
        this.a = (com.yy.game.gamemodule.teamgame.teammatch.module.b) r2;
    L5:
        setNeedFullScreen(true);
        this.b = (TeamMatchGameGroupThemeConfig) UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_MATCH_ROOM_GAME_GROUP_THEME);
    }

    public abstract boolean Ac();

    public abstract void Bc();

    public abstract void Cc();

    public abstract void Ec();

    public abstract void Fc();

    public abstract void Ic(String r1, boolean r2, Drawable r3);

    public abstract void Jc(String r1, String r2, int r3);

    public abstract void Kc(String r1, int r2);

    public abstract void Mc(String r1, String r2, int r3);

    public abstract void Nc();

    public abstract void Oc();

    public abstract void Sc();

    public abstract void Tc();

    public abstract void Uc();

    public abstract void Vc(List<UserInfoKS> r1);

    public abstract void Yc();

    public abstract void ad();

    public abstract void bd();

    public abstract void cd();

    public abstract void dd();

    public abstract void ed();

    public abstract void gd();

    public abstract int getPageType();

    public abstract void hd(String r1, long r2, long r4, boolean r6);

    public abstract void id(boolean r1);

    public abstract void setDefaultBarrages(List<String> r1);

    public abstract void setHasRulesEnter(boolean r1);

    public abstract void setHomeOwner(boolean r1);

    public abstract void setInviteCallback(IInviteCallback r1);

    public abstract void setInviteDatas(List<InviteItem> r1);

    public abstract void setInviteListTotalGone(boolean r1);

    public abstract void setMatchGuideShow(boolean r1);

    public abstract void setModeClickEnable(boolean r1);

    public abstract void setModeClickable(boolean r1);

    public abstract void setPlayCount(int r1);

    public abstract void setSeatUnready(int r1);

    public abstract void setWinCount(int r1);

    public abstract void tb(int r1, UserInfoKS r2);

    public abstract void uc(Context r1, int r2);

    public void wc(Context r8, String r9) {
        TeamMatchGameGroupThemeConfig r0 = this.b;
        if (r0 == null) goto L8;
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r10 = r0.a(r9);
        if (r10 == null) goto L9;
        View r4 = findViewById(R.id.entrance_icon);
        RecycleImageView r1 = (RecycleImageView) findViewById(R.id.entrance_title);
        i.a.b(r8, r10.getGame_group_entrance_icon(), r4, 51.0f, 48.0f);
        g.Q(r1, r10.getGame_group_entrance_title());
        return;
    L9:
        return;
    }

    public abstract void xc();
}
