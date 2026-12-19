package com.yy.hiyo.channel.plugins.party3d.ktv;

import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter;
import com.yy.hiyo.channel.plugins.party3d.action.ActionGuidePresenter;
import com.yy.hiyo.channel.plugins.party3d.bottombar.KTV3dBottomPresenter;
import com.yy.hiyo.channel.plugins.party3d.ktv.popular.KTVPopularPresenter;
import com.yy.hiyo.channel.plugins.party3d.rhythm.MetaBoltRhythmPresenter;
import com.yy.hiyo.channel.plugins.party3d.rhythm.MusicRhythmPresenter;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class KTV3dPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a k = null;

    @Nullable
    private com.yy.hiyo.ktvtool.base.inter.controller.a h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @Nullable
    private View j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public KTV3dPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    @Nullable
    public final Integer jf() {
        com.yy.hiyo.ktvtool.base.inter.controller.a r0 = this.h;
        if (r0 == null) goto L11;
        com.yy.hiyo.ktvtool.base.service.b r1 = r0.f();
        if (r1 == null) goto L11;
        KTV3dData r2 = r1.getData();
        if (r2 == null) goto L11;
        SingingSong r3 = r2.getCurSinging();
        if (r3 == null) goto L11;
        return Integer.valueOf(r3.getSingProgress());
    L11:
        return null;
    }

    @Nullable
    public final com.yy.hiyo.ktvtool.base.service.b kf() {
        com.yy.hiyo.ktvtool.base.inter.controller.a r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.f();
    }

    @Nullable
    public final Integer lf() {
        com.yy.hiyo.ktvtool.base.inter.controller.a r0 = this.h;
        if (r0 == null) goto L11;
        com.yy.hiyo.ktvtool.base.service.b r1 = r0.f();
        if (r1 == null) goto L11;
        KTV3dData r2 = r1.getData();
        if (r2 == null) goto L11;
        SingingSong r3 = r2.getCurSinging();
        if (r3 == null) goto L11;
        return Integer.valueOf(r3.getSingProgressTotal());
    L11:
        return null;
    }

    public final void mf() {
        com.yy.hiyo.ktvtool.base.inter.controller.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    public final void nf(@Nullable Function0<Unit> r2) {
        com.yy.hiyo.ktvtool.base.inter.controller.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.ktvtool.base.inter.controller.a r0 = this.h;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.h = null;
        this.i.a();
    }

    @KvoMethodAnnotation(name = "kvo_rhythm_path", sourceClass = SingingSong.class)
    public final void onRhythmChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.hiyo.ktvtool.base.inter.controller.a r4 = this.h;
        if (r4 == null) goto L11;
        com.yy.hiyo.ktvtool.base.service.b r5 = r4.f();
        if (r5 == null) goto L11;
        KTV3dData r6 = r5.getData();
        if (r6 == null) goto L11;
        SingingSong r7 = r6.getCurSinging();
        if (r7 == null) goto L11;
        String r8 = r7.getRhythmPath();
    L12:
        boolean r0 = d1.g("key_no_use_metabolt", false);
        if (fd.b.f() == false) goto L16;
        if (r0 == true) goto L16;
        ((MetaBoltRhythmPresenter) getPresenter(MetaBoltRhythmPresenter.class)).qf(r8);
        return;
    L16:
        if (r0 == false) goto L20;
        ((MusicRhythmPresenter) getPresenter(MusicRhythmPresenter.class)).wf(r8);
        return;
    L20:
        return;
    L11:
        r8 = null;
        goto L12
    }

    @KvoMethodAnnotation(name = "kvo_cur_singer", sourceClass = SingingSong.class)
    public final void onSingerChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        ((KTV3dBottomPresenter) getPresenter(KTV3dBottomPresenter.class)).Di();
    }

    public final void setVisible(boolean r3) {
        View r0 = this.j;
        if (r0 == null) goto L9;
        if (r3 == false) goto L7;
        int r1 = 0;
    L8:
        r0.setVisibility(r1);
        goto L9
    L7:
        r1 = 8;
    L9:
        ((KTVPopularPresenter) getPresenter(KTVPopularPresenter.class)).setVisible(r3);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L5;
        YYPlaceHolderView r5 = (YYPlaceHolderView) r4;
    L6:
        if (r5 == null) goto L9;
        com.yy.hiyo.ktvtool.base.inter.controller.a r0 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Ca((com.yy.hiyo.channel.cbase.context.c) getMvpContext());
        this.h = r0;
        Intrinsics.e(r0);
        e0 r1 = bf().r().getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r1, "page.getWindow().panelLayer");
        View r2 = r0.a(r1);
        this.j = r2;
        Intrinsics.e(r2);
        r5.c(r2);
        com.yy.base.event.kvo.helper.a r6 = this.i;
        com.yy.hiyo.ktvtool.base.inter.controller.a r3 = this.h;
        Intrinsics.e(r3);
        r6.d(r3.f().getData().getCurSinging());
        getPresenter(IKTV3dGamePresenter.class);
        getPresenter(KTVGuidePresenter.class);
        ActionGuidePresenter r7 = (ActionGuidePresenter) getPresenter(ActionGuidePresenter.class);
        return;
    L9:
        return;
    L5:
        r5 = null;
        goto L6
    }
}
