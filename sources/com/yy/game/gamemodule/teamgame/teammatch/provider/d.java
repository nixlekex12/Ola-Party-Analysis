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
import com.yy.appbase.unifyconfig.config.pb;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.GamePlayCountBean;
import com.yy.hiyo.game.framework.bean.GameWinData;
import com.yy.hiyo.game.framework.bean.MultiModePlayBean;
import com.yy.hiyo.game.service.i;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d extends k implements com.yy.game.gamemodule.teamgame.teammatch.services.b {
    String a;
    com.yy.game.gamemodule.teamgame.teammatch.model.invite.b b;
    private int c;

    class a implements INetRespCallback<GameWinData> {
        final /* synthetic */ String a;
        final /* synthetic */ d b;

        a(d r1, String r2) {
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
            if (r3.isSuccess() == false) goto L12;
            Map<String, GamePlayCountBean> r5 = GameDataModel.mGamePlayedMap;
            GamePlayCountBean r6 = r5.get(this.a);
            GameWinData r0 = r3.data;
            if (r0 != null) goto L8;
            m.d("TeamGameDataModel", "组队游戏获取游戏战绩数据为空", new Object[0]);
            return;
        L8:
            if (r6 != null) goto L10;
            GamePlayCountBean r7 = new GamePlayCountBean();
            r7.setGid(this.a);
            r7.setTotalCount(r3.data.getTotalCount());
            r7.setWinCount(r3.data.getWinCount());
            r5.put(this.a, r7);
            return;
        L10:
            r6.setTotalCount(r0.getTotalCount());
            r6.setWinCount(r3.data.getWinCount());
            return;
        }
    }

    public d(com.yy.framework.core.m r1, String r2) {
        super(r1);
        this.c = -1;
        this.a = r2;
    }

    public d(com.yy.framework.core.m r1, String r2, int r3) {
        super(r1);
        this.a = r2;
        this.c = r3;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public boolean An(String r1) {
        pb.a r2 = tO(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return r2.c();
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
        return null;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public String Cd(String r1) {
        return null;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public com.yy.game.gamemodule.teamgame.teammatch.model.invite.b D5() {
        if (this.b != null) goto L6;
        this.b = com.yy.game.gamemodule.teamgame.teammatch.model.invite.b.f().g(uO()).h(vO()).k(yO()).j(xO()).i(wO()).f();
    L6:
        return this.b;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public Drawable DB() {
        int r0 = this.c;
        if (r0 > 0) goto L7;
        return new ColorDrawable(-16510942);
    L7:
        return x0.e(r0);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public boolean Jz(String r1) {
        pb.a r2 = tO(r1);
        if (r2 != null) goto L5;
        return true;
    L5:
        return r2.k();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public void Sd(int r1) {
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public void To(String r1, int r2) {
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public void U9(String r4) {
        HashMap r0 = new HashMap();
        r0.put("gid", r4);
        HttpUtil.httpReq(UriProvider.u0, r0, 1, new a(this, r4));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public MultiModePlayBean X4(String r1, int r2) {
        return null;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public boolean ec(String r1) {
        pb.a r2 = tO(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return r2.d();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public String js(String r1) {
        pb.a r2 = tO(r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.e();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public GameInfo l() {
        return ((i) getServiceManager().U(i.class)).getGameInfoByGid(this.a);
    }

    public pb.a tO(String r3) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_GAME_CONFIG);
        if ((r0 instanceof pb) == true) goto L5;
        return null;
    L5:
        if (p1.G(r3) == true) goto L7;
        return null;
    L7:
        return ((pb) r0).a(r3);
    }

    public String uO() {
        pb.a r0 = tO(this.a);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.f();
    }

    public String vO() {
        pb.a r0 = tO(this.a);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.g();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.b
    public String wK(String r3) {
        GameInfo r0 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r3);
        pb.a r4 = tO(r3);
        if (r4 == null) goto L11;
        if (r0 == null) goto L10;
        if (r0.getScreenDire() != 2) goto L10;
        return r4.b();
    L10:
        return r4.a();
    L11:
        return "";
    }

    public String wO() {
        pb.a r0 = tO(this.a);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.h();
    }

    public String xO() {
        pb.a r0 = tO(this.a);
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.i();
    }

    public String yO() {
        pb.a r0 = tO(this.a);
        if (r0 != null) goto L5;
        return "";
    L5:
        return t1.p(r0.j());
    }
}
