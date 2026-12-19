package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.teamgame.utils.GameModeSP;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class m implements JsEvent {
    private final JsMethod a;
    private final com.yy.appbase.web.b b;
    private final boolean c;
    private IWebBusinessHandler d;
    private d f;
    private GameModel g;
    private WebBusinessHandlerCallback h;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ m c;

        a(m r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.a(this.c, this.a, this.b);
        }
    }

    class b extends WebBusinessHandlerCallback {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onWebViewDestroy() {
            super.onWebViewDestroy();
            com.yy.base.logger.m.l("DownloadGameJsEvent", "onWebViewDestroy", new Object[0]);
            if (m.b(this.a) != null) goto L5;
        L7:
            m.d(this.a, null);
            if (m.f(this.a) == null) goto L10;
            m.f(this.a).addWebViewListener(null);
        L10:
            m.g(this.a, null);
            m.h(this.a, null);
            return;
        L5:
            if (m.b(this.a).getGameInfo() == null) goto L7;
            m r0 = this.a;
            m.e(r0, m.b(r0).getGameInfo().downloadInfo);
            goto L7
        }
    }

    class c implements Runnable {
        final /* synthetic */ GameModel a;
        final /* synthetic */ m b;

        c(m r1, GameModel r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.getGameInfo() != null) goto L5;
            return;
        L5:
            switch(this.a.getGameInfo().getGameMode()) {
                case 1: goto L12;
                case 2: goto L11;
                case 3: goto L10;
                case 4: goto L9;
                case 5: goto L12;
                case 6: goto L8;
                case 7: goto L12;
                case 8: goto L6;
                case 9: goto L7;
                default: goto L6;
            };
        L6:
            com.yy.base.logger.m.d("DownloadGameJsEvent", "unknown game mode %d", new Object[]{this.a});
            return;
        L7:
            m.c(this.b, this.a);
            return;
        L8:
            m.m(this.b, this.a);
            return;
        L9:
            m.l(this.b, this.a);
            return;
        L10:
            m.j(this.b, this.a);
            return;
        L11:
            m.k(this.b, this.a);
            return;
        L12:
            m.i(this.b, this.a);
        }
    }

    static class d {

        @SerializedName("oldMethod")
        String a;

        @SerializedName("gameId")
        String b;

        @SerializedName("gameModel")
        int c;

        @SerializedName("showResultMode")
        String d;

        @SerializedName("activityId")
        String e;

        @SerializedName("extra")
        String f;

        @SerializedName("multiModelId")
        int g;

        @SerializedName("extend")
        Map<String, Object> h;

        @SerializedName("payload")
        String i;

        @SerializedName("openGameSource")
        String j;

        @SerializedName("coinGrade")
        int k;

        @SerializedName("first_ent_type")
        int l;

        @SerializedName("second_ent_type")
        int m;

        @SerializedName("third_ent_type")
        int n;

        @SerializedName("comment_field")
        String o;

        d() {
            this.a = "";
            this.b = "";
            this.d = "";
            this.e = "";
            this.f = "";
            this.h = new HashMap();
            this.i = "";
            this.j = "";
            this.k = 0;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.o = "";
        }
    }

    m(@NonNull JsMethod r2, boolean r3, @NonNull com.yy.appbase.web.b r4) {
        this.h = new b(this);
        this.a = r2;
        this.b = r4;
        this.c = r3;
    }

    private void A(GameModel r4) {
        if (r4 == null) goto L17;
        if (r4.getGameInfo() == null) goto L17;
        int r0 = GameModeSP.getGameSelectedMode(r4.getGameInfo().gid);
        d r1 = this.f;
        if (r1 == null) goto L11;
        int r2 = r1.g;
        if (r2 == 0) goto L11;
        r0 = r2;
    L11:
        com.yy.hiyo.game.service.bean.l r3 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_HOME);
        if (r4.getExt() == null) goto L14;
        r3.addAllExtendValue(r4.getExt());
    L14:
        r3.setGameInfo(r4.getGameInfo());
        r3.x(r0);
        r3.addExtendValue("first_ent_type", Integer.valueOf(this.f.l));
        r3.addExtendValue("second_ent_type", Integer.valueOf(this.f.m));
        r3.addExtendValue("third_ent_type", Integer.valueOf(this.f.n));
        r3.addExtendValue("comment_field", this.f.o);
        ((com.yy.hiyo.game.service.f) this.b.getService().U(com.yy.hiyo.game.service.f.class)).jf(r4.getGameInfo(), r3);
        return;
    L17:
        if (com.yy.base.g.f == true) goto L20;
        return;
    L20:
        throw new IllegalArgumentException("game info can not be null.");
    }

    private void B(GameModel r4) {
        com.yy.hiyo.game.service.bean.j r0 = new com.yy.hiyo.game.service.bean.j(GameContextDef$JoinFrom.FROM_H5);
        if (r4.getExt() == null) goto L5;
        r0.addAllExtendValue(r4.getExt());
    L5:
        r0.setGameInfo(r4.getGameInfo());
        r0.addExtendValue("first_ent_type", Integer.valueOf(this.f.l));
        r0.addExtendValue("second_ent_type", Integer.valueOf(this.f.m));
        r0.addExtendValue("third_ent_type", Integer.valueOf(this.f.n));
        r0.addExtendValue("comment_field", this.f.o);
        ((com.yy.hiyo.game.service.f) this.b.getService().U(com.yy.hiyo.game.service.f.class)).Yx(r4.getGameInfo(), r0);
    }

    private void C(GameDownloadInfo r1) {
        if (r1 == null) goto L5;
        com.yy.base.event.kvo.a.e(r1, this);
        return;
    }

    private void D(GameDownloadInfo r4) {
        float r0 = r4.getProgress() / (r4.getTotalBytes() * 1.0f);
        if (this.d == null) goto L11;
        BaseJsParam.DataBuilder r5 = BaseJsParam.builder().put("gameId", r4.gameId).put("progress", String.valueOf(r0));
        d r1 = this.f;
        if (r1 != null) goto L7;
    L9:
        this.d.loadNotifyJs(com.yy.appbase.web.h.f.notifyName(), r5.build().toJson());
        this.d.loadPureJs(p1.p("callWebviewMethod('updateProgress', '%s')", new Object[]{String.valueOf(r0)}));
        return;
    L7:
        if (TextUtils.isEmpty(r1.e) == true) goto L9;
        r5.put("activityId", this.f.e);
        goto L9
    }

    static /* synthetic */ void a(m r0, String r1, IJsEventCallback r2) {
        r0.q(r1, r2);
    }

    static /* synthetic */ GameModel b(m r0) {
        return r0.g;
    }

    static /* synthetic */ void c(m r0, GameModel r1) {
        r0.B(r1);
    }

    static /* synthetic */ GameModel d(m r0, GameModel r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void e(m r0, GameDownloadInfo r1) {
        r0.C(r1);
    }

    static /* synthetic */ IWebBusinessHandler f(m r0) {
        return r0.d;
    }

    static /* synthetic */ IWebBusinessHandler g(m r0, IWebBusinessHandler r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ d h(m r0, d r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ void i(m r0, GameModel r1) {
        r0.y(r1);
    }

    static /* synthetic */ void j(m r0, GameModel r1) {
        r0.w(r1);
    }

    static /* synthetic */ void k(m r0, GameModel r1) {
        r0.z(r1);
    }

    static /* synthetic */ void l(m r0, GameModel r1) {
        r0.A(r1);
    }

    static /* synthetic */ void m(m r0, GameModel r1) {
        r0.x(r1);
    }

    private void n(Map<String, Object> r9, GameModel.Builder r10, String r11) {
        if (r9 == null) goto L19;
        String r1 = (String) r9.get("mpl_id");
        Double r3 = (Double) r9.get("mpl_playType");
        Double r5 = (Double) r9.get("mpl_award_type");
        Double r12 = (Double) r9.get("mpl_award_cost");
        if (p1.G(r1) == false) goto L6;
        r10.addExt("mpl_id", r1);
    L6:
        if (r3 == null) goto L8;
        r10.addExt("mpl_playType", Integer.valueOf(r3.intValue()));
    L8:
        if (r12 == null) goto L10;
        r10.addExt("mpl_award_cost", Integer.valueOf(r12.intValue()));
    L10:
        if (r5 == null) goto L12;
        r10.addExt("mpl_award_type", Integer.valueOf(r5.intValue()));
    L12:
        r10.addExt("mpl_game_id", this.f.b);
        if (p1.G(r11) == true) goto L15;
        return;
    L15:
        if (p1.G(r1) == false) goto L21;
        if (r3 == null) goto L22;
        r(r11, r1, r3.intValue());
        return;
    L22:
        return;
    L21:
        return;
    }

    private void o(GameInfo r3) {
        com.yy.base.event.kvo.a.c(r3.downloadInfo, this);
        ((IGameService) this.b.getService().U(IGameService.class)).Wf(r3, GameDownloadInfo.DownloadType.no_pause);
    }

    private void p(d r7, @Nullable IJsEventCallback r8) {
        this.f = r7;
        GameInfo r0 = ((com.yy.hiyo.game.service.i) this.b.getService().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7.b);
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("DownloadGameJsEvent", "startGame can not found game info with gameId: %s", new Object[]{r7.b});
        v(r8, r7.b, r7.e, 3);
        return;
    L6:
        HashMap r2 = new HashMap();
        if ("nativeStartGame".equals(r7.a) == true) goto L9;
    L13:
        r2.put("key_show_result_mode", r7.d);
        String r3 = r7.e;
    L14:
        r2.put("key_activity", r3);
        if (TextUtils.isEmpty(r7.i) == true) goto L18;
        r2.put("js_paylod", r7.i);
    L18:
        if (TextUtils.isEmpty(r7.f) == true) goto L20;
        r2.put("extend_from_h5", r7.f);
    L20:
        r2.put("h5_detail", r7.j);
        r2.put("game_from", GameContextDef$GameFrom.ACTIVITY_PAGE_GAME.getId());
        GameModel.Builder r4 = GameModel.newBuilder().gameInfo(r0).ext(r2);
        n(r7.h, r4, r0.gid);
        boolean r5 = t(r7);
        GameModel r6 = r4.build();
        if (((IGameService) this.b.getService().U(IGameService.class)).ry(r0) == true) goto L26;
        if (r5 == true) goto L26;
        v(r8, r7.b, r7.e, 2);
        this.g = r6;
        o(r0);
        return;
    L26:
        v(r8, r7.b, r7.e, 1);
        if (this.c == false) goto L30;
        s(r6);
        return;
    L30:
        return;
    L9:
        if (TextUtils.isEmpty(r7.d) == false) goto L13;
        if (TextUtils.isEmpty(r7.e) == false) goto L13;
        r2.put("key_show_result_mode", "2");
        r3 = "1";
        goto L14
    }

    private void q(String r4, @Nullable IJsEventCallback r5) {
        d r6 = (d) com.yy.base.utils.json.a.j(r4, d.class);
        if (r6 != null) goto L8;
        com.yy.base.logger.m.d("DownloadGameJsEvent", "startGameAsync parse param json failed", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "parse param json failed"));
        return;
    L10:
        return;
    L8:
        p(r6, r5);
    }

    private void s(@Nonnull GameModel r2) {
        com.yy.base.taskexecutor.u.W(new c(this, r2));
    }

    private boolean t(d r6) {
        com.yy.base.logger.m.l("DownloadGameJsEvent", "isPkEvent payload: %s", new Object[]{r6.i});
        if (com.yy.base.utils.r.e(r6.i) == false) goto L10;
        return false;
    L10:
        return "platform".equals(new JSONObject(r6.i).optString("src", ""));
    L7:
        e = move-exception;
        com.yy.base.logger.m.w("DownloadGameJsEvent", "isPkEvent JSONException: %s", new Object[]{e.getMessage()});
        return false;
    }

    private void u(String r3, int r4, String r5) {
        if (this.d == null) goto L11;
        BaseJsParam.DataBuilder r6 = BaseJsParam.builder().put("gameId", r3);
        d r0 = this.f;
        if (r0 != null) goto L7;
    L9:
        r6.put("status", Integer.valueOf(r4)).put(RemoteMessageConst.MessageBody.MSG, r5);
        this.d.loadNotifyJs(com.yy.appbase.web.h.e.notifyName(), r6.jsonData());
        return;
    L7:
        if (TextUtils.isEmpty(r0.e) == true) goto L9;
        r6.put("activityId", this.f.e);
        goto L9
    }

    private void v(@Nullable IJsEventCallback r3, String r4, String r5, int r6) {
        if (r3 == null) goto L8;
        BaseJsParam.DataBuilder r7 = BaseJsParam.builder().put("gameId", r4).put("result", Integer.valueOf(r6));
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r7.put("activityId", r5);
    L6:
        r3.callJs(r7.build());
        return;
    }

    private void w(GameModel r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.getGameInfo() == null) goto L16;
        GameContextDef$JoinFrom r1 = GameContextDef$JoinFrom.FROM_H5;
        com.yy.hiyo.game.service.bean.singlegame.a r2 = new com.yy.hiyo.game.service.bean.singlegame.a.b(r1).e("").d();
        r2.addAllExtendValue(r6.getExt());
        r2.addExtendValue("first_ent_type", Integer.valueOf(this.f.l));
        r2.addExtendValue("second_ent_type", Integer.valueOf(this.f.m));
        r2.addExtendValue("third_ent_type", Integer.valueOf(this.f.n));
        r2.addExtendValue("comment_field", this.f.o);
        Map<String, Object> r3 = this.f.h;
        if (r3 != null) goto L10;
    L12:
        ((com.yy.hiyo.game.service.f) this.b.getService().U(com.yy.hiyo.game.service.f.class)).Yx(r6.getGameInfo(), r2);
        return;
    L10:
        if (r3.get("mpl_id") == null) goto L12;
        com.yy.hiyo.game.service.bean.k r4 = new com.yy.hiyo.game.service.bean.k(r1);
        r4.addAllExtendValue(r6.getExt());
        ((com.yy.hiyo.game.service.f) this.b.getService().U(com.yy.hiyo.game.service.f.class)).l6(r4, 3);
        return;
    }

    private void x(GameModel r4) {
        if (r4 == null) goto L12;
        if (r4.getGameInfo() == null) goto L12;
        IndieGamePlayContext r0 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_H5).roomId("").payload("").build();
        if (r4.getExt() == null) goto L9;
        r0.addAllExtendValue(r4.getExt());
    L9:
        r0.addExtendValue("first_ent_type", Integer.valueOf(this.f.l));
        r0.addExtendValue("second_ent_type", Integer.valueOf(this.f.m));
        r0.addExtendValue("third_ent_type", Integer.valueOf(this.f.n));
        r0.addExtendValue("comment_field", this.f.o);
        ((com.yy.hiyo.game.service.f) this.b.getService().U(com.yy.hiyo.game.service.f.class)).Yx(r4.getGameInfo(), r0);
        return;
    L12:
        if (com.yy.base.g.f == true) goto L15;
        return;
    L15:
        throw new IllegalArgumentException("game info can not be null.");
    }

    private void y(GameModel r5) {
        if (r5 != null) goto L19;
        com.yy.base.logger.m.d("DownloadGameJsEvent", "startPk gameModel == null", new Object[0]);
        return;
    L19:
        com.yy.hiyo.game.service.bean.i r1 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_H5);     // Catch: Exception -> L16
        d r2 = this.f;     // Catch: Exception -> L16
        if (r2 == null) goto L12;
        if (r2.k <= 0) goto L12;
        r1.addExtendValue("coin_grade", ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(this.f.k));     // Catch: Exception -> L16
    L12:
        if (r5.getExt() == null) goto L14;
        r1.addAllExtendValue(r5.getExt());     // Catch: Exception -> L16
    L14:
        r1.addExtendValue("first_ent_type", Integer.valueOf(this.f.l));     // Catch: Exception -> L16
        r1.addExtendValue("second_ent_type", Integer.valueOf(this.f.m));     // Catch: Exception -> L16
        r1.addExtendValue("third_ent_type", Integer.valueOf(this.f.n));     // Catch: Exception -> L16
        r1.addExtendValue("comment_field", this.f.o);     // Catch: Exception -> L16
        ((com.yy.hiyo.game.service.f) this.b.getService().U(com.yy.hiyo.game.service.f.class)).R6(r5.getGameInfo(), r1, null);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("DownloadGameJsEvent", e);
    }

    private void z(GameModel r4) {
        if (r4 == null) goto L12;
        if (r4.getGameInfo() == null) goto L12;
        com.yy.hiyo.game.service.bean.o r0 = new com.yy.hiyo.game.service.bean.o(GameContextDef$JoinFrom.FROM_H5);
        if (r4.getExt() == null) goto L9;
        r0.addAllExtendValue(r4.getExt());
    L9:
        r0.addExtendValue("first_ent_type", Integer.valueOf(this.f.l));
        r0.addExtendValue("second_ent_type", Integer.valueOf(this.f.m));
        r0.addExtendValue("third_ent_type", Integer.valueOf(this.f.n));
        r0.addExtendValue("comment_field", this.f.o);
        ((com.yy.hiyo.game.service.f) this.b.getService().U(com.yy.hiyo.game.service.f.class)).Yx(r4.getGameInfo(), r0);
        return;
    L12:
        if (com.yy.base.g.f == true) goto L15;
        return;
    L15:
        throw new IllegalArgumentException("game info can not be null.");
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("DownloadGameJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        this.d = r3;
        r3.addWebViewListener(this.h);
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return this.a;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 2)
    public void onState(com.yy.base.event.kvo.b r7) {
        GameDownloadInfo r8 = (GameDownloadInfo) r7.t();
        com.yy.base.logger.m.o();
        if (r8.getState() != GameDownloadInfo.DownloadState.download_finish) goto L15;
        GameModel r0 = this.g;
        if (r0 == null) goto L13;
        GameInfo r1 = r0.getGameInfo();
        if (this.c == false) goto L12;
        if (r1 == null) goto L12;
        if (p1.k(r8.gameId, r1.getGid()) == false) goto L12;
        s(this.g);
    L12:
        C(r8);
    L13:
        u(r8.gameId, r8.getState().getValue(), "");
        return;
    L15:
        if (r8.getState() != GameDownloadInfo.DownloadState.download_fail) goto L19;
        String r2 = p1.p("{\"errorCode\": %d, \"errorInfo\": %s}", new Object[]{Integer.valueOf(r8.downloadErrCode), r8.downloadErrInfo});
    L17:
        u(r8.gameId, r8.getState().getValue(), r2);
        return;
    L19:
        if (r8.getState() != GameDownloadInfo.DownloadState.downloading) goto L23;
        r2 = p1.p("{\"totalSize\": %d, \"curSize\": %d}", new Object[]{Long.valueOf(r8.getTotalBytes()), Long.valueOf(r8.getProgress())});
        goto L17
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 2)
    public void onUpdateProgress(com.yy.base.event.kvo.b r6) {
        GameDownloadInfo r7 = (GameDownloadInfo) r6.t();
        com.yy.base.logger.m.o();
        if (r7.getState() == GameDownloadInfo.DownloadState.downloading) goto L5;
        return;
    L5:
        if (r7.downloadType != GameDownloadInfo.DownloadType.silent) goto L7;
        return;
    L7:
        if (r7.getTotalBytes() == 0) goto L13;
        u(r7.gameId, r7.getState().getValue(), p1.p("{\"totalSize\": %d, \"curSize\": %d}", new Object[]{Long.valueOf(r7.getTotalBytes()), Long.valueOf(r7.getProgress())}));
        D(r7);
        return;
    }

    void r(String r4, String r5, int r6) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033843").p("function_id", "game_in_up").p("gid", r4).p("game_round_id", r5).p("gid_type", String.valueOf(r6)));
    }
}
