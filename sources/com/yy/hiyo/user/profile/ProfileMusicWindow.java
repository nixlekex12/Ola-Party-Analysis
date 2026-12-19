package com.yy.hiyo.user.profile;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.channel.base.bean.KTVPlayerInfo;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileMusicWindow extends YYFrameLayout implements View.OnClickListener, com.yy.hiyo.user.profile.bean.e, com.yy.hiyo.bbs.base.callback.q {

    @NotNull
    public static final a g = null;

    @Nullable
    private final ProfileMusicPresenterVM a;

    @Nullable
    private com.yy.hiyo.bbs.base.l b;

    @Nullable
    private List<? extends BasePostInfo> c;

    @Nullable
    private com.yy.hiyo.user.profile.widget.j d;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public ProfileMusicWindow(@NotNull final Context r5, @Nullable ProfileMusicPresenterVM r6) {
        Intrinsics.checkNotNullParameter(r5, "mContext");
        super(r5);
        this.a = r6;
        this.f = kotlin.k.b(new ProfileMusicWindow$pageMvpContext$2(r5, this));
        LayoutInflater.from(getContext()).inflate(R.layout.layout_profile_bbs_new, this);
        com.yy.hiyo.bbs.base.service.g r7 = (com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class);
        View r0 = findViewById(R.id.postListView);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.postListView)");
        com.yy.hiyo.bbs.base.l r8 = r7.hF((YYPlaceHolderView) r0, 4, 14, false);
        this.b = r8;
        if (r8 == null) goto L5;
        r8.P(10, this);
    L5:
        com.yy.hiyo.bbs.base.l r9 = this.b;
        if (r9 == null) goto L8;
        r9.N(false);
    L8:
        com.yy.hiyo.bbs.base.l r10 = this.b;
        if (r10 == null) goto L11;
        r10.F(R.color.color_fafafa);
    L11:
        com.yy.hiyo.bbs.base.l r11 = this.b;
        if (r11 == null) goto L14;
        r11.Q(this);
    L14:
        showLoading();
        if (r6 == null) goto L17;
        r6.i(r6.e());
    L17:
        StringBuilder r12 = new StringBuilder();
        r12.append("getMusicMasterPostList ");
        if (r6 == null) goto L20;
        Long r1 = Long.valueOf(r6.e());
    L21:
        r12.append(r1);
        com.yy.base.logger.m.b("ProfileMusicWindow", r12.toString(), new Object[0]);
        if (r6 == null) goto L26;
        androidx.lifecycle.t<com.yy.hiyo.user.profile.bbs.d<BasePostInfo>> r13 = r6.j();
        if (r13 == null) goto L26;
        r13.j(getPageMvpContext().G2(), new v1(this));
    L26:
        if (r6 == null) goto L30;
        androidx.lifecycle.t<com.yy.hiyo.user.profile.bbs.d<BasePostInfo>> r14 = r6.g();
        if (r14 == null) goto L30;
        r14.j(getPageMvpContext().G2(), new w1(this));
    L30:
        if (r6 == null) goto L35;
        androidx.lifecycle.t<Boolean> r15 = r6.f();
        if (r15 == null) goto L36;
        r15.j(getPageMvpContext().G2(), new x1(this));
        return;
    L36:
        return;
    L35:
        return;
    L20:
        r1 = null;
        goto L21
    }

    public static /* synthetic */ void gc(ProfileMusicWindow r0, Boolean r1) {
        pc(r0, r1);
    }

    private final PageMvpContext getPageMvpContext() {
        return (PageMvpContext) this.f.getValue();
    }

    public static /* synthetic */ void hc(ProfileMusicWindow r0, com.yy.hiyo.user.profile.bbs.d r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void jc(ProfileMusicWindow r0, com.yy.hiyo.user.profile.bbs.d r1) {
        mc(r0, r1);
    }

    private static final void lc(ProfileMusicWindow r1, com.yy.hiyo.user.profile.bbs.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.a().isEmpty() == false) goto L7;
        r1.showNoData();
        com.yy.hiyo.bbs.base.a.a.s();
        return;
    L7:
        r1.wc(r2.a(), r2.b().d());
    }

    private static final void mc(ProfileMusicWindow r1, com.yy.hiyo.user.profile.bbs.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.qc(r2.a(), r2.b().d());
        return;
    }

    private static final void pc(ProfileMusicWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L6;
        r1.showError();
        return;
    }

    private final void uc(com.yy.hiyo.voice.base.voiceprogressbar.i r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.d;
        KTVPlayerInfo r1 = new KTVPlayerInfo();
        String r2 = null;
        if (r5 == null) goto L5;
        String r3 = r5.d();
    L6:
        r1.setSongId(r3);
        if (r5 == null) goto L9;
        String r4 = r5.a();
    L10:
        r1.setLyricUrl(r4);
        if (r5 == null) goto L13;
        String r6 = r5.b();
    L14:
        r1.setSinger(r6);
        if (r5 == null) goto L17;
        String r7 = r5.c();
    L18:
        r1.setSongCover(r7);
        if (r5 == null) goto L21;
        String r8 = r5.f();
    L22:
        r1.setSongUrl(r8);
        if (r5 == null) goto L25;
        r2 = r5.e();
    L25:
        r1.setSongName(r2);
        Bundle r9 = new Bundle();
        r9.putSerializable("KTVPlayerInfo", r1);
        r0.setData(r9);
        r0.arg1 = 4;
        com.yy.framework.core.v.r().v(r0);
        return;
    L21:
        r8 = null;
        goto L22
    L17:
        r7 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        ProfileMusicPresenterVM r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(r0.e());
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        ProfileMusicPresenterVM r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(r0.e());
        return;
    }

    @Nullable
    public final ProfileMusicPresenterVM getVm() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        ProfileMusicPresenterVM r0 = this.a;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        ProfileMusicPresenterVM r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(r0.e());
        return;
    }

    public void i1() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L5;
        r0.Q(null);
    L5:
        com.yy.hiyo.bbs.base.l r1 = this.b;
        if (r1 == null) goto L9;
        r1.R();
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r1) {
        uc(((com.yy.hiyo.voice.base.voiceprogressbar.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.voiceprogressbar.b.class)).Rp());
    }

    @Override // com.yy.hiyo.user.profile.bean.e
    public void onPageShown() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    @Override // com.yy.hiyo.user.profile.bean.e
    public void p0() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L6;
        r0.A();
        return;
    }

    public final void qc(@NotNull List<? extends BasePostInfo> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L6;
        r0.D(r2, r3);
        return;
    }

    public final void setRefresh(@NotNull com.yy.hiyo.user.profile.widget.j r2) {
        Intrinsics.checkNotNullParameter(r2, "profileHeaderAnimator");
        this.d = r2;
        com.yy.hiyo.bbs.base.l r3 = this.b;
        if (r3 == null) goto L6;
        r3.B();
        return;
    }

    public final void showError() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L5;
        r0.showError();
    L5:
        com.yy.hiyo.user.profile.widget.j r1 = this.d;
        if (r1 == null) goto L9;
        r1.i();
        return;
    }

    public final void showLoading() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L6;
        r0.showLoading();
        return;
    }

    public final void showNoData() {
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L5;
        r0.K();
    L5:
        com.yy.hiyo.user.profile.widget.j r1 = this.d;
        if (r1 == null) goto L9;
        r1.i();
        return;
    }

    public final void wc(@NotNull List<? extends BasePostInfo> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.yy.hiyo.bbs.base.l r0 = this.b;
        if (r0 == null) goto L5;
        r0.G(r2, r3);
    L5:
        this.c = r2;
        com.yy.hiyo.user.profile.widget.j r4 = this.d;
        if (r4 == null) goto L9;
        r4.i();
        return;
    }
}
