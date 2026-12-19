package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameMatchNotifyRes;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class MatchGameJsEvent implements JsEvent {
    private final com.yy.appbase.web.b a;

    @DontProguardClass
    static class MatchGameParam extends GameMatchNotifyRes {
        String activityId;
        String extra;
        String showResultMode;

        private MatchGameParam(GameMatchNotifyRes.Builder r1) {
            super(r1);
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ MatchGameJsEvent c;

        a(MatchGameJsEvent r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            MatchGameJsEvent.a(this.c, this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ MatchGameParam a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ Map c;
        final /* synthetic */ MatchGameJsEvent d;

        b(MatchGameJsEvent r1, MatchGameParam r2, GameInfo r3, Map r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.game.service.bean.pkgame.a r0 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_H5);
            r0.setGameUrl(this.a.getResource().getUrl());
            r0.setGameInfo(this.b);
            r0.setPlayerSessionId(this.a.getResource().getRoomid());
            r0.addAllExtendValue(this.c);
            com.yy.appbase.service.g0 r1 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
            UserInfoKS r2 = r1.u3(this.a.getUid());
            if (com.yy.base.utils.r.e(this.a.getNick()) == true) goto L6;
            r2.setValue("nick", this.a.getNick());
        L6:
            if (this.a.getSex() == (-1)) goto L9;
            r2.setValue("sex", Integer.valueOf((int) this.a.getSex()));
        L9:
            if (com.yy.base.utils.r.e(this.a.getAvatarUrl()) == true) goto L11;
            r2.setValue("avatar", this.a.getAvatarUrl());
        L11:
            UserInfoKS r3 = r1.u3(com.yy.appbase.account.b.n());
            r0.updateUserInfo(r2.uid, r2);
            r0.updateUserInfo(r3.uid, r3);
            ((com.yy.hiyo.game.service.f) MatchGameJsEvent.b(this.d).getService().U(com.yy.hiyo.game.service.f.class)).Yx(this.b, r0);
        }
    }

    MatchGameJsEvent(@NonNull com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(MatchGameJsEvent r0, String r1, IJsEventCallback r2) {
        r0.c(r1, r2);
    }

    static /* synthetic */ com.yy.appbase.web.b b(MatchGameJsEvent r0) {
        return r0.a;
    }

    private void c(@NonNull String r5, @Nullable IJsEventCallback r6) {
        MatchGameParam r7 = (MatchGameParam) com.yy.base.utils.json.a.j(r5, MatchGameParam.class);
        if (r7 == null) goto L13;
        GameInfo r0 = ((com.yy.hiyo.game.service.i) this.a.getService().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7.getGameId());
        if (r0 != null) goto L10;
        String r1 = r7.getGameId();
        String r8 = r7.activityId;
        int r2 = 3;
    L7:
        d(r6, r1, r8, r2);
        return;
    L10:
        if (((IGameService) this.a.getService().U(IGameService.class)).ry(r0) == true) goto L12;
        r1 = r7.getGameId();
        r8 = r7.activityId;
        r2 = 2;
        goto L7
    L12:
        d(r6, r7.getGameId(), r7.activityId, 1);
        HashMap r9 = new HashMap();
        r9.put("key_activity", r7.activityId);
        r9.put("key_show_result_mode", r7.showResultMode);
        r9.put("extend_from_h5", r7.extra);
        com.yy.base.taskexecutor.u.W(new b(this, r7, r0, r9));
        return;
    L13:
        if (r6 == null) goto L17;
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    private void d(@Nullable IJsEventCallback r3, String r4, String r5, int r6) {
        if (r3 == null) goto L8;
        BaseJsParam.DataBuilder r7 = BaseJsParam.builder().put("gameId", r4).put("result", Integer.valueOf(r6));
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r7.put("activityId", r5);
    L6:
        r3.callJs(r7.build());
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("MatchGameJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.j;
    }
}
