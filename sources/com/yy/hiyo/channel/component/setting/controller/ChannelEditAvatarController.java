package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.ChannelEditAvatarWindow;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelEditAvatarController extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.channel.component.setting.callback.n {

    @NotNull
    public static final a f = null;

    @Nullable
    private ChannelEditAvatarWindow b;

    @Nullable
    private GroupSettingViewModel c;

    @NotNull
    private final kotlin.j d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.base.callback.a<String> b;

        b(long r1, com.yy.base.callback.a<String> r3) {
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

    public static final class c implements com.yy.hiyo.channel.base.service.y.h {
        final /* synthetic */ ChannelEditAvatarController a;

        c(ChannelEditAvatarController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("ChannelEditAvatarController", "updateChannelAvatar failed, channelId: " + r2 + " , code: " + r3 + ", tips: " + r4, new Object[0]);
            ChannelEditAvatarController.AO(this.a).a();
            if (r3 == 1016) goto L6;
            ToastUtils.q(ChannelEditAvatarController.zO(this.a), x0.k(R.string.upload_failed), 0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void onSuccess(@Nullable String r2) {
            ChannelEditAvatarController.AO(this.a).a();
            if (r2 == null) goto L10;
            ChannelEditAvatarWindow r0 = ChannelEditAvatarController.BO(this.a);
            if (r0 == null) goto L11;
            com.yy.hiyo.channel.component.setting.page.h r1 = r0.getPage();
            if (r1 == null) goto L12;
            r1.Z(r2);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    static {
        f = new a(null);
    }

    public ChannelEditAvatarController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.d = kotlin.k.a(LazyThreadSafetyMode.NONE, ChannelEditAvatarController$mLoadingDialog$2.INSTANCE);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h AO(ChannelEditAvatarController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ ChannelEditAvatarWindow BO(ChannelEditAvatarController r0) {
        return r0.b;
    }

    private final com.yy.appbase.ui.dialog.m0 CO() {
        return (com.yy.appbase.ui.dialog.m0) this.d.getValue();
    }

    private final void DO() {
        GroupSettingViewModel r0 = this.c;
        Integer r1 = null;
        if (r0 == null) goto L16;
        ChannelDetailInfo r2 = r0.z(null);
        if (r2 == null) goto L16;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L16;
        if (r3.version != 1) goto L15;
        ChannelEditAvatarWindow r4 = this.b;
        if (r4 == null) goto L16;
        com.yy.hiyo.channel.component.setting.page.h r5 = r4.getPage();
        if (r5 == null) goto L16;
        r5.Z(r3.avatar);
        goto L16
    L15:
        HO(r3.ownerUid, new h(this));
    L16:
        ChannelEditAvatarWindow r6 = this.b;
        if (r6 == null) goto L25;
        com.yy.hiyo.channel.component.setting.page.h r7 = r6.getPage();
        if (r7 == null) goto L26;
        GroupSettingViewModel r8 = this.c;
        if (r8 == null) goto L23;
        r1 = Integer.valueOf(r8.B());
    L23:
        r7.b0(r1);
        return;
    L26:
        return;
    }

    private static final void EO(ChannelEditAvatarController r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelEditAvatarWindow r3 = r1.b;
        if (r3 == null) goto L8;
        com.yy.hiyo.channel.component.setting.page.h r4 = r3.getPage();
        if (r4 == null) goto L9;
        r4.Z(r2);
        return;
    L9:
        return;
    }

    private final void FO() {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StatusBarManager.INSTANCE.setTransparentState(getActivity(), false);
        return;
    }

    private static final void GO(ChannelEditAvatarController r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        ToastUtils.q(r2.mContext, x0.k(R.string.upload_failed), 0);
        com.yy.base.logger.m.l("ChannelProfileEditController", "upload failed", new Object[0]);
        return;
    L11:
        r2.mDialogLinkManager.x(r2.CO());
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r2.IO(r3);
        return;
    L5:
        if (r3.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final void HO(long r3, com.yy.base.callback.a<String> r5) {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L6;
        r0.EB(r3, new b(r3, r5));
        return;
    }

    private final void IO(String r3) {
        GroupSettingViewModel r0 = this.c;
        if (r0 == null) goto L6;
        r0.b0(r3, new c(this));
        return;
    }

    public static /* synthetic */ void xO(ChannelEditAvatarController r0, String r1) {
        EO(r0, r1);
    }

    public static /* synthetic */ void yO(ChannelEditAvatarController r0, String r1) {
        GO(r0, r1);
    }

    public static final /* synthetic */ Context zO(ChannelEditAvatarController r0) {
        return r0.mContext;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.n
    public void a1(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).vu("FTEditChannelProfileCover", new i(this), 8);
        GroupSettingViewModel r0 = this.c;
        boolean r1 = false;
        if (r0 == null) goto L11;
        ChannelDetailInfo r2 = r0.z(null);
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        if (r3.isFamily() != true) goto L11;
        r1 = true;
    L11:
        if (r1 == false) goto L16;
        GroupSettingViewModel r4 = this.c;
        if (r4 == null) goto L17;
        r4.x(r5, 1);
        return;
    L17:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.appbase.a.d.f0;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L16;
        ChannelEditAvatarWindow r2 = this.b;
        if (r2 == null) goto L14;
        this.mWindowMgr.p(false, r2);
    L14:
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");
        String r6 = (String) r5;
        this.c = new GroupSettingViewModel(r6);
        FragmentActivity r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        ChannelEditAvatarWindow r7 = new ChannelEditAvatarWindow(r3, this, r6);
        this.b = r7;
        this.mWindowMgr.r(r7, true);
        DO();
        return;
    L16:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.n
    public void onClose() {
        this.mWindowMgr.p(true, this.b);
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        FO();
    }
}
