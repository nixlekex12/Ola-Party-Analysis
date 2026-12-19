package com.yy.game.gamemodule.simplegame.single.list;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.hiyo.grace.v1;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.appbase.deeplink.data.SingleGameLinkParam;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleBullet;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleBulletList;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleInfo;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddlePageInfo;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameReliveInfo;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameResultData;
import com.yy.hiyo.game.base.GameDataBean;
import com.yy.hiyo.game.base.SingleGameExtInfo;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.bean.SingleGameListItem;
import com.yy.hiyo.game.base.singlegame.SingleGamePref;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.share.base.p;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.webwindow.IWebViewWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class d extends com.yy.framework.core.l implements com.yy.game.gamemodule.simplegame.single.list.callback.a, com.yy.hiyo.share.base.f {
    private Context a;
    private SingleGameListWindow b;
    private Map<String, SingleGameListItem> c;
    private Map<String, SingleGameMiddleInfo> d;
    private List<SingleGameMiddleInfo> f;
    private List<String> g;
    private Map<String, Float> h;
    private List<String> i;
    private List<GameInfo> j;
    private String k;
    private boolean l;
    private AbstractWindow m;
    private boolean n;
    private boolean o;
    private Message p;
    private Map<String, String> q;
    private long r;
    private List<SingleGameMiddleBullet> s;
    private com.yy.game.gamemodule.simplegame.single.list.request.b t;
    private String u;
    private SingleGameMiddleInfo v;

    class a implements p {
        final /* synthetic */ String a;
        final /* synthetic */ d b;

        a(d r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.base.p
        public void a(int r4) {
            d.FO(this.b, this.a, r4, true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
            return;
        }
    }

    class c implements INetRespCallback<SingleGameMiddlePageInfo> {
        final /* synthetic */ d a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20027427").p("function_id", "2").p("event_time", String.valueOf(System.currentTimeMillis())).p("error_code", "0").p("game_type", "1");
                com.yy.base.logger.m.l("SingleGameListController", com.yy.base.utils.json.a.o(r0), new Object[0]);
                com.yy.yylite.commonbase.hiido.i.O(r0);
            }
        }

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r3, Exception r4, int r5) {
            com.yy.base.logger.m.d("SingleGameListController", "requestMiddlePageInfo onError", new Object[0]);
            if (r4 == null) goto L6;
            com.yy.base.logger.m.d("SingleGameListController", "requestMiddlePageInfo onError: %s", new Object[]{r4.toString()});
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r4, BaseResponseBean<SingleGameMiddlePageInfo> r5, int r6) {
            com.yy.base.logger.m.l("SingleGameListController", "requestMiddlePageInfo onResponse %s", new Object[]{r4});
            if (r5 != null) goto L5;
        L21:
            Object[] r7 = new Object[1];
            if (r5 != null) goto L24;
            String r8 = "res == null";
        L25:
            r7[0] = r8;
            com.yy.base.logger.m.d("SingleGameListController", "requestMiddlePageInfo onResponse msg: %s", r7);
            return;
        L24:
            r8 = r5.message;
            goto L25
        L5:
            if (r5.isSuccess() == false) goto L21;
            SingleGameMiddlePageInfo r9 = r5.data;
            if (r9 == null) goto L20;
            List<SingleGameMiddleInfo> r10 = r9.gameMiddleInfos;
            if (r10 != null) goto L11;
            return;
        L11:
            GameInfoModuleData r11 = (GameInfoModuleData) com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class);
            Iterator<SingleGameMiddleInfo> r12 = r10.iterator();
        L13:
            if (r12.hasNext() == false) goto L19;
            SingleGameMiddleInfo r0 = r12.next();
            if (r0 == null) goto L13;
            if (TextUtils.isEmpty(r0.gameId) == true) goto L13;
            SingleGameMiddlePageInfo r1 = r5.data;
            r0.biggerRank = r1.biggerRank;
            r0.ranklimit = r1.ranklimit;
            d.GO(this.a).put(r0.gameId, r0);
            r11.updateSingleGameBestScore(new com.yy.hiyo.game.kvomodule.d(r0.gameId, r0.historyBest));
            goto L13
        L19:
            u.q(new a(this));
            d.HO(this.a);
            return;
        L20:
            com.yy.base.logger.m.d("SingleGameListController", "requestMiddlePageInfo onResponse res data is null", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.list.d$d, reason: collision with other inner class name */
    class C0921d implements INetRespCallback<SingleGameMiddleBulletList> {
        final /* synthetic */ d a;

        C0921d(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r3, Exception r4, int r5) {
            com.yy.base.logger.m.d("SingleGameListController", "requestBarrageInfo onError", new Object[0]);
            if (r4 == null) goto L6;
            com.yy.base.logger.m.d("SingleGameListController", "requestBarrageInfo onError: %s", new Object[]{r4.toString()});
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r4, BaseResponseBean<SingleGameMiddleBulletList> r5, int r6) {
            com.yy.base.logger.m.l("SingleGameListController", "requestBarrageInfo onResponse %s", new Object[]{r4});
            if (r5 != null) goto L5;
        L10:
            Object[] r7 = new Object[1];
            if (r5 != null) goto L13;
            String r8 = "res == null";
        L14:
            r7[0] = r8;
            com.yy.base.logger.m.d("SingleGameListController", "requestBarrageInfo onResponse msg: %s", r7);
            return;
        L13:
            r8 = r5.message;
            goto L14
        L5:
            if (r5.isSuccess() == false) goto L10;
            SingleGameMiddleBulletList r9 = r5.data;
            if (r9 == null) goto L9;
            d.vO(this.a, r9.bullets);
            d.wO(this.a, System.currentTimeMillis());
            return;
        L9:
            com.yy.base.logger.m.d("SingleGameListController", "requestBarrageInfo onResponse res data is null", new Object[0]);
        }
    }

    class e implements t {
        final /* synthetic */ List a;
        final /* synthetic */ d b;

        e(d r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            com.yy.base.logger.m.d("SingleGameListController", "mapBulletData getUserInfo onError: %s, %d", new Object[]{r3, Long.valueOf(r4)});
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r12) {
            if (r12 != null) goto L4;
            return;
        L4:
            if (r12.isEmpty() == true) goto L30;
            int r0 = r12.size();
            int r2 = 0;
        L7:
            if (r2 >= r0) goto L21;
            UserInfoKS r3 = r12.get(r2);
            if (r3 == null) goto L20;
            int r4 = this.a.size();
            int r5 = 0;
        L12:
            if (r5 >= r4) goto L20;
            SingleGameMiddleBullet r6 = (SingleGameMiddleBullet) this.a.get(r5);
            if (r6 == null) goto L19;
            if (r3.uid != r6.uid) goto L19;
            SingleGameMiddleBullet r7 = (SingleGameMiddleBullet) d.xO(this.b).get(r5);
            r7.avatar = r3.avatar;
            SingleGameMiddleBullet r8 = (SingleGameMiddleBullet) d.xO(this.b).get(r5);
            r8.nickName = r3.nick;
        L19:
            r5 = r5 + 1;
        L20:
            r2 = r2 + 1;
            goto L7
        L21:
            d r13 = this.b;
            d.yO(r13, d.xO(r13));
            return;
        }
    }

    class f implements com.yy.socialplatformbase.callback.k {
        final /* synthetic */ d a;

        f(d r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void a(ShareData r2) {
            d.zO(this.a, false);
            if (com.yy.base.logger.m.o() == true) goto L6;
            com.yy.base.logger.m.o();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void b(ShareData r1, Exception r2) {
            d.zO(this.a, false);
            if (com.yy.base.logger.m.o() == true) goto L6;
            com.yy.base.logger.m.o();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void c(ShareData r2) {
            d.zO(this.a, false);
            if (com.yy.base.logger.m.o() == true) goto L6;
            com.yy.base.logger.m.o();
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ d a;

        g(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.tO(this.a) == null) goto L6;
            d.uO(this.a).r(d.tO(this.a), true);
            return;
        }
    }

    class h implements com.yy.base.imageloader.g.d {
        final /* synthetic */ boolean a;
        final /* synthetic */ d b;

        h(d r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            if (r3 == null) goto L7;
            SingleGameMiddleInfo r0 = d.AO(this.b);
            r0.tempBgUrl = d.AO(this.b).bgUrl;
            d.AO(this.b).tempBitmap = r3;
            if (this.a == false) goto L8;
            d.AO(this.b).recycleTempBitmap();
            return;
        L8:
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    class i implements Runnable {
        final /* synthetic */ d a;

        i(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.SINGLE_GAME_SCROLL_TO_ENTRANCE;
            this.a.sendMessage(r0);
        }
    }

    class j implements Runnable {
        final /* synthetic */ d a;

        j(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("SingleGameListController", "refresh game record after 5 seconds.", new Object[0]);
            this.a.WO();
        }
    }

    class k implements Runnable {
        final /* synthetic */ SingleGameReliveInfo[] a;
        final /* synthetic */ String b;
        final /* synthetic */ d c;

        k(d r1, SingleGameReliveInfo[] r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a[0] = (SingleGameReliveInfo) com.yy.base.utils.json.a.j(this.b, SingleGameReliveInfo.class);
        }
    }

    class l implements Runnable {
        final /* synthetic */ SingleGameReliveInfo[] a;
        final /* synthetic */ d b;

        l(d r1, SingleGameReliveInfo[] r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleGameReliveInfo r0 = this.a[0];
            if (r0 != null) goto L5;
            return;
        L5:
            String r1 = r0.mGameId;
            if (TextUtils.isEmpty(r1) == false) goto L8;
            return;
        L8:
            com.yy.base.logger.m.l("SingleGameListController", "game call app share game id: %s", new Object[]{r1});
            this.b.PO(r1);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027257").p("event", "click").p("event_id", "app_revival"));
        }
    }

    class m implements Runnable {
        final /* synthetic */ Message a;
        final /* synthetic */ d b;

        m(d r1, Message r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.BO(this.b, this.a);
        }
    }

    class n implements com.yy.game.gamemodule.simplegame.single.list.request.a {
        final /* synthetic */ d a;

        n(d r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.simplegame.single.list.request.a
        public void a() {
            this.a.WO();
        }

        @Override // com.yy.game.gamemodule.simplegame.single.list.request.a
        public void onError(Exception r1) {
        }

        @Override // com.yy.game.gamemodule.simplegame.single.list.request.a
        public void onSuccess(List<SingleGameListItem> r2) {
            d.CO(this.a, r2);
            d.DO(this.a, r2);
            d.EO(this.a, r2);
        }
    }

    class o implements p {
        final /* synthetic */ String a;
        final /* synthetic */ d b;

        o(d r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.base.p
        public void a(int r4) {
            d.FO(this.b, this.a, r4, false);
        }
    }

    public d(com.yy.framework.core.m r4) {
        super(r4);
        this.d = new HashMap();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new HashMap();
        this.k = "";
        this.n = false;
        this.o = false;
        this.r = 0;
        this.s = new ArrayList();
        this.u = "";
        this.a = r4.getContext();
        XO();
        TF();
    }

    static /* synthetic */ SingleGameMiddleInfo AO(d r0) {
        return r0.v;
    }

    static /* synthetic */ void BO(d r0, Message r1) {
        r0.JO(r1);
    }

    static /* synthetic */ void CO(d r0, List r1) {
        r0.NO(r1);
    }

    static /* synthetic */ void DO(d r0, List r1) {
        r0.IO(r1);
    }

    static /* synthetic */ void EO(d r0, List r1) {
        r0.SO(r1);
    }

    static /* synthetic */ void FO(d r0, String r1, int r2, boolean r3) {
        r0.QO(r1, r2, r3);
    }

    static /* synthetic */ Map GO(d r0) {
        return r0.d;
    }

    static /* synthetic */ void HO(d r0) {
        r0.TO();
    }

    private void IO(List<SingleGameListItem> r6) {
        HashMap r0 = new HashMap();
        if (r.f(r6) == true) goto L16;
        int r1 = 0;
    L6:
        if (r1 >= r6.size()) goto L16;
        SingleGameListItem r2 = r6.get(r1);
        if (r2 == null) goto L14;
        GameDataBean r3 = r2.dataItem;
        if (r3 == null) goto L14;
        if (r3.isWaitingOffline() == false) goto L14;
        r0.put(r2.getGameId(), Integer.valueOf(r1));
    L14:
        r1 = r1 + 1;
    L16:
        if (r.g(r0) == true) goto L26;
        Iterator r4 = r0.entrySet().iterator();
    L19:
        if (r4.hasNext() == false) goto L40;
        Map.Entry r5 = (Map.Entry) r4.next();
        if (r5 == null) goto L19;
        int r7 = ((Integer) r5.getValue()).intValue();
        if (((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).isOftenPlayUser((String) r5.getKey()) == true) goto L24;
        r6.remove(r7);
        goto L19
    L24:
        r6.add(r6.remove(r7));
        goto L19
    L40:
        return;
    }

    private void JO(Message r5) {
        Object r0 = r5.obj;
        if ((r0 instanceof SingleGameLinkParam) == false) goto L11;
        SingleGameLinkParam r1 = (SingleGameLinkParam) r0;
        String r2 = r1.businessId;
        String r3 = r1.gameId;
        if (TextUtils.isEmpty(r3) == true) goto L11;
        this.k = r3;
        if ("download_from_h5".equals(r2) == false) goto L11;
        if (r1.isFirstLaunch == false) goto L11;
        SingleGamePref.setBoolean("buff_" + r3, true);
        SingleGamePref.setBoolean("download_from_share", true);
    L11:
        Bundle r6 = r5.getData();
        String r4 = g5();
        boolean r7 = false;
        if (r6 == null) goto L14;
        boolean r8 = r6.getBoolean("KEY_AUTO_DOWNLOAD", false);
        r7 = r6.getBoolean("KEY_AUTO_START", false);
    L16:
        if (r.e(r4) == true) goto L22;
        if (r7 == false) goto L19;
        dP(r4);
        return;
    L19:
        if (r8 == false) goto L24;
        Tq(r4);
        return;
    L24:
        return;
    L22:
        return;
    L14:
        r8 = false;
        goto L16
    }

    private void KO() {
        if (r.f(this.i) == false) goto L5;
        return;
    L5:
        Iterator<String> r0 = this.i.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        Tq(r0.next());
        goto L7
    L9:
        this.i = null;
    }

    private boolean LO(GameDownloadInfo r2) {
        if (r2.downloadType != GameDownloadInfo.DownloadType.silent) goto L5;
        return true;
    L5:
        return false;
    }

    private void MO(List<SingleGameMiddleBullet> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isEmpty() == true) goto L18;
        int r0 = r6.size();
        ArrayList r1 = new ArrayList(r0);
        this.s = r6;
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L12;
        SingleGameMiddleBullet r3 = r6.get(r2);
        if (r3 == null) goto L11;
        r1.add(Long.valueOf(r3.uid));
    L11:
        r2 = r2 + 1;
        goto L7
    L12:
        ((g0) getServiceManager().U(g0.class)).O6(r1, new e(this, r6));
        return;
    }

    private void NO(List<SingleGameListItem> r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SINGLE_GAME_LIST_GET;
        r0.obj = r3;
        sendMessage(r0);
    }

    private void OO() {
        SingleGameListWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.Yc(this.f, g5());
        return;
    }

    private void QO(String r7, int r8, boolean r9) {
        u.W(new b(this));
        int r0 = 5;
        if (r8 == 1) goto L14;
        if (r8 == 2) goto L13;
        if (r8 == 3) goto L12;
        if (r8 != 5) goto L8;
        String r1 = "share_fb";
        r0 = 1;
    L15:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "4").p("gid", r7).p("share_channel", String.valueOf(r0)));
        if (r9 == false) goto L18;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027257").p("event", "click").p("event_id", r1));
    L18:
        if (r8 != 3) goto L23;
        if (((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).sj(r8) == true) goto L23;
        return;
    L23:
        if (TextUtils.isEmpty(r7) == true) goto L25;
        bP(r8, r7, r9);
        return;
    L25:
        com.yy.base.logger.m.d("SingleGameListController", "[onShareItemClick] can not get gameId", new Object[0]);
        return;
    L8:
        if (r8 == 13) goto L10;
        r1 = "";
        goto L15
    L10:
        r0 = 6;
        r1 = x0.k(R.string.hago_app_name);
        goto L15
    L12:
        r0 = 4;
        r1 = "ins";
        goto L15
    L13:
        r1 = "share_wa";
        r0 = 3;
        goto L15
    L14:
        r1 = "share_line";
        r0 = 2;
        goto L15
    }

    private void RO(List<SingleGameMiddleBullet> r2) {
        if (this.o == true) goto L5;
        return;
    L5:
        SingleGameListWindow r0 = this.b;
        if (r0 == null) goto L9;
        r0.setBulletData(r2);
        this.o = false;
        return;
    }

    private void SO(List<SingleGameListItem> r5) {
        if (r.f(r5) == false) goto L5;
        return;
    L5:
        this.c = new HashMap();
        ArrayList r0 = new ArrayList();
        List<SingleGameMiddleInfo> r1 = this.f;
        if (r1 == null) goto L9;
        r1.clear();
    L9:
        if (r.f(this.g) == true) goto L11;
        this.g.clear();
    L11:
        Iterator<SingleGameListItem> r6 = r5.iterator();
    L13:
        if (r6.hasNext() == false) goto L24;
        SingleGameListItem r2 = r6.next();
        if (r2 == null) goto L13;
        this.c.put(r2.getGameId(), r2);
        SingleGameMiddleInfo r3 = SingleGameMiddleInfo.create(r2);
        GameDataBean r4 = r2.dataItem;
        if (r4 == null) goto L20;
        r0.add(r4);
    L20:
        if (TextUtils.isEmpty(r3.gameId) == true) goto L13;
        if (this.g.contains(r3.gameId) == true) goto L13;
        this.f.add(r3);
        this.g.add(r3.gameId);
        goto L13
    L24:
        UO(r0);
        WO();
        KO();
    }

    private void TO() {
        Iterator<SingleGameMiddleInfo> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        SingleGameMiddleInfo r1 = r0.next();
        if (r1 == null) goto L4;
        if (TextUtils.isEmpty(r1.gameId) == true) goto L4;
        r1.updateMiddleInfo(this.d.get(r1.gameId));
        goto L4
    L10:
        OO();
    }

    private void UO(List<GameDataBean> r5) {
        if (r.f(r5) == false) goto L6;
        return;
    L6:
        if (this.j != null) goto L8;
        this.j = new ArrayList(r5.size());
    L8:
        Iterator<GameDataBean> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L12;
        GameDataBean r0 = r6.next();
        this.j.add(GameDataBean.toGameInfo(r0, GameInfoSource.SINGLE, -1));
        goto L10
    L12:
        hP();
    }

    private void VO(boolean r5) {
        List<SingleGameMiddleInfo> r0 = Tf();
        if (r.f(r0) == true) goto L31;
        if (r5 == false) goto L6;
        this.v = r0.get(0);
    L17:
        SingleGameMiddleInfo r1 = this.v;
        if (r1 != null) goto L20;
        return;
    L20:
        if (p1.G(r1.bgUrl) == false) goto L33;
        SingleGameMiddleInfo r2 = this.v;
        r2.tempBgUrl = r2.bgUrl;
        com.yy.base.imageloader.g.t0(com.yy.base.g.b, this.v.bgUrl, new h(this, r5)).y(a1.f().m(), a1.f().e()).u(DecodeFormat.PREFER_ARGB_8888).m();
        return;
    L33:
        return;
    L6:
        Iterator<SingleGameMiddleInfo> r3 = r0.iterator();
    L8:
        if (r3.hasNext() == false) goto L17;
        SingleGameMiddleInfo r4 = r3.next();
        if (r4 == null) goto L8;
        if (p1.E(r4.gameId) == true) goto L8;
        if (r4.gameId.equals(this.k) == false) goto L8;
        this.v = r4;
        goto L17
    }

    private void XO() {
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.appbase.notify.a.j, this);
        z.i().p(com.yy.appbase.notify.a.k, this);
        z.i().p(com.yy.appbase.notify.a.t, this);
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.framework.core.e.h, this);
    }

    private void YO(String r9) {
        com.yy.base.logger.m.l("SingleGameListController", "requestBarrageInfo game id list: %s", new Object[]{r9});
        if (TextUtils.isEmpty(r9) == false) goto L5;
        return;
    L5:
        long r4 = System.currentTimeMillis() - this.r;
        com.yy.base.logger.m.l("SingleGameListController", "requestBarrageInfo time diff: %s", new Object[]{Long.valueOf(r4)});
        if (r4 > 300000) goto L9;
        cP();
        return;
    L9:
        HashMap r1 = new HashMap(1);
        r1.put("gameIds", r9);
        HttpUtil.httpReq(UriProvider.Z0(), r1, 2, new C0921d(this));
    }

    private void ZO(String r5) {
        com.yy.base.logger.m.l("SingleGameListController", "requestMiddlePageInfo gameIds %s", new Object[]{r5});
        if (r5 != null) goto L5;
        return;
    L5:
        HashMap r1 = new HashMap(1);
        r1.put("gameIds", r5);
        HttpUtil.httpReq(UriProvider.b1(), r1, 2, new c(this));
    }

    private void cP() {
        List<SingleGameMiddleBullet> r0 = this.s;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L13;
        com.yy.base.logger.m.l("SingleGameListController", "show barrage with cache", new Object[0]);
        SingleGameListWindow r1 = this.b;
        if (r1 == null) goto L12;
        r1.setBulletData(this.s);
        return;
    L12:
        return;
    }

    private void dP(@NotNull String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L6;
        return;
    L6:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L9;
        com.yy.base.logger.m.d("SingleGameListController", "sorry the network is not available.", new Object[0]);
        return;
    L9:
        Tq(r7);
        SingleGameListWindow r1 = this.b;
        if (r1 == null) goto L12;
        r1.setAutoStartGid(r7);
    L12:
        Map<String, SingleGameListItem> r2 = this.c;
        if (r2 != null) goto L15;
        return;
    L15:
        SingleGameListItem r3 = r2.get(r7);
        if (r3 != null) goto L18;
        return;
    L18:
        GameInfo r4 = r3.generateGameInfo();
        if (r4 != null) goto L22;
        return;
    L22:
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L24;
        return;
    L24:
        boolean r5 = ((IGameService) getServiceManager().U(IGameService.class)).ry(r4);
        com.yy.base.logger.m.l("SingleGameListController", "startSingleGameDefault game id: %s can play: %s", new Object[]{r7, Boolean.valueOf(r5)});
        if (r5 == false) goto L29;
        r4.setExt(this.q);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r4, new com.yy.hiyo.game.service.bean.singlegame.a.b(GameContextDef$JoinFrom.FROM_H5).e("").d());
        this.q = null;
        return;
    }

    private void eP(GameInfo r1) {
        if (r1 == null) goto L5;
        com.yy.base.event.kvo.a.e(r1.downloadInfo, this);
        return;
    }

    private void fP(String r3, float r4) {
        if (r4 <= 1.0f) goto L5;
        this.h.remove(r3);
    L6:
        SingleGameListWindow r0 = this.b;
        if (r0 != null) goto L9;
        return;
    L9:
        if (TextUtils.equals(r3, r0.getCurGame()) == false) goto L13;
        this.b.cd(r3, r4);
        return;
    L13:
        return;
    L5:
        this.h.put(r3, Float.valueOf(r4));
        goto L6
    }

    private void gP(GameDownloadInfo r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.getTotalBytes() != 0) goto L6;
        float r0 = 0.0f;
    L7:
        fP(r6.gameId, r0);
        return;
    L6:
        r0 = r6.getProgress() / r6.getTotalBytes();
        goto L7
    }

    private void hP() {
        if (r.f(this.j) == false) goto L5;
        return;
    L5:
        if (getServiceManager() != null) goto L7;
        return;
    L7:
        if (getServiceManager().U(com.yy.hiyo.game.service.i.class) == null) goto L12;
        ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).updateSingleGameInfo(this.j);
        this.j = null;
        return;
    }

    private void showWindow() {
        if (this.b != null) goto L7;
        VO(true);
        this.b = new SingleGameListWindow(this.a, this, this);
        u.X(new g(this), 100);
    L5:
        this.b.Oc(g5());
        return;
    L7:
        if ((this.mWindowMgr.f() instanceof SingleGameListWindow) == true) goto L5;
        AbstractWindow r0 = this.m;
        if (r0 == null) goto L12;
        this.mWindowMgr.p(false, r0);
        this.m = null;
    L12:
        this.mWindowMgr.p(false, this.b);
        SingleGameListWindow r1 = new SingleGameListWindow(this.a, this, this);
        this.b = r1;
        this.mWindowMgr.r(r1, true);
    }

    static /* synthetic */ SingleGameListWindow tO(d r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.framework.core.ui.f uO(d r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ void vO(d r0, List r1) {
        r0.MO(r1);
    }

    static /* synthetic */ long wO(d r0, long r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ List xO(d r0) {
        return r0.s;
    }

    static /* synthetic */ void yO(d r0, List r1) {
        r0.RO(r1);
    }

    static /* synthetic */ boolean zO(d r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public boolean CD(String r7) {
        SingleGameListItem r0 = this.c.get(r7);
        if (r0 == null) goto L12;
        GameInfo r1 = r0.generateGameInfo();
        if (r1 == null) goto L11;
        boolean r4 = ((IGameService) getServiceManager().U(IGameService.class)).ry(r1);
        if (r4 == false) goto L9;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r1, new com.yy.hiyo.game.service.bean.singlegame.a.b(GameContextDef$JoinFrom.FROM_DEFAULT).e("").d());
    L14:
        return r4;
    L9:
        com.yy.base.logger.m.l("SingleGameListController", "[playGame] game: %s, not validate, maybe need download", new Object[]{r7});
        goto L14
    L11:
        com.yy.base.logger.m.d("SingleGameListController", "[playGame] can not create gameInfo for game: %s", new Object[]{r7});
        return false;
    L12:
        com.yy.base.logger.m.d("SingleGameListController", "[playGame] can not find game: %d", new Object[]{r7});
        return false;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void FG(String r1) {
        this.k = r1;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void Nu(String r2) {
        com.yy.hiyo.game.framework.module.common.f.e().i(r2);
    }

    public void PO(String r3) {
        com.yy.hiyo.share.base.c r0 = (com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.t3(this, new a(this, r3));
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public boolean Qw(String r3) {
        return ((IGameService) getServiceManager().U(IGameService.class)).ax(r3);
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void TF() {
        if (this.t != null) goto L5;
        this.t = new com.yy.game.gamemodule.simplegame.single.list.request.b(new n(this));
    L5:
        com.yy.base.logger.m.l("SingleGameListController", "requestSingleGameList:started:%b", new Object[]{Boolean.valueOf(com.yy.base.g.o)});
        if (com.yy.base.g.o == false) goto L8;
        this.t.m();
    L8:
        this.t.q();
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public List<SingleGameMiddleInfo> Tf() {
        return this.f;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void Tq(String r5) {
        if (r.g(this.c) == true) goto L5;
        SingleGameListItem r6 = this.c.get(r5);
        if (r6 == null) goto L17;
        GameInfo r7 = r6.generateGameInfo();
        if (r7 != null) goto L14;
        return;
    L14:
        if (((IGameService) getServiceManager().U(IGameService.class)).ry(r7) == true) goto L19;
        this.h.put(r7.getGid(), Float.valueOf(0.0f));
        r7.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.single);
        ((IGameService) getServiceManager().U(IGameService.class)).Jk(r7);
        com.yy.base.event.kvo.a.c(r7.downloadInfo, this);
        return;
    L19:
        return;
    L17:
        return;
    L5:
        if (this.i != null) goto L7;
        this.i = new ArrayList();
    L7:
        this.i.add(r5);
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public boolean Ur(String r2) {
        if (this.h.keySet().contains(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.h.get(r2) == null) goto L7;
        return true;
    }

    public void WO() {
        if (this.c == null) goto L6;
        aP(new ArrayList(this.c.keySet()));
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void Wj(String r3) {
        com.yy.hiyo.share.base.c r0 = (com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.t3(this, new o(this, r3));
    }

    public void aP(List<String> r9) {
        StringBuilder r0 = new StringBuilder("");
        if (r9 == null) goto L16;
        int r2 = 0;
    L6:
        if (r2 >= r9.size()) goto L16;
        String r3 = r9.get(r2);
        if (TextUtils.isEmpty(r3) == true) goto L14;
        if (TextUtils.isEmpty(r0) == true) goto L13;
        if (r2 <= 0) goto L13;
        r0.append(",");
    L13:
        r0.append(r3);
    L14:
        r2 = r2 + 1;
    L16:
        if (r9 != null) goto L18;
    L25:
        com.yy.base.logger.m.d("SingleGameListController", "[requestBestDay] list: %s", new Object[]{r0.toString()});
        return;
    L18:
        if (r9.size() <= 0) goto L25;
        if (com.yy.appbase.account.b.n() <= 0) goto L24;
        ZO(r0.toString());
        if (this.o == false) goto L30;
        YO(r0.toString());
        this.o = false;
        return;
    L30:
        return;
    L24:
        com.yy.base.logger.m.d("SingleGameListController", "[requestSingleGameRecord] wrong uid: %d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
    }

    public void bP(int r11, String r12, boolean r13) {
        boolean r4 = true;
        if (TextUtils.isEmpty(r12) == true) goto L41;
        SingleGameMiddleInfo r0 = null;
        List<SingleGameMiddleInfo> r6 = this.f;
        if (r6 == null) goto L14;
        Iterator<SingleGameMiddleInfo> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L14;
        SingleGameMiddleInfo r8 = r7.next();
        if (r8 == null) goto L8;
        if (TextUtils.equals(r12, r8.gameId) == false) goto L8;
        r0 = r8;
    L14:
        if (r0 == null) goto L40;
        this.l = true;
        if (r13 == false) goto L22;
        int r1 = Math.max(0, r0.historyBest);
        if (r1 > 0) goto L21;
        r4 = false;
    L21:
        int r5 = r1;
        boolean r9 = r4;
        boolean r10 = false;
    L34:
        SingleGameExtInfo r2 = r0.extInfo;
        if (r2 == null) goto L38;
        String r3 = r2.shareBGUrl;
        if (r3 == null) goto L38;
    L39:
        ((com.yy.hiyo.game.service.r) getServiceManager().U(com.yy.hiyo.game.service.r.class)).Cf(r11, r12, r0.gameName, r3, r5, r9, r10, new f(this), r13);
        return;
    L38:
        r3 = "";
        goto L39
    L22:
        int r14 = r0.todayBest;
        if (r14 > 0) goto L26;
        r14 = Math.max(0, r0.historyBest);
    L26:
        int r15 = r0.todayBest;
        if (r15 > 0) goto L29;
        r9 = true;
    L30:
        if (r15 > 0) goto L33;
        r4 = false;
    L33:
        r5 = r14;
        r10 = r4;
        goto L34
    L29:
        r9 = false;
        goto L30
    L40:
        com.yy.base.logger.m.d("SingleGameListController", "[share] null gameInfo, type: %d, game: %s", new Object[]{Integer.valueOf(r11), r12});
        return;
    L41:
        com.yy.base.logger.m.d("SingleGameListController", "[share] empty game id, type: %d, gameId: %s", new Object[]{Integer.valueOf(r11), r12});
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "single_game_middle_page";
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public float e9(String r2) {
        Float r3 = this.h.get(r2);
        if (r3 != null) goto L7;
        return 0.0f;
    L7:
        return r3.floatValue();
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void fA() {
        sendMessage(com.yy.framework.core.d.SINGLE_GAME_PLAY);
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public String g5() {
        return this.k;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r12) {
        int r0 = r12.what;
        if (r0 != com.yy.framework.core.d.MSG_OPEN_SINGLE_GAME_LIST_WINDOW) goto L28;
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L8;
        com.yy.base.logger.m.d("SingleGameListController", "[handleMessage] gaming, can not open", new Object[0]);
        return;
    L8:
        this.o = true;
        TF();
        Bundle r1 = r12.getData();
        if (r1 == null) goto L14;
        String r2 = r1.getString("game_id", "");
        if (TextUtils.isEmpty(r2) == false) goto L13;
        r2 = this.k;
    L13:
        this.k = r2;
    L14:
        showWindow();
        if (r1 == null) goto L22;
        String r6 = r1.getString("mpl_game_id", "");
        if (p1.G(r6) == false) goto L22;
        if (this.b == null) goto L22;
        this.b.bd(r6, r1.getString("mpl_id", ""), r1.getInt("mpl_playType", 0), r1.getString("key_activity", ""), r1.getInt("mpl_award_type", 0));
    L22:
        if (this.b != null) goto L24;
    L26:
        this.p = r12;
        return;
    L24:
        if (this.mWindowMgr.f() != this.b) goto L26;
        JO(r12);
        return;
    L28:
        if (r0 != com.yy.hiyo.game.a.e) goto L31;
        TF();
        return;
    L31:
        if (r0 != com.yy.hiyo.game.framework.msg.a.l) goto L34;
        com.yy.base.logger.m.l("SingleGameListController", "toRankList", new Object[0]);
        this.n = ((Boolean) r12.obj).booleanValue();
        nd(g5());
        return;
    L34:
        if (r0 != com.yy.hiyo.game.framework.msg.a.m) goto L37;
        this.o = true;
        WO();
        return;
    L37:
        if (r0 != com.yy.framework.core.d.SINGLE_GAME_RELIVE_SHARE) goto L48;
        String r13 = (String) r12.obj;
        com.yy.base.logger.m.l("SingleGameListController", "game call app share request json: %s", new Object[]{r13});
        if (TextUtils.isEmpty(r13) == false) goto L41;
        return;
    L41:
        SingleGameReliveInfo[] r3 = new SingleGameReliveInfo[1];
        u.t(new k(this, r3, r13), new l(this, r3));
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r5) {
        int r0 = r5.what;
        if (r0 != com.yy.hiyo.game.framework.msg.a.n) goto L20;
        if (com.yy.base.utils.network.g.N(this.mContext) == false) goto L7;
        WO();
        com.yy.appbase.ui.toast.h.i(x0.k(R.string.tips_single_game_middle_update_score), AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, -15152314, false);
        u.X(new j(this), 5000);
    L28:
        return super.handleMessageSync(r5);
    L7:
        if (r.f(this.f) == true) goto L28;
        if (p1.G(this.k) == false) goto L28;
        Iterator<SingleGameMiddleInfo> r1 = this.f.iterator();
    L12:
        if (r1.hasNext() == false) goto L28;
        SingleGameMiddleInfo r2 = r1.next();
        if (r2 == null) goto L12;
        if (this.k.equals(r2.gameId) == false) goto L12;
        r2.isDisconnect = true;
        this.u = r2.gameId;
        OO();
        goto L28
    L20:
        if (r0 != com.yy.hiyo.game.a.f) goto L28;
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == true) goto L28;
        this.k = (String) r5.obj;
        if (this.b != null) goto L26;
        this.b = new SingleGameListWindow(this.mContext, this, this);
    L26:
        this.mWindowMgr.r(this.b, false);
        VO(false);
        goto L28
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void n() {
        SingleGameListWindow r0 = this.b;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.b = null;
    L6:
        if (SingleGamePref.getBoolean("download_from_share", false) == false) goto L9;
        u.X(new i(this), 300);
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public void nd(String r8) {
        if (TextUtils.isEmpty(r8) == true) goto L31;
        WebEnvSettings r0 = new WebEnvSettings();
        Map<String, SingleGameListItem> r2 = this.c;
        if (r2 != null) goto L7;
        SingleGameListItem r3 = null;
    L8:
        String r4 = "";
        if (r3 == null) goto L16;
        GameDataBean r5 = r3.dataItem;
        if (r5 == null) goto L16;
        String r6 = r5.getBannerImgColor();
        SingleGameExtInfo r7 = r3.dataItem.singleGameExt;
        if (r7 == null) goto L15;
        String r9 = r7.viewColor;
    L18:
        if (r6 != null) goto L20;
        String r10 = "";
    L21:
        if (r9 == null) goto L24;
        r4 = r9.replace("#", "%23");
    L24:
        r0.url = UriProvider.c1(r8, r10, r4);
        r0.usePageTitle = false;
        r0.isFullScreen = true;
        if (this.n == false) goto L27;
        r0.isShowStatusBar = false;
    L27:
        r0.disablePullRefresh = true;
        r0.enableTranslucent = false;
        r0.backBtnResId = R.drawable.nav_back_white;
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
        if ((this.mWindowMgr.f() instanceof IWebViewWindow) == false) goto L30;
        this.m = this.mWindowMgr.f();
    L30:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025737").p("gid", r8).p("function_id", "rank_click").p("page_id", "middle_page"));
        this.n = false;
        return;
    L20:
        r10 = r6.replace("#", "%23");
        goto L21
    L15:
        r9 = "";
    L16:
        r9 = "";
        r6 = r9;
        goto L18
    L7:
        r3 = r2.get(r8);
        goto L8
    L31:
        com.yy.base.logger.m.d("SingleGameListController", "[toRankList] empty game id", new Object[0]);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r6) {
        int r0 = r6.a;
        if (r0 != com.yy.framework.core.e.q) goto L5;
    L52:
        this.d.clear();
        this.s.clear();
        return;
    L5:
        if (r0 == com.yy.framework.core.e.s) goto L52;
        if (r0 != com.yy.appbase.notify.a.j) goto L15;
        Object r7 = r6.b;
        if ((r7 instanceof GameInfo) == false) goto L60;
        GameInfo r8 = (GameInfo) r7;
        if (Ur(r8.getGid()) == false) goto L19;
        fP(r8.getGid(), 10.0f);
    L19:
        eP(r8);
        return;
    L60:
        return;
    L15:
        if (r0 != com.yy.appbase.notify.a.k) goto L21;
        Object r9 = r6.b;
        if ((r9 instanceof GameInfo) == false) goto L61;
        r8 = (GameInfo) r9;
        goto L19
    L61:
        return;
    L21:
        if (r0 != com.yy.appbase.notify.a.t) goto L27;
        Object r10 = r6.b;
        if ((r10 instanceof SingleGameResultData) == false) goto L63;
        com.yy.base.logger.m.l("SingleGameListController", "single game record score insertIfNewUserNotExist: %s", new Object[]{(SingleGameResultData) r10});
    L25:
        WO();
        return;
    L63:
        return;
    L27:
        if (r0 != com.yy.framework.core.e.p) goto L47;
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L31;
        return;
    L31:
        if (this.b != null) goto L33;
        return;
    L33:
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L35;
        return;
    L35:
        if (r.f(this.f) == false) goto L37;
        return;
    L37:
        if (p1.G(this.u) == false) goto L69;
        Iterator<SingleGameMiddleInfo> r11 = this.f.iterator();
    L40:
        if (r11.hasNext() == false) goto L72;
        SingleGameMiddleInfo r1 = r11.next();
        if (r1 == null) goto L40;
        if (this.u.equals(r1.gameId) == false) goto L40;
        r1.isDisconnect = false;
        this.u = "";
        goto L25
    L72:
        return;
    L69:
        return;
    L47:
        if (r0 != com.yy.framework.core.e.h) goto L70;
        com.yy.base.logger.m.l("SingleGameListController", "N_STARTUP_FINISHED:started:%b,mRequestManager:%s", new Object[]{Boolean.valueOf(com.yy.base.g.o), this.t});
        com.yy.game.gamemodule.simplegame.single.list.request.b r12 = this.t;
        if (r12 == null) goto L51;
        r12.m();
    L51:
        hP();
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public boolean oi(String r7, String r8, int r9, String r10, int r11) {
        Map<String, SingleGameListItem> r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        SingleGameListItem r1 = r0.get(r7);
        if (r1 == null) goto L15;
        GameInfo r2 = r1.generateGameInfo();
        if (r2 == null) goto L14;
        boolean r4 = ((IGameService) getServiceManager().U(IGameService.class)).ry(r2);
        if (r4 == false) goto L12;
        com.yy.hiyo.game.service.bean.singlegame.a r3 = new com.yy.hiyo.game.service.bean.singlegame.a.b(GameContextDef$JoinFrom.FROM_DEFAULT).e("").d();
        r3.addExtendValue("mpl_id", r8);
        r3.addExtendValue("mpl_playType", Integer.valueOf(r9));
        r3.addExtendValue("mpl_game_id", r7);
        r3.addExtendValue("key_activity", r10);
        r3.addExtendValue("mpl_award_type", Integer.valueOf(r11));
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r2, r3);
    L17:
        return r4;
    L12:
        com.yy.base.logger.m.l("SingleGameListController", "[playGame] game: %s, not validate, maybe need download", new Object[]{r7});
        goto L17
    L14:
        com.yy.base.logger.m.d("SingleGameListController", "[playGame] can not create gameInfo for game: %s", new Object[]{r7});
        return false;
    L15:
        com.yy.base.logger.m.d("SingleGameListController", "[playGame] can not find game: %d", new Object[]{r7});
        return false;
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onUpdateProgress(com.yy.base.event.kvo.b r4) {
        GameDownloadInfo r5 = (GameDownloadInfo) r4.t();
        com.yy.base.logger.m.l("SingleGameListController", "onUpdateProgress gid: %s, state: %s, cur: %s, total: %s", new Object[]{r5.gameId, r5.getState(), Long.valueOf(r5.getProgress()), Long.valueOf(r5.getTotalBytes())});
        if (r5.getState() == GameDownloadInfo.DownloadState.downloading) goto L5;
        return;
    L5:
        if (LO(r5) == true) goto L10;
        gP(r5);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.b != r2) goto L6;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r4) {
        super.onWindowShown(r4);
        if (r4 != this.b) goto L8;
        Message r5 = this.p;
        if (r5 == null) goto L9;
        this.p = null;
        u.X(new m(this, r5), 200);
        return;
    L9:
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.a
    public List<SingleGameMiddleBullet> zK() {
        return this.s;
    }
}
