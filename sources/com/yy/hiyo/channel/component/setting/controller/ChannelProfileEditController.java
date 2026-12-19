package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelProfileEditWindow;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelProfileEditController extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.channel.component.setting.callback.i {

    @NotNull
    public static final a l = null;

    @Nullable
    private GroupSettingViewModel b;

    @Nullable
    private ChannelProfileEditWindow c;

    @NotNull
    private String d;
    private int f;

    @Nullable
    private ChannelInfo g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private String j;

    @Nullable
    private com.yy.hiyo.channel.base.service.y.b k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.y.b {
        final /* synthetic */ ChannelProfileEditController a;

        b(ChannelProfileEditController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void Hc(String r1, long r2) {
            com.yy.hiyo.channel.base.service.z.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            com.yy.hiyo.channel.base.service.z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            com.yy.hiyo.channel.base.service.z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g5(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
            if (Intrinsics.c(r2, ChannelProfileEditController.zO(this.a)) == false) goto L14;
            if (r3 == null) goto L6;
            ChannelInfo r4 = r3.baseInfo;
        L7:
            if (r4 == null) goto L15;
            ChannelProfileEditWindow r5 = ChannelProfileEditController.CO(this.a);
            if (r5 == null) goto L16;
            com.yy.hiyo.channel.component.setting.page.z r6 = r5.getPage();
            if (r6 == null) goto L17;
            ChannelInfo r7 = r3.baseInfo;
            Intrinsics.checkNotNullExpressionValue(r7, "info.baseInfo");
            r6.mc(r7);
            return;
        L17:
            return;
        L16:
            return;
        L15:
            return;
        L6:
            r4 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List r3, List r4, ThemeItemBean r5) {
            com.yy.hiyo.channel.base.service.z.e(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.h {
        final /* synthetic */ ChannelProfileEditController a;

        c(ChannelProfileEditController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelProfileEditController", "updateChannelAvatar failed, channelId: " + r2 + " , code: " + r3 + ", tips: " + r4, new Object[0]);
            ChannelProfileEditController.BO(this.a).a();
            if (r3 == 1016) goto L6;
            ToastUtils.q(ChannelProfileEditController.AO(this.a), x0.k(R.string.upload_failed), 0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void onSuccess(@Nullable String r3) {
            ChannelProfileEditController.BO(this.a).a();
            ChannelProfileEditController.DO(this.a).p(true, ChannelProfileEditController.CO(this.a));
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.service.callback.t {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.base.callback.a<String> b;

        d(long r1, com.yy.base.callback.a<String> r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            this.b.onResponse("");
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r8) {
            Intrinsics.checkNotNullParameter(r8, "userInfo");
            long r0 = this.a;
            com.yy.base.callback.a<String> r2 = this.b;
            Iterator<T> r9 = r8.iterator();
        L4:
            if (r9.hasNext() == false) goto L12;
            UserInfoKS r3 = (UserInfoKS) r9.next();
            if (r0 != r3.uid) goto L4;
            r2.onResponse(r3.avatar);
            return;
        }
    }

    static {
        l = new a(null);
    }

    public ChannelProfileEditController(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "environment");
        super(r3);
        this.d = "";
        this.f = -1;
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.h = kotlin.k.a(r0, ChannelProfileEditController$mLoadingDialog$2.INSTANCE);
        this.i = kotlin.k.a(r0, new ChannelProfileEditController$okCancelDialog$2(this));
        this.j = "";
    }

    public static final /* synthetic */ Context AO(ChannelProfileEditController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h BO(ChannelProfileEditController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ ChannelProfileEditWindow CO(ChannelProfileEditController r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f DO(ChannelProfileEditController r0) {
        return r0.mWindowMgr;
    }

    private final com.yy.hiyo.channel.base.service.y.b EO() {
        com.yy.hiyo.channel.base.service.y.b r0 = this.k;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        b r1 = new b(this);
        this.k = r1;
        Intrinsics.e(r1);
        return r1;
    }

    private final com.yy.appbase.ui.dialog.m0 FO() {
        return (com.yy.appbase.ui.dialog.m0) this.h.getValue();
    }

    private final com.yy.appbase.ui.dialog.f0 GO() {
        return (com.yy.appbase.ui.dialog.f0) this.i.getValue();
    }

    private static final void HO(ChannelProfileEditController r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        ToastUtils.q(r2.mContext, x0.k(R.string.upload_failed), 0);
        com.yy.base.logger.m.l("ChannelProfileEditController", "upload failed", new Object[0]);
        return;
    L12:
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r2.j = r3;
        ChannelProfileEditWindow r4 = r2.c;
        if (r4 == null) goto L18;
        com.yy.hiyo.channel.component.setting.page.z r5 = r4.getPage();
        if (r5 == null) goto L19;
        r5.Ac(r3);
        return;
    L19:
        return;
    L18:
        return;
    L5:
        if (r3.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final void IO(long r3, com.yy.base.callback.a<String> r5) {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L6;
        r0.EB(r3, new d(r3, r5));
        return;
    }

    private final void JO(ChannelInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.version != 1) goto L10;
        ChannelProfileEditWindow r0 = this.c;
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.component.setting.page.z r1 = r0.getPage();
        if (r1 == null) goto L14;
        r1.Ac(r3.avatar);
        return;
    L14:
        return;
    L13:
        return;
    L10:
        IO(r3.ownerUid, new u(this));
    }

    private static final void KO(ChannelProfileEditController r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelProfileEditWindow r3 = r1.c;
        if (r3 == null) goto L8;
        com.yy.hiyo.channel.component.setting.page.z r4 = r3.getPage();
        if (r4 == null) goto L9;
        r4.Ac(r2);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void xO(ChannelProfileEditController r0, String r1) {
        KO(r0, r1);
    }

    public static /* synthetic */ void yO(ChannelProfileEditController r0, String r1) {
        HO(r0, r1);
    }

    public static final /* synthetic */ String zO(ChannelProfileEditController r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.i
    public void N1() {
        if (this.j.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.mWindowMgr.p(true, this.c);
        return;
    L8:
        this.mDialogLinkManager.x(FO());
        GroupSettingViewModel r1 = this.b;
        if (r1 == null) goto L13;
        r1.b0(this.j, new c(this));
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.i
    public void So() {
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).vu("FTEditChannelProfileCover", new v(this), 8);
        ChannelInfo r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L12;
        GroupSettingViewModel r2 = this.b;
        if (r2 == null) goto L12;
        r2.x(this.d, 1);
    L12:
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_COVER});
        return;
    L5:
        if (r0.isFamily() != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        ChannelInfo r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.d.a0;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L24;
        ChannelProfileEditWindow r3 = this.c;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
    L14:
        Object r6 = r5.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        this.d = (String) r6;
        GroupSettingViewModel r7 = new GroupSettingViewModel(this.d);
        r7.b(EO());
        this.b = r7;
        this.f = r7.B();
        GroupSettingViewModel r8 = this.b;
        if (r8 == null) goto L19;
        ChannelDetailInfo r9 = r8.z(null);
        if (r9 == null) goto L19;
        r0 = r9.baseInfo;
    L19:
        this.g = r0;
        FragmentActivity r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        ChannelProfileEditWindow r10 = new ChannelProfileEditWindow(r4, this);
        ChannelInfo r11 = this.g;
        if (r11 == null) goto L22;
        r10.getPage().mc(r11);
    L22:
        this.c = r10;
        this.mWindowMgr.r(r10, true);
        JO(this.g);
        return;
    L24:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.i
    public void onBack() {
        if (this.j.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.mDialogLinkManager.x(GO());
        return;
    L8:
        this.mWindowMgr.p(true, this.c);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.c = null;
        this.j = "";
        this.k = null;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.i
    public void yh() {
        Message r0 = Message.obtain();
        if (this.f < 15) goto L5;
        int r1 = com.yy.appbase.a.d.F;
    L6:
        r0.what = r1;
        Bundle r2 = new Bundle();
        r2.putString("currentGroupId", this.d);
        GroupSettingViewModel r3 = this.b;
        String r4 = null;
        if (r3 == null) goto L13;
        ChannelDetailInfo r5 = r3.z(null);
        if (r5 == null) goto L13;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L13;
        r4 = r6.name;
    L13:
        r2.putString("contentData", r4);
        r0.setData(r2);
        sendMessage(r0);
        com.yy.hiyo.channel.service.f0.c(this.d);
        ChannelInfo r7 = this.g;
        boolean r8 = true;
        if (r7 != null) goto L16;
    L18:
        r8 = false;
    L19:
        if (r8 == false) goto L24;
        GroupSettingViewModel r9 = this.b;
        if (r9 == null) goto L25;
        r9.x(this.d, 0);
        return;
    L25:
        return;
    L24:
        return;
    L16:
        if (r7.isFamily() != true) goto L18;
    L5:
        r1 = com.yy.appbase.a.d.q;
        goto L6
    }
}
