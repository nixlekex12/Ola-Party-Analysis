package com.yy.hiyo.game.framework.msg.controller;

import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.y1;
import com.yy.framework.core.k;
import com.yy.hiyo.game.framework.bean.GameUserInfo;
import com.yy.hiyo.game.framework.core.player.u;
import com.yy.hiyo.game.service.l;
import com.yy.hiyo.game.service.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class j extends k {

    @NotNull
    private final u a;

    @NotNull
    private final com.yy.hiyo.game.service.c b;

    @NotNull
    private final c c;

    @NotNull
    private final b d;
    private final boolean f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    @NotNull
    private final String j;

    public static final class a implements a0 {
        final /* synthetic */ j a;
        final /* synthetic */ ArrayList<GameUserInfo> b;
        final /* synthetic */ int c;

        a(j r1, ArrayList<GameUserInfo> r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void c(List r0, j r1, ArrayList r2, int r3) {
            f(r0, r1, r2, r3);
        }

        public static /* synthetic */ void d(j r0, ArrayList r1, String r2, int r3) {
            e(r0, r1, r2, r3);
        }

        private static final void e(j r1, ArrayList r2, String r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$gameUserInfos");
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            j.tO(r1, r2, r3, 1, r4);
        }

        private static final void f(List r7, j r8, ArrayList r9, int r10) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            Intrinsics.checkNotNullParameter(r9, "$gameUserInfos");
            Object[] r0 = new Object[1];
            if (r7 != null) goto L5;
            Object r2 = "";
        L6:
            r0[0] = r2;
            m.l("ComGameCallAppWithTypeHandler", "getUserInfoFromApp onSuccess,userInfoKSList =%s ", r0);
            if (r7 != null) goto L9;
        L17:
            j.tO(r8, r9, "", 0, r10);
            return;
        L9:
            if (r7.isEmpty() == true) goto L17;
            Iterator r11 = r7.iterator();
        L13:
            if (r11.hasNext() == false) goto L15;
            UserInfoKS r1 = (UserInfoKS) r11.next();
            GameUserInfo r3 = new GameUserInfo();
            r3.avatar = r1.avatar;
            String r4 = r1.birthday;
            r3.birthday = r4;
            r3.nick = r1.nick;
            r3.city = r1.lastLoginLocation;
            r3.sex = r1.sex;
            r3.uid = r1.uid;
            r3.vid = r1.vid;
            r3.zodiac = y1.a(r4);
            r3.locationTude = r1.locationTude;
            r3.hideLocation = r1.hideLocation;
            r3.firstLoginTime = r1.firstLoginTime;
            r3.lastLoginTime = r1.lastLastLoginTime;
            r3.avatar3d = r1.avatar3d;
            r3.avatarScene = r1.shot3d;
            r9.add(r3);
            goto L13
        L15:
            j.tO(r8, r9, "", 0, r10);
            return;
        L5:
            r2 = r7;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r3, @Nullable final String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "response");
            m.l("ComGameCallAppWithTypeHandler", "getUserInfoFromApp:id = %s,msg = %s,response=%s ", new Object[]{Integer.valueOf(r3), r4, r5});
            final j r6 = this.a;
            final ArrayList<GameUserInfo> r7 = this.b;
            final int r0 = this.c;
            com.yy.base.taskexecutor.u.q(new i(r6, r7, r4, r0));
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @Nullable final List<? extends UserInfoKS> r5) {
            final j r6 = this.a;
            final ArrayList<GameUserInfo> r0 = this.b;
            final int r1 = this.c;
            com.yy.base.taskexecutor.u.q(new h(r5, r6, r0, r1));
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class b implements com.yy.hiyo.game.service.m {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.m
        @NotNull
        public String[] a() {
            return new String[]{"hg.getFriendUids", "hg.friendUids", "hg.showShareMenu", "hg.hideShareMenu", "hg.getUserInfoByUids"};
        }

        @Override // com.yy.hiyo.game.service.m
        public void b(@NotNull String r2, @NotNull Map<String, ? extends Object> r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "type");
            Intrinsics.checkNotNullParameter(r3, "msgObj");
            if (p1.E(r2) == false) goto L7;
            m.d("ComGameCallAppWithTypeHandler", "type message empty !!!", new Object[0]);
            return;
        L7:
            switch(r2.hashCode()) {
                case -606388046: goto L25;
                case -437216472: goto L21;
                case -107513510: goto L17;
                case 284032013: goto L13;
                case 1444418096: goto L10;
                default: goto L32;
            };
        L32:
            return;
        L10:
            if (r2.equals("hg.friendUids") == false) goto L33;
        L23:
            j.vO(this.a, r2, r3, r4);
            return;
        L33:
            return;
        L13:
            if (r2.equals("hg.hideShareMenu") == false) goto L34;
            j.wO(this.a, r2, r3, r4);
            return;
        L34:
            return;
        L17:
            if (r2.equals("hg.getUserInfoByUids") == false) goto L35;
            j.uO(this.a, r3, r4);
            return;
        L35:
            return;
        L21:
            if (r2.equals("hg.getFriendUids") == true) goto L23;
            return;
        L25:
            if (r2.equals("hg.showShareMenu") == false) goto L37;
            j.xO(this.a, r2, r3, r4);
            return;
        }

        @Override // com.yy.hiyo.game.service.m
        public /* synthetic */ int c(String r1) {
            return l.a(this, r1);
        }

        @Override // com.yy.hiyo.game.service.m
        public /* synthetic */ void d(String r1, String r2, int r3, Long r4) {
            l.c(this, r1, r2, r3, r4);
        }
    }

    public static final class c implements o {
        final /* synthetic */ j a;

        c(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.o
        @NotNull
        public String[] a() {
            return new String[]{"hg.getUserInfo"};
        }

        @Override // com.yy.hiyo.game.service.o
        @NotNull
        public Object b(@NotNull String r1, @NotNull Map<String, ? extends Object> r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "type");
            Intrinsics.checkNotNullParameter(r2, "msgObj");
            if (Intrinsics.c(r1, "hg.getUserInfo") == true) goto L5;
            return "";
        L5:
            return this.a.DO();
        }

        @Override // com.yy.hiyo.game.service.o
        public boolean c() {
            return false;
        }
    }

    public j(@Nullable com.yy.framework.core.m r2, @NotNull u r3, @NotNull com.yy.hiyo.game.service.c r4) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "iCocosProxyService");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = new c(this);
        this.d = new b(this);
        this.g = "http://www.baidu.com";
        this.h = "test title";
        this.i = "https://pub-static.haozhaopian.net/static/web/site/features/cn/crop/images/crop_20a7dc7fbd29d679b456fa0f77bd9525d.jpg";
        this.j = "test content";
    }

    private final void AO(String r5, Map<String, ? extends Object> r6, int r7) {
        List r8 = r.X0(((com.yy.hiyo.relation.base.friend.a) getServiceManager().U(com.yy.hiyo.relation.base.friend.a.class)).Yf().getUidList());
        r8.add(Long.valueOf(com.yy.appbase.account.b.n()));
        HashMap r0 = new HashMap();
        JSONArray r1 = new JSONArray();
        Iterator r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        r1.put(((Number) r9.next()).longValue());
        goto L4
    L6:
        String r10 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "json.toString()");
        r0.put("uids", r10);
        this.b.F5(r5, r0, r7);
    }

    private final void BO(String r1, Map<String, ? extends Object> r2, int r3) {
        sendMessage(com.yy.hiyo.game.framework.module.share.share.b.b);
    }

    private final void CO(String r9, Map<String, ? extends Object> r10, int r11) {
        JSONObject r3 = com.yy.base.utils.json.a.e();
        Object r5 = r10.get("title");     // Catch: JSONException -> L25
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L25
        String r6 = (String) r5;     // Catch: JSONException -> L25
        Object r7 = r10.get("goToUrl");     // Catch: JSONException -> L25
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L25
        String r8 = (String) r7;     // Catch: JSONException -> L25
        Object r12 = r10.get("imageUrl");     // Catch: JSONException -> L25
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L25
        String r13 = (String) r12;     // Catch: JSONException -> L25
        Object r14 = r10.get(RemoteMessageConst.Notification.CONTENT);     // Catch: JSONException -> L25
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L25
        String r15 = (String) r14;     // Catch: JSONException -> L25
        if (p1.E(r6) == true) goto L6;
    L8:
        r3.put("title", r6);     // Catch: JSONException -> L25
        if (p1.E(r8) == true) goto L11;
    L13:
        r3.put("goToUrl", r8);     // Catch: JSONException -> L25
        if (p1.E(r13) == true) goto L16;
    L18:
        r3.put("imageUrl", r13);     // Catch: JSONException -> L25
        if (p1.E(r15) == true) goto L21;
    L23:
        r3.put(RemoteMessageConst.Notification.CONTENT, r15);     // Catch: JSONException -> L25
    L27:
        sendMessage(com.yy.hiyo.game.framework.module.share.share.b.a, 0, 0, r3.toString());
        return;
    L21:
        if (this.f == false) goto L23;
        r15 = this.j;     // Catch: JSONException -> L25
        goto L23
    L16:
        if (this.f == false) goto L18;
        r13 = this.i;     // Catch: JSONException -> L25
        goto L18
    L11:
        if (this.f == false) goto L13;
        r8 = this.g;     // Catch: JSONException -> L25
        goto L13
    L6:
        if (this.f == false) goto L8;
        r6 = this.h;     // Catch: JSONException -> L25
    L25:
        e = move-exception;
        m.d("ComGameCallAppWithTypeHandler", "handleShowShareGame error: " + Log.getStackTraceString(e), new Object[0]);
        goto L27
    }

    public static final /* synthetic */ void tO(j r0, List r1, String r2, int r3, int r4) {
        r0.yO(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void uO(j r0, Map r1, int r2) {
        r0.zO(r1, r2);
    }

    public static final /* synthetic */ void vO(j r0, String r1, Map r2, int r3) {
        r0.AO(r1, r2, r3);
    }

    public static final /* synthetic */ void wO(j r0, String r1, Map r2, int r3) {
        r0.BO(r1, r2, r3);
    }

    public static final /* synthetic */ void xO(j r0, String r1, Map r2, int r3) {
        r0.CO(r1, r2, r3);
    }

    private final void yO(List<? extends GameUserInfo> r3, String r4, int r5, int r6) {
        HashMap r0 = new HashMap();
        String r7 = com.yy.base.utils.json.a.o(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "toJson(userInfos)");
        r0.put("users", r7);
        r0.put("errMsg", r4);
        r0.put("errCode", Integer.valueOf(r5));
        this.b.F5("hg.getUserInfoByUids.callback", r0, r6);
        m.l("ComGameCallAppWithTypeHandler", "appGetUserInfoCallback:" + r0, new Object[0]);
    }

    private final void zO(Map<String, ? extends Object> r12, int r13) {
        ArrayList r0 = new ArrayList();
        m.l("ComGameCallAppWithTypeHandler", "getUserInfo params %s", new Object[]{r12});
        if (r12 != null) goto L6;
        m.l("ComGameCallAppWithTypeHandler", "getUserInfo err,arg is empty", new Object[0]);
        yO(r0, "arg is empty", 1, r13);
        return;
    L6:
        Object r14 = r12.get("uids");
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.String");
        String r15 = (String) r14;
        ArrayList r6 = new ArrayList();
        JSONArray r7 = new JSONArray(r15);     // Catch: Exception -> L17
        int r16 = r7.length();     // Catch: Exception -> L17
        int r8 = 0;
    L8:
        if (r8 >= r16) goto L12;
        r6.add(Long.valueOf(r7.optLong(r8)));     // Catch: Exception -> L17
        r8 = r8 + 1;
        goto L8
    L12:
        if (r6.size() != 0) goto L15;
        m.l("ComGameCallAppWithTypeHandler", "getUserInfoFromApp err,arg is empty", new Object[0]);
        yO(r0, "arg is empty", 1, r13);
        return;
    L15:
        m.l("ComGameCallAppWithTypeHandler", "getUserInfoFromApp,uids:%s", new Object[]{r6});
        com.yy.appbase.kvomodule.d r17 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r17);
        ((com.yy.appbase.kvomodule.module.c) r17).z(r6, new a(this, r0, r13));
        return;
    L17:
        m.d("ComGameCallAppWithTypeHandler", "getUserInfo err,arg is empty", new Object[0]);
        yO(r0, "json parse error", 1, r13);
    }

    @NotNull
    public final Object DO() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…    AccountUtil.getUid())");
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("nickName", r0.nick);     // Catch: JSONException -> L5
        r1.put("avatarUrl", r0.avatar);     // Catch: JSONException -> L5
        r1.put("gender", r0.sex);     // Catch: JSONException -> L5
        r1.put("country", r0.lastLoginLocation);     // Catch: JSONException -> L5
        r1.put("firstLoginTime", r0.firstLoginTime);     // Catch: JSONException -> L5
        r1.put("lastLoginTime", r0.lastLastLoginTime);     // Catch: JSONException -> L5
    L7:
        String r2 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObj.toString()");
        return r2;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        this.b.Vv(this.d);
        this.b.rp(this.c);
    }

    public final void init() {
        this.b.ft(this.d);
        this.b.mF(this.c);
    }
}
