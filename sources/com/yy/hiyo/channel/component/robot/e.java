package com.yy.hiyo.channel.component.robot;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import net.ihago.channel.srv.robot.AddRobotReq;
import net.ihago.channel.srv.robot.AddRobotRes;
import net.ihago.channel.srv.robot.GetConfigReq;
import net.ihago.channel.srv.robot.GetConfigRes;
import net.ihago.channel.srv.robot.GetRobotInsListReq;
import net.ihago.channel.srv.robot.GetRobotInsListRes;
import net.ihago.channel.srv.robot.GetRobotTemplatesReq;
import net.ihago.channel.srv.robot.GetRobotTemplatesRes;
import net.ihago.channel.srv.robot.RobotIns;
import net.ihago.channel.srv.robot.RobotTemplate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends k implements com.yy.hiyo.channel.component.robot.c {

    @NotNull
    public static final a g = null;
    private static int h;
    private static boolean i;

    @NotNull
    private static Map<String, com.yy.hiyo.channel.component.robot.bean.a> j;
    private static long k;
    private static boolean l;

    @NotNull
    private static String m;

    @Nullable
    private RobotListWindow a;

    @Nullable
    private DeleteRobotWindow b;

    @NotNull
    private List<r> c;

    @NotNull
    private List<r> d;

    @NotNull
    private String f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.robot.e$a$a, reason: collision with other inner class name */
        public static final class C1341a extends com.yy.hiyo.proto.callback.k<GetRobotInsListRes> {
            final /* synthetic */ com.yy.base.callback.a<List<r>> g;

            C1341a(com.yy.base.callback.a<List<r>> r1) {
                this.g = r1;
            }

            @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
                x((GetRobotInsListRes) r1, r2, r4);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public void u(@Nullable String r3, int r4) {
                super.u(r3, r4);
                m.l("RobotListController", "onError,[reason" + r3 + ", code:" + r4 + "] ", new Object[0]);
                this.g.onResponse(new ArrayList());
            }

            @Override // com.yy.hiyo.proto.callback.k
            public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
                x((GetRobotInsListRes) r1, r2, r4);
            }

            public void x(@NotNull GetRobotInsListRes r3, long r4, @Nullable String r6) {
                Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
                super.w(r3, r4, r6);
                List<RobotIns> r5 = r3.robotInses;
                Intrinsics.checkNotNullExpressionValue(r5, "message.robotInses");
                if ((!r5.isEmpty()) == false) goto L9;
                ArrayList r7 = new ArrayList();
                Iterator<RobotIns> r8 = r3.robotInses.iterator();
            L6:
                if (r8.hasNext() == false) goto L8;
                RobotIns r9 = r8.next();
                r r0 = new r();
                r0.a = r9.tid;
                r0.c = r9.name;
                r0.d = r9.desc;
                r0.f = true;
                r0.e = r9.avatar;
                r0.i = r9.ext;
                r0.j = r9.cid;
                r0.b = r9.ttype;
                r0.g = r9.insId;
                r7.add(r0);
                goto L6
            L8:
                e.g.h(r7.size());
                com.yy.base.callback.a<List<r>> r10 = this.g;
            L10:
                r10.onResponse(r7);
                return;
            L9:
                e.g.h(0);
                r10 = this.g;
                r7 = new ArrayList();
                goto L10
            }
        }

        public static final class b extends com.yy.hiyo.proto.callback.k<GetConfigRes> {
            final /* synthetic */ com.yy.base.callback.a<com.yy.hiyo.channel.component.robot.bean.a> g;
            final /* synthetic */ String h;

            b(com.yy.base.callback.a<com.yy.hiyo.channel.component.robot.bean.a> r1, String r2) {
                this.g = r1;
                this.h = r2;
            }

            @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
            public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
                x((GetConfigRes) r1, r2, r4);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public void u(@Nullable String r4, int r5) {
                super.u(r4, r5);
                e.g.j(false);
                com.yy.hiyo.channel.component.robot.bean.a r0 = new com.yy.hiyo.channel.component.robot.bean.a();
                r0.a = false;
                r0.b = 0;
                this.g.onResponse(r0);
                m.l("RobotListController", "requestRobotConfig onError,reason" + r4 + ", code:" + r5, new Object[0]);
            }

            @Override // com.yy.hiyo.proto.callback.k
            public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
                x((GetConfigRes) r1, r2, r4);
            }

            public void x(@NotNull GetConfigRes r4, long r5, @Nullable String r7) {
                Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
                super.w(r4, r5, r7);
                m.l("RobotListController", "requestRobotConfig onResponse,show:" + r4.entrance_gray + " max:" + r4.max_robots + ' ', new Object[0]);
                com.yy.hiyo.channel.component.robot.bean.a r6 = new com.yy.hiyo.channel.component.robot.bean.a();
                Boolean r8 = r4.entrance_gray;
                Intrinsics.checkNotNullExpressionValue(r8, "message.entrance_gray");
                r6.a = r8.booleanValue();
                Integer r9 = r4.max_robots;
                Intrinsics.checkNotNullExpressionValue(r9, "message.max_robots");
                r6.b = r9.intValue();
                Long r10 = r4.robotUid;
                Intrinsics.checkNotNullExpressionValue(r10, "message.robotUid");
                r6.c = r10.longValue();
                a r11 = e.g;
                Long r12 = r4.robotUid;
                Intrinsics.checkNotNullExpressionValue(r12, "message.robotUid");
                r11.l(r12.longValue());
                r11.j(false);
                this.g.onResponse(r6);
                r11.b().put(this.h, r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return e.uO();
        }

        @NotNull
        public final Map<String, com.yy.hiyo.channel.component.robot.bean.a> b() {
            return e.vO();
        }

        public final boolean c() {
            return e.xO();
        }

        public final boolean d() {
            return e.yO();
        }

        @NotNull
        public final String e() {
            return e.zO();
        }

        public final void f(@NotNull String r3, @NotNull com.yy.base.callback.a<List<r>> r4) {
            Intrinsics.checkNotNullParameter(r3, "mChannelID");
            Intrinsics.checkNotNullParameter(r4, "callback");
            GetRobotInsListReq r5 = new GetRobotInsListReq.Builder().cid(r3).build();
            com.yy.hiyo.proto.r.o().M(r5, new C1341a(r4));
        }

        public final void g(@NotNull String r2, long r3, @NotNull com.yy.base.callback.a<com.yy.hiyo.channel.component.robot.bean.a> r5) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r5, "callback");
            if (d() == false) goto L6;
            return;
        L6:
            if (b().get(r2) == null) goto L9;
            com.yy.hiyo.channel.component.robot.bean.a r4 = b().get(r2);
            Intrinsics.e(r4);
            r5.onResponse(r4);
            return;
        L9:
            j(true);
            GetConfigReq r6 = new GetConfigReq.Builder().cid(r2).uid(Long.valueOf(r3)).build();
            com.yy.hiyo.proto.r.o().M(r6, new b(r5, r2));
        }

        public final void h(int r1) {
            e.DO(r1);
        }

        public final void i(boolean r1) {
            e.EO(r1);
        }

        public final void j(boolean r1) {
            e.FO(r1);
        }

        public final void k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            e.GO(r2);
        }

        public final void l(long r1) {
            e.HO(r1);
        }

        public final void m(boolean r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "robotInsId");
            i(r2);
            k(r3);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<AddRobotRes> {
        final /* synthetic */ e g;

        b(e r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AddRobotRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("RobotListController", "onError,[reason" + r3 + ", code:" + r4 + ']', new Object[0]);
            if (r4 != 1005) goto L6;
            ToastUtils.l(e.wO(this.g), R.string.add_robot_number_limit);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AddRobotRes) r1, r2, r4);
        }

        public void x(@NotNull AddRobotRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (r4 != 0) goto L6;
            e.CO(this.g);
            return;
        L6:
            if (r4 != 1005) goto L10;
            ToastUtils.l(e.wO(this.g), R.string.add_robot_number_limit);
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetRobotTemplatesRes> {
        final /* synthetic */ e g;
        final /* synthetic */ Ref$BooleanRef h;

        c(e r1, Ref$BooleanRef r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRobotTemplatesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("RobotListController", "onError,[reason" + r3 + ", code:" + r4 + "] ", new Object[0]);
            RobotListWindow r5 = e.AO(this.g);
            if (r5 == null) goto L6;
            r5.Ec(new ArrayList());
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRobotTemplatesRes) r1, r2, r4);
        }

        public void x(@NotNull GetRobotTemplatesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            e.BO(this.g).clear();
            List<RobotTemplate> r4 = r2.robotTemplates;
            Intrinsics.checkNotNullExpressionValue(r4, "message.robotTemplates");
            if ((!r4.isEmpty()) == false) goto L11;
            Iterator<RobotTemplate> r6 = r2.robotTemplates.iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            RobotTemplate r7 = r6.next();
            r r8 = new r();
            Ref$BooleanRef r9 = this.h;
            r8.a = r7.tid;
            r8.c = r7.name;
            r8.b = r7.ttype;
            r8.d = r7.desc;
            r8.f = false;
            r8.e = r7.avatar;
            r8.h = r7.owner;
            Integer r10 = r7.status;
            Intrinsics.checkNotNullExpressionValue(r10, "robot.status");
            r8.k = r10.intValue();
            r8.l = r9.element;
            e.BO(this.g).add(r8);
            goto L6
        L8:
            RobotListWindow r11 = e.AO(this.g);
            if (r11 == null) goto L16;
        L13:
            r11.Ec(e.BO(this.g));
            return;
        L16:
            return;
        L11:
            r11 = e.AO(this.g);
            if (r11 != null) goto L13;
        }
    }

    static {
        g = new a(null);
        j = new LinkedHashMap();
        m = "";
    }

    public e(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = "";
    }

    public static final /* synthetic */ RobotListWindow AO(e r0) {
        return r0.a;
    }

    public static final /* synthetic */ List BO(e r0) {
        return r0.d;
    }

    public static final /* synthetic */ void CO(e r0) {
        r0.JO();
    }

    public static final /* synthetic */ void DO(int r0) {
        h = r0;
    }

    public static final /* synthetic */ void EO(boolean r0) {
        l = r0;
    }

    public static final /* synthetic */ void FO(boolean r0) {
        i = r0;
    }

    public static final /* synthetic */ void GO(String r0) {
        m = r0;
    }

    public static final /* synthetic */ void HO(long r0) {
        k = r0;
    }

    private final String IO(r r10) {
        String r0 = r10.d;
        Intrinsics.checkNotNullExpressionValue(r0, "robotInfo.detail");
        boolean r1 = true;
        if (r0.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        String r4 = "";
        if (r2 == false) goto L9;
        String r3 = Uri.encode(r10.d, "UTF-8");
    L10:
        String r5 = r10.i;
        Intrinsics.checkNotNullExpressionValue(r5, "robotInfo.ext");
        if (r5.length() <= 0) goto L13;
        boolean r6 = true;
    L14:
        if (r6 == false) goto L16;
        String r7 = Uri.encode(r10.i, "UTF-8");
    L17:
        String r8 = r10.e;
        Intrinsics.checkNotNullExpressionValue(r8, "robotInfo.avatar");
        if (r8.length() <= 0) goto L20;
        boolean r9 = true;
    L21:
        if (r9 == false) goto L23;
        String r11 = Uri.encode(r10.e, "UTF-8");
    L24:
        String r12 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r12, "robotInfo.robotName");
        if (r12.length() > 0) goto L28;
        r1 = false;
    L28:
        if (r1 == false) goto L31;
        r4 = Uri.encode(r10.c, "UTF-8");
    L31:
        return "insid=" + r10.g + "&cid=" + this.f + "&tid=" + r10.a + "&name=" + r4 + "&desc=" + r3 + "&avatar=" + r11 + "&ext=" + r7 + "&ttype=" + r10.b + "&userRole=" + com.yy.hiyo.channel.cbase.channelhiido.a.a.k0();
    L23:
        r11 = "";
        goto L24
    L20:
        r9 = false;
        goto L21
    L16:
        r7 = "";
        goto L17
    L13:
        r6 = false;
        goto L14
    L9:
        r3 = "";
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    private final void JO() {
        RobotListWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.Bc(true);
    L5:
        j r1 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        Ref$BooleanRef r2 = new Ref$BooleanRef();
        if (r1 != null) goto L8;
    L12:
        GetRobotTemplatesReq r3 = new GetRobotTemplatesReq.Builder().cid(this.f).build();
        com.yy.hiyo.proto.r.o().M(r3, new c(this, r2));
        g.f(this.f, new d(this));
        return;
    L8:
        if (r1.t3().d4() != 15) goto L10;
    L11:
        r2.element = true;
        goto L12
    L10:
        if (r1.t3().d4() != 10) goto L12;
        goto L11
    }

    private static final void KO(e r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c.clear();
        List<r> r0 = r2.c;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.addAll(r3);
        RobotListWindow r4 = r2.a;
        if (r4 == null) goto L6;
        r4.Cc(r2.c);
        return;
    }

    private final void LO() {
        if (this.b != null) goto L5;
        this.b = new DeleteRobotWindow(this.mContext, this, "RobotListWindow");
    L5:
        DeleteRobotWindow r0 = this.b;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        this.mWindowMgr.r(this.b, true);
        DeleteRobotWindow r1 = this.b;
        if (r1 == null) goto L12;
        r1.Ac(this.c);
        return;
    }

    private final void MO() {
        if (this.a != null) goto L5;
        this.a = new RobotListWindow(this.mContext, this, "RobotListWindow");
    L5:
        RobotListWindow r0 = this.a;
        if (r0 == null) goto L8;
        this.mWindowMgr.n(r0, false);
    L8:
        this.mWindowMgr.r(this.a, true);
    }

    public static /* synthetic */ void tO(e r0, List r1) {
        KO(r0, r1);
    }

    public static final /* synthetic */ int uO() {
        return h;
    }

    public static final /* synthetic */ Map vO() {
        return j;
    }

    public static final /* synthetic */ Context wO(e r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ boolean xO() {
        return l;
    }

    public static final /* synthetic */ boolean yO() {
        return i;
    }

    public static final /* synthetic */ String zO() {
        return m;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L13;
        Object r6 = r5.obj;
        if ((r6 instanceof String) == false) goto L12;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        this.f = (String) r6;
    L12:
        MO();
        return;
    L13:
        if (r5 != null) goto L15;
    L17:
        r0 = false;
    L18:
        if (r0 == false) goto L22;
        LO();
        return;
    L22:
        return;
    L15:
        if (r5.what != com.yy.hiyo.channel.cbase.d.s) goto L17;
    L5:
        if (r5.what != com.yy.hiyo.channel.cbase.d.r) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.robot.c
    public void jh(@NotNull r r5) {
        Intrinsics.checkNotNullParameter(r5, "robotInfo");
        WebEnvSettings r0 = new WebEnvSettings();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L5;
        String r1 = f.a();
    L6:
        r0.url = r1 + '?' + IO(r5);
        r0.isFullScreen = true;
        r0.hideTitleBar = true;
        m.l("RobotListController", "jumpRobotPage,url:" + r0.url, new Object[0]);
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        ((h0) r2.U(h0.class)).loadUrl(r0);
        com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r4 = r5.a;
        Intrinsics.checkNotNullExpressionValue(r4, "robotInfo.robotId");
        r3.m4(r4, r5.f);
        return;
    L5:
        r1 = f.b();
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.robot.c
    public void lm() {
        RobotListWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.hiyo.channel.component.robot.c
    public void o6(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "robotId");
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        JO();
    }

    @Override // com.yy.hiyo.channel.component.robot.c
    public void s1(@NotNull r r4) {
        Intrinsics.checkNotNullParameter(r4, "robotInfo");
        AddRobotReq r0 = new AddRobotReq.Builder().ttype(r4.b).tid(r4.a).avatar("").cid(this.f).name("").desc("").build();
        com.yy.hiyo.proto.r.o().M(r0, new b(this));
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r5 = r4.a;
        Intrinsics.checkNotNullExpressionValue(r5, "robotInfo.robotId");
        r1.k4(r5);
    }
}
