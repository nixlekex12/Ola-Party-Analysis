package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.component.setting.window.ChannelAddWhiteWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.UpdateChannelWhiteListReq;
import net.ihago.channel.srv.mgr.UpdateChannelWhiteListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelAddWhiteController extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.channel.component.setting.callback.a {

    @NotNull
    public static final a h = null;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private ChannelAddWhiteWindow c;

    @Nullable
    private com.yy.hiyo.channel.component.setting.viewmodel.j d;

    @NotNull
    private String f;

    @NotNull
    private ArrayList<Long> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<UpdateChannelWhiteListRes> {
        final /* synthetic */ ChannelAddWhiteController d;
        final /* synthetic */ Long f;
        final /* synthetic */ int g;

        b(ChannelAddWhiteController r1, Long r2, int r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("ChannelAddWhiteController", "onWhiteAdd fail, channelId:%s, uid:%s, errorCode:%s", new Object[]{ChannelAddWhiteController.xO(this.d), this.f, Integer.valueOf(r5)});
            ChannelAddWhiteController.zO(this.d).a();
            ToastUtils.l(ChannelAddWhiteController.yO(this.d), R.string.check_network_and_retry);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("ChannelAddWhiteController", "onWhiteAdd fail timeout, channelId:%s, uid:%s", new Object[]{ChannelAddWhiteController.xO(this.d), this.f});
            ChannelAddWhiteController.zO(this.d).a();
            ToastUtils.l(ChannelAddWhiteController.yO(this.d), R.string.check_network_and_retry);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(UpdateChannelWhiteListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull UpdateChannelWhiteListRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            ChannelAddWhiteController.zO(this.d).a();
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L7;
            com.yy.base.logger.m.l("ChannelAddWhiteController", "onWhiteAdd success, channelId:%s, uid:%s", new Object[]{ChannelAddWhiteController.xO(this.d), this.f});
            ChannelAddWhiteWindow r7 = ChannelAddWhiteController.BO(this.d);
            if (r7 == null) goto L9;
            r7.xc(this.g);
            return;
        L9:
            return;
        L7:
            com.yy.base.logger.m.l("ChannelAddWhiteController", "onWhiteAdd fail, channelId:%s, uid:%s, errorCode:%s", new Object[]{ChannelAddWhiteController.xO(this.d), this.f, Long.valueOf(r6)});
            ToastUtils.l(ChannelAddWhiteController.yO(this.d), R.string.check_network_and_retry);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ChannelAddWhiteController a;
        final /* synthetic */ String b;

        c(ChannelAddWhiteController r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r9, long r10) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
            ChannelAddWhiteController.zO(this.a).a();
            ArrayList r11 = new ArrayList();
            String r12 = this.b;
            ChannelAddWhiteController r0 = this.a;
            Iterator<T> r13 = r9.iterator();
        L4:
            if (r13.hasNext() == false) goto L21;
            com.yy.hiyo.channel.component.setting.data.i r1 = (com.yy.hiyo.channel.component.setting.data.i) r13.next();
            UserInfoKS r2 = r1.c().c();
            if (r2 == null) goto L8;
            Long r3 = Long.valueOf(r2.uid);
        L9:
            UserInfoKS r4 = r1.c().c();
            boolean r5 = true;
            if (r4 == null) goto L16;
            String r6 = r4.nick;
            if (r6 == null) goto L16;
            Intrinsics.checkNotNullExpressionValue(r6, "nick");
            if (kotlin.text.h.U(r6, r12, false, 2, null) != true) goto L16;
        L17:
            if (r5 == false) goto L4;
            if (kotlin.collections.r.Y(ChannelAddWhiteController.AO(r0), r3) == true) goto L4;
            r11.add(r1);
        L16:
            r5 = false;
            goto L17
        L8:
            r3 = null;
            goto L9
        L21:
            ChannelAddWhiteWindow r14 = ChannelAddWhiteController.BO(this.a);
            if (r14 == null) goto L32;
            r14.wc(r11);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.channel.component.setting.viewmodel.j.a<List<? extends com.yy.hiyo.channel.component.setting.data.i>> {
        final /* synthetic */ ChannelAddWhiteController a;

        d(ChannelAddWhiteController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.setting.data.i> r1, long r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.setting.viewmodel.j.a
        public void b(@NotNull HashMap<Long, Boolean> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        public void c(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r4, long r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            ChannelAddWhiteController.zO(this.a).a();
            ArrayList r6 = new ArrayList();
            ChannelAddWhiteController r7 = this.a;
            Iterator<T> r8 = r4.iterator();
        L4:
            if (r8.hasNext() == false) goto L12;
            com.yy.hiyo.channel.component.setting.data.i r0 = (com.yy.hiyo.channel.component.setting.data.i) r8.next();
            UserInfoKS r1 = r0.c().c();
            if (r1 == null) goto L8;
            Long r2 = Long.valueOf(r1.uid);
        L10:
            if (kotlin.collections.r.Y(ChannelAddWhiteController.AO(r7), r2) == true) goto L4;
            r6.add(r0);
            goto L4
        L8:
            r2 = null;
            goto L10
        L12:
            ChannelAddWhiteWindow r9 = ChannelAddWhiteController.BO(this.a);
            if (r9 == null) goto L21;
            r9.wc(r6);
            return;
        }
    }

    static {
        h = new a(null);
    }

    public ChannelAddWhiteController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = kotlin.k.b(ChannelAddWhiteController$progressDialog$2.INSTANCE);
        this.f = "";
        this.g = new ArrayList();
    }

    public static final /* synthetic */ ArrayList AO(ChannelAddWhiteController r0) {
        return r0.g;
    }

    public static final /* synthetic */ ChannelAddWhiteWindow BO(ChannelAddWhiteController r0) {
        return r0.c;
    }

    private final com.yy.appbase.ui.dialog.m0 CO() {
        return (com.yy.appbase.ui.dialog.m0) this.b.getValue();
    }

    private final void DO() {
        com.yy.base.logger.m.l("ChannelAddWhiteController", "requestAllData, channelId:%s, whiteList:%s", new Object[]{this.f, this.g});
        this.mDialogLinkManager.x(CO());
        com.yy.hiyo.channel.component.setting.viewmodel.j r2 = this.d;
        if (r2 == null) goto L6;
        r2.l(5, Integer.MAX_VALUE, 0, false, new d(this));
        return;
    }

    public static final /* synthetic */ String xO(ChannelAddWhiteController r0) {
        return r0.f;
    }

    public static final /* synthetic */ Context yO(ChannelAddWhiteController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h zO(ChannelAddWhiteController r0) {
        return r0.mDialogLinkManager;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.a
    public void R(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.CONTENT);
        if (r9.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        DO();
        return;
    L9:
        com.yy.base.logger.m.l("ChannelAddWhiteController", "onSearchContentChange, channelId:%s, content:%s", new Object[]{this.f, r9});
        this.mDialogLinkManager.x(CO());
        com.yy.hiyo.channel.component.setting.viewmodel.j r2 = this.d;
        if (r2 == null) goto L13;
        r2.l(5, Integer.MAX_VALUE, 0, false, new c(this, r9));
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.a
    public void X() {
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r5);
        if (r5.what != com.yy.hiyo.channel.b.l) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L16;
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        ChannelAddWhiteWindow r2 = new ChannelAddWhiteWindow(r1, this, this);
        this.c = r2;
        this.mWindowMgr.r(r2, true);
        if (r5.getData() == null) goto L17;
        Bundle r6 = r5.getData();
        if (r6.containsKey(RemoteMessageConst.Notification.CHANNEL_ID) == false) goto L13;
        Object r3 = r6.get(RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.String");
        String r4 = (String) r3;
        this.f = r4;
        this.d = new com.yy.hiyo.channel.component.setting.viewmodel.j(r4);
        DO();
    L13:
        if (r6.containsKey("whiteList") == false) goto L18;
        Object r7 = r6.get("whiteList");
        Intrinsics.f(r7, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Long>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Long> }");
        this.g = (ArrayList) r7;
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.a
    public void onBack() {
        ChannelAddWhiteWindow r0 = this.c;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        com.yy.base.logger.m.l("ChannelAddWhiteController", "onWindowDetach", new Object[0]);
        super.onWindowDetach(r4);
        this.c = null;
        this.f = "";
        this.g.clear();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.a
    public void zn(@Nullable Long r5, int r6) {
        if (com.yy.base.utils.r.e(this.f) == false) goto L6;
        com.yy.base.logger.m.l("ChannelAddWhiteController", "onWhiteAdd, channelId null", new Object[0]);
        return;
    L6:
        if (r5 != null) goto L9;
        com.yy.base.logger.m.l("ChannelAddWhiteController", "onWhiteAdd, uid null", new Object[0]);
        return;
    L9:
        com.yy.base.logger.m.l("ChannelAddWhiteController", "onWhiteAdd, channelId:%s, uid:%s", new Object[]{this.f, r5});
        this.mDialogLinkManager.x(CO());
        com.yy.hiyo.proto.r.o().M(new UpdateChannelWhiteListReq.Builder().cid(this.f).uid(r5).is_del(Boolean.FALSE).build(), new b(this, r5, r6));
    }
}
