package com.yy.game.gamemodule.teamgame.teammatch.provider;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.TeamMultiGameConfigData;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.GamePlayCountBean;
import com.yy.hiyo.game.framework.bean.GameWinData;
import com.yy.hiyo.game.framework.bean.MultiModePlayBean;
import com.yy.hiyo.game.framework.bean.h;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k implements com.yy.game.gamemodule.teamgame.teammatch.services.b {
    String a;
    int b;
    com.yy.game.gamemodule.teamgame.teammatch.model.invite.b c;
    private int d;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.provider.a$a, reason: collision with other inner class name */
    class C0948a implements INetRespCallback<GameWinData> {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        C0948a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r1, Exception r2, int r3) {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r2, BaseResponseBean<GameWinData> r3, int r4) {
            if (r3.isSuccess() == false) goto L11;
            Map<String, GamePlayCountBean> r5 = GameDataModel.mGamePlayedMap;
            GamePlayCountBean r6 = r5.get(this.a);
            GameWinData r0 = r3.data;
            if (r0 != null) goto L7;
            return;
        L7:
            if (r6 != null) goto L9;
            GamePlayCountBean r7 = new GamePlayCountBean();
            r7.setGid(this.a);
            r7.setTotalCount(r3.data.getTotalCount());
            r7.setWinCount(r3.data.getWinCount());
            r5.put(this.a, r7);
            return;
        L9:
            r6.setTotalCount(r0.getTotalCount());
            r6.setWinCount(r3.data.getWinCount());
            return;
        }
    }

    class b implements INetRespCallback<GameWinData> {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        b(a r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r1, Exception r2, int r3) {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r4, BaseResponseBean<GameWinData> r5, int r6) {
            if (r5.isSuccess() == false) goto L25;
            Map<String, h> r7 = GameDataModel.mModePlayedMap;
            h r0 = r7.get(this.a);
            if (r5.data != null) goto L8;
            m.d("ModeGameDataProvider", "updataModeWinData RES = %s", new Object[]{r4});
            return;
        L8:
            if (r0 != null) goto L11;
            h r8 = new h();
            r8.b(this.a);
            ArrayList r1 = new ArrayList();
            MultiModePlayBean r2 = new MultiModePlayBean();
            r2.setMultiModeId(this.b);
            r2.setTotalCount(r5.data.getTotalCount());
            r2.setWinCount(r5.data.getWinCount());
            r1.add(r2);
            r8.c(r1);
            r7.put(this.a, r8);
            return;
        L11:
            if (r.f(r0.a()) == false) goto L13;
            ArrayList r9 = new ArrayList();
            MultiModePlayBean r10 = new MultiModePlayBean();
            r10.setMultiModeId(this.b);
            r10.setTotalCount(r5.data.getTotalCount());
            r10.setWinCount(r5.data.getWinCount());
            r9.add(r10);
            r0.c(r9);
            return;
        L13:
            Iterator<MultiModePlayBean> r11 = r0.a().iterator();
        L15:
            if (r11.hasNext() == false) goto L20;
            MultiModePlayBean r12 = r11.next();
            if (r12.getMultiModeId() != this.b) goto L15;
            r12.setTotalCount(r5.data.getTotalCount());
            r12.setWinCount(r5.data.getWinCount());
            return;
        L20:
            MultiModePlayBean r13 = new MultiModePlayBean();
            r13.setMultiModeId(this.b);
            r13.setTotalCount(r5.data.getTotalCount());
            r13.setWinCount(r5.data.getWinCount());
            r0.a().add(r13);
            return;
        }
    }

    public a(com.yy.framework.core.m r1, String r2, int r3, int r4) {
        super(r1);
        this.a = r2;
        this.d = r3;
        this.b = r4;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public boolean An(String r3) {
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r4 = uO(r3, this.b);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getBgurlninepatch() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public GamePlayCountBean Ap(String r3) {
        Map<String, GamePlayCountBean> r0 = GameDataModel.mGamePlayedMap;
        if (r0.get(r3) != null) goto L6;
        GamePlayCountBean r1 = new GamePlayCountBean();
        r1.setGid(r3);
        r0.put(r3, r1);
    L6:
        return r0.get(r3);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public GameModeInfo C2() {
        GameInfo r0 = l();
        if (r0 != null) goto L5;
        return null;
    L5:
        MultiModeInfo r1 = r0.getMultiModeInfo();
        if (r1 != null) goto L8;
        return null;
    L8:
        if (r1.getModeList() != null) goto L10;
        return null;
    L10:
        if (r1.getModeList().size() == 0) goto L19;
        GameModeInfo r2 = r1.findModeById(this.b);
        if (r2 == null) goto L15;
        return r2;
    L15:
        return r1.getModeList().get(0);
    L19:
        return null;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public String Cd(String r1) {
        TeamMultiGameConfigData.GameConfigItem r2 = tO(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getModeCenterGuide();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public com.yy.game.gamemodule.teamgame.teammatch.model.invite.b D5() {
        if (this.c != null) goto L6;
        this.c = com.yy.game.gamemodule.teamgame.teammatch.model.invite.b.f().g(vO()).h(wO()).k(zO()).j(yO()).i(xO()).f();
    L6:
        return this.c;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public Drawable DB() {
        int r0 = this.d;
        if (r0 > 0) goto L7;
        return new ColorDrawable(-16510942);
    L7:
        return x0.e(r0);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public boolean Jz(String r2) {
        TeamMultiGameConfigData.GameConfigItem r3 = tO(r2);
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.getGamebackbtnshow() == 1) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public void Sd(int r2) {
        if (r2 == this.b) goto L5;
        this.c = null;
    L5:
        this.b = r2;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public void To(String r4, int r5) {
        HashMap r0 = new HashMap();
        r0.put("gid", r4);
        r0.put("submode", String.valueOf(r5));
        HttpUtil.httpReq(UriProvider.u0, r0, 1, new b(this, r4, r5));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public void U9(String r4) {
        HashMap r0 = new HashMap();
        r0.put("gid", r4);
        r0.put("submode", String.valueOf(this.b));
        HttpUtil.httpReq(UriProvider.u0, r0, 1, new C0948a(this, r4));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public MultiModePlayBean X4(String r5, int r6) {
        Map<String, h> r0 = GameDataModel.mModePlayedMap;
        h r1 = r0.get(r5);
        if (r1 != null) goto L7;
        h r2 = new h();
        r2.b(r5);
        ArrayList r3 = new ArrayList();
        MultiModePlayBean r4 = new MultiModePlayBean();
        r4.setMultiModeId(r6);
        r3.add(r4);
        r2.c(r3);
        r0.put(r5, r2);
        return r4;
    L7:
        if (r.f(r1.a()) == false) goto L10;
        ArrayList r7 = new ArrayList();
        MultiModePlayBean r8 = new MultiModePlayBean();
        r8.setMultiModeId(r6);
        r7.add(r8);
        r1.c(r7);
        return r8;
    L10:
        Iterator<MultiModePlayBean> r9 = r1.a().iterator();
    L12:
        if (r9.hasNext() == false) goto L16;
        MultiModePlayBean r10 = r9.next();
        if (r10.getMultiModeId() != r6) goto L12;
        return r10;
    L16:
        MultiModePlayBean r11 = new MultiModePlayBean();
        r11.setMultiModeId(r6);
        r1.a().add(r11);
        return r11;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public boolean ec(String r3) {
        TeamMultiGameConfigData.GameConfigItem r4 = tO(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getGuideswitch() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public String js(String r2) {
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r3 = uO(r2, this.b);
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.getGuideurl();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public GameInfo l() {
        return ((i) getServiceManager().U(i.class)).getGameInfoByGid(this.a);
    }

    public TeamMultiGameConfigData.GameConfigItem tO(String r3) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_GAME_MULTI_CONFIG);
        if ((r0 instanceof TeamMultiGameConfigData) == true) goto L5;
        return null;
    L5:
        if (p1.G(r3) == true) goto L7;
        return null;
    L7:
        return ((TeamMultiGameConfigData) r0).getGame(r3);
    }

    public TeamMultiGameConfigData.GameConfigItem.TemplateListBean uO(String r4, int r5) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_GAME_MULTI_CONFIG);
        if ((r0 instanceof TeamMultiGameConfigData) == true) goto L5;
    L20:
        return null;
    L5:
        if (p1.G(r4) == false) goto L20;
        TeamMultiGameConfigData.GameConfigItem r6 = ((TeamMultiGameConfigData) r0).getGame(r4);
        if (r6 != null) goto L10;
        return null;
    L10:
        if (r6.getTemplateList() != null) goto L12;
        return null;
    L12:
        Iterator<TeamMultiGameConfigData.GameConfigItem.TemplateListBean> r1 = r6.getTemplateList().iterator();
    L14:
        if (r1.hasNext() == false) goto L19;
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r2 = r1.next();
        if (r2.getId() != r5) goto L14;
        return r2;
    L19:
        return r6.getTemplateList().get(0);
    }

    public String vO() {
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r0 = uO(this.a, this.b);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getSharecontent();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public String wK(String r3) {
        GameInfo r0 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r3);
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r4 = uO(r3, this.b);
        if (r4 == null) goto L11;
        if (r0 == null) goto L10;
        if (r0.getScreenDire() != 2) goto L10;
        return r4.getBgurlLandscape();
    L10:
        return r4.getBgurl();
    L11:
        return "";
    }

    public String wO() {
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r0 = uO(this.a, this.b);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getShareimage();
    }

    public String xO() {
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r0 = uO(this.a, this.b);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getSharesubtitle();
    }

    public String yO() {
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r0 = uO(this.a, this.b);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getSharetitle();
    }

    public String zO() {
        TeamMultiGameConfigData.GameConfigItem.TemplateListBean r0 = uO(this.a, this.b);
        if (r0 != null) goto L5;
        return "";
    L5:
        return t1.p(r0.getShareurl());
    }
}
