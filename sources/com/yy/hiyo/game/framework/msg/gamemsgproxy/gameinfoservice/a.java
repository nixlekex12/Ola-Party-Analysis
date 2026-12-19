package com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespOriginJsonParseCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.y1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.GameUserInfo;
import com.yy.hiyo.game.framework.bean.ScreenSafeBean;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Vector;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends com.yy.hiyo.game.framework.msg.gamemsgproxy.proxy.a {

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice.a$a, reason: collision with other inner class name */
    class C1852a implements INetRespOriginJsonParseCallback<String> {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ a c;

        C1852a(a r1, String r2, long r3) {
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
        public void onError(g r3, Exception r4, int r5) {
            m.d("LuaGameInfoController", "getInfoFromApp err:", new Object[]{r4.getMessage()});
            this.c.yO(this.a, this.b, null);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<String> r4, int r5) {
            m.l("LuaGameInfoController", "getInfoFromApp resp:%s", new Object[]{r3});
            this.c.yO(this.a, this.b, r3);
        }
    }

    class b implements t {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ List c;
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice.a$b$a, reason: collision with other inner class name */
        class RunnableC1853a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ b b;

            RunnableC1853a(b r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.l("LuaGameInfoController", "getUserInfoFromApp onSuccess,userInfoKSList =%s ", new Object[]{this.a});
                if (this.a.isEmpty() == false) goto L6;
            L4:
                b r0 = this.b;
                r0.d.zO(r0.a, r0.b, com.yy.base.utils.json.a.o(r0.c));
                return;
            L6:
                Iterator r1 = this.a.iterator();
            L8:
                if (r1.hasNext() == false) goto L4;
                UserInfoKS r2 = (UserInfoKS) r1.next();
                GameUserInfo r3 = new GameUserInfo();
                r3.avatar = r2.avatar;
                String r4 = r2.birthday;
                r3.birthday = r4;
                r3.nick = r2.nick;
                r3.city = r2.lastLoginLocation;
                r3.sex = r2.sex;
                r3.uid = r2.uid;
                r3.zodiac = y1.a(r4);
                r3.locationTude = r2.locationTude;
                r3.hideLocation = r2.hideLocation;
                r3.vid = r2.vid;
                this.b.c.add(r3);
                goto L8
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice.a$b$b, reason: collision with other inner class name */
        class RunnableC1854b implements Runnable {
            final /* synthetic */ b a;

            RunnableC1854b(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.a;
                r0.d.zO(r0.a, r0.b, com.yy.base.utils.json.a.o(r0.c));
            }
        }

        b(a r1, String r2, long r3, List r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            m.l("LuaGameInfoController", "getUserInfoFromApp:msg = %s,code=%d ", new Object[]{r3, Long.valueOf(r4)});
            u.q(new RunnableC1854b(this));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r2) {
            u.q(new RunnableC1853a(this, new ArrayList(r2)));
        }
    }

    public a(com.yy.framework.core.m r1, com.yy.hiyo.game.framework.msg.gamemsgproxy.b r2) {
        super(r1, r2);
    }

    private String AO() {
        String r0 = com.yy.appbase.account.b.v();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = SystemUtils.e();
    L5:
        if (r0 != null) goto L9;
        return "";
    L9:
        return r0.toUpperCase(Locale.US);
    }

    public void BO(String r5, long r6, Vector<String> r8) {
        com.google.gson.m r9 = new com.google.gson.m();
        r9.o("appVersion", CommonHttpHeader.getHagoAppVerStr());
        r9.o("appId", "olaparty");
        r9.o("deviceID", CommonHttpHeader.getHagoDeviceId());
        r9.o("deviceName", Build.DEVICE);
        r9.o("systemVersion", Build.VERSION.RELEASE);
        r9.o("lang", SystemUtils.g());
        r9.n("idc", Integer.valueOf(UriProvider.q0()));
        r9.o("country", AO());
        com.google.gson.m r0 = new com.google.gson.m();
        r0.n("width", Integer.valueOf(a1.f().m()));
        r0.n("height", Integer.valueOf(a1.f().e()));
        r9.l("screenSize", r0);
        com.google.gson.m r1 = new com.google.gson.m();
        ScreenSafeBean r2 = EO(this.mContext);
        r1.n("top", Integer.valueOf(r2.getTop()));
        r1.n("left", Integer.valueOf(r2.getLeft()));
        r1.n("bottom", Integer.valueOf(r2.getBottom()));
        r1.n("right", Integer.valueOf(r2.getRight()));
        r9.l("safeAreaInset", r1);
        wO(r5, r6, r9.toString());
    }

    public void CO(String r9, long r10, Vector<String> r12) {
        String r0 = "";
        if (r12 != null) goto L5;
    L39:
        m.l("LuaGameInfoController", "getGameInfoFromApp args is empty", new Object[0]);
        xO(r9, r10, "");
        return;
    L5:
        if (r12.isEmpty() == true) goto L39;
        String r13 = r12.get(0);
        if (p1.E(r13) == true) goto L39;
        c0 r3 = getServiceManager();
        if (r3 == null) goto L37;
        i r4 = (i) r3.U(i.class);
        if (r4 == null) goto L37;
        String r5 = null;
        r5 = com.yy.base.utils.json.a.f(r13).optString("gid");     // Catch: Exception -> L17
    L20:
        if (p1.E(r5) == false) goto L23;
        xO(r9, r10, "");
        return;
    L23:
        GameInfo r14 = r4.getGameInfoByGid(r5);
        if (r14 != null) goto L27;
        m.l("LuaGameInfoController", "getGameInfoFromApp null", new Object[0]);
        xO(r9, r10, "");
        return;
    L27:
        String r15 = com.yy.base.utils.json.a.o(r14);
        e r6 = com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class);     // Catch: Exception -> L33
        if ((r6 instanceof GameInfoModuleData) == false) goto L31;
        r0 = ((GameInfoModuleData) r6).getRunningGameData().getCurGameLang();     // Catch: Exception -> L33
    L31:
        JSONObject r7 = com.yy.base.utils.json.a.f(r15);     // Catch: Exception -> L33
        r7.put("app_lang", r0);     // Catch: Exception -> L33
        r15 = r7.toString();     // Catch: Exception -> L33
    L35:
        m.l("LuaGameInfoController", "getGameInfoFromApp ret:%s", new Object[]{r15});
        xO(r9, r10, r15);
        return;
    L33:
        e = move-exception;
        e.printStackTrace();
        m.d("LuaGameInfoController", "parse ret json err:%s", new Object[]{r15});
    L17:
        e = move-exception;
        e.printStackTrace();
        m.d("LuaGameInfoController", "parse gid err:%s", new Object[]{r13});
    L37:
        m.l("LuaGameInfoController", "servicemanager or gameinfoservice is null", new Object[0]);
        xO(r9, r10, "");
    }

    public void DO(String r17, long r18, Vector<String> r20) {
        HashMap r5 = null;
        int r8 = 1;
        if (r20 != null) goto L5;
    L48:
        m.l("LuaGameInfoController", "getInfoFromApp err,args is not valid:args:%s", new Object[]{r20});
    L40:
        yO(r17, r18, null);
        return;
    L5:
        if (r20.size() < 3) goto L48;
        String r9 = r20.get(0);
        String r11 = r20.get(1);
        String r13 = r20.get(2);
        if (r20.size() != 4) goto L10;
        String r0 = r20.get(3);
    L11:
        String r10 = r0;
        if ("HTTP".equalsIgnoreCase(r9) == false) goto L43;
        if (p1.E(r13) == false) goto L16;
    L39:
        m.l("LuaGameInfoController", "url error:%s", new Object[]{r13});
        goto L40
    L16:
        if (r13.startsWith("http") == false) goto L39;
        if (p1.E(r10) == true) goto L36;
        HashMap r12 = new HashMap();     // Catch: Exception -> L29
        JSONObject r1 = new JSONObject(r10);     // Catch: Exception -> L27
        Iterator<String> r6 = r1.keys();     // Catch: Exception -> L27
    L23:
        if (r6.hasNext() == false) goto L26;
        String r14 = r6.next();     // Catch: Exception -> L27
        r12.put(r14, r1.optString(r14));     // Catch: Exception -> L27
        goto L23
    L26:
        r5 = r12;
    L27:
        e = e;
        r5 = r12;
    L30:
        m.d("LuaGameInfoController", "parseConfig exception, msg:%s, configs:%s", new Object[]{e.getMessage(), r10});
        if (com.yy.base.utils.g.e() == false) goto L36;
        throw new RuntimeException(e);
    L29:
        e = e;
    L36:
        if ("POST".equalsIgnoreCase(r11) == false) goto L38;
        r8 = 2;
    L38:
        HttpUtil.httpReq(r13, r5, r8, new C1852a(this, r17, r18));
        return;
    L43:
        if ("PB".equalsIgnoreCase(r9) == false) goto L45;
        m.d("LuaGameInfoController", "PB req is ignore!", new Object[0]);
    L46:
        yO(r17, r18, null);
        return;
    L45:
        m.l("LuaGameInfoController", "request type err,type:%s", new Object[]{r9});
        goto L46
    L10:
        r0 = "";
        goto L11
    }

    public ScreenSafeBean EO(Context r4) {
        ScreenSafeBean r0 = new ScreenSafeBean();
        if (a1.f().n(getActivity()) == true) goto L5;
    L8:
        return r0;
    L5:
        if (this.mWindowMgr.f().getScreenOrientationType() != 0) goto L7;
        r0.setLeft(SystemUtils.m(r4));
        r0.setRight(SystemUtils.m(r4));
        goto L8
    L7:
        r0.setTop(SystemUtils.m(r4));
        goto L8
    }

    public void FO(String r9, long r10, Vector<String> r12) {
        ArrayList r5 = new ArrayList();
        if (r12 != null) goto L5;
    L22:
        m.l("LuaGameInfoController", "getUserInfoFromApp err,arg is empty", new Object[0]);
        zO(r9, r10, com.yy.base.utils.json.a.o(r5));
        return;
    L5:
        if (r12.isEmpty() == true) goto L22;
        String r3 = r12.get(0);
        if (p1.E(r3) == false) goto L11;
        m.l("LuaGameInfoController", "getUserInfoFromApp err,arg is empty", new Object[0]);
        zO(r9, r10, com.yy.base.utils.json.a.o(r5));
        return;
    L11:
        ArrayList r6 = new ArrayList();
        r6.addAll(com.yy.base.utils.json.a.i(r3, Long.class));     // Catch: Exception -> L14
    L17:
        if (r6.isEmpty() == false) goto L20;
        m.l("LuaGameInfoController", "parse uid err,uid = %s", new Object[]{r12});
        zO(r9, r10, com.yy.base.utils.json.a.o(r5));
        return;
    L20:
        m.l("LuaGameInfoController", "getUserInfoFromApp,uids:%s", new Object[]{r6});
        ((g0) ServiceManagerProxy.getService(g0.class)).O6(r6, new b(this, r9, r10, r5));
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L17
    }

    public void GO(String r3, String r4, long r5, String r7) {
        HashMap r0 = new HashMap();
        r0.put("context", r4);
        r0.put("seqId", Long.valueOf(r5));
        r0.put("jsonData", r7);
        tO().c(r3, r0, com.yy.hiyo.game.framework.msg.gamemsgproxy.i.a);
    }

    public void uO(String r8) {
        m.l("LuaGameInfoController", "appEnterBackground context = %s", new Object[]{r8});
        GO("appEnterBackground", r8, com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().Fc(), "");
    }

    public void vO(String r8) {
        m.l("LuaGameInfoController", "appEnterForeground context = %s", new Object[]{r8});
        GO("appEnterForeground", r8, com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().Fc(), "");
    }

    public void wO(String r10, long r11, String r13) {
        m.l("LuaGameInfoController", "appGetDeviceInfoCallback context = %s dataJson = %s", new Object[]{r10, r13});
        GO("appGetDeviceInfoCallback", r10, r11, r13);
    }

    public void xO(String r10, long r11, String r13) {
        m.l("LuaGameInfoController", "appGetGameInfoCallback context = %s dataJson = %s", new Object[]{r10, r13});
        GO("appGetGameInfoCallback", r10, r11, r13);
    }

    public void yO(String r10, long r11, String r13) {
        m.l("LuaGameInfoController", "appGetInfoFromAppCallback context = %s dataJson = %s", new Object[]{r10, r13});
        GO("appGetInfoFromAppCallback", r10, r11, r13);
    }

    public void zO(String r10, long r11, String r13) {
        m.l("LuaGameInfoController", "appGetUserInfoCallback context = %s dataJson = %s", new Object[]{r10, r13});
        GO("appGetUserInfoCallback", r10, r11, r13);
    }
}
