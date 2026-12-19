package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting;

import android.annotation.SuppressLint;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.yy.architecture.Status;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.PkGameListViewModel;
import com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.PkGamePanelContext;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ChallengePresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChallengeGameSettingPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements c {

    @Nullable
    private RelativeLayout.LayoutParams h;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private l i;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.a j;

    @Nullable
    private List<Integer> k;

    @NotNull
    private ArrayList<String> l;

    public static final class a extends l.f {
        final /* synthetic */ ChallengeGameSettingPresenter a;

        a(ChallengeGameSettingPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@NotNull l r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, "panel");
            ChallengeGameSettingPresenter.kf(this.a);
        }
    }

    public ChallengeGameSettingPresenter() {
        this.l = new ArrayList();
    }

    public static /* synthetic */ void jf(ChallengeGameSettingPresenter r0, com.yy.architecture.b r1) {
        nf(r0, r1);
    }

    public static final /* synthetic */ void kf(ChallengeGameSettingPresenter r0) {
        r0.pf();
    }

    private final void lf() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        this.h = r0;
        r0.addRule(12);
        l r1 = new l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.i = r1;
        r1.setShowAnim(r1.createBottomShowAnimation());
        l r2 = this.i;
        if (r2 == null) goto L8;
        if (r2 == null) goto L6;
        Animation r3 = r2.createBottomHideAnimation();
    L7:
        r2.setHideAnim(r3);
        goto L8
    L6:
        r3 = null;
    L8:
        l r4 = this.i;
        if (r4 == null) goto L12;
        r4.setListener(new a(this));
        return;
    }

    private final void mf(PkGamePanelContext r3) {
        PkGameListViewModel r0 = new PkGameListViewModel();
        r0.kf(r3);
        r0.ef().j(r0.mo770getLifeCycleOwner(), new b(this));
    }

    private static final void nf(ChallengeGameSettingPresenter r2, com.yy.architecture.b r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L5;
        Status r0 = r3.a;
    L7:
        if (r0 != Status.SUCCESS) goto L14;
        List r4 = (List) r3.b;
        if (r4 == null) goto L16;
        Iterator r5 = r4.iterator();
    L12:
        if (r5.hasNext() == false) goto L17;
        GameInfo r1 = (GameInfo) r5.next();
        r2.l.add(r1.gid);
        goto L12
    L17:
        return;
    L16:
        return;
    L14:
        return;
    L5:
        r0 = null;
        goto L7
    }

    private final void pf() {
        this.i = null;
        this.j = null;
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.c
    public void p5() {
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L7;
        FragmentActivity r1 = r0.getContext();
        if (r1 == null) goto L7;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.c r2 = new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.c(r1);
    L8:
        if (r2 == null) goto L11;
        r2.show();
        return;
    L11:
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.c
    public void q8(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "selectorNum");
        int r5 = p1.N(r4);
        if (this.k != null) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        r0.add("yigedoubunengsi_yn");
        ((ChallengePresenter) getPresenter(ChallengePresenter.class)).tf(r5, r0);
        AbsChannelWindow r1 = ef();
        if (r1 == null) goto L10;
        e0 r2 = r1.getPanelLayer();
        if (r2 == null) goto L10;
        r2.jc(this.i, true);
    L10:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.f1(r5);
    }

    public final void qf(@Nullable List<Integer> r4) {
        lf();
        this.k = r4;
        com.yy.hiyo.channel.cbase.context.c r1 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r1 == null) goto L5;
        FragmentActivity r2 = r1.getContext();
    L6:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.a r0 = new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.a(r2, this);
        this.j = r0;
        l r3 = this.i;
        if (r3 == null) goto L9;
        r3.setContent(r0, this.h);
    L9:
        AbsChannelWindow r5 = ef();
        if (r5 == null) goto L14;
        e0 r6 = r5.getPanelLayer();
        if (r6 == null) goto L14;
        r6.xc(this.i, true);
    L14:
        if (r4 != null) goto L16;
    L23:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.a r7 = this.j;
        if (r7 == null) goto L27;
        mf(new PkGamePanelContext(r7));
        return;
    L27:
        return;
    L16:
        if ((!r4.isEmpty()) == false) goto L23;
        int r8 = r4.get(0).intValue();
        if (r4.size() <= 1) goto L20;
        r8 = r4.get(1).intValue();
    L20:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting.a r9 = this.j;
        if (r9 == null) goto L23;
        r9.t3(r4, r8);
        goto L23
    L5:
        r2 = null;
        goto L6
    }
}
