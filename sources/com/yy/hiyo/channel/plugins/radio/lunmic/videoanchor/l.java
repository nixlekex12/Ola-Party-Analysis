package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class l extends com.yy.framework.core.k implements com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c {

    @NotNull
    public static final a k = null;

    @NotNull
    private String a;
    private final f b;

    @NotNull
    private final List<UserInfoKS> c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private VideoAnchorWindow f;
    private boolean g;
    private int h;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.schedule.a i;

    @NotNull
    private b j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d
        public void a(boolean r2) {
            l.zO(this.a, r2);
            VideoAnchorWindow r0 = l.yO(this.a);
            if (r0 == null) goto L5;
            r0.setHasMore(r2);
        L5:
            VideoAnchorWindow r3 = l.yO(this.a);
            if (r3 == null) goto L9;
            r3.Vc();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d
        public void onError(int r1, @Nullable String r2) {
            VideoAnchorWindow r3 = l.yO(this.a);
            if (r3 == null) goto L6;
            r3.Vc();
            return;
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ l a;
        final /* synthetic */ UserInfoKS b;

        public static final class a implements e {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e
            public void onError(int r1, @Nullable String r2) {
            }

            @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.e
            public void onSuccess() {
                ToastUtils.q(l.vO(this.a), x0.k(R.string.tips_delete_video_anchor_success), 0);
            }
        }

        c(l r1, UserInfoKS r2) {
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
            l.xO(this.a).jG(l.uO(this.a), this.b.uid, new a(this.a));
        }
    }

    public static final class d implements com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d {
        final /* synthetic */ l a;
        final /* synthetic */ String b;

        d(l r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d
        public void a(boolean r4) {
            l.zO(this.a, r4);
            if (r4 == false) goto L5;
            l.xO(this.a).zy(false, l.uO(this.a), this);
            return;
        L5:
            VideoAnchorWindow r5 = l.yO(this.a);
            if (r5 == null) goto L10;
            l r0 = this.a;
            r5.setSearchResult(l.tO(r0, this.b, l.wO(r0)));
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.d
        public void onError(int r3, @Nullable String r4) {
            VideoAnchorWindow r5 = l.yO(this.a);
            if (r5 == null) goto L6;
            l r6 = this.a;
            r5.setSearchResult(l.tO(r6, this.b, l.wO(r6)));
            return;
        }
    }

    static {
        k = new a(null);
    }

    public l(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.a = "";
        this.b = (f) getServiceManager().U(f.class);
        this.c = new ArrayList();
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.g = true;
        this.j = new b(this);
    }

    private final void AO(UserInfoKS r4) {
        n();
        com.yy.hiyo.channel.plugins.radio.lunmic.schedule.a r0 = this.i;
        if (r0 == null) goto L5;
        r0.d(r4.uid);
        sendMessage(com.yy.appbase.a.d.C0, 0, 0, r0);
    L5:
        this.i = null;
        LoopMicReportTrack.a.I(this.a);
    }

    private final List<UserInfoKS> BO(String r7, List<UserInfoKS> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L8;
        UserInfoKS r1 = (UserInfoKS) r9.next();
        String r2 = r1.nick;
        Intrinsics.checkNotNullExpressionValue(r2, "it.nick");
        if (kotlin.text.h.U(r2, r7, false, 2, null) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    private final void CO() {
        DO();
        this.d.d(this.b.a());
        this.b.zy(true, this.a, this.j);
    }

    private final void DO() {
        this.c.clear();
        List<UserInfoKS> r0 = this.c;
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(0);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…         .getUserInfo(0L)");
        r0.add(r1);
    }

    public static final /* synthetic */ List tO(l r0, String r1, List r2) {
        return r0.BO(r1, r2);
    }

    public static final /* synthetic */ String uO(l r0) {
        return r0.a;
    }

    public static final /* synthetic */ Context vO(l r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ List wO(l r0) {
        return r0.c;
    }

    public static final /* synthetic */ f xO(l r0) {
        return r0.b;
    }

    public static final /* synthetic */ VideoAnchorWindow yO(l r0) {
        return r0.f;
    }

    public static final /* synthetic */ void zO(l r0, boolean r1) {
        r0.g = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void DH(@NotNull UserInfoKS r9) {
        Intrinsics.checkNotNullParameter(r9, "userInfo");
        this.mDialogLinkManager.x(new f0(x0.l(R.string.tips_make_sure_delete_video_anchor, new Object[]{r9.nick}), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new c(this, r9)));
        RoomTrack.INSTANCE.anchorListDeleteClick();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void Sb(@NotNull UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
        AO(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void U4(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "keyword");
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return;
    L6:
        if (this.g == true) goto L10;
        VideoAnchorWindow r0 = this.f;
        if (r0 == null) goto L12;
        r0.setSearchResult(BO(r4, this.c));
        return;
    L12:
        return;
    L10:
        d r1 = new d(this, r4);
        this.b.zy(false, this.a, r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L20;
        VideoAnchorWindow r3 = this.f;
        if (r3 == null) goto L12;
        this.mWindowMgr.p(false, r3);
    L12:
        this.h = 0;
        this.i = null;
        Object r6 = r5.obj;
        if ((r6 instanceof String) == false) goto L16;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        this.a = (String) r6;
    L18:
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.f = new VideoAnchorWindow(r1, this.h, this);
        CO();
        this.mWindowMgr.r(this.f, true);
        return;
    L16:
        if ((r6 instanceof com.yy.hiyo.channel.plugins.radio.lunmic.schedule.a) == false) goto L18;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.lunmic.schedule.AddAnchorScheduleParam");
        com.yy.hiyo.channel.plugins.radio.lunmic.schedule.a r7 = (com.yy.hiyo.channel.plugins.radio.lunmic.schedule.a) r6;
        this.i = r7;
        Intrinsics.e(r7);
        this.a = r7.b();
        this.h = 1;
        goto L18
    L20:
        return;
    L5:
        if (r5.what != com.yy.appbase.a.d.z0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void loadMore() {
        this.b.zy(false, this.a, this.j);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void n() {
        this.mWindowMgr.p(true, this.f);
        this.f = null;
        this.b.px();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void nt(@NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r4, "userInfo");
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4.uid));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        r0.setChannelId(this.a);
        r0.setSource(25);
        sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        this.d.a();
        this.h = 0;
        this.i = null;
        if (Intrinsics.c(this.f, r3) == false) goto L6;
        this.f = null;
        return;
    }

    @KvoMethodAnnotation(name = "videoAnchorList", sourceClass = VideoAnchorModuleData.class)
    public final void updateVideoAnchorList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L11;
        DO();
        if (com.yy.base.utils.r.f(r3) == true) goto L7;
        this.c.addAll(r3);
    L7:
        VideoAnchorWindow r4 = this.f;
        if (r4 == null) goto L12;
        r4.setVideoAnchors(this.c);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void v0() {
        Bundle r0 = new Bundle();
        r0.putString("cid", this.a);
        Message r1 = new Message();
        r1.setData(r0);
        r1.what = com.yy.appbase.a.d.A0;
        r1.obj = this;
        sendMessage(r1);
        RoomTrack.INSTANCE.anchorListAddNewClick();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor.c
    public void v2() {
        sendMessage(com.yy.appbase.a.d.z, 10, 1, this.a);
        RoomTrack.INSTANCE.anchorListRuleClick();
    }
}
