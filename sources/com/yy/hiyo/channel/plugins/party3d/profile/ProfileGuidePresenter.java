package com.yy.hiyo.channel.plugins.party3d.profile;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.guidehandler.GuideControllerPresenter;
import com.yy.hiyo.channel.component.guidehandler.GuideLevelData;
import com.yy.hiyo.channel.plugins.party3d.Party3dGuidePresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ProfileGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.component.guidehandler.c {

    @NotNull
    public static final a l = null;

    @Nullable
    private PopupWindow h;

    @NotNull
    private Function0<Unit> i;

    @Nullable
    private com.yy.hiyo.channel.component.guidehandler.b j;

    @NotNull
    private final Runnable k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public ProfileGuidePresenter() {
        this.i = ProfileGuidePresenter$mF$1.INSTANCE;
        this.k = new p(this);
    }

    public static /* synthetic */ void jf(ProfileGuidePresenter r0) {
        mf(r0);
    }

    public static /* synthetic */ void kf(Function0 r0, ProfileGuidePresenter r1) {
        qf(r0, r1);
    }

    public static final /* synthetic */ void lf(ProfileGuidePresenter r0, View r1, Function0 r2) {
        r0.pf(r1, r2);
    }

    private static final void mf(ProfileGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PopupWindow r2 = r1.h;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private final void pf(View r7, final Function0<Unit> r8) {
        if (isDestroyed() == false) goto L5;
    L25:
        com.yy.hiyo.channel.component.guidehandler.b r9 = this.j;
        if (r9 == null) goto L28;
        r9.a(Ud());
    L28:
        if (r8 == null) goto L32;
        r8.invoke();
        return;
    L32:
        return;
    L5:
        if (d1.g("key_upgrade_tips_is_show", false) == true) goto L25;
        if (((Party3dGuidePresenter) getPresenter(Party3dGuidePresenter.class)).If() == false) goto L14;
        com.yy.hiyo.channel.component.guidehandler.b r10 = this.j;
        if (r10 == null) goto L31;
        r10.a(Ud());
        return;
    L31:
        return;
    L14:
        if (this.h != null) goto L16;
        View r2 = LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_party3d_scene_upgrade_tips, null, false);
        Intrinsics.checkNotNullExpressionValue(r2, "from(anchorView.context)…null, false\n            )");
        PopupWindow r4 = new PopupWindow(r2, -2, -2);
        this.h = r4;
        Intrinsics.e(r4);
        r4.setClippingEnabled(false);
        PopupWindow r3 = this.h;
        Intrinsics.e(r3);
        r3.setOutsideTouchable(true);
        PopupWindow r5 = this.h;
        Intrinsics.e(r5);
        r5.setTouchable(true);
        PopupWindow r6 = this.h;
        Intrinsics.e(r6);
        r6.setFocusable(true);
        PopupWindow r11 = this.h;
        Intrinsics.e(r11);
        r11.setBackgroundDrawable(new ColorDrawable(0));
        PopupWindow r1 = this.h;
        Intrinsics.e(r1);
        r1.setOnDismissListener(new o(r8, this));
    L16:
        int r12 = CommonExtensionsKt.d(48).intValue();
        int r13 = StatusBarManager.INSTANCE.getStatusBarHeight(r7.getContext()) + w0.d(45.0f);
        if (e0.i() == false) goto L19;
        int r14 = 5;
    L20:
        int r15 = 48 | r14;
        PopupWindow r16 = this.h;
        if (r16 == null) goto L23;
        r16.showAtLocation(r7, r15, r12, r13);
    L23:
        u.Z(this.k);
        u.X(this.k, 5000);
        d1.u("key_upgrade_tips_is_show", true);
        com.yy.hiyo.channel.cbase.module.party3d.a.a.w(cf());
        return;
    L19:
        r14 = 3;
        goto L20
    }

    private static final void qf(Function0 r1, ProfileGuidePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L5;
        r1.invoke();
    L5:
        u.Z(r2.k);
        com.yy.hiyo.channel.component.guidehandler.b r3 = r2.j;
        if (r3 == null) goto L9;
        r3.a(r2.Ud());
        return;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ee(@NotNull com.yy.hiyo.channel.component.guidehandler.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.j = r2;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    public void Ke(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public GuideLevelData Ud() {
        return GuideLevelData.SCENE_UPGRADE;
    }

    @Override // com.yy.hiyo.channel.component.guidehandler.c
    @NotNull
    public Function0<Unit> Y9() {
        return this.i;
    }

    public final void nf() {
        u.Z(this.k);
        PopupWindow r0 = this.h;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(this.k);
    }

    public final void rf(@NotNull final View r3, @Nullable final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "anchorView");
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == false) goto L5;
        pf(r3, r4);
        return;
    L5:
        ((GuideControllerPresenter) getPresenter(GuideControllerPresenter.class)).kf(this, new ProfileGuidePresenter$showTips$1(this, r3, r4));
    }
}
