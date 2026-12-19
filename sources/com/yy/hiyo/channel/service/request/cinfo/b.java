package com.yy.hiyo.channel.service.request.cinfo;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import biz.CDynamic;
import biz.CInfo;
import biz.PluginInfo;
import biz.PluginType;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.c5;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.proto.r;
import common.ERet;
import common.Result;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.ihago.base.tag.Tag;
import net.ihago.channel.srv.mgr.CloseRoomReq;
import net.ihago.channel.srv.mgr.CloseRoomRes;
import net.ihago.channel.srv.mgr.CreateReq;
import net.ihago.channel.srv.mgr.CreateRes;
import net.ihago.channel.srv.mgr.DisbandReq;
import net.ihago.channel.srv.mgr.DisbandRes;
import net.ihago.channel.srv.mgr.DoNotDisturbReq;
import net.ihago.channel.srv.mgr.DoNotDisturbRes;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.GetCInfoListReq;
import net.ihago.channel.srv.mgr.GetCInfoListRes;
import net.ihago.channel.srv.mgr.GetCInfoReq;
import net.ihago.channel.srv.mgr.GetCInfoRes;
import net.ihago.channel.srv.mgr.GetEnterTokenReq;
import net.ihago.channel.srv.mgr.GetEnterTokenRes;
import net.ihago.channel.srv.mgr.ModifyReq;
import net.ihago.channel.srv.mgr.ModifyRes;
import net.ihago.channel.srv.mgr.SetChannelBGIMGReq;
import net.ihago.channel.srv.mgr.SetChannelBGIMGRes;
import net.ihago.channel.srv.mgr.SetLightEffectReq;
import net.ihago.channel.srv.mgr.SetLightEffectRes;

/* JADX INFO: loaded from: classes7.dex */
public class b extends com.yy.hiyo.channel.base.a {
    private static ArrayList<WeakReference<o>> d;
    private com.yy.hiyo.channel.service.request.b<com.yy.hiyo.channel.base.a.c> b;
    private com.yy.hiyo.channel.service.request.b<com.yy.hiyo.channel.base.a.b> c;

    class a extends com.yy.hiyo.proto.callback.d<CreateRes> {
        final boolean d;
        final ChannelPluginData f;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.create.a g;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.a h;
        final /* synthetic */ long i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$a$a, reason: collision with other inner class name */
        class RunnableC1724a implements Runnable {
            final /* synthetic */ a a;

            RunnableC1724a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.service.j.a r0 = this.a.h;
                if (r0 == null) goto L5;
                r0.a(100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "createChannel Timeout params:%s!", new Object[]{this.a.g});
                com.yy.hiyo.channel.base.a.o("channel/create", SystemClock.uptimeMillis() - this.a.i, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$a$b, reason: collision with other inner class name */
        class RunnableC1725b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ a c;

            RunnableC1725b(a r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.service.j.a r0 = this.c.h;
                if (r0 == null) goto L9;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.a;
                if (r4 != null) goto L8;
                r4 = "";
            L8:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.b);
                r0.a(100, "", new Exception(r3.toString()));
            L9:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "createChannel netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/create", SystemClock.uptimeMillis() - this.c.i, false, this.b);
            }
        }

        a(com.yy.hiyo.channel.base.bean.create.a r1, com.yy.hiyo.channel.base.service.j.a r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.d = r1.r;
            this.f = r1.o;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((CreateRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1725b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1724a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull CreateRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable CreateRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull CreateRes r11, long r12, String r14) {
            if (r.u(r12) == false) goto L10;
            ChannelInfo r15 = com.yy.hiyo.channel.base.a.m(r11.cinfo);
            r15.channelTemplateId = r11.channel_template_id;
            ChannelDetailInfo r13 = new ChannelDetailInfo();
            r13.extInfo.isShowGamePanel = this.d;
            r13.baseInfo = r15;
            r13.dynamicInfo = new ChannelDynamicInfo();
            com.yy.hiyo.channel.base.service.j.a r0 = this.h;
            if (r0 == null) goto L7;
            r0.h(r13);
        L7:
            b.q(r15);
            com.yy.base.logger.m.l("ChannelRequest_Cinfo", "createChannel success info:%s", new Object[]{r13});
            long r5 = SystemClock.uptimeMillis() - this.i;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/create", r5, r7, r12);
            return;
        L10:
            if (this.h == null) goto L53;
            String r1 = "";
            if (r12 != ECode.CHANNEL_NUM_LIMIT.getValue()) goto L14;
        L47:
            this.h.c(r14);
        L48:
            Object[] r16 = new Object[2];
            r16[0] = Long.valueOf(r12);
            Result r17 = r11.result;
            if (r17 == null) goto L51;
            r1 = r17.errmsg;
        L51:
            r16[1] = r1;
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "createChannel error code:%d,errortips:%s", r16);
            r5 = SystemClock.uptimeMillis() - this.i;
            r7 = false;
            goto L8
        L14:
            if (r12 == ECode.MAX_CHANNEL_COUNT_LIMIT.getValue()) goto L47;
            if (r12 != ECode.SENSITIVE.getValue()) goto L20;
            this.h.d(this.g, r14);
            goto L48
        L20:
            if (r12 != ECode.NO_PERMIT.getValue()) goto L22;
        L46:
            this.h.e(r14);
            goto L48
        L22:
            if (r12 == ERet.kRetErrPermissionDenied.getValue()) goto L46;
            if (r12 != ECode.CAN_NOT_USE_OLD_VERSION.getValue()) goto L28;
            this.h.g(r14);
            goto L48
        L28:
            if (r12 != ECode.CREATE_FAMILY_APPLY.getValue()) goto L31;
            this.h.f(r14);
            goto L48
        L31:
            if (r12 != ECode.FAMILY_CREATE_FROZE.getValue()) goto L34;
            this.h.b(r11.family_create_froze_seconds);
            goto L48
        L34:
            if (com.yy.hiyo.proto.callback.d.k(r11.result) == false) goto L40;
            com.yy.hiyo.channel.base.service.j.a r4 = this.h;
            int r8 = 1016;
            StringBuilder r9 = new StringBuilder();
            r9.append("code:");
            r9.append(r12);
            r9.append(" msg:");
            if (r14 != null) goto L39;
            r14 = "";
        L39:
            r9.append(r14);
            Exception r10 = new Exception(r9.toString());
        L45:
            r4.a(r8, "", r10);
            goto L48
        L40:
            r4 = this.h;
            r8 = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
            StringBuilder r18 = new StringBuilder();
            r18.append("code:");
            r18.append(r12);
            r18.append(" msg:");
            if (r14 != null) goto L44;
            r14 = "";
        L44:
            r18.append(r14);
            r10 = new Exception(r18.toString());
            goto L45
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$b, reason: collision with other inner class name */
    class C1726b extends com.yy.hiyo.proto.callback.d<SetLightEffectRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.a.g d;
        final /* synthetic */ b f;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$b$a */
        class a implements Runnable {
            final /* synthetic */ C1726b a;

            a(C1726b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "updateLightEffect retryWhenTimeout", new Object[0]);
                com.yy.hiyo.channel.base.a.g r0 = this.a.d;
                if (r0 == null) goto L6;
                r0.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "retryWhenTimeout", new Exception("updateLightEffect retryWhenTimeout"));
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$b$b, reason: collision with other inner class name */
        class RunnableC1727b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ C1726b c;

            RunnableC1727b(C1726b r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "updateLightEffect retryWhenError reason:%s code:%d", new Object[]{this.a, Integer.valueOf(this.b)});
                com.yy.hiyo.channel.base.a.g r0 = this.c.d;
                if (r0 == null) goto L10;
                String r2 = this.a;
                StringBuilder r4 = new StringBuilder();
                r4.append("code:");
                r4.append(this.b);
                r4.append(" msg:");
                String r5 = this.a;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r0.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r2, new Exception(r4.toString()));
                return;
            }
        }

        C1726b(b r1, com.yy.hiyo.channel.base.a.g r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((SetLightEffectRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1727b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull SetLightEffectRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable SetLightEffectRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull SetLightEffectRes r5, long r6, String r8) {
            if (r.u(r6) == false) goto L7;
            com.yy.hiyo.channel.base.a.g r7 = this.d;
            if (r7 == null) goto L15;
            r7.onSuccess();
            return;
        L15:
            return;
        L7:
            com.yy.hiyo.channel.base.a.g r9 = this.d;
            if (r9 == null) goto L17;
            StringBuilder r2 = new StringBuilder();
            r2.append("code:");
            r2.append(r6);
            r2.append(" msg:");
            if (r8 == null) goto L12;
            String r10 = r8;
        L13:
            r2.append(r10);
            r9.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r8, new Exception(r2.toString()));
            return;
        L12:
            r10 = "";
            goto L13
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<ModifyRes> {
        final /* synthetic */ CInfo d;
        final /* synthetic */ long f;
        final /* synthetic */ com.yy.hiyo.channel.base.a.g g;
        final /* synthetic */ CInfo h;
        final /* synthetic */ b i;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.a.g r0 = this.a.g;
                if (r0 == null) goto L5;
                r0.a(100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "modifyCinfo error Timeout cid:%s", new Object[]{this.a.d.cid});
                com.yy.hiyo.channel.base.a.o("channel/cmodefy", SystemClock.uptimeMillis() - this.a.f, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$c$b, reason: collision with other inner class name */
        class RunnableC1728b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ c c;

            RunnableC1728b(c r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.a.g r0 = this.c.g;
                if (r0 == null) goto L9;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.a;
                if (r4 != null) goto L8;
                r4 = "";
            L8:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.b);
                r0.a(100, "", new Exception(r3.toString()));
            L9:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "modifyCinfo netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/cmodefy", SystemClock.uptimeMillis() - this.c.f, false, this.b);
            }
        }

        c(b r1, CInfo r2, long r3, com.yy.hiyo.channel.base.a.g r5, CInfo r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r5;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ModifyRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1728b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull ModifyRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable ModifyRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull ModifyRes r12, long r13, String r15) {
            if (r.u(r13) == false) goto L16;
            if (ChannelDefine.a == true) goto L7;
            com.yy.base.logger.m.l("ChannelRequest_Cinfo", "modifyCinfo success cid:%s, new cinfo:%s", new Object[]{this.d.cid, com.yy.hiyo.channel.base.a.m(r12.cinfo)});
        L7:
            com.yy.hiyo.channel.base.a.o("channel/cmodefy", SystemClock.uptimeMillis() - this.f, true, r13);
            com.yy.hiyo.channel.base.a.g r0 = this.g;
            if (r0 == null) goto L11;
            r0.onSuccess();
        L11:
            if (com.yy.base.utils.r.e(this.h.name) == true) goto L69;
            com.yy.hiyo.channel.base.a.g r1 = this.g;
            if (r1 == null) goto L69;
            r1.g(r12.tag_id);
        L69:
            if (r13 == ECode.CHANNEL_MODIFY_MONEY_NOT_ALLOWED.getValue()) goto L71;
            return;
        L71:
            if (TextUtils.isEmpty(r15) == true) goto L75;
            ToastUtils.q(com.yy.base.g.b, r15, 1);
            return;
        L75:
            return;
        L16:
            if (this.g == null) goto L69;
            if (com.yy.base.g.f == true) goto L20;
        L22:
            String r2 = "";
            if (r13 == ECode.CHANNEL_RENAME_LIMIT.getValue()) goto L31;
            if (r13 == ECode.CHANNEL_MODIFY_MONEY_NOT_ALLOWED.getValue()) goto L31;
            if (r13 == ECode.NO_ARROW.getValue()) goto L31;
            if (r13 == ECode.CHANNEL_MOD_NAME_LIMIT.getValue()) goto L31;
        L35:
            if (r13 != ECode.NO_PERMIT.getValue()) goto L37;
        L60:
            this.g.c();
        L61:
            Object[] r5 = new Object[3];
            r5[0] = this.d.cid;
            r5[1] = Long.valueOf(r13);
            Result r14 = r12.result;
            if (r14 == null) goto L64;
            r2 = r14.errmsg;
        L64:
            r5[2] = r2;
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "modify error cid:%s, code:%d,errortips:%s", r5);
            if (ChannelDefine.a == true) goto L67;
            CInfo r3 = this.d;
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "modifyCinfo error cid:%s, cInfo:%s", new Object[]{r3.cid, r3.toString()});
        L67:
            com.yy.hiyo.channel.base.a.o("channel/cmodefy", SystemClock.uptimeMillis() - this.f, false, r13);
            goto L69
        L37:
            if (r13 == ERet.kRetErrPermissionDenied.getValue()) goto L60;
            if (r13 != ECode.SENSITIVE.getValue()) goto L43;
            this.g.e();
            goto L61
        L43:
            if (r13 != ECode.CHANNEL_MODIFY_CREATE_UID_LIMIT.getValue()) goto L46;
            this.g.d();
            goto L61
        L46:
            if (r13 == ECode.CHANNEL_MODIFY_CHANNEL_TYPE_LIMIT.getValue()) goto L48;
        L50:
            int r6 = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
            if (r13 != ECode.RATELIMIT.getValue()) goto L53;
        L54:
            r6 = 1016;
        L55:
            com.yy.hiyo.channel.base.a.g r7 = this.g;
            StringBuilder r8 = new StringBuilder();
            r8.append("code:");
            r8.append(r13);
            r8.append(" msg:");
            if (r15 == null) goto L58;
            String r9 = r15;
        L59:
            r8.append(r9);
            r7.a(r6, "", new Exception(r8.toString()));
            goto L61
        L58:
            r9 = "";
            goto L59
        L53:
            if (com.yy.hiyo.proto.callback.d.k(r12.result) == false) goto L55;
        L48:
            if (r12.label_modify_secs.longValue() <= 0) goto L50;
            com.yy.hiyo.channel.base.a.g r10 = this.g;
            String r11 = x0.l(R.string.channel_change_category_fail_tips, new Object[]{CommonExtensionsKt.g(2592000L)});
        L33:
            r10.f(r11);
        L31:
            if (p1.G(r12.result.errmsg) == false) goto L35;
            r10 = this.g;
            r11 = r12.result.errmsg;
            goto L33
        L20:
            if (r13 == ECode.CHANNEL_RENAME_LIMIT.getValue()) goto L22;
            ECode.NO_ARROW.getValue();
            goto L22
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<DoNotDisturbRes> {
        final /* synthetic */ v0.g d;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ long h;
        final /* synthetic */ b i;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.a;
                v0.g r1 = r0.d;
                if (r1 == null) goto L5;
                r1.a(r0.f, 100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "updateDoNotDisturb error Timeout cid:%s", new Object[]{this.a.f});
                com.yy.hiyo.channel.base.a.o("channel/setdonotdisturb", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$d$b, reason: collision with other inner class name */
        class RunnableC1729b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ d c;

            RunnableC1729b(d r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.c;
                v0.g r1 = r0.d;
                if (r1 == null) goto L9;
                String r2 = r0.f;
                StringBuilder r4 = new StringBuilder();
                String r5 = this.a;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r4.append(" code:");
                r4.append(this.b);
                r1.a(r2, 100, "", new Exception(r4.toString()));
            L9:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "updateDoNotDisturb netError cid:%s,code:%d, reason:%s!", new Object[]{this.c.f, Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/setdonotdisturb", SystemClock.uptimeMillis() - this.c.h, false, this.b);
            }
        }

        d(b r1, v0.g r2, String r3, boolean r4, long r5) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((DoNotDisturbRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1729b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull DoNotDisturbRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable DoNotDisturbRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull DoNotDisturbRes r11, long r12, String r14) {
            if (r.u(r12) == false) goto L9;
            v0.g r13 = this.d;
            if (r13 == null) goto L7;
            r13.c(this.f, this.g);
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Cinfo", "updateDoNotDisturb  success cid:%s!", new Object[]{this.f});
            long r5 = SystemClock.uptimeMillis() - this.h;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/setdonotdisturb", r5, r7, r12);
            return;
        L9:
            v0.g r0 = this.d;
            if (r0 == null) goto L23;
            String r4 = "";
            if (r0 == null) goto L18;
            String r6 = this.f;
            StringBuilder r8 = new StringBuilder();
            r8.append("code:");
            r8.append(r12);
            r8.append(" msg:");
            if (r14 != null) goto L17;
            r14 = "";
        L17:
            r8.append(r14);
            r0.a(r6, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r8.toString()));
        L18:
            Object[] r15 = new Object[3];
            r15[0] = this.f;
            r15[1] = Long.valueOf(r12);
            Result r16 = r11.result;
            if (r16 == null) goto L21;
            r4 = r16.errmsg;
        L21:
            r15[2] = r4;
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "updateDoNotDisturb error cid:%s,code:%d,errortips:%s", r15);
            r5 = SystemClock.uptimeMillis() - this.h;
            r7 = false;
            goto L8
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<GetEnterTokenRes> {
        final /* synthetic */ y.e d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ b h;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.a;
                y.e r1 = r0.d;
                if (r1 == null) goto L5;
                r1.a(r0.f, 100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getInviteEnterToken error Timeout cid:%s", new Object[]{this.a.f});
                com.yy.hiyo.channel.base.a.o("channel/getentertoken", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$e$b, reason: collision with other inner class name */
        class RunnableC1730b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ e c;

            RunnableC1730b(e r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.c;
                y.e r1 = r0.d;
                if (r1 == null) goto L9;
                String r2 = r0.f;
                StringBuilder r4 = new StringBuilder();
                String r5 = this.a;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r4.append(" code:");
                r4.append(this.b);
                r1.a(r2, 100, "", new Exception(r4.toString()));
            L9:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getInviteEnterToken netError cid:%s, code:%d, reason:%s!", new Object[]{this.c.f, Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/getentertoken", SystemClock.uptimeMillis() - this.c.g, false, this.b);
            }
        }

        e(b r1, y.e r2, String r3, long r4) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetEnterTokenRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1730b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetEnterTokenRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetEnterTokenRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetEnterTokenRes r12, long r13, String r15) {
            if (r.u(r13) == false) goto L9;
            String r14 = r12.enter_token;
            y.e r16 = this.d;
            if (r16 == null) goto L7;
            r16.onSuccess(this.f, r14);
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Cinfo", "getInviteEnterToken success:%s token:%s", new Object[]{this.f, r14});
            long r5 = SystemClock.uptimeMillis() - this.g;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/getentertoken", r5, r7, r13);
            return;
        L9:
            y.e r0 = this.d;
            if (r0 == null) goto L23;
            String r6 = "";
            if (r0 == null) goto L18;
            String r8 = this.f;
            StringBuilder r9 = new StringBuilder();
            r9.append("code:");
            r9.append(r13);
            r9.append(" msg:");
            if (r15 != null) goto L17;
            r15 = "";
        L17:
            r9.append(r15);
            r0.a(r8, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r9.toString()));
        L18:
            Object[] r17 = new Object[3];
            r17[0] = this.f;
            r17[1] = Long.valueOf(r13);
            Result r18 = r12.result;
            if (r18 == null) goto L21;
            r6 = r18.errmsg;
        L21:
            r17[2] = r6;
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getInviteEnterToken error cid:%s,code:%d,errortips:%s", r17);
            r5 = SystemClock.uptimeMillis() - this.g;
            r7 = false;
            goto L8
        }
    }

    class f extends com.yy.hiyo.proto.callback.k<SetChannelBGIMGRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.a.g g;
        final /* synthetic */ b h;

        f(b r1, com.yy.hiyo.channel.base.a.g r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((SetChannelBGIMGRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            this.g.a(r4, r3, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((SetChannelBGIMGRes) r1, r2, r4);
        }

        public void x(@NonNull SetChannelBGIMGRes r1, long r2, String r4) {
            if (r.u(r2) == false) goto L5;
            this.g.onSuccess();
            return;
        L5:
            this.g.a((int) r2, r4, null);
        }
    }

    class g extends com.yy.hiyo.proto.callback.k<SetChannelBGIMGRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.a.g g;
        final /* synthetic */ b h;

        g(b r1, com.yy.hiyo.channel.base.a.g r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((SetChannelBGIMGRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            this.g.a(r4, r3, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((SetChannelBGIMGRes) r1, r2, r4);
        }

        public void x(@NonNull SetChannelBGIMGRes r1, long r2, String r4) {
            if (r.u(r2) == false) goto L5;
            this.g.onSuccess();
            return;
        L5:
            this.g.a((int) r2, r4, null);
        }
    }

    class h implements com.yy.hiyo.channel.base.a.g {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ boolean b;
        final /* synthetic */ b c;

        h(b r1, com.yy.appbase.callback.b r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void a(int r2, String r3, Exception r4) {
            com.yy.appbase.callback.b r5 = this.a;
            if (r5 == null) goto L6;
            r5.W8(r2, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void c() {
            com.yy.hiyo.channel.base.b.c(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void d() {
            com.yy.hiyo.channel.base.b.a(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void e() {
            com.yy.hiyo.channel.base.b.b(this);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void f(String r1) {
            com.yy.hiyo.channel.base.b.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public /* synthetic */ void g(String r1) {
            com.yy.hiyo.channel.base.b.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.a.g
        public void onSuccess() {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.O1(Boolean.valueOf(this.b), new Object[0]);
            return;
        }
    }

    class i extends com.yy.hiyo.proto.callback.d<CloseRoomRes> {
        final /* synthetic */ b d;

        i(b r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((CloseRoomRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull CloseRoomRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable CloseRoomRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull CloseRoomRes r1, long r2, String r4) {
            r.u(r2);
        }
    }

    class j extends com.yy.hiyo.proto.callback.d<DisbandRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.b d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ b h;

        class a implements Runnable {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "disbandSubGroup Timeout cID:%s", new Object[]{this.a.f});
                j r0 = this.a;
                com.yy.hiyo.channel.base.service.j.b r1 = r0.d;
                if (r1 == null) goto L5;
                r1.b(r0.f, null, 99, "");
            L5:
                com.yy.hiyo.channel.base.a.o("channel/remove", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$j$b, reason: collision with other inner class name */
        class RunnableC1731b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ j c;

            RunnableC1731b(j r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                j r0 = this.c;
                com.yy.hiyo.channel.base.service.j.b r1 = r0.d;
                if (r1 == null) goto L8;
                String r2 = r0.f;
                long r4 = this.a;
                String r3 = this.b;
                if (r3 != null) goto L7;
                r3 = "";
            L7:
                r1.b(r2, null, r4, r3);
            L8:
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "disbandSubGroup netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                com.yy.hiyo.channel.base.a.o("channel/remove", SystemClock.uptimeMillis() - this.c.g, false, this.a);
            }
        }

        j(b r1, com.yy.hiyo.channel.base.service.j.b r2, String r3, long r4) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((DisbandRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1731b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull DisbandRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable DisbandRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull DisbandRes r11, long r12, String r14) {
            if (r.u(r12) == false) goto L10;
            com.yy.hiyo.channel.base.service.j.b r13 = this.d;
            if (r13 == null) goto L7;
            r13.onSuccess(this.f);
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Cinfo", "disbandSubGroup success cID:%s", new Object[]{this.f});
            long r5 = SystemClock.uptimeMillis() - this.g;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/remove", r5, r7, r12);
            return;
        L10:
            if (this.d != null) goto L12;
            return;
        L12:
            if (r12 != ECode.STILL_IN_CHANNEL.getValue()) goto L15;
            this.d.c(this.f);
        L22:
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "disbandSubGroup error code:%d, errortips:%s", new Object[]{Long.valueOf(r12), r14});
            r5 = SystemClock.uptimeMillis() - this.g;
            r7 = false;
            goto L8
        L15:
            if (r12 != ECode.CHANNEL_DELTOP_FORBIDDEN.getValue()) goto L17;
            this.d.a(this.f);
            goto L22
        L17:
            com.yy.hiyo.channel.base.service.j.b r4 = this.d;
            String r6 = this.f;
            if (r14 != null) goto L20;
            String r9 = "";
        L21:
            r4.b(r6, r11, r12, r9);
            goto L22
        L20:
            r9 = r14;
            goto L21
        }
    }

    class k implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.n b;
        final /* synthetic */ com.yy.hiyo.channel.base.a.b c;
        final /* synthetic */ b d;

        k(b r1, String r2, com.yy.hiyo.channel.base.bean.n r3, com.yy.hiyo.channel.base.a.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.r(this.d, this.a, this.b, this.c);
        }
    }

    class l extends com.yy.hiyo.proto.callback.d<GetCInfoRes> {
        final /* synthetic */ String d;
        final /* synthetic */ long f;
        final /* synthetic */ com.yy.hiyo.channel.base.a.b g;
        final /* synthetic */ b h;

        class a implements Runnable {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getChannelInfo Timeout cid:%s!", new Object[]{this.a.d});
                l r0 = this.a;
                b.w(r0.h, r0.d, 100, "", new Exception("Time out!"));
                b.t(this.a.h).d();
                com.yy.hiyo.channel.base.a.o("channel/getcinfo", SystemClock.uptimeMillis() - this.a.f, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$l$b, reason: collision with other inner class name */
        class RunnableC1732b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ l c;

            RunnableC1732b(l r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                l r0 = this.c;
                b r1 = r0.h;
                String r2 = r0.d;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.a;
                if (r4 != null) goto L6;
                r4 = "";
            L6:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.b);
                b.w(r1, r2, 100, "", new Exception(r3.toString()));
                b.t(this.c.h).d();
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getChannelInfo netError cid:%s, code:%d, reason:%s!", new Object[]{this.c.d, Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/getcinfo", SystemClock.uptimeMillis() - this.c.f, false, this.b);
            }
        }

        l(b r1, String r2, long r3, com.yy.hiyo.channel.base.a.b r5) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetCInfoRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1732b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetCInfoRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetCInfoRes r2) {
            if (com.yy.base.g.f == true) goto L7;
            b.t(this.h).d();
            return;
        L7:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetCInfoRes r11, long r12, String r14) {
            if (r.u(r12) == false) goto L21;
            boolean r15 = b.u(r11);
            ChannelInfo r0 = com.yy.hiyo.channel.base.a.m(r11.cinfo);
            ThemeItemBean r5 = ThemeItemBean.toThemeItemBean(r11.party_background);
            r0.partyTheme = r5;
            if (r5 == null) goto L7;
            r0.partyThemeId = r5.getThemeId();
        L7:
            r0.roleCount = r11.role_count.intValue();
            r0.roleLimit = r11.role_limit.intValue();
            if (r0.isTopChannel() == true) goto L10;
        L12:
            long r6 = r11.master_limit.intValue();
        L13:
            r0.masterLimit = r6;
            r0.isBgInReview = !r11.is_bgi_audit_active.booleanValue();
            b.v(this.h, r0, r11.top_online.intValue());
            com.yy.base.logger.m.l("ChannelRequest_Cinfo", "getChannelInfo success cid:%s,info:%s", new Object[]{this.d, r0.toString()});
            com.yy.hiyo.channel.base.a.o("channel/getcinfo", SystemClock.uptimeMillis() - this.f, true, r12);
            if (r15 == false) goto L16;
        L31:
            b.t(this.h).d();
            return;
        L16:
            if (com.yy.base.g.f == false) goto L31;
            throw new RuntimeException("getChannelInfo data from server is not valid!");
        L10:
            if (r0.isFamily() == false) goto L12;
            r6 = r11.cinfo.role_limit.master.longValue();
            goto L13
        L21:
            if (this.g == null) goto L31;
            Object[] r1 = new Object[2];
            r1[0] = Long.valueOf(r12);
            Result r13 = r11.result;
            if (r13 == null) goto L25;
            String r16 = r13.errmsg;
        L26:
            r1[1] = r16;
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getChannelInfo error code:%d,errortips:%s", r1);
            b r17 = this.h;
            String r2 = this.d;
            StringBuilder r4 = new StringBuilder();
            r4.append("code:");
            r4.append(r12);
            r4.append(" msg:");
            if (r14 != null) goto L30;
            r14 = "";
        L30:
            r4.append(r14);
            b.w(r17, r2, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r4.toString()));
            com.yy.hiyo.channel.base.a.o("channel/getcinfo", SystemClock.uptimeMillis() - this.f, false, r12);
            goto L31
        L25:
            r16 = "";
            goto L26
        }
    }

    class m implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ com.yy.hiyo.channel.base.a.c d;
        final /* synthetic */ b f;

        m(b r1, String r2, String r3, long r4, com.yy.hiyo.channel.base.a.c r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.x(this.f, this.a, this.b, this.c, this.d);
        }
    }

    class n extends com.yy.hiyo.proto.callback.d<GetCInfoListRes> {
        final /* synthetic */ String d;
        final /* synthetic */ long f;
        final /* synthetic */ com.yy.hiyo.channel.base.a.c g;
        final /* synthetic */ b h;

        class a implements Runnable {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getTopAndSubChannelInfos Timeout cid:%s", new Object[]{this.a.d});
                n r0 = this.a;
                b.s(r0.h, r0.d, 100, "", new Exception("Time out!"));
                b.y(this.a.h).d();
                com.yy.hiyo.channel.base.a.o("channel/getgroups", SystemClock.uptimeMillis() - this.a.f, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.b$n$b, reason: collision with other inner class name */
        class RunnableC1733b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ n c;

            RunnableC1733b(n r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                n r0 = this.c;
                b r1 = r0.h;
                String r2 = r0.d;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.a;
                if (r4 != null) goto L6;
                r4 = "";
            L6:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.b);
                b.s(r1, r2, 100, "", new Exception(r3.toString()));
                b.y(this.c.h).d();
                com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getTopAndSubChannelInfos netError cid:%s, code:%d, reason:%s!", new Object[]{this.c.d, Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/getgroups", SystemClock.uptimeMillis() - this.c.f, false, this.b);
            }
        }

        n(b r1, String r2, long r3, com.yy.hiyo.channel.base.a.c r5) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetCInfoListRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1733b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetCInfoListRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetCInfoListRes r2) {
            if (com.yy.base.g.f == true) goto L7;
            b.y(this.h).d();
            return;
        L7:
            throw new RuntimeException("ChannelRequest_Cinfo error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetCInfoListRes r16, long r17, String r19) {
            if (r.u(r17) == false) goto L9;
            List<CInfo> r2 = r16.cinfos;
            List<CDynamic> r14 = r16.dynamics;
            b.z(this.h, r2, r14, r16.role_count, r16.role_limit, ThemeItemBean.toThemeItemBean(r16.party_background));
            if (ChannelDefine.a == true) goto L7;
            com.yy.base.logger.m.l("ChannelRequest_Cinfo", "getTopAndSubChannelInfos success cid:%s, staticInfos:%s, dynamicInfos:%s", new Object[]{this.d, r2.toString(), r14.toString()});
        L7:
            com.yy.hiyo.channel.base.a.o("channel/getgroups", SystemClock.uptimeMillis() - this.f, true, r17);
        L19:
            b.y(this.h).d();
            return;
        L9:
            if (this.g == null) goto L19;
            Object[] r3 = new Object[3];
            r3[0] = this.d;
            r3[1] = Long.valueOf(r17);
            Result r1 = r16.result;
            if (r1 == null) goto L13;
            String r4 = r1.errmsg;
        L14:
            r3[2] = r4;
            com.yy.base.logger.m.d("ChannelRequest_Cinfo", "getTopAndSubChannelInfos error cid:%s code:%d,errortips:%s", r3);
            b r5 = this.h;
            String r6 = this.d;
            StringBuilder r7 = new StringBuilder();
            r7.append("code:");
            r7.append(r17);
            r7.append(" msg:");
            if (r19 == null) goto L17;
            String r8 = r19;
        L18:
            r7.append(r8);
            b.s(r5, r6, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r7.toString()));
            com.yy.hiyo.channel.base.a.o("channel/getgroups", SystemClock.uptimeMillis() - this.f, false, r17);
            goto L19
        L17:
            r8 = "";
            goto L18
        L13:
            r4 = "";
            goto L14
        }
    }

    public interface o {
        void a(ChannelInfo r1);
    }

    public b() {
    }

    public static synchronized void A(o r4) {
        monitor-enter(b.class);
        if (r4 != null) goto L26;
        monitor-exit(b.class);
        return;
    L26:
    L23:
        th = move-exception;
        throw th;
    L8:
        if (d != null) goto L10;
        d = new ArrayList(3);     // Catch: Throwable -> L23
    L10:
        o r1 = null;
        Iterator<WeakReference<o>> r2 = d.iterator();     // Catch: Throwable -> L23
    L12:
        if (r2.hasNext() == false) goto L20;
        WeakReference<o> r3 = r2.next();     // Catch: Throwable -> L23
        if (r3 == null) goto L16;
        r1 = r3.get();     // Catch: Throwable -> L23
    L16:
        if (r1 == null) goto L12;
        if (r1 != r4) goto L12;
        monitor-exit(b.class);
        return;
    L20:
        d.add(new WeakReference(r4));     // Catch: Throwable -> L23
        monitor-exit(b.class);
    }

    public static void E(com.yy.hiyo.channel.base.bean.create.a r1, com.yy.hiyo.channel.base.service.j.a r2) {
        G("", r1, r2);
    }

    public static void F(String r5, CInfo r6, com.yy.hiyo.channel.base.bean.create.a r7, com.yy.hiyo.channel.base.service.j.a r8) {
        CreateReq.Builder r9 = new CreateReq.Builder().cinfo(r6).entry_point(Integer.valueOf(r7.j));
        long r0 = r7.k;
        if (r0 > 0) goto L5;
        r9.card_id(Long.valueOf(r0));
    L5:
        ChannelPluginData r1 = r7.o;
        if (r1 == null) goto L9;
        r9.plugin_info(W(r1));
    L9:
        if (p1.G(r7.P) == false) goto L11;
        r9.channel_template_id(r7.P);
    L11:
        r9.channel_template_version(Long.valueOf(com.yy.hiyo.channel.cbase.e.b.getLong("key_last_channel_template_ver", 0)));
        long r2 = SystemClock.uptimeMillis();
        r.o().N(r5, r9.build(), new a(r7, r8, r2));
    }

    public static void G(String r3, com.yy.hiyo.channel.base.bean.create.a r4, com.yy.hiyo.channel.base.service.j.a r5) {
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "createChannel parentCID:%s, params:%s", new Object[]{r3, r4.toString()});
        F(r3, X(r3, r4), r4, r5);
    }

    private void J(String r9, com.yy.hiyo.channel.base.bean.n r10, com.yy.hiyo.channel.base.a.b r11) {
        if (this.c != null) goto L6;
        this.c = new com.yy.hiyo.channel.service.request.b();
    L6:
        if (this.c.c() == false) goto L9;
        this.c.a(r11);
        return;
    L9:
        this.c.e(r11);
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "getChannelInfo cid:%s", new Object[]{r9});
        if (r10 == null) goto L12;
        GetCInfoReq.Builder r12 = new GetCInfoReq.Builder().cid(r9).selector(com.yy.hiyo.channel.base.a.n()).ret_top_party_bg(Boolean.valueOf(r10.a())).ret_top_online(Boolean.valueOf(r10.b()));
        Boolean r0 = Boolean.TRUE;
        GetCInfoReq.Builder r13 = r12.return_roles(r0);
    L13:
        r.o().N(r9, r13.return_bgi_audit_active(r0).build(), new l(this, r9, SystemClock.uptimeMillis(), r11));
        return;
    L12:
        GetCInfoReq.Builder r14 = new GetCInfoReq.Builder().cid(r9).ret_top_party_bg(Boolean.FALSE);
        r0 = Boolean.TRUE;
        r13 = r14.return_roles(r0).selector(com.yy.hiyo.channel.base.a.n());
        goto L13
    }

    private void M(String r7, String r8, long r9, com.yy.hiyo.channel.base.a.c r11) {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.channel.service.request.b();
    L6:
        if (this.b.c() == false) goto L9;
        this.b.a(r11);
        return;
    L9:
        this.b.e(r11);
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "getTopAndSubChannelInfos pid:%s cid:%s, ver:%s", new Object[]{r7, r8, Long.valueOf(r9)});
        r.o().N(r8, new GetCInfoListReq.Builder().cid(r8).return_roles(Boolean.TRUE).selector(com.yy.hiyo.channel.base.a.n()).build(), new n(this, r8, SystemClock.uptimeMillis(), r11));
    }

    private static boolean N(GetCInfoRes r5) {
        if (r5 != null) goto L4;
    L10:
        return false;
    L4:
        if (r5.cinfo.__isDefaultInstance() == true) goto L10;
        if (r5.cinfo.owner.longValue() <= 0) goto L10;
        if (com.yy.base.utils.r.e(r5.cinfo.cid) == true) goto L10;
        return true;
    }

    private static /* synthetic */ void O(com.yy.appbase.callback.b r4, String r5) {
        if (r4 == null) goto L5;
        r4.W8(-1, "proto had been remove", new Object[0]);
    L5:
        com.yy.base.logger.m.d("ChannelRequest_Cinfo", "proto had been remove", new Object[]{r5});
    }

    private void P(CInfo r2, CInfo r3, com.yy.hiyo.channel.base.a.g r4) {
        Q(r2, r3, new ModifyReq.Builder(), r4);
    }

    private void Q(CInfo r12, CInfo r13, ModifyReq.Builder r14, com.yy.hiyo.channel.base.a.g r15) {
        ModifyReq r16 = r14.cinfo(r13).set_fields(r12).build();
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "modify cInfo:%s, \n selector %s", new Object[]{r13.toString(), r12.toString()});
    L6:
        r.o().N(r13.cid, r16, new c(this, r13, SystemClock.uptimeMillis(), r15, r12));
        return;
    L5:
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "modify cInfo:%s", new Object[]{r13.cid});
        goto L6
    }

    private static synchronized void R(ChannelInfo r4) {
        monitor-enter(b.class);
        ArrayList<WeakReference<o>> r1 = d;     // Catch: Throwable -> L22
        if (r1 != null) goto L7;
    L20:
        monitor-exit(b.class);
        return;
    L7:
        if (r1.size() <= 0) goto L20;
        o r2 = null;
        Iterator<WeakReference<o>> r3 = d.iterator();     // Catch: Throwable -> L22
    L10:
        if (r3.hasNext() == false) goto L18;
        WeakReference<o> r5 = r3.next();     // Catch: Throwable -> L22
        if (r5 == null) goto L15;
        r2 = r5.get();     // Catch: Throwable -> L22
    L15:
        if (r2 == null) goto L10;
        r2.a(r4);     // Catch: Throwable -> L22
        goto L10
    L18:
        monitor-exit(b.class);
        return;
    L22:
        th = move-exception;
        throw th;
    }

    private void S(ChannelInfo r3, int r4) {
        List<com.yy.hiyo.channel.base.a.b> r0 = this.c.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<com.yy.hiyo.channel.base.a.b> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().b(r3, r4);
        goto L8
    L13:
        return;
    }

    private void T(String r3, int r4, String r5, Exception r6) {
        List<com.yy.hiyo.channel.base.a.b> r0 = this.c.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<com.yy.hiyo.channel.base.a.b> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().a(r3, r4, r5, r6);
        goto L8
    L13:
        return;
    }

    private void U(String r3, int r4, String r5, Exception r6) {
        List<com.yy.hiyo.channel.base.a.c> r0 = this.b.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<com.yy.hiyo.channel.base.a.c> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().a(r3, r4, r5, r6);
        goto L8
    L13:
        return;
    }

    private void V(List<CInfo> r9, List<CDynamic> r10, List<Integer> r11, List<Integer> r12, ThemeItemBean r13) {
        List<com.yy.hiyo.channel.base.a.c> r0 = this.b.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<com.yy.hiyo.channel.base.a.c> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().b(r9, r10, r11, r12, r13);
        goto L8
    L13:
        return;
    }

    private static PluginInfo W(ChannelPluginData r3) {
        PluginInfo.Builder r0 = new PluginInfo.Builder().pid(r3.getPluginId());
        int r1 = PluginType.PT_CHAT.getValue();
        int r4 = r3.getMode();
        if (r4 != 11) goto L7;
        PluginType r5 = PluginType.PT_KTV;
    L5:
        r1 = r5.getValue();
    L30:
        r0.type(Integer.valueOf(r1));
        return r0.build();
    L7:
        if (r4 != 13) goto L10;
        r5 = PluginType.PT_MAKEFRIENDS;
        goto L5
    L10:
        if (r4 != 14) goto L13;
        r5 = PluginType.PT_RADIO;
        goto L5
    L13:
        if (r4 != 15) goto L16;
        r5 = PluginType.PT_MULTIVIDEO;
        goto L5
    L16:
        if (r4 != 1) goto L19;
        r5 = PluginType.PT_BASE;
        goto L5
    L19:
        if (r4 != 300) goto L22;
        r5 = PluginType.PT_ZHU_LI;
        goto L5
    L22:
        if (r4 != 102) goto L25;
        r5 = PluginType.PT_GAMBLING;
        goto L5
    L25:
        if (r4 != 103) goto L28;
        r5 = PluginType.PT_INTERACTIVE;
        goto L5
    L28:
        if (r4 != 104) goto L30;
        r5 = PluginType.PT_CLOUD_GAME;
        goto L5
    }

    private static CInfo X(String r4, com.yy.hiyo.channel.base.bean.create.a r5) {
        ChannelInfo r0 = new ChannelInfo();
        if (p1.G(r4) == false) goto L6;
    L4:
        r0.pid = r4;
    L8:
        r0.name = r5.b;
        boolean r1 = false;
        if (p1.G(r5.c) == false) goto L11;
        ChannelTag r6 = new ChannelTag();
        r0.tag = r6;
        r6.setTags(new ArrayList(0));
        ChannelTagItem r7 = new ChannelTagItem();
        r7.setTagId(p1.I(r5.c));
        r0.tag.getTags().add(r7);
        r0.tag.inflate(null);
    L11:
        r0.enterMode = r5.q;
        r0.password = r5.p;
        r0.creator = r5.f;
        r0.ownerUid = r5.e;
        if (r5.a != 2) goto L14;
        r1 = true;
    L14:
        r0.isPrivate = r1;
        r0.avatar = r5.n;
        r0.lockEnterMode = r5.u;
        if (r5.h == false) goto L17;
        r0.isSameCity = true;
        r0.sameCityInfo = r5.i;
    L17:
        String r8 = r5.v;
        r0.source = r8;
        r0.joinMode = r5.w;
        if ("hago.family".equals(r8) == false) goto L20;
        r0.joinPayLevel = r5.x;
        r0.joinActiveTime = r5.y;
        r0.joinActiveDays = r5.z;
        r0.joinActiveMic = r5.A;
        r0.joinConditionOr = Boolean.valueOf(r5.B);
    L20:
        r0.firstType = r5.C;
        r0.secondType = r5.D;
        r0.indieGameId = r5.L;
        return com.yy.hiyo.channel.base.a.k(r0);
    L6:
        if (p1.G(r5.g) == false) goto L8;
        r4 = r5.g;
        goto L4
    }

    public static /* synthetic */ void p(com.yy.appbase.callback.b r0, String r1) {
        O(r0, r1);
    }

    static /* synthetic */ void q(ChannelInfo r0) {
        R(r0);
    }

    static /* synthetic */ void r(b r0, String r1, com.yy.hiyo.channel.base.bean.n r2, com.yy.hiyo.channel.base.a.b r3) {
        r0.J(r1, r2, r3);
    }

    static /* synthetic */ void s(b r0, String r1, int r2, String r3, Exception r4) {
        r0.U(r1, r2, r3, r4);
    }

    static /* synthetic */ com.yy.hiyo.channel.service.request.b t(b r0) {
        return r0.c;
    }

    static /* synthetic */ boolean u(GetCInfoRes r0) {
        return N(r0);
    }

    static /* synthetic */ void v(b r0, ChannelInfo r1, int r2) {
        r0.S(r1, r2);
    }

    static /* synthetic */ void w(b r0, String r1, int r2, String r3, Exception r4) {
        r0.T(r1, r2, r3, r4);
    }

    static /* synthetic */ void x(b r0, String r1, String r2, long r3, com.yy.hiyo.channel.base.a.c r5) {
        r0.M(r1, r2, r3, r5);
    }

    static /* synthetic */ com.yy.hiyo.channel.service.request.b y(b r0) {
        return r0.b;
    }

    static /* synthetic */ void z(b r0, List r1, List r2, List r3, List r4, ThemeItemBean r5) {
        r0.V(r1, r2, r3, r4, r5);
    }

    public void B(String r8, FamilyGateInfo r9, com.yy.hiyo.channel.base.a.g r10) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r8;
        CInfo.Builder r11 = new CInfo.Builder();
        if (r9.getWealth() == (-1)) goto L6;
        r0.joinPayLevel = r9.getWealth();
        r11.join_pay_level(1L);
    L6:
        if (r9.getDuration() == (-1)) goto L9;
        r0.joinActiveTime = r9.getDuration();
        r11.join_active_time(1L);
    L9:
        if (r9.getActiveDay() == (-1)) goto L12;
        r0.joinActiveDays = r9.getActiveDay();
        r11.join_active_days(1L);
    L12:
        if (r9.getActiveMic() == (-1)) goto L15;
        r0.joinActiveMic = r9.getActiveMic();
        r11.join_mic_average_time(1L);
    L15:
        if (r9.isOpen() == null) goto L17;
        r0.joinConditionOr = Boolean.valueOf(!r9.isOpen().booleanValue());
        r11.join_condition_or(Boolean.TRUE);
    L17:
        Q(r11.build(), com.yy.hiyo.channel.base.a.k(r0), new ModifyReq.Builder(), r10);
    }

    public void C(String r3, com.yy.hiyo.channel.base.a.g r4) {
        SetChannelBGIMGReq r5 = new SetChannelBGIMGReq.Builder().cid(r3).is_default(Boolean.TRUE).build();
        r.o().M(r5, new g(this, r4));
    }

    public void D(String r4) {
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "closeChannel cID:%s", new Object[]{r4});
        r.o().N(r4, new CloseRoomReq.Builder().cid(r4).build(), new i(this));
    }

    public void H(String r11, com.yy.hiyo.channel.base.service.j.b r12) {
        DisbandReq r0 = new DisbandReq.Builder().cid(r11).build();
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "disbandSubGroup cID:%s", new Object[]{r11});
        r.o().N(r11, r0, new j(this, r12, r11, SystemClock.uptimeMillis()));
    }

    public void I(String r2, com.yy.hiyo.channel.base.bean.n r3, com.yy.hiyo.channel.base.a.b r4) {
        if (u.O() == false) goto L5;
        J(r2, r3, r4);
        return;
    L5:
        u.W(new k(this, r2, r3, r4));
    }

    public void K(String r10, y.e r11) {
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "getInviteEnterToken cid:%s", new Object[]{r10});
        r.o().N(r10, new GetEnterTokenReq.Builder().cid(r10).build(), new e(this, r11, r10, SystemClock.uptimeMillis()));
    }

    public void L(String r8, String r9, long r10, com.yy.hiyo.channel.base.a.c r12, boolean r13) {
        if (u.O() == false) goto L5;
        M(r8, r9, r10, r12);
        return;
    L5:
        u.W(new m(this, r8, r9, r10, r12));
    }

    public void Y(String r2, String r3, boolean r4, com.yy.hiyo.channel.base.a.g r5) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.announcement = r3;
        CInfo.Builder r6 = new CInfo.Builder();
        r6.bulletin("1");
        ModifyReq.Builder r7 = new ModifyReq.Builder().push_bulletin(Boolean.valueOf(r4));
        Q(r6.build(), com.yy.hiyo.channel.base.a.k(r0), r7, r5);
    }

    public void Z(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.avatar = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.avatar("1");
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void a0(String r2, int r3, String r4, int r5, com.yy.hiyo.channel.base.a.g r6) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.enterMode = r3;
        r0.password = r4;
        r0.lockEnterMode = r5;
        CInfo.Builder r7 = new CInfo.Builder();
        r7.enter_mode(1);
        r7.password(r4);
        if (r5 == (-1)) goto L5;
        r7.lock_enter_mode(Integer.valueOf(r5));
    L5:
        P(r7.build(), com.yy.hiyo.channel.base.a.k(r0), r6);
    }

    public void b0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.guestSpeakLimitBitmask = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.guest_speak_limit(1);
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void c0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.intro = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.intro("1");
        ModifyReq.Builder r6 = new ModifyReq.Builder();
        Q(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r6, r4);
    }

    public void d0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.name = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.name("1");
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void e0(String r2, boolean r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.noShowInPublic = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.not_show_in_public(Boolean.TRUE);
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void f0(String r2, boolean r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        if (r3 == false) goto L5;
        int r5 = 5;
    L6:
        r0.channelShowPermit = r5;
        CInfo.Builder r6 = new CInfo.Builder();
        r6.channel_show_permit(1);
        P(r6.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
        return;
    L5:
        r5 = 1;
        goto L6
    }

    public void g0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.roomAvatar = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.room_avatar("1");
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void h0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.speakMode = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.speak_mode(1);
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void i0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.voiceEnterMode = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.channel_voice_enter_mode(1);
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void j0(final String r1, boolean r2, double r3, double r5, final com.yy.appbase.callback.b<Boolean> r7) {
        u.W(new com.yy.hiyo.channel.service.request.cinfo.a(r7, r1));
    }

    public void k0(String r4, int r5, int r6, boolean r7, com.yy.hiyo.channel.base.a.g r8) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r4;
        r0.firstType = r5;
        r0.secondType = r6;
        CInfo.Builder r9 = new CInfo.Builder();
        r9.first_type(1);
        r9.second_type(1);
        if (r5 != 3) goto L26;
        if (r7 == false) goto L26;
        com.yy.appbase.unifyconfig.config.a r10 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_CHAT_CLASSIFICATION);
        if ((r10 instanceof c5) == false) goto L26;
        List<GroupChatClassificationData> r11 = ((c5) r10).a();
        if (com.yy.base.utils.r.f(r11) == true) goto L26;
        Iterator<GroupChatClassificationData> r12 = r11.iterator();
    L11:
        if (r12.hasNext() == false) goto L26;
        GroupChatClassificationData r1 = r12.next();
        if (r1.getId() != r5) goto L11;
        List<GroupChatClassificationData> r13 = r1.getSubClassification();
        if (com.yy.base.utils.r.f(r13) == true) goto L26;
        Iterator<GroupChatClassificationData> r14 = r13.iterator();
    L18:
        if (r14.hasNext() == false) goto L26;
        GroupChatClassificationData r15 = r14.next();
        if (r15.getId() != r6) goto L18;
        if (com.yy.base.utils.r.f(r15.getGameIds()) == true) goto L26;
        String r16 = r15.getGameIds().get(0);
        if (p1.G(r16) == false) goto L26;
        r0.indieGameId = r16;
        r0.source = "hago.indiegame";
        r9.indie_gameid = "1";
        r9.source = "1";
    L26:
        P(r9.build(), com.yy.hiyo.channel.base.a.k(r0), r8);
    }

    public void l0(String r2, int r3, int r4, int r5, com.yy.hiyo.channel.base.a.g r6) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.postSyncRole = r4;
        r0.postSyncContent = r3;
        r0.postOperRole = r5;
        CInfo.Builder r7 = new CInfo.Builder();
        r7.post_sync_role(Integer.valueOf(r4));
        r7.post_sync_content(Integer.valueOf(r3));
        r7.post_oper_role(Integer.valueOf(r5));
        P(r7.build(), com.yy.hiyo.channel.base.a.k(r0), r6);
    }

    public void m0(String r2, int r3, int r4, com.yy.hiyo.channel.base.a.g r5) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.postSyncRole = r4;
        r0.postSyncContent = r3;
        CInfo.Builder r6 = new CInfo.Builder();
        r6.post_sync_role(Integer.valueOf(r4));
        r6.post_sync_content(Integer.valueOf(r3));
        P(r6.build(), com.yy.hiyo.channel.base.a.k(r0), r5);
    }

    public void n0(String r12, boolean r13, v0.g r14) {
        DoNotDisturbReq r0 = new DoNotDisturbReq.Builder().cid(r12).notify(Boolean.valueOf(!r13)).build();
        com.yy.base.logger.m.l("ChannelRequest_Cinfo", "updateDoNotDisturb cid:%s, switchOn:%d", new Object[]{r12, Integer.valueOf(r13 ? 1 : 0)});
        r.o().N(r12, r0, new d(this, r14, r12, r13, SystemClock.uptimeMillis()));
    }

    public void o0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        SetChannelBGIMGReq r5 = new SetChannelBGIMGReq.Builder().cid(r2).img(r3).is_default(Boolean.FALSE).build();
        r.o().M(r5, new f(this, r4));
    }

    public void p0(String r3, String r4, com.yy.hiyo.channel.base.a.g r5) {
        SetLightEffectReq r6 = new SetLightEffectReq.Builder().cid(r3).affect(r4).build();
        r.o().N(r3, r6, new C1726b(this, r5));
    }

    public void q0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.openVoiceChatMode = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.voice_mode(1);
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void r0(String r2, boolean r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.isPrivate = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.is_private(Boolean.TRUE);
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void s0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r2;
        r0.joinMode = r3;
        CInfo.Builder r5 = new CInfo.Builder();
        r5.join_mode(1);
        P(r5.build(), com.yy.hiyo.channel.base.a.k(r0), r4);
    }

    public void t0(String r3, boolean r4, com.yy.appbase.callback.b<Boolean> r5) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r3;
        r0.sendPicSwitch = r4;
        CInfo.Builder r6 = new CInfo.Builder();
        r6.pic_send_mod(1);
        P(r6.build(), com.yy.hiyo.channel.base.a.k(r0), new h(this, r5, r4));
    }

    public void u0(String r5, ArrayList<String> r6, com.yy.hiyo.channel.base.a.g r7) {
        ChannelInfo r0 = new ChannelInfo();
        r0.gid = r5;
        r0.tag = new ChannelTag();
        Iterator<String> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        String r9 = r8.next();
        if (com.yy.base.utils.r.e(r9) == true) goto L4;
        if (r0.tag.getTags() != null) goto L10;
        r0.tag.setTags(new ArrayList(1));
    L10:
        r0.tag.getTags().add(new ChannelTagItem(p1.I(r9)));
        goto L4
    L11:
        CInfo.Builder r10 = new CInfo.Builder();
        r10.tags(Collections.singletonList(new Tag.Builder().tid("1").build()));
        P(r10.build(), com.yy.hiyo.channel.base.a.k(r0), r7);
    }
}
