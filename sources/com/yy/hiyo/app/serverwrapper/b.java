package com.yy.hiyo.app.serverwrapper;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.joyy.hagorpc.WsStatus;
import com.live.party.R;
import com.yy.appbase.banned.BannedDialog;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.ui.dialog.l0;
import com.yy.appbase.unifyconfig.config.k7;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.WsConnectUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.x;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.webservice.WebEnvSettings;
import common.ERet;
import common.Header;
import ikxd.cproxy.CProxy;
import ikxd.cproxy.ToastNotify;
import ikxd.cproxy.Uri;
import ikxd.cproxy.WsCode;
import ikxd.informAgainst.BannedNotify;
import ikxd.informAgainst.FastUnseal;
import ikxd.informAgainst.FeedbackNotify;
import ikxd.informAgainst.InformAgainst;
import ikxd.informAgainst.RoomDynamicPunishNotify;
import ikxd.msg.PullType;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b implements t, com.yy.hiyo.proto.callback.h {
    private final n a;
    private boolean b;
    private t c;
    private t d;
    private boolean f;
    private boolean g;
    Runnable h;
    private BannedDialog i;

    class a implements BannedDialog.b {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h b;
        final /* synthetic */ b c;

        a(b r1, String r2, com.yy.framework.core.ui.dialog.frame.h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.banned.BannedDialog.b
        public void a(@NonNull String r2) {
            b.m(this.c, r2);
        }

        @Override // com.yy.appbase.banned.BannedDialog.b
        public void b(@NonNull GlobalBanInterface.b r2) {
            b.n(this.c, r2);
        }

        @Override // com.yy.appbase.banned.BannedDialog.b
        public void c() {
            com.yy.appbase.ui.dialog.d r0 = new com.yy.appbase.ui.dialog.d(b.r(this.c).getActivity());
            r0.x(this.a);
            r0.y(4);
            r0.z(true);
            this.b.x(r0);
        }

        @Override // com.yy.appbase.banned.BannedDialog.b
        public void d() {
            com.yy.appbase.ui.dialog.d r0 = new com.yy.appbase.ui.dialog.d(b.r(this.c).getActivity());
            r0.x(this.a);
            r0.y(4);
            this.b.x(r0);
        }

        @Override // com.yy.appbase.banned.BannedDialog.b
        public void onCancel() {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.serverwrapper.b$b, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC1043b implements DialogInterface.OnDismissListener {
        final /* synthetic */ b a;

        DialogInterfaceOnDismissListenerC1043b(b r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            b.k(this.a, null);
        }
    }

    class c implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        class a implements INetRespCallback<com.yy.hiyo.app.serverwrapper.appeal.e> {
            final /* synthetic */ c a;

            a(c r1) {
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
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
                com.yy.base.logger.m.d("WsServiceWrapper", "againstQuery onError Exception:" + r2.toString(), new Object[0]);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r7, BaseResponseBean<com.yy.hiyo.app.serverwrapper.appeal.e> r8, int r9) {
                if (r8 == null) goto L5;
                com.yy.base.logger.m.l("WsServiceWrapper", "againstQuery onResponse res:" + r8, new Object[0]);
            L6:
                if (r8 == null) goto L28;
                com.yy.hiyo.app.serverwrapper.appeal.e r1 = r8.data;
                if (r1 != null) goto L10;
                return;
            L10:
                if (r.f(r1.a()) == false) goto L12;
                return;
            L12:
                if (r8.isSuccess() == false) goto L26;
                com.yy.hiyo.app.serverwrapper.appeal.d r10 = r8.data.a().get(0);
                if (r10.c() != d1.n("flag_appeal_result_id_" + com.yy.appbase.account.b.n(), 0)) goto L17;
                return;
            L17:
                if (r10.c() > r10.b()) goto L20;
                return;
            L20:
                if (this.a.a == r10.e()) goto L23;
                return;
            L23:
                if (r10.a() != 2) goto L25;
                com.yy.base.logger.m.l("WsServiceWrapper", "againstQuery onResponse Appeal_result: 2", new Object[0]);
                d1.x("flag_appeal_result_id_" + com.yy.appbase.account.b.n(), r10.c());
                b.s(this.a.b, r10.d());
                return;
            L25:
                com.yy.base.logger.m.l("WsServiceWrapper", "againstQuery onResponse Appeal_result:" + r10.a(), new Object[0]);
                return;
            L26:
                com.yy.base.logger.m.d("WsServiceWrapper", "againstQuery onResponse res:" + r8, new Object[0]);
                return;
            L28:
                return;
            L5:
                com.yy.base.logger.m.l("WsServiceWrapper", "againstQuery onResponse res: null", new Object[0]);
                goto L6
            }
        }

        c(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.app.serverwrapper.appeal.c r0 = new com.yy.hiyo.app.serverwrapper.appeal.c();
            r0.a(com.yy.appbase.account.b.n());
            String r1 = CommonHttpHeader.getAuthToken();
            HashMap r2 = new HashMap();
            r2.put("Appeal-Token", r1);
            String r3 = b.q(this.b, UriProvider.s0() + "/inform_against/query_user_appeal?data=", com.yy.base.utils.json.a.o(r0));
            com.yy.base.logger.m.l("WsServiceWrapper", "againstQuery onResponse url:" + r3, new Object[0]);
            HttpUtil.httpReq(r3, null, 1, new a(this), r2);
        }
    }

    class d implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ b c;

        d(b r1, long r2, long r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("WsServiceWrapper", "autoFeedbackAfterBanned", new Object[0]);
            d1.x("key_auto_feedback_by_banned", this.a);
            Message r0 = new Message();
            Bundle r1 = new Bundle();
            r1.putString("feedback_content", "banned auto feedback");
            r1.putBoolean("feedback_silent", true);
            r1.putLong("uid", this.b);
            r0.what = com.yy.framework.core.d.REPORT_FEEDBACK;
            r0.setData(r1);
            v.r().v(r0);
        }
    }

    class e implements Runnable {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.c(this.a, true);
            b.f(this.a, false);
            if (b.r(this.a).getServiceManager() == null) goto L10;
            com.yy.hiyo.im.r r0 = (com.yy.hiyo.im.r) b.r(this.a).getServiceManager().U(com.yy.hiyo.im.r.class);
            if (r0 == null) goto L11;
            com.yy.hiyo.im.k r1 = r0.kj();
            if (r1 == null) goto L12;
            r1.b(PullType.Default.getValue());
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    class f implements com.yy.hiyo.login.account.m.a {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.account.m.a
        public boolean a(int r7) {
            boolean r0 = false;
            if (r7 == 4000) goto L9;
            if (r7 == 4004) goto L9;
            if (r7 == WsCode.kWsCloseTokenNotAuthorized.getValue()) goto L9;
            return false;
        L9:
            b r2 = this.a;
            long r3 = r7;
            if (r7 != 4004) goto L12;
            r0 = true;
        L12:
            b.t(r2, r3, r0, "");
            return true;
        }
    }

    class g implements com.yy.hiyo.proto.callback.f<CProxy> {
        final /* synthetic */ b a;

        class a extends com.yy.hiyo.proto.callback.d<CProxy> {
            final /* synthetic */ g d;

            a(g r1) {
                this.d = r1;
            }

            @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
            public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
                m((CProxy) r1);
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r1, String r2, int r3) {
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r1) {
                return false;
            }

            public void m(@Nullable CProxy r3) {
                com.yy.base.logger.m.l("WsServiceWrapper", "发送探针成功", new Object[0]);
            }
        }

        g(b r1) {
            this.a = r1;
        }

        private void b(@NonNull CProxy r3) {
            com.yy.hiyo.proto.r.o().G(r3, new a(this));
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull CProxy r7) {
            Uri r0 = r7.uri;
            if (r0 != Uri.kUriToastNotify) goto L16;
            Header r1 = r7.header;
            if (r1 != null) goto L7;
            return;
        L7:
            if (r1.code.longValue() != ERet.kRetErrVersion.getValue()) goto L9;
            b.u(this.a);
            return;
        L9:
            ToastNotify r8 = r7.toast_notify;
            if (r8 != null) goto L13;
            return;
        L13:
            if (r8.logout.booleanValue() == false) goto L21;
            b.t(this.a, r1.code.longValue(), r8.multi_app.booleanValue(), r8.toast);
            return;
        L21:
            return;
        L16:
            if (r0 != Uri.kUriProbeNotify) goto L23;
            b(r7);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_cproxy_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((CProxy) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class h implements com.yy.hiyo.proto.callback.f<InformAgainst> {
        final /* synthetic */ b a;

        class a implements t {
            final /* synthetic */ InformAgainst a;
            final /* synthetic */ h b;

            a(h r1, InformAgainst r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.framework.core.t
            public void notify(y r3) {
                if (r3 != null) goto L4;
            L6:
                z.i().t(com.yy.framework.core.e.h, b.w(this.b.a));
                b.x(this.b.a, null);
                return;
            L4:
                if (r3.a != com.yy.framework.core.e.h) goto L6;
                b.v(this.b.a, this.a);
                goto L6
            }
        }

        h(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull InformAgainst r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            ikxd.informAgainst.Uri r0 = r3.uri;
            if (r0 != ikxd.informAgainst.Uri.kUriBannedNotify) goto L13;
            com.yy.hiyo.login.account.m.q().N();
            if (com.yy.base.g.o == false) goto L10;
            b.v(this.a, r3);
            return;
        L10:
            if (b.w(this.a) != null) goto L26;
            b.x(this.a, new a(this, r3));
            z.i().p(com.yy.framework.core.e.h, b.w(this.a));
            return;
        L26:
            return;
        L13:
            if (r0 != ikxd.informAgainst.Uri.kUriFeedbackNotify) goto L16;
            b.y(this.a, r3.feedback_notify);
            return;
        L16:
            if (r0 != ikxd.informAgainst.Uri.kUriVideoWarnNotify) goto L19;
            String r4 = r3.video_warn_notify.c_id;
            b.z(this.a, r4);
            return;
        L19:
            if (r0 != ikxd.informAgainst.Uri.kUriAudioAIPornNotify) goto L22;
            String r5 = r3.audio_ai_porn_notify.c_id;
            b.A(this.a, r5);
            return;
        L22:
            if (r0 != ikxd.informAgainst.Uri.kUriRoomDynamicPunishNotify) goto L31;
            b.e(this.a, r3.room_dp_punish);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_inform_against_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((InformAgainst) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class i implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ b d;

        i(b r1, boolean r2, long r3, String r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        public static /* synthetic */ void a(i r0, String r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(String r3) {
            e0 r0 = new e0();
            if (r.e(r3) == false) goto L6;
            r3 = x0.k(R.string.login_kick_off_tips_new);
        L6:
            r0.q(r3);
            r0.p(true);
            r0.u(true);
            r0.s(x0.k(R.string.btn_ok));
            r0.f();
            b.r(this.d).a().x(r0);
        }

        private void c(long r4) {
            com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "login_risk_reminder_window_show").p("uid", "" + r4));
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.appbase.account.b.n() <= 0) goto L10;
            if (this.a == true) goto L10;
            if (k7.i() == false) goto L10;
            com.yy.hiyo.login.account.m.q().m(com.yy.appbase.account.b.n());
        L10:
            if (this.a == false) goto L13;
            v.r().d(s0.b, 9, -1, null);
            return;
        L13:
            if (this.b == WsCode.kWsCloseTokenNotAuthorized.getValue()) goto L17;
            c(com.yy.appbase.account.b.n());
            v.r().d(s0.b, 2, -1, null);
            final String r0 = this.c;
            u.X(new com.yy.hiyo.app.serverwrapper.c(this, r0), 500);
            return;
        }
    }

    class j implements t {
        final /* synthetic */ Runnable a;
        final /* synthetic */ b b;

        j(b r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.t
        public void notify(y r3) {
            if (r3 != null) goto L4;
        L6:
            z.i().t(com.yy.framework.core.e.h, b.g(this.b));
            b.h(this.b, null);
            return;
        L4:
            if (r3.a != com.yy.framework.core.e.h) goto L6;
            this.a.run();
            goto L6
        }
    }

    class k implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ long d;
        final /* synthetic */ long f;
        final /* synthetic */ boolean g;
        final /* synthetic */ String h;
        final /* synthetic */ GlobalBanInterface.b i;
        final /* synthetic */ String j;
        final /* synthetic */ long k;
        final /* synthetic */ b l;

        class a implements BannedDialog.b {
            final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
            final /* synthetic */ k b;

            a(k r1, com.yy.framework.core.ui.dialog.frame.h r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.banned.BannedDialog.b
            public void a(@NonNull String r2) {
                b.m(this.b.l, r2);
            }

            @Override // com.yy.appbase.banned.BannedDialog.b
            public void b(@NonNull GlobalBanInterface.b r2) {
                b.n(this.b.l, r2);
            }

            @Override // com.yy.appbase.banned.BannedDialog.b
            public void c() {
                com.yy.appbase.ui.dialog.d r0 = new com.yy.appbase.ui.dialog.d(b.r(this.b.l).getActivity());
                r0.x(this.b.j);
                r0.y(4);
                r0.z(true);
                this.a.x(r0);
            }

            @Override // com.yy.appbase.banned.BannedDialog.b
            public void d() {
                com.yy.appbase.ui.dialog.d r0 = new com.yy.appbase.ui.dialog.d(b.r(this.b.l).getActivity());
                r0.x(this.b.j);
                r0.y(4);
                this.a.x(r0);
            }

            @Override // com.yy.appbase.banned.BannedDialog.b
            public void onCancel() {
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.serverwrapper.b$k$b, reason: collision with other inner class name */
        class DialogInterfaceOnDismissListenerC1044b implements DialogInterface.OnDismissListener {
            final /* synthetic */ k a;

            DialogInterfaceOnDismissListenerC1044b(k r1) {
                this.a = r1;
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface r2) {
                b.k(this.a.l, null);
            }
        }

        k(b r1, String r2, String r3, String r4, long r5, long r7, boolean r9, String r10, GlobalBanInterface.b r11, String r12, long r13) {
            this.l = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r7;
            this.g = r9;
            this.h = r10;
            this.i = r11;
            this.j = r12;
            this.k = r13;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.framework.core.ui.dialog.frame.h r0 = b.r(this.l).a();
            if (r0 != null) goto L5;
            return;
        L5:
            b.i(this.l, s0.b, 4, -1, null);
            if (b.j(this.l) == null) goto L8;
            return;
        L8:
            BannedDialog r1 = b.l(this.l, this.a, this.b, this.c, this.d, this.f, 1, this.g, this.h, this.i);
            b.k(this.l, r1);
            r1.show();
            r1.X(new a(this, r0));
            r1.setOnDismissListener(new DialogInterfaceOnDismissListenerC1044b(this));
            b.o(this.l, this.k);
        }
    }

    class l implements Runnable {
        final /* synthetic */ b a;

        class a implements l0 {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.ui.dialog.l0
            public void onOk() {
                x.d(b.r(this.a.a).getActivity(), "https://play.google.com/store/apps/details?id=com.live.party");
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.serverwrapper.b$l$b, reason: collision with other inner class name */
        class DialogInterfaceOnCancelListenerC1045b implements DialogInterface.OnCancelListener {
            final /* synthetic */ l a;

            DialogInterfaceOnCancelListenerC1045b(l r1) {
                this.a = r1;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface r2) {
                b.p(this.a.a, com.yy.framework.core.d.APP_EXIT);
            }
        }

        l(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.framework.core.ui.dialog.frame.h r0 = b.r(this.a).a();
            if (r0 != null) goto L5;
            return;
        L5:
            k0 r1 = new k0(x0.k(R.string.upgrade_tip), true, new a(this), false);
            r1.f(true);
            r1.d(new DialogInterfaceOnCancelListenerC1045b(this));
            r0.x(r1);
        }
    }

    class m implements Runnable {
        final /* synthetic */ b a;

        m(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.d(this.a) == false) goto L6;
            b.f(this.a, false);
            this.a.h.run();
            return;
        }
    }

    public interface n {
        com.yy.framework.core.ui.dialog.frame.h a();

        Activity getActivity();

        c0 getServiceManager();
    }

    public b(n r2) {
        this.h = new e(this);
        this.a = r2;
        O();
    }

    static /* synthetic */ void A(b r0, String r1) {
        r0.I(r1);
    }

    private void B(long r2) {
        u.q(new c(this, r2));
    }

    private void C(long r9) {
        if (k7.c() == false) goto L8;
        long r0 = d1.n("key_auto_feedback_by_banned", 0);
        long r4 = System.currentTimeMillis();
        if ((r4 - r0) <= 86400000) goto L9;
        u.X(new d(this, r4, r9), k7.f());
        return;
    L9:
        return;
    }

    @NonNull
    private BannedDialog D(String r26, String r27, String r28, long r29, long r31, int r33, boolean r34, String r35, GlobalBanInterface.b r36) {
        boolean r1 = true;
        Object[] r2 = new Object[1];
        if (r36 != null) goto L5;
    L7:
        r1 = false;
    L8:
        r2[0] = Boolean.valueOf(r1);
        com.yy.base.logger.m.l("WsServiceWrapper", "getBannedDialog %s", r2);
        if (r36 == null) goto L15;
        if (r36.a == false) goto L15;
        return new com.yy.appbase.banned.e(this.a.getActivity(), r26, r27, r28, r29, r31, r35, r36);
    L15:
        return new BannedDialog(this.a.getActivity(), r26, r27, r28, r29, r31, r33, r34, r35);
    L5:
        if (r36.a == false) goto L7;
        goto L7
    }

    private String E(String r2, String r3) {
        return r2 + r3;
    }

    private void F(GlobalBanInterface.a r15) {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a.a();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.i == null) goto L8;
        return;
    L8:
        String r1 = CommonHttpHeader.getAuthToken();
        String r3 = r15.a;
        String r4 = r15.b;
        String r5 = r15.c;
        long r6 = r15.d;
        long r8 = r15.e;
        boolean r11 = r15.g;
        GlobalBanInterface.b r2 = r15.i;
        if (r2 == null) goto L11;
        r2.d = r1;
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        GlobalBanInterface.b r10 = r15.i;
        r10.e = r7.vid;
    L11:
        BannedDialog r16 = D(r3, r4, r5, r6, r8, 3, r11, r15.h, r15.i);
        r16.show();
        this.i = r16;
        r16.X(new a(this, r1, r0));
        r16.setOnDismissListener(new DialogInterfaceOnDismissListenerC1043b(this));
    }

    private void G(InformAgainst r21) {
        com.yy.base.logger.m.d("WsServiceWrapper", "kUriBannedNotify: %s", new Object[]{Long.valueOf(r21.banned_notify.unseal_time.longValue())});
        BannedNotify r1 = r21.banned_notify;
        String r3 = r1.msg;
        String r4 = r1.reason_msg;
        String r5 = r1.against_desc;
        long r6 = r1.days.intValue();
        long r8 = r21.banned_notify.remain_second.longValue();
        boolean r10 = r21.banned_notify.vip.booleanValue();
        BannedNotify r2 = r21.banned_notify;
        FastUnseal r7 = r2.fast_unseal;
        String r9 = r2.new_token;
        if (TextUtils.isEmpty(r9) == false) goto L5;
        r9 = CommonHttpHeader.getAuthToken();
    L5:
        String r13 = r9;
        if (r7 == null) goto L8;
        GlobalBanInterface.b r11 = new GlobalBanInterface.b(r7.open.booleanValue(), r7.cur_score.longValue(), r7.unseal_score.longValue());
        r11.d = r13;
        r11.e = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).vid;
    L9:
        J(r3, r4, r5, r6, r8, r10, r21.banned_notify.detail_url, r11, r13);
        return;
    L8:
        r11 = null;
        goto L9
    }

    private void H(long r10, boolean r12, String r13) {
        com.yy.hiyo.login.account.m.q().O();
        com.yy.base.logger.m.d("WsServiceWrapper", "onNotify logout: kickoff!, code %s, kickoffByOurOtherApp %s", new Object[]{Long.valueOf(r10), Boolean.valueOf(r12)});
        i r0 = new i(this, r12, r10, r13);
        if (com.yy.appbase.account.b.n() <= 0) goto L8;
        if (com.yy.base.g.o == false) goto L8;
        r0.run();
        return;
    L8:
        if (this.d != null) goto L12;
        this.d = new j(this, r0);
        z.i().p(com.yy.framework.core.e.h, this.d);
        return;
    }

    private void I(String r4) {
        com.yy.base.logger.m.l("WsServiceWrapper", "handleUriAudioWarnNotify %s", new Object[]{r4});
        z.i().l(y.b(v2.e, r4));
    }

    private void J(String r17, String r18, String r19, long r20, long r22, boolean r24, String r25, GlobalBanInterface.b r26, String r27) {
        com.yy.hiyo.proto.r.o().g();
        long r14 = com.yy.appbase.account.b.n();
        u.W(new k(this, r17, r18, r19, r20, r22, r24, r25, r26, r27, r14));
        B(r14);
    }

    private void K(RoomDynamicPunishNotify r4) {
        com.yy.base.logger.m.l("WsServiceWrapper", "handleUriDialogWarnNotify %s", new Object[]{r4});
        z.i().l(y.b(v2.f, r4));
    }

    private void L(FeedbackNotify r5) {
        com.yy.appbase.service.app.a r0 = (com.yy.appbase.service.app.a) ServiceManagerProxy.getService(com.yy.appbase.service.app.a.class);
        Object[] r2 = new Object[2];
        r2[0] = VersionUtils.f();
        if (r0 == null) goto L5;
        String r1 = r0.xm();
    L6:
        r2[1] = r1;
        com.yy.base.logger.m.d("WsServiceWrapper", "auto feedback:%s,branch:%s", r2);
        if (com.yy.base.g.f == false) goto L9;
        ToastUtils.q(com.yy.base.g.b, "receive feedback notify", 1);
    L9:
        U(com.yy.framework.core.d.MSG_FEED_BACK_AUTO_REPORT_LOG, r5);
        return;
    L5:
        r1 = "";
        goto L6
    }

    private void M(String r4) {
        com.yy.base.logger.m.l("WsServiceWrapper", "handleUriVideoWarnNotify %s", new Object[]{r4});
        z.i().l(y.b(v2.d, r4));
    }

    private void N() {
        com.yy.hiyo.proto.r.o().B(new g(this));
        com.yy.hiyo.proto.r.o().B(new h(this));
        Q();
    }

    private void O() {
        z.i().p(com.yy.framework.core.e.h, this);
        z.i().p(com.yy.framework.core.e.i, this);
        z.i().p(a0.i0, this);
        N();
        com.yy.hiyo.login.account.m.q().W(new f(this));
    }

    private /* synthetic */ void P(WsStatus r6, String r7, int r8) {
        String r0 = com.yy.hiyo.proto.r.o().q();
        if (r6 != WsStatus.CONNECT_SUCCESS) goto L20;
        z.i().l(y.a(a0.D));
        com.yy.hiyo.push.base.g.b();
        if (this.b == false) goto L8;
        u.X(this.h, com.yy.appbase.abtest.localab.g.b().nextInt(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL));
    L11:
        WsConnectUtils.b(true);
        z.i().l(y.a(com.yy.appbase.notify.a.v));
        if (this.f == true) goto L18;
        boolean r9 = com.yy.hiyo.proto.r.o().v();
        this.f = r9;
        if (r9 == false) goto L18;
        d1.u("ws_stat_connect", true);
        if (d1.e("ws_stat_never_connect") == false) goto L18;
        d1.t("ws_stat_never_connect");
    L18:
        com.yy.hiyo.app.perf.b.z(0, r0, r7, com.yy.hiyo.proto.r.o().s());
        return;
    L8:
        if (com.yy.base.g.p == false) goto L10;
        this.h.run();
        goto L11
    L10:
        this.g = true;
        goto L11
    L20:
        if (r6 != WsStatus.CONNECT_FAIL) goto L22;
    L25:
        com.yy.hiyo.app.perf.b.z(r8, r0, r7, com.yy.hiyo.proto.r.o().s());
        if (com.yy.base.g.o == false) goto L28;
        Bundle r10 = new Bundle();
        r10.putString(RemoteMessageConst.Notification.URL, r0);
        Message r11 = Message.obtain();
        r11.what = com.yy.framework.core.d.MSG_NET_WORK_CHECK_BY_WS_ERROR;
        r11.obj = r7;
        r11.setData(r10);
        v.r().v(r11);
    L28:
        WsConnectUtils.b(false);
        z.i().l(y.b(com.yy.appbase.notify.a.w, r7));
        return;
    L22:
        if (r6 == WsStatus.CONNECTING) goto L28;
        if (com.yy.hiyo.proto.r.o().v() == true) goto L28;
        goto L25
    }

    private void Q() {
        if (d1.e("ws_stat_connect") == false) goto L8;
        boolean r1 = d1.g("ws_stat_connect", true);
        if (d1.e("ws_stat_never_connect") == false) goto L7;
        com.yy.hiyo.app.perf.b.A(r1, d1.g("ws_stat_never_connect", false));
        goto L8
    L7:
        com.yy.hiyo.app.perf.b.A(r1, false);
    L8:
        boolean r2 = com.yy.hiyo.proto.r.o().v();
        if (com.yy.base.env.l.K() == false) goto L13;
        if (r2 == true) goto L13;
        d1.u("ws_stat_never_connect", true);
    L13:
        if (this.f == true) goto L21;
        this.f = r2;
        if (r2 == false) goto L19;
        d1.u("ws_stat_connect", true);
        if (d1.e("ws_stat_never_connect") == false) goto L22;
        d1.t("ws_stat_never_connect");
        return;
    L22:
        return;
    L19:
        d1.u("ws_stat_connect", !com.yy.base.utils.network.g.N(com.yy.base.g.b));
        return;
    }

    private void R(GlobalBanInterface.b r3) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class) == null) goto L6;
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).dL(r3);
        return;
    }

    private void S(String r4) {
        v.r().j(com.yy.appbase.a.u, 1);
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r4;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }

    private void T(int r2, int r3, int r4, Object r5) {
        v.r().d(r2, r3, r4, r5);
    }

    private void U(int r3, Object r4) {
        v.r().d(r3, 0, 0, r4);
    }

    private void V(int r2) {
        v.r().i(r2);
    }

    private void W(String r4) {
        com.yy.base.logger.m.l("WsServiceWrapper", "showSafelyReviewDialog", new Object[0]);
        com.yy.hiyo.app.serverwrapper.appeal.b r0 = new com.yy.hiyo.app.serverwrapper.appeal.b(r4);
        com.yy.framework.core.ui.dialog.frame.h r5 = this.a.a();
        if (r5 != null) goto L5;
        return;
    L5:
        r5.x(r0);
    }

    private void X() {
        u.W(new l(this));
    }

    public static /* synthetic */ void b(b r0, WsStatus r1, String r2, int r3) {
        r0.P(r1, r2, r3);
    }

    static /* synthetic */ boolean c(b r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ boolean d(b r0) {
        return r0.g;
    }

    static /* synthetic */ void e(b r0, RoomDynamicPunishNotify r1) {
        r0.K(r1);
    }

    static /* synthetic */ boolean f(b r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ t g(b r0) {
        return r0.d;
    }

    static /* synthetic */ t h(b r0, t r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void i(b r0, int r1, int r2, int r3, Object r4) {
        r0.T(r1, r2, r3, r4);
    }

    static /* synthetic */ BannedDialog j(b r0) {
        return r0.i;
    }

    static /* synthetic */ BannedDialog k(b r0, BannedDialog r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ BannedDialog l(b r0, String r1, String r2, String r3, long r4, long r6, int r8, boolean r9, String r10, GlobalBanInterface.b r11) {
        return r0.D(r1, r2, r3, r4, r6, r8, r9, r10, r11);
    }

    static /* synthetic */ void m(b r0, String r1) {
        r0.S(r1);
    }

    static /* synthetic */ void n(b r0, GlobalBanInterface.b r1) {
        r0.R(r1);
    }

    static /* synthetic */ void o(b r0, long r1) {
        r0.C(r1);
    }

    static /* synthetic */ void p(b r0, int r1) {
        r0.V(r1);
    }

    static /* synthetic */ String q(b r0, String r1, String r2) {
        return r0.E(r1, r2);
    }

    static /* synthetic */ n r(b r0) {
        return r0.a;
    }

    static /* synthetic */ void s(b r0, String r1) {
        r0.W(r1);
    }

    static /* synthetic */ void t(b r0, long r1, boolean r3, String r4) {
        r0.H(r1, r3, r4);
    }

    static /* synthetic */ void u(b r0) {
        r0.X();
    }

    static /* synthetic */ void v(b r0, InformAgainst r1) {
        r0.G(r1);
    }

    static /* synthetic */ t w(b r0) {
        return r0.c;
    }

    static /* synthetic */ t x(b r0, t r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void y(b r0, FeedbackNotify r1) {
        r0.L(r1);
    }

    static /* synthetic */ void z(b r0, String r1) {
        r0.M(r1);
    }

    @Override // com.yy.hiyo.proto.callback.h
    public void a(final WsStatus r1, String r2, final int r3, final String r4) {
        boolean r5 = com.yy.base.g.a;
        u.W(new com.yy.hiyo.app.serverwrapper.a(this, r1, r4, r3));
    }

    @Override // com.yy.framework.core.t
    public void notify(y r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = r4.a;
        if (r0 != com.yy.framework.core.e.h) goto L11;
        if (com.yy.hiyo.proto.r.o().v() == false) goto L9;
        a(WsStatus.CONNECT_SUCCESS, com.yy.hiyo.proto.r.o().i(), 0, "");
    L9:
        com.yy.hiyo.proto.r.o().e(this);
        com.yy.hiyo.module.externalpack.a.a.b(this.a);
        return;
    L11:
        if (r0 != com.yy.framework.core.e.i) goto L14;
        u.W(new m(this));
        return;
    L14:
        if (r0 != a0.i0) goto L19;
        F((GlobalBanInterface.a) r4.b);
        return;
    }
}
