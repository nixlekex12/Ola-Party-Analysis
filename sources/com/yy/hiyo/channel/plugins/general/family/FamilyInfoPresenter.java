package com.yy.hiyo.channel.plugins.general.family;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.s;
import com.yy.hiyo.channel.plugins.general.info.GeneralInfoPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyInfoPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @Nullable
    private GeneralInfoPage h;

    @Nullable
    private View i;

    @Nullable
    private Function0<Unit> j;

    @SourceDebugExtension
    public static final class a extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ FamilyInfoPresenter a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.family.FamilyInfoPresenter$a$a, reason: collision with other inner class name */
        public static final class C1578a implements com.yy.hiyo.channel.plugins.family.base.component.c {
            final /* synthetic */ FamilyInfoPresenter a;

            C1578a(FamilyInfoPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.plugins.family.base.component.c
            public void Zs() {
                View r0 = FamilyInfoPresenter.jf(this.a);
                if (r0 == null) goto L6;
                RelativeLayout r1 = FamilyInfoPresenter.lf(this.a).r().getBarLayer();
                Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");
                r1.removeView(r0);
                return;
            }

            @Override // com.yy.hiyo.channel.plugins.family.base.component.c
            public void onBack() {
                Function0<Unit> r0 = this.a.pf();
                if (r0 == null) goto L6;
                r0.invoke();
                return;
            }
        }

        a(FamilyInfoPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((com.yy.hiyo.channel.plugins.family.base.c) r1, r2);
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7.m() == false) goto L21;
            n r9 = (n) ServiceManagerProxy.getService(n.class);
            FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context");
            s r1 = new s(this.a.e());
            FamilyInfoPresenter r2 = this.a;
            r1.e(true);
            EnterParam r3 = r2.getChannel().v();
            String r4 = null;
            if (r3 == null) goto L7;
            Integer r5 = Integer.valueOf(r3.entry);
        L9:
            if (r5 != null) goto L12;
        L14:
            EnterParam r6 = r2.getChannel().v();
            if (r6 == null) goto L17;
            r4 = (String) r6.getExtra("family_entry_source", "0");
        L17:
            if (r4 != null) goto L19;
            String r10 = "";
        L20:
            r1.f(r10);
            Unit r11 = Unit.a;
            com.yy.hiyo.channel.plugins.family.base.component.b r12 = r9.iN(r0, r1, new C1578a(this.a), this.a.ef());
            FamilyInfoPresenter.mf(this.a, r12.getView());
            ViewGroup.LayoutParams r13 = new ViewGroup.LayoutParams(-1, -1);
            RelativeLayout r14 = FamilyInfoPresenter.lf(this.a).r().getBarLayer();
            Intrinsics.f(r14, "null cannot be cast to non-null type android.view.ViewGroup");
            View r15 = FamilyInfoPresenter.jf(this.a);
            Intrinsics.e(r15);
            r14.addView(r15, r13);
            StatusBarManager r16 = StatusBarManager.INSTANCE;
            FragmentActivity r17 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            Intrinsics.f(r17, "null cannot be cast to non-null type android.app.Activity");
            r16.offsetView(r17, r12.getToolBar());
            return;
        L19:
            r10 = r4;
            goto L20
        L12:
            if (r5.intValue() != 28) goto L14;
            r10 = "1";
            goto L20
        L7:
            r5 = null;
            goto L9
        L21:
            GeneralInfoPage r18 = FamilyInfoPresenter.kf(this.a);
            if (r18 == null) goto L24;
            r18.v4(this.a.getChannel().t3().x4(com.yy.appbase.account.b.n()));
        L24:
            GeneralInfoPage r19 = FamilyInfoPresenter.kf(this.a);
            if (r19 == null) goto L29;
            RelativeLayout r20 = FamilyInfoPresenter.lf(this.a).r().getBarLayer();
            Intrinsics.f(r20, "null cannot be cast to non-null type android.view.ViewGroup");
            r19.t4(r20);
            return;
        }
    }

    public FamilyInfoPresenter() {
    }

    public static final /* synthetic */ View jf(FamilyInfoPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ GeneralInfoPage kf(FamilyInfoPresenter r0) {
        return r0.nf();
    }

    public static final /* synthetic */ c lf(FamilyInfoPresenter r0) {
        return r0.bf();
    }

    public static final /* synthetic */ void mf(FamilyInfoPresenter r0, View r1) {
        r0.i = r1;
    }

    private final GeneralInfoPage nf() {
        if (this.h != null) goto L6;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        GeneralInfoPage r0 = new GeneralInfoPage(r1);
        r0.setChannelApi(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel());
        r0.setChannelId(e());
        r0.setPageHidden(new FamilyInfoPresenter$getInfoPage$1$1(this));
        r0.setCloseAction(new FamilyInfoPresenter$getInfoPage$1$2(this));
        r0.setInviteAction(new FamilyInfoPresenter$getInfoPage$1$3(this));
        this.h = r0;
    L6:
        return this.h;
    }

    @Nullable
    public final Function0<Unit> pf() {
        return this.j;
    }

    public final void qf(@Nullable Function0<Unit> r1) {
        this.j = r1;
    }

    public final void rf() {
        ((n) ServiceManagerProxy.getService(n.class)).H0(e(), new a(this));
    }
}
