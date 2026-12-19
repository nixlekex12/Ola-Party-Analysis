package com.yy.im.module.room.refactor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.service.l;
import com.yy.appbase.service.m;
import com.yy.appbase.service.n;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.n0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.d0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.IMConfigData;
import com.yy.hiyo.channel.base.bean.IMReportData;
import com.yy.hiyo.channel.base.bean.k0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.teamgame.TeamModeHelper;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.hiyo.im.base.data.MtProfileData;
import com.yy.hiyo.matchlistbase.tag.MatchTagsData;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.im.chatim.IMContext;
import com.yy.im.module.room.refactor.game.IMGameVM;
import com.yy.im.module.room.refactor.viewmodel.HiidoReportVM;
import com.yy.im.module.room.refactor.viewmodel.ImGiftVM;
import com.yy.im.module.room.refactor.viewmodel.ImPublicScreenVM;
import com.yy.im.module.room.refactor.viewmodel.ImTeamUpVM;
import com.yy.im.module.room.utils.NoSocialGuideHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ai.srv.chatagent.ChatFeedbackReq;
import net.ihago.im.srv.emoji.ECode;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.im.srv.emoji.Source;
import net.ihago.ymicro.api.hmtagmgr.GetIMCardReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImClickEventHandler extends com.yy.im.module.room.refactor.a {

    @NotNull
    public static final a l = null;

    @NotNull
    private final IMContext a;

    @NotNull
    private final Context b;
    private final long c;

    @NotNull
    private final kotlin.j d;

    @Nullable
    private PopupWindow e;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;
    private boolean i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    @Nullable
    private List<Integer> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l {
        final /* synthetic */ ImClickEventHandler a;
        final /* synthetic */ com.yy.im.model.a b;
        final /* synthetic */ String c;

        public static final class a implements m {
            final /* synthetic */ ImClickEventHandler a;

            a(ImClickEventHandler r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.m
            public void onError(int r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "errorMsg");
                com.yy.base.logger.m.l("CustomEmoji", "addCustomEmijo code:%d msg:$%s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r3)});
                ImClickEventHandler.g0(this.a, r3);
            }

            @Override // com.yy.appbase.service.m
            public void onSuccess(@NotNull List<FavorItem> r2) {
                Intrinsics.checkNotNullParameter(r2, "createItem");
            }
        }

        b(ImClickEventHandler r1, com.yy.im.model.a r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.l
        public void a(boolean r6) {
            if (r6 == false) goto L5;
            ToastUtils.l(ImClickEventHandler.c0(this.a), R.string.emoji_already_add);
            return;
        L5:
            if (this.b.a.isTenorGif() == false) goto L7;
            Source r7 = Source.S_TENOR;
        L8:
            int r8 = r7.getValue();
            ArrayList r0 = new ArrayList(1);
            r0.add(Integer.valueOf(r8));
            ArrayList r9 = new ArrayList(1);
            String r2 = this.c;
            Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.Notification.URL);
            r9.add(r2);
            ArrayList r3 = new ArrayList(1);
            r3.add(Integer.valueOf(com.yy.hiyo.emotion.base.d.a.i(this.b.a.getReserve1())));
            c0 r1 = ServiceManagerProxy.d();
            if (r1 == null) goto L15;
            n r4 = (n) r1.U(n.class);
            if (r4 == null) goto L16;
            r4.cq(r0, r9, r3, new a(this.a));
            return;
        L16:
            return;
        L15:
            return;
        L7:
            r7 = Source.S_IM_MSG;
            goto L8
        }
    }

    public static final class c implements com.yy.hiyo.im.view.d.b {
        final /* synthetic */ ImClickEventHandler a;
        final /* synthetic */ com.yy.im.model.a b;

        c(ImClickEventHandler r1, com.yy.im.model.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void a() {
            ImClickEventHandler.Z(this.a, this.b);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void b() {
            ImClickEventHandler.X(this.a, this.b);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void c() {
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void d() {
            ImClickEventHandler.Y(this.a, this.b);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void e() {
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void f() {
            ImClickEventHandler.k0(this.a, this.b);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void g() {
            com.yy.hiyo.im.view.d.b.a.a(this);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void w0() {
            ImClickEventHandler.h0(this.a, this.b);
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ ImClickEventHandler a;
        final /* synthetic */ com.yy.im.model.a b;

        d(ImClickEventHandler r1, com.yy.im.model.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            ImClickEventHandler.e0(this.a).r().If();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (this.b.a.getMsgType() != 41) goto L5;
            ImClickEventHandler.e0(this.a).t().pf(this.b.a.getContent());
        L5:
            ImClickEventHandler.e0(this.a).A().Df(new com.yy.hiyo.im.base.data.e(r.e(this.b), ListDataState.DEL));
            ImClickEventHandler.e0(this.a).A().vf(this.b.a());
            ToastUtils.l(com.yy.base.g.b, R.string.im_message_deleted);
            ImClickEventHandler.e0(this.a).r().Jf();
        }
    }

    public static final class e implements com.yy.hiyo.amongus.base.f {
        final /* synthetic */ ImClickEventHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ long d;

        e(ImClickEventHandler r1, String r2, String r3, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.amongus.base.f
        public void a(boolean r5) {
            if (r5 == false) goto L4;
            ImClickEventHandler.a0(this.a, this.b, this.c, this.d);
            return;
        L4:
            com.yy.hiyo.amongus.base.c.c(null);
        }
    }

    public static final class f implements com.yy.hiyo.im.view.d.b {
        final /* synthetic */ ImClickEventHandler a;
        final /* synthetic */ com.yy.im.model.a b;

        f(ImClickEventHandler r1, com.yy.im.model.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void a() {
            ImClickEventHandler.Z(this.a, this.b);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void b() {
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void c() {
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void d() {
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void e() {
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void f() {
            ImClickEventHandler.k0(this.a, this.b);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void g() {
            com.yy.hiyo.im.view.d.b.a.a(this);
        }

        @Override // com.yy.hiyo.im.view.d.b
        public void w0() {
        }
    }

    public static final class g implements com.yy.im.module.room.widget.e.b {
        final /* synthetic */ ImClickEventHandler a;

        g(ImClickEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.widget.e.b
        public void a() {
            ImClickEventHandler.b0(this.a).a();
        }

        @Override // com.yy.im.module.room.widget.e.b
        public void c() {
            ImClickEventHandler.b0(this.a).a();
        }
    }

    public static final class h implements h0 {
        final /* synthetic */ ImClickEventHandler a;
        final /* synthetic */ com.yy.im.model.a b;

        h(ImClickEventHandler r1, com.yy.im.model.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            ImClickEventHandler.i0(this.a, this.b);
        }
    }

    public static final class i extends Handler {
        final /* synthetic */ ImClickEventHandler a;
        final /* synthetic */ com.yy.im.model.a b;

        i(ImClickEventHandler r1, com.yy.im.model.a r2, Looper r3) {
            this.a = r1;
            this.b = r2;
            super(r3);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            super.handleMessage(r2);
            Object r3 = r2.obj;
            if ((r3 instanceof Boolean) == false) goto L8;
            Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) r3).booleanValue() == false) goto L9;
            ImClickEventHandler.n0(this.a, this.b);
            return;
        L9:
            return;
        }
    }

    public static final class j implements com.yy.hiyo.im.base.d<Object> {
        j() {
        }

        @Override // com.yy.hiyo.im.base.d
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "reason");
        }

        @Override // com.yy.hiyo.im.base.d
        public void b(@Nullable Object r1) {
        }
    }

    public static final class k implements n0.i {
        final /* synthetic */ ImClickEventHandler a;

        k(ImClickEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.n0.i
        public void a() {
        }

        @Override // com.yy.appbase.ui.dialog.n0.i
        public void b() {
            com.yy.framework.core.ui.dialog.frame.h r0 = ImClickEventHandler.e0(this.a).M();
            if (r0 == null) goto L5;
            r0.a();
        L5:
            c0 r1 = ServiceManagerProxy.d();
            if (r1 == null) goto L11;
            i0 r2 = (i0) r1.U(i0.class);
            if (r2 == null) goto L12;
            r2.nO(UriProvider.p1());
            return;
        L12:
            return;
        }
    }

    static {
        l = new a(null);
    }

    public ImClickEventHandler(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r3;
        this.b = r3.getContext();
        this.c = r3.Q().p();
        this.d = kotlin.k.b(ImClickEventHandler$aiRpcService$2.INSTANCE);
        this.f = kotlin.k.b(ImClickEventHandler$rpcService$2.INSTANCE);
        this.g = kotlin.k.b(ImClickEventHandler$mtProfileData$2.INSTANCE);
        this.h = kotlin.k.b(new ImClickEventHandler$dialogLinkManager$2(this));
        this.j = new com.yy.base.event.kvo.helper.a(this);
    }

    private final void A0(int r2) {
        if (r2 != ECode.NUMBER_LIMIT.getValue()) goto L7;
        Context r3 = com.yy.base.g.b;
        int r0 = R.string.emoji_num_limit;
    L5:
        ToastUtils.l(r3, r0);
        return;
    L7:
        if (r2 != ECode.REVIEW_FAIL.getValue()) goto L10;
        r3 = com.yy.base.g.b;
        r0 = R.string._create_emoji_failed;
        goto L5
    }

    private final boolean B0(String r6) {
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
    L16:
        return false;
    L11:
        if (kotlin.text.h.P(r6, "http", false, 2, null) == false) goto L14;
        return true;
    L14:
        if (w1.j0(r6) == false) goto L16;
        return true;
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private static final void D0(ImClickEventHandler r6, com.yy.im.model.a r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        String r0 = r6.x0(r7.a);
        if (r8 == null) goto L5;
        com.yy.hiyo.camera.base.b.a.e(r8);
    L5:
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        ArrayList<String> r3 = new ArrayList(0);
        ImMessageDBBean r4 = r7.a;
        Intrinsics.checkNotNullExpressionValue(r4, "data.message");
        int r5 = r6.w0(r4, r3);
        if (com.yy.base.utils.r.f(r3) == false) goto L8;
        r2.putString(RemoteMessageConst.Notification.URL, r0);
    L9:
        r2.putBoolean("hide_down_load", true);
        r2.putParcelable("view_dimension", new ViewDimension(r8));
        r2.putInt("from_entrance", 2);
        r1.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r1.setData(r2);
        v.r().v(r1);
        ImMessageDBBean r9 = r7.a;
        if (r9 != null) goto L12;
        return;
    L12:
        if (r9.getFromType() != 2) goto L16;
        r6.a.r().fg();
        return;
    L16:
        return;
    L8:
        r2.putInt("index", r5);
        r2.putStringArrayList("photo_list", r3);
        goto L9
    }

    private final void H0(com.yy.im.model.a r10) {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a.M();
        if (r0 == null) goto L6;
        r0.x(new f0(x0.k(R.string.short_tips_confirm_report), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new h(this, r10)));
        return;
    }

    private final void I0(com.yy.im.model.a r1) {
        J0(r1);
    }

    private final void J0(final com.yy.im.model.a r21) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_COMMON_CONFIG);
        if ((r0 instanceof k0) == false) goto L5;
        k0 r1 = (k0) r0;
    L6:
        final ArrayList r2 = new ArrayList();
        final ArrayList r3 = new ArrayList();
        final ArrayList r4 = new ArrayList();
        final Ref$IntRef r6 = new Ref$IntRef();
        r6.element = d0.a;
        final Ref$IntRef r7 = new Ref$IntRef();
        int r5 = r21.a.getMsgType();
        int r9 = 41;
        int r10 = 2;
        if (r5 == 0) goto L20;
        if (r5 == 41) goto L10;
        int r8 = 1;
    L33:
        List<com.yy.hiyo.im.base.data.c> r11 = this.a.D().lf();
        if (r11 == null) goto L54;
        int r13 = r11.indexOf(r21);
        int r14 = 0;
    L36:
        if (r13 < 0) goto L54;
        if (r14 >= r8) goto L54;
        ImMessageDBBean r15 = r11.get(r13).a();
        if (r15 == null) goto L40;
        if (r15.getMsgType() != r9) goto L44;
        com.yy.hiyo.report.base.i r12 = new com.yy.hiyo.report.base.i();
        r12.b(r15.getUuid());
        r12.a(r15.getContent());
        int r16 = r8;
        List<com.yy.hiyo.im.base.data.c> r18 = r11;
        r12.c(r15.getSendTime() / ((long) 1000));
        r4.add(com.yy.base.utils.json.a.o(r12));
        r14 = r14 + 1;
        int r19 = r13;
    L53:
        r13 = r19 - 1;
        r8 = r16;
        r11 = r18;
        r9 = 41;
        r10 = 2;
        goto L36
    L44:
        r16 = r8;
        r18 = r11;
        int r17 = r13;
        if (r15.getUid() == this.c) goto L47;
    L52:
        r19 = r17;
        goto L53
    L47:
        if (r15.getMsgType() != 0) goto L52;
        r14 = r14 + 1;
        if (r15.getContentType() != r10) goto L51;
        com.yy.hiyo.report.base.i r20 = new com.yy.hiyo.report.base.i();
        r20.b(r15.getUuid());
        r20.a(r15.getContent());
        r19 = r17;
        r20.c(r15.getSendTime() / ((long) 1000));
        r3.add(com.yy.base.utils.json.a.o(r20));
        goto L53
    L51:
        r19 = r17;
        com.yy.hiyo.report.base.i r22 = new com.yy.hiyo.report.base.i();
        r22.b(r15.getUuid());
        r22.a(r15.getContent());
        r22.c(r15.getSendTime() / ((long) 1000));
        r2.add(com.yy.base.utils.json.a.o(r22));
        goto L53
    L40:
        return;
    L54:
        com.yy.base.logger.m.l("ImClickEventVM", "report content %s,imgUrlsList = %s audioList= %s", new Object[]{r2, r3, r4});
        u.q(new com.yy.im.module.room.refactor.d(this, r2, r3, r4, r21, r6, r7));
        return;
    L10:
        r6.element = d0.b;
        r7.element = 25;
        if (r1 == null) goto L17;
        IMConfigData r23 = r1.a();
        if (r23 == null) goto L17;
        IMReportData r24 = r23.getReport();
        if (r24 == null) goto L17;
        int r25 = r24.getAudioCount();
    L18:
        r8 = Math.max(r25, 1);
    L17:
        r25 = 1;
        goto L18
    L20:
        if (r21.a.getContentType() != 2) goto L27;
        if (r1 == null) goto L17;
        IMConfigData r26 = r1.a();
        if (r26 == null) goto L17;
        IMReportData r27 = r26.getReport();
        if (r27 == null) goto L17;
        r25 = r27.getPicCount();
        goto L18
    L27:
        if (r1 == null) goto L17;
        IMConfigData r28 = r1.a();
        if (r28 == null) goto L17;
        IMReportData r29 = r28.getReport();
        if (r29 == null) goto L17;
        r25 = r29.getTxtCount();
        goto L18
    L5:
        r1 = null;
        goto L6
    }

    private static final void K0(ImClickEventHandler r4, ArrayList r5, ArrayList r6, ArrayList r7, com.yy.im.model.a r8, Ref$IntRef r9, Ref$IntRef r10) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$contentList");
        Intrinsics.checkNotNullParameter(r6, "$imgUrlsList");
        Intrinsics.checkNotNullParameter(r7, "$audioList");
        Intrinsics.checkNotNullParameter(r8, "$msgData");
        Intrinsics.checkNotNullParameter(r9, "$contentType");
        Intrinsics.checkNotNullParameter(r10, "$chatType");
        Bundle r0 = new Bundle();
        r0.putLong("targetUid", r4.c);
        r0.putStringArrayList("textList", r5);
        r0.putStringArrayList("imgList", r6);
        r0.putStringArrayList("audioList", r7);
        r0.putStringArrayList("uuids", r.g(new String[]{r8.a.getUuid()}));
        Message r11 = Message.obtain();
        r11.setData(r0);
        r11.what = r9.element;
        r11.arg1 = r10.element;
        r11.replyTo = new Messenger(new i(r4, r8, Looper.getMainLooper()));
        v.r().v(r11);
    }

    private final void L0(com.yy.im.model.a r4) {
        com.yy.hiyo.im.base.m r5 = com.yy.hiyo.im.base.m.o().p(r4.a.getUid()).A(r4.a.getToUserId()).B(r4.a.getUuid()).y(r4.a.getTags()).o();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.im.r r1 = (com.yy.hiyo.im.r) r0.U(com.yy.hiyo.im.r.class);
        if (r1 == null) goto L11;
        com.yy.hiyo.im.l r2 = r1.wx();
        if (r2 == null) goto L12;
        r2.i(r5, new j());
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void M0(final com.yy.im.model.a r3) {
        com.yy.hiyo.im.f.c(this.b, new ImClickEventHandler$revokeClicked$1(this, r3));
    }

    private static final void N0(com.yy.im.model.a r4) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r5 = com.yy.hiyo.im.n.a.s(r4.a.getToUserId(), r4.a.getImageUrl(), r4.a.getReserve3());
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.im.r r1 = (com.yy.hiyo.im.r) r0.U(com.yy.hiyo.im.r.class);
        if (r1 == null) goto L11;
        com.yy.hiyo.im.l r2 = r1.wx();
        if (r2 == null) goto L12;
        r2.c((com.yy.hiyo.im.base.m) r5.first, (ImMessageDBBean) r5.second, null);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void O0(com.yy.hiyo.im.view.d.a r7) {
        MotionEvent r0 = this.a.a0();
        Float r1 = null;
        if (r0 == null) goto L5;
        Float r2 = Float.valueOf(r0.getRawY());
    L6:
        float r3 = CommonExtensionsKt.n(r2);
        MotionEvent r4 = this.a.a0();
        if (r4 == null) goto L9;
        r1 = Float.valueOf(r4.getRawX());
    L9:
        float r5 = CommonExtensionsKt.n(r1);
        if (this.a.m() == null) goto L15;
        PopupWindow r6 = this.e;
        if (r6 == null) goto L16;
        r6.showAtLocation(this.a.m(), 0, (int) (r5 - w0.d(110.0f)), (int) (r3 - w0.d((r7.a() * 40) + 18.0f)));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void P0(com.yy.im.model.a r4) {
        com.yy.base.logger.m.l("ImClickEventVM", "showSubmittedDialog", new Object[0]);
        n0 r0 = new n0(R.drawable.img_im_report_success);
        r0.k(2);
        r0.j(new com.yy.im.module.room.refactor.e(this));
        com.yy.framework.core.ui.dialog.frame.h r1 = this.a.M();
        if (r1 == null) goto L5;
        r1.y(r0);
    L5:
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r2 instanceof q2) == true) goto L8;
        return;
    L8:
        if (r4.a.getReserveInt1() != 1) goto L16;
        q2 r3 = (q2) r2;
        if (r3.a() != null) goto L12;
        return;
    L12:
        if (r3.a().r == false) goto L18;
        r0.l(new k(this));
        r0.n();
        return;
    L18:
        return;
    }

    private static final void Q0(final ImClickEventHandler r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L8;
        com.yy.hiyo.relation.base.a r7 = (com.yy.hiyo.relation.base.a) r6.U(com.yy.hiyo.relation.base.a.class);
        if (r7 == null) goto L9;
        r7.l3(r4.c, new ImClickEventHandler$showSubmitDialog$1$1(r4), new ImClickEventHandler$showSubmitDialog$1$2(r4));
        return;
    L9:
        return;
    }

    public static /* synthetic */ void T(ImClickEventHandler r0, com.yy.im.model.a r1, View r2) {
        D0(r0, r1, r2);
    }

    public static /* synthetic */ void U(com.yy.im.model.a r0) {
        N0(r0);
    }

    public static /* synthetic */ void V(ImClickEventHandler r0, ArrayList r1, ArrayList r2, ArrayList r3, com.yy.im.model.a r4, Ref$IntRef r5, Ref$IntRef r6) {
        K0(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void W(ImClickEventHandler r0, int r1) {
        Q0(r0, r1);
    }

    public static final /* synthetic */ void X(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.o0(r1);
    }

    public static final /* synthetic */ void Y(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.r0(r1);
    }

    public static final /* synthetic */ void Z(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.s0(r1);
    }

    public static final /* synthetic */ void a0(ImClickEventHandler r0, String r1, String r2, long r3) {
        r0.t0(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h b0(ImClickEventHandler r0) {
        return r0.v0();
    }

    public static final /* synthetic */ Context c0(ImClickEventHandler r0) {
        return r0.b;
    }

    public static final /* synthetic */ MtProfileData d0(ImClickEventHandler r0) {
        return r0.y0();
    }

    public static final /* synthetic */ IMContext e0(ImClickEventHandler r0) {
        return r0.a;
    }

    public static final /* synthetic */ List f0(ImClickEventHandler r0) {
        return r0.k;
    }

    public static final /* synthetic */ void g0(ImClickEventHandler r0, int r1) {
        r0.A0(r1);
    }

    public static final /* synthetic */ void h0(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.H0(r1);
    }

    public static final /* synthetic */ void i0(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.I0(r1);
    }

    public static final /* synthetic */ void j0(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.L0(r1);
    }

    public static final /* synthetic */ void k0(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.M0(r1);
    }

    public static final /* synthetic */ void l0(ImClickEventHandler r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void m0(ImClickEventHandler r0, List r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void n0(ImClickEventHandler r0, com.yy.im.model.a r1) {
        r0.P0(r1);
    }

    private final void o0(com.yy.im.model.a r4) {
        com.yy.im.module.room.utils.f.a.i();
        String r0 = r4.a.getContent();
        String r1 = r4.a.getContent();
        Intrinsics.checkNotNullExpressionValue(r1, "msgData.message.content");
        q0(r1, new b(this, r4, r0));
    }

    private final void p0(com.yy.im.model.a r5, boolean r6, boolean r7, boolean r8, boolean r9) {
        com.yy.hiyo.im.view.d.a r0 = new com.yy.hiyo.im.view.d.a(0, 1, null);
        r0.c = r6;
        r0.d = r7;
        r0.b = r8;
        r0.f = r9;
        r0.e = true;
        this.e = new com.yy.hiyo.im.view.a(this.b, r0, new c(this, r5));
        O0(r0);
    }

    private final boolean q0(String r3, l r4) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        n r1 = (n) r0.U(n.class);
        if (r1 == null) goto L7;
        return r1.Wn(r3, r4);
    L7:
        return false;
    }

    private final void r0(com.yy.im.model.a r6) {
        SystemUtils.q(this.b);
        if (r6.a.getContentType() != 2) goto L8;
        String r0 = r6.a.getContent();
        int[] r7 = r6.a.getImageSize();
        if (r7 == null) goto L7;
        HashMap r1 = new HashMap();
        r1.put("width", r7[0] + "");
        r1.put("height", r7[1] + "");
        r0 = com.yy.hiyo.im.v.b(r0, r1);
    L7:
        String r8 = "[image]" + r0 + "[/image]";
    L9:
        SystemUtils.z(r8);
        return;
    L8:
        r8 = r6.a.getContent();
        goto L9
    }

    private final void s0(com.yy.im.model.a r10) {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a.M();
        if (r0 == null) goto L5;
        r0.x(new f0(x0.k(R.string.tip_im_delete), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new d(this, r10)));
    L5:
        this.a.r().Bf();
    }

    private final void t0(String r4, String r5, long r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0.obj = EnterParam.of(r4).Z(154).m0("").q0(r5).y0(r6).f0(true).h0("13").a0(new EntryInfo(FirstEntType.IM, "2", "2")).V();
        v.r().v(r0);
    }

    private final net.ihago.ai.srv.chatagent.a u0() {
        return (net.ihago.ai.srv.chatagent.a) this.d.getValue();
    }

    private final com.yy.framework.core.ui.dialog.frame.h v0() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.h.getValue();
    }

    private final int w0(ImMessageDBBean r9, ArrayList<String> r10) {
        Iterator<com.yy.hiyo.im.base.data.c> r0 = this.a.D().lf().iterator();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r0.hasNext() == false) goto L24;
        com.yy.hiyo.im.base.data.c r4 = r0.next();
        ImMessageDBBean r5 = r4.a();
        boolean r6 = true;
        if (r5 != null) goto L8;
    L10:
        boolean r7 = false;
    L11:
        if (r7 == false) goto L4;
        ImMessageDBBean r8 = r4.a();
        if (r8 != null) goto L15;
    L17:
        r6 = false;
    L18:
        if (r6 == true) goto L4;
        if (Intrinsics.c(r4.a(), r9) == false) goto L23;
        r2 = r3;
    L23:
        r10.add(x0(r4.a()));
        r3 = r3 + 1;
        goto L4
    L15:
        if (r8.getMsgType() != 62) goto L17;
    L8:
        if (r5.getContentType() != 2) goto L10;
        r7 = true;
        goto L11
    L24:
        return r2;
    }

    private final String x0(ImMessageDBBean r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        String r0 = r3.getReserve2();
        if (B0(r0) == true) goto L11;
        String r1 = r3.getReserve5();
        if (B0(r1) == false) goto L10;
        return r1;
    L10:
        return r3.getContent();
    L11:
        return r0;
    }

    private final MtProfileData y0() {
        return (MtProfileData) this.g.getValue();
    }

    private final net.ihago.ymicro.api.hmtagmgr.a z0() {
        return (net.ihago.ymicro.api.hmtagmgr.a) this.f.getValue();
    }

    @Override // com.yy.im.module.room.refactor.a
    public void A() {
        super.A();
        this.a.Z().nf(false);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void B() {
        this.a.Z().pf();
    }

    public void C0(@Nullable final View r2, @Nullable final com.yy.im.model.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        u.q(new com.yy.im.module.room.refactor.c(this, r3, r2));
    }

    @Override // com.yy.im.module.room.refactor.a
    public void D(long r4, int r6) {
        if (this.a.k().ef() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.im.session.base.data.g r0 = new com.yy.hiyo.im.session.base.data.g(this.a.Q().l(), r4, true);
        ProfileReportBean r1 = new ProfileReportBean();
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.i()));
        r1.setUid(Long.valueOf(r4));
        r1.setExtObject(r0);
        r1.setSource(r6);
        z.i().l(y.b(a0.R, r1));
        this.a.r().Ff();
    }

    public void E0(@Nullable com.yy.im.model.a r3) {
        if (r3 == null) goto L13;
        ImMessageDBBean r4 = r3.a;
        if (r4 == null) goto L14;
        String r5 = r4.getJumpUrl();
        if (r5 == null) goto L15;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L16;
        i0 r1 = (i0) r0.U(i0.class);
        if (r1 == null) goto L17;
        r1.nO(r5);
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.im.module.room.refactor.a
    public void F(@Nullable String r7, @Nullable String r8, boolean r9, @Nullable String r10, long r11, @Nullable String r13) {
        if (com.yy.appbase.util.v.c("im_voice_room_invite_click", 700) == true) goto L5;
        return;
    L5:
        if (p1.E(r10) == true) goto L7;
        com.yy.hiyo.channel.plugins.family.base.i r12 = com.yy.hiyo.channel.plugins.family.base.i.a;
        if (r12.b(r10) == false) goto L20;
        Intrinsics.e(r10);
        r10 = r12.a(r10, "10");
    L20:
        c0 r14 = ServiceManagerProxy.d();
        if (r14 == null) goto L31;
        i0 r15 = (i0) r14.U(i0.class);
        if (r15 == null) goto L32;
        r15.nO(r10);
        return;
    L32:
        return;
    L31:
        return;
    L7:
        if (Intrinsics.c("hago.amongus", r13) == false) goto L16;
        c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L27;
        com.yy.hiyo.amongus.base.d r17 = (com.yy.hiyo.amongus.base.d) r16.U(com.yy.hiyo.amongus.base.d.class);
        if (r17 == null) goto L28;
        if (r7 != null) goto L14;
        String r18 = "";
    L15:
        r17.A4(r18, new e(this, r7, r8, r11));
        return;
    L14:
        r18 = r7;
        goto L15
    L28:
        return;
    L27:
        return;
    L16:
        t0(r7, r8, r11);
    }

    public void F0(@Nullable com.yy.im.model.a r4) {
        if (r4 == null) goto L4;
        ImMessageDBBean r0 = r4.a;
    L5:
        if (r0 == null) goto L13;
        String r5 = r4.a.getReserve1();
        com.yy.hiyo.game.service.bean.k r1 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_IM);
        r1.e(r5);
        r1.f("default");
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L11;
        com.yy.hiyo.game.service.f r3 = (com.yy.hiyo.game.service.f) r2.U(com.yy.hiyo.game.service.f.class);
        if (r3 == null) goto L11;
        r3.l6(r1, 3);
    L11:
        HiidoReportVM r6 = this.a.r();
        Intrinsics.checkNotNullExpressionValue(r5, "gameId");
        r6.Cf(r5);
        return;
    L13:
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.im.module.room.refactor.a
    public void G(@Nullable View r8, @Nullable com.yy.im.model.a r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        boolean r1 = false;
        com.yy.hiyo.im.view.d.a r10 = new com.yy.hiyo.im.view.d.a(0, 1, null);
        r10.e = true;
        if ((System.currentTimeMillis() - r9.a.getSendTime()) <= s1.d.c(3)) goto L7;
        boolean r0 = true;
    L9:
        if (d1.g("key_im_revoke_is_open", false) == true) goto L11;
    L14:
        r10.f = r1;
        this.e = new com.yy.hiyo.im.view.a(this.b, r10, new f(this, r9));
        O0(r10);
        return;
    L11:
        if (r9.a.isSendByMe() == false) goto L14;
        if (r0 == true) goto L14;
        r1 = true;
        goto L14
    L7:
        r0 = false;
        goto L9
    }

    public void G0() {
        PopupWindow r0 = this.e;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        r0.dismiss();
    L6:
        this.e = null;
        return;
    }

    @Override // com.yy.im.module.room.refactor.a
    public void H() {
        super.H();
        if (CommonExtensionsKt.k(y0().getAppealRule()) == false) goto L5;
        String r0 = y0().getAppealRule();
    L6:
        Context r2 = this.b;
        Intrinsics.checkNotNullExpressionValue(r0, "rule");
        String r3 = x0.k(R.string.tips_im_appeal_title);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_im_appeal_title)");
        com.yy.im.module.room.widget.e r1 = new com.yy.im.module.room.widget.e.a(r2, r0, r3, new g(this)).o();
        v0().x(r1);
        return;
    L5:
        r0 = x0.k(R.string.tips_im_appeal_content);
        goto L6
    }

    @Override // com.yy.im.module.room.refactor.a
    public void I() {
        super.I();
        com.yy.im.module.room.widget.j r0 = new com.yy.im.module.room.widget.j();
        v0().x(r0);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void J(@Nullable com.yy.im.model.a r5) {
        if (r5 == null) goto L5;
        ImMessageDBBean r6 = r5.a;
    L6:
        if (r6 != null) goto L8;
        return;
    L8:
        ImGiftVM.Ff(this.a.v(), r6, false, 2, null);
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.im.module.room.refactor.a
    public void K(@Nullable String r2) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        this.a.p().Vf(r2);
        return;
    L4:
        if (r2.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @Override // com.yy.im.module.room.refactor.a
    public void L(@Nullable Activity r2, int r3, @Nullable String r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.yy.appbase.ui.dialog.d r0 = new com.yy.appbase.ui.dialog.d(r2);
        r0.w(r4);
        r0.y(r3);
        new com.yy.framework.core.ui.dialog.frame.h(r2).x(r0);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void M(@Nullable NoSocialGuideHandler.c r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.a.r().ig(r2);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void N(@Nullable com.yy.im.model.a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        ImPublicScreenVM r5 = this.a.D();
        com.yy.hiyo.im.base.data.e r0 = new com.yy.hiyo.im.base.data.e(null, null, 3, null);
        r0.g(ListDataState.UPDATE);
        r5.kf(r0);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void O(@Nullable final com.yy.im.model.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.q(new com.yy.im.module.room.refactor.b(r2));
    }

    @Override // com.yy.im.module.room.refactor.a
    public void P(@Nullable String r17, @Nullable String r18, @Nullable String r19, long r20, @Nullable String r22, @Nullable String r23, int r24, int r25, int r26, @Nullable String r27, int r28) {
        this.a.A().Of(r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, -1);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void R(@Nullable com.yy.im.model.a r2) {
        if (r2 == null) goto L4;
        ImMessageDBBean r3 = r2.a;
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        this.a.v().mf(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // com.yy.im.module.room.refactor.a
    public void S(@Nullable com.yy.im.model.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ArrayList r0 = new ArrayList();
        ImMessageDBBean r4 = r3.a;
        Intrinsics.checkNotNullExpressionValue(r4, "item.message");
        r0.add(r4);
        this.a.A().Xf(r0);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void a() {
        super.a();
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.f1("3"));
    }

    @Override // com.yy.im.module.room.refactor.a
    @NotNull
    public List<com.yy.hiyo.im.base.data.c> b() {
        return this.a.D().lf();
    }

    @Override // com.yy.im.module.room.refactor.a
    @NotNull
    public HeadFrameType c() {
        return this.a.I().lf();
    }

    @Override // com.yy.im.module.room.refactor.a
    @NotNull
    public MtProfileData d(@NotNull com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r3, "messageData");
        if (this.i == true) goto L6;
        this.i = true;
        this.j.d(((com.yy.hiyo.matchlistbase.tag.a) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.tag.a.class)).getData());
        GetIMCardReq r4 = new GetIMCardReq.Builder().uid(Long.valueOf(this.c)).build();
        net.ihago.ymicro.api.hmtagmgr.a r0 = z0();
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        r0.a(r4).a().a(new ImClickEventHandler$getProfileCardInfo$1(this)).a(new ImClickEventHandler$getProfileCardInfo$2(this));
    L6:
        return y0();
    }

    @Override // com.yy.im.module.room.refactor.a
    @NotNull
    public HiidoReportVM e() {
        return this.a.r();
    }

    @Override // com.yy.im.module.room.refactor.a
    public void f() {
        this.a.T().pf();
    }

    @Override // com.yy.im.module.room.refactor.a
    public void g(int r8, boolean r9, @Nullable GameInfo r10, @Nullable String r11, @Nullable Map<String, ? extends Object> r12) {
        this.a.p().Hf(r8, r9, r10, r11, r12);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void h(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L11;
        GameInfo r2 = r0.getGameInfoByGid(r8);
        if (r2 != null) goto L7;
        return;
    L7:
        if (TeamModeHelper.isMultiMode(r2) == false) goto L9;
        this.a.p().Uf(r2, null);
        return;
    L9:
        IMGameVM.gg(this.a.p(), r2, null, null, 4, null);
        return;
    }

    @Override // com.yy.im.module.room.refactor.a
    public void i(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.d("ImClickEventVM", "jumpPostDetail postId为空", new Object[0]);
        return;
    L12:
        this.a.r().Kf(r4);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r2 = new Bundle();
        r2.putString("bbs_post_detail_postid", r4);
        r2.putInt("bbs_post_detail_from", 15);
        r0.setData(r2);
        v.r().v(r0);
        return;
    L5:
        if (r4.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.im.module.room.refactor.a
    public void j() {
        this.a.w().Mf("couple");
    }

    @Override // com.yy.im.module.room.refactor.a
    public void k() {
        this.a.r().yf();
    }

    @Override // com.yy.im.module.room.refactor.a
    public void l() {
        this.a.C().mf();
    }

    @Override // com.yy.im.module.room.refactor.a
    public void m(@Nullable com.yy.im.model.a r13, @Nullable View r14) {
        if (r13 != null) goto L5;
        return;
    L5:
        if (r13.a.getUid() == this.c) goto L7;
    L15:
        boolean r8 = false;
    L17:
        if (r13.a.getContentType() != 1) goto L19;
        boolean r10 = true;
    L21:
        if ((System.currentTimeMillis() - r13.a.getSendTime()) <= s1.d.c(3)) goto L23;
        boolean r0 = true;
    L25:
        if (d1.g("key_im_revoke_is_open", false) == true) goto L27;
    L30:
        boolean r11 = false;
    L32:
        if (r13.a.getContentType() != 2) goto L34;
        boolean r9 = true;
    L35:
        p0(r13, r8, r9, r10, r11);
        return;
    L34:
        r9 = false;
        goto L35
    L27:
        if (r13.a.isSendByMe() == false) goto L30;
        if (r0 == true) goto L30;
        r11 = true;
        goto L32
    L23:
        r0 = false;
        goto L25
    L19:
        r10 = false;
        goto L21
    L7:
        if (r13.a.getMsgType() != 41) goto L9;
    L14:
        r8 = true;
        goto L17
    L9:
        if (r13.a.getMsgType() != 0) goto L15;
        if (r13.a.getContentType() == 2) goto L14;
        if (r13.a.getContentType() != 1) goto L15;
        goto L14
    }

    @Override // com.yy.im.module.room.refactor.a
    public void n(@Nullable String r2, int r3) {
        this.a.p().Nf(r2, r3);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void o(@Nullable View r6, @Nullable com.yy.im.model.a r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        int r1 = r7.a.getMsgType();
        if (r1 != 11) goto L8;
        Intent r8 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r8.setData(Uri.fromParts("package", com.yy.base.g.m, null));
        this.b.startActivity(r8);
        return;
    L8:
        if (r1 != 19) goto L10;
        com.yy.base.logger.m.l("ImClickEventVM", "item.message.getReserve3()=%s", new Object[]{r7.a.getReserve3()});     // Catch: JSONException -> L15
        JSONObject r2 = com.yy.base.utils.json.a.f(r7.a.getReserve3());     // Catch: JSONException -> L15
        String r3 = r2.optString("gameId");     // Catch: JSONException -> L15
        String r4 = r2.optString("roomId");     // Catch: JSONException -> L15
        String r5 = r2.optString("infoPayload");     // Catch: JSONException -> L15
        HiidoReportVM r9 = this.a.r();     // Catch: JSONException -> L15
        Intrinsics.checkNotNullExpressionValue(r3, "gameId");     // Catch: JSONException -> L15
        r9.ef(r3, r7.a.getUid());     // Catch: JSONException -> L15
        this.a.p().Rf(r3, r4, r5);     // Catch: JSONException -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("ImClickEventVM", e);
        return;
    L10:
        if (r1 != 56) goto L23;
        this.a.r().Zf();
        this.a.y().Hf();
        return;
    }

    @Override // com.yy.im.module.room.refactor.a
    public void p(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        ImTeamUpVM r0 = this.a.Z();
        Intrinsics.e(r2);
        r0.ef(r2);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void q() {
        v.r().c(com.yy.framework.core.d.SHOW_WINDOW_SETTING, 1, -1);
        this.a.r().Wf();
        this.a.D().qf(17);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void r(@Nullable View r3, @Nullable com.yy.im.model.a r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.a.getContentType() != 2) goto L8;
        C0(r3, r4);
        return;
    L8:
        if (r4.a.getMsgType() != 9) goto L11;
        F0(r4);
        return;
    L11:
        if (r4.a.getMsgType() != 29) goto L16;
        E0(r4);
        return;
    }

    @Override // com.yy.im.module.room.refactor.a
    public void s(@Nullable String r5, @NotNull String r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r6, "invitedId");
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.j r1 = r0.tm(r5);
    L10:
        if (r1 == null) goto L14;
        com.yy.hiyo.channel.base.service.d1 r2 = r1.t3();
        if (r2 == null) goto L14;
        r2.i2("0", r6, "", null);
    L14:
        Intrinsics.e(r5);
        EnterParam r8 = EnterParam.of(r5).m0("").q0(r7).Z(154).a0(new EntryInfo(FirstEntType.IM, "2", "2")).o0("pluginType", 1).o0("imApplyJoinBase", Boolean.TRUE).V();
        Message r9 = Message.obtain();
        r9.what = com.yy.appbase.a.d.f;
        r9.obj = r8;
        v.r().v(r9);
        return;
    L8:
        r1 = null;
        goto L10
    }

    @Override // com.yy.im.module.room.refactor.a
    public void u(boolean r9, @Nullable com.yy.im.model.a r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        ImMessageDBBean r0 = r10.a;
        if (r0 == null) goto L11;
        if (r9 == false) goto L9;
        int r1 = 2;
    L10:
        r0.setBindType(r1);
        goto L11
    L9:
        r1 = 3;
    L11:
        ArrayList r2 = new ArrayList();
        ImMessageDBBean r3 = r10.a;
        Intrinsics.checkNotNullExpressionValue(r3, "item.message");
        r2.add(r3);
        this.a.A().Xf(r2);
        u0().a(new ChatFeedbackReq(Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(this.c), r10.a.getUuid(), Boolean.valueOf(r9), "")).a().a(ImClickEventHandler$onLikeClick$1.INSTANCE).a(ImClickEventHandler$onLikeClick$2.INSTANCE);
    }

    @KvoMethodAnnotation(name = "kvo_tags_config_list", sourceClass = MatchTagsData.class)
    public final void updateTagConfig(@NotNull final com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(r2, this));
    }

    @Override // com.yy.im.module.room.refactor.a
    public void v(@NotNull ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "postMessage");
        this.a.T().wf(r2);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void w() {
        this.a.C().qf();
    }

    @Override // com.yy.im.module.room.refactor.a
    public void x(@NotNull com.yy.im.model.a r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "messageData");
        this.a.C().rf(r2, r3);
    }

    @Override // com.yy.im.module.room.refactor.a
    public void z(@Nullable String r2) {
        this.a.r().Vf(r2);
    }
}
