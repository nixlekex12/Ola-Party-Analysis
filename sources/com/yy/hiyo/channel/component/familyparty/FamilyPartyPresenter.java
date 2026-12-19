package com.yy.hiyo.channel.component.familyparty;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.n0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.service.familypartyactivity.FamilyPartyModuleData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.component.notice.ChannelNoticePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.game.IGameOperationPresenter;
import com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout;
import com.yy.hiyo.channel.widget.FamilyPartyFlagView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.ActStatus;
import net.ihago.money.api.familyparty.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyPartyPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    public static final a m = null;
    private boolean h;
    private boolean i;

    @Nullable
    private FamilyPartyActivityJoinLayout j;

    @Nullable
    private FamilyPartyFlagView k;

    @NotNull
    private final j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.familypartyactivity.c {
        final /* synthetic */ FamilyPartyPresenter a;

        b(FamilyPartyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.familypartyactivity.c
        public void onError(int r1, @Nullable String r2) {
            if (r1 != ECode.PartyBookingRepeated.getValue()) goto L5;
            FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            int r4 = R.string.family_party_activity_book_repeat;
        L6:
            ToastUtils.l(r3, r4);
            return;
        L5:
            r3 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            r4 = R.string.family_party_activity_book_failed;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.familypartyactivity.c
        public void onSuccess() {
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.family_party_activity_book_success);
        }
    }

    public static final class c implements FamilyPartyFlagView.a {
        final /* synthetic */ FamilyPartyPresenter a;

        c(FamilyPartyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyFlagView.a
        public void onClick() {
            if (FamilyPartyPresenter.pf(this.a) == false) goto L5;
            FamilyPartyPresenter.tf(this.a);
            return;
        L5:
            FamilyPartyActivityJoinLayout r0 = FamilyPartyPresenter.qf(this.a);
            if (r0 != null) goto L8;
        L10:
            boolean r1 = false;
        L11:
            if (r1 == false) goto L15;
            FamilyPartyPresenter.sf(this.a, false);
            return;
        L15:
            return;
        L8:
            if (r0.getVisibility() != 0) goto L10;
            r1 = true;
            goto L11
        }
    }

    public static final class d implements FamilyPartyActivityJoinLayout.a {
        final /* synthetic */ FamilyPartyPresenter a;

        public static final class a implements com.yy.hiyo.report.base.c {
            final /* synthetic */ FamilyPartyPresenter a;

            a(FamilyPartyPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.report.base.c
            public void a(int r1, @Nullable Exception r2) {
            }

            @Override // com.yy.hiyo.report.base.c
            public void onSuccess(@Nullable String r2) {
                n0 r3 = new n0(R.drawable.img_im_report_success);
                com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
                if (r0 == null) goto L8;
                h r1 = r0.getDialogLinkManager();
                if (r1 == null) goto L9;
                r1.y(r3);
                return;
            L9:
                return;
            }
        }

        d(FamilyPartyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void a() {
            this.a.Cf();
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void b() {
            this.a.uf();
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void c() {
            FamilyPartyPresenter.sf(this.a, false);
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void d() {
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void e() {
            long r0 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getChannel().getOwnerUid();
            com.yy.hiyo.channel.base.service.familypartyactivity.d r2 = (com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.service.familypartyactivity.d.class);
            if (r2 == null) goto L6;
            r2.eh(r0, new a(this.a));
            return;
        }
    }

    static {
        m = new a(null);
    }

    public FamilyPartyPresenter() {
        this.h = true;
        this.l = k.b(new FamilyPartyPresenter$mBinder$2(this));
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.service.familypartyactivity.d.class, new com.yy.hiyo.channel.component.familyparty.b(this));
    }

    private final boolean Bf(com.yy.hiyo.channel.base.service.familypartyactivity.a r5) {
        if (r5 == null) goto L4;
        String r0 = r5.a();
    L6:
        if (CommonExtensionsKt.k(r0) == false) goto L20;
        if (r5 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == true) goto L22;
        if (r5 != null) goto L15;
    L17:
        boolean r6 = false;
    L18:
        if (r6 == false) goto L20;
        return true;
    L15:
        if (r5.h() != ActStatus.Beginning.getValue()) goto L17;
        r6 = true;
        goto L18
    L22:
        return true;
    L9:
        if (r5.h() != ActStatus.Planning.getValue()) goto L11;
        r1 = true;
    L20:
        return false;
    L4:
        r0 = null;
        goto L6
    }

    private static final void Df(com.yy.hiyo.channel.base.service.familypartyactivity.d r0) {
        r0.rh();
    }

    private static final void Ef(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void Ff(FamilyPartyPresenter r1, com.yy.hiyo.channel.base.service.familypartyactivity.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        r1.wf().d(r2.N6());
        r1.wf().d(r1.getChannel().v3().a());
    }

    private final void Hf(boolean r2, String r3) {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == false) goto L5;
        return;
    L5:
        TopPresenter r0 = (TopPresenter) getPresenter(TopPresenter.class);
        if (r0 == null) goto L8;
        r0.jg(r2, r3);
    L8:
        IGameOperationPresenter r1 = (IGameOperationPresenter) getPresenter(IGameOperationPresenter.class);
        if (r1 == null) goto L12;
        r1.jf(r2, r3);
        return;
    }

    private final void If(boolean r2) {
        FamilyPartyActivityJoinLayout r0 = this.j;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        FamilyPartyFlagView r1 = this.k;
        if (r1 == null) goto L8;
        r1.s3(r2);
    L8:
        this.i = !r2;
    }

    private final void Jf() {
        FamilyPartyActivityJoinLayout r0 = this.j;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        FamilyPartyFlagView r1 = this.k;
        if (r1 == null) goto L8;
        r1.t3();
    L8:
        this.i = false;
    }

    private final void Kf(com.yy.hiyo.channel.base.service.familypartyactivity.a r1, boolean r2) {
        if (r2 == false) goto L7;
        FamilyPartyActivityJoinLayout r3 = this.j;
        if (r3 == null) goto L6;
        r3.setData(r1);
    L6:
        Jf();
        return;
    L7:
        If(true);
    }

    public static /* synthetic */ void jf(Function1 r0, Object r1) {
        Ef(r0, r1);
    }

    public static /* synthetic */ void kf(FamilyPartyPresenter r0, com.yy.hiyo.channel.base.service.familypartyactivity.d r1) {
        nf(r0, r1);
    }

    public static /* synthetic */ void lf(FamilyPartyPresenter r0, com.yy.hiyo.channel.base.service.familypartyactivity.d r1) {
        Ff(r0, r1);
    }

    public static /* synthetic */ void mf(com.yy.hiyo.channel.base.service.familypartyactivity.d r0) {
        Df(r0);
    }

    private static final void nf(FamilyPartyPresenter r1, com.yy.hiyo.channel.base.service.familypartyactivity.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.Km(r1.Ze().extInfo.transEnterInfo.get("family_party_info"));
    }

    public static final /* synthetic */ boolean pf(FamilyPartyPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ FamilyPartyActivityJoinLayout qf(FamilyPartyPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ void rf(FamilyPartyPresenter r0, com.yy.hiyo.channel.base.service.familypartyactivity.a r1) {
        r0.yf(r1);
    }

    public static final /* synthetic */ void sf(FamilyPartyPresenter r0, boolean r1) {
        r0.If(r1);
    }

    public static final /* synthetic */ void tf(FamilyPartyPresenter r0) {
        r0.Jf();
    }

    private final com.yy.base.event.kvo.helper.a wf() {
        return (com.yy.base.event.kvo.helper.a) this.l.getValue();
    }

    private final void yf(com.yy.hiyo.channel.base.service.familypartyactivity.a r3) {
        if (this.h == false) goto L6;
        boolean r0 = Bf(r3);
    L5:
        Kf(r3, r0);
        return;
    L6:
        if (r3 == null) goto L10;
        com.yy.hiyo.channel.base.service.familypartyactivity.a.C1214a r1 = r3.e();
        if (r1 == null) goto L10;
        String r2 = r1.b();
    L12:
        if (Intrinsics.c(r2, e()) == true) goto L14;
    L16:
        r0 = false;
        goto L5
    L14:
        if (Bf(r3) == false) goto L16;
        r0 = true;
    L10:
        r2 = null;
        goto L12
    }

    private final void zf(com.yy.hiyo.channel.base.service.familypartyactivity.a r5) {
        boolean r1 = true;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().mode != 1) goto L6;
        return;
    L6:
        if (r5 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == true) goto L13;
    L15:
        r1 = false;
    L16:
        if (r5 == null) goto L21;
        com.yy.hiyo.channel.base.service.familypartyactivity.a.C1214a r6 = r5.e();
        if (r6 == null) goto L21;
        String r7 = r6.a();
        if (r7 == null) goto L21;
    L22:
        Hf(r1, r7);
        return;
    L21:
        r7 = "";
        goto L22
    L13:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().mode == 1) goto L15;
    L8:
        if (r5.h() != ActStatus.Beginning.getValue()) goto L10;
        r2 = true;
        goto L11
    }

    public final void Af(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        FamilyPartyFlagView r0 = new FamilyPartyFlagView(r1);
        r4.c(r0);
        r0.setClickListener(new c(this));
        this.k = r0;
    }

    public final void Cf() {
        com.yy.hiyo.channel.base.service.familypartyactivity.d r0 = (com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class);
        if (r0 == null) goto L9;
        FamilyPartyModuleData r1 = r0.N6();
        if (r1 == null) goto L9;
        Act r2 = r1.getActivity();
        if (r2 == null) goto L9;
        String r3 = r2.jump_url;
    L10:
        if (r3 != null) goto L12;
        return;
    L12:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r3);
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().mode != 1) goto L15;
        com.yy.hiyo.channel.base.service.familypartyactivity.b r4 = com.yy.hiyo.channel.base.service.familypartyactivity.b.a;
        String r5 = "2";
    L16:
        r4.g(r5);
        return;
    L15:
        r4 = com.yy.hiyo.channel.base.service.familypartyactivity.b.a;
        r5 = "1";
    L9:
        r3 = null;
        goto L10
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.service.familypartyactivity.d.class, new com.yy.hiyo.channel.component.familyparty.c());
        if (r4 == true) goto L6;
        LiveData<Boolean> r5 = ((ChannelNoticePresenter) getPresenter(ChannelNoticePresenter.class)).qf();
        ?? r6 = getMvpContext();
        final Function1<Boolean, Unit> r0 = new FamilyPartyPresenter$onPageAttach$2(this);
        r5.j(r6, new com.yy.hiyo.channel.component.familyparty.d(r0));
        return;
    }

    public final void Gf(boolean r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        wf().a();
        ((com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class)).Q7(this.h);
    }

    @KvoMethodAnnotation(name = "kvo_my_activity", sourceClass = FamilyPartyModuleData.class, thread = 1)
    public final void onMyActivityInfoChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.familypartyactivity.a r6 = (com.yy.hiyo.channel.base.service.familypartyactivity.a) r5.o();
        boolean r0 = ((ChannelNoticePresenter) getPresenter(ChannelNoticePresenter.class)).tf();
        m.l("FamilyPartyPresenter", "onMyActivityInfoChanged isNoticeShowing = " + r0, new Object[0]);
        if (r0 == false) goto L8;
        return;
    L8:
        yf(r6);
    }

    @KvoMethodAnnotation(name = "kvo_room_activity", sourceClass = FamilyPartyModuleData.class, thread = 1)
    public final void onRoomActivityInfoChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        zf((com.yy.hiyo.channel.base.service.familypartyactivity.a) r2.o());
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FamilyPartyActivityJoinLayout r0 = new FamilyPartyActivityJoinLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        int r2 = 0;
        if (r4.getVisibility() != 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == true) goto L12;
        r2 = 8;
    L12:
        r0.setVisibility(r2);
        ((YYPlaceHolderView) r4).c(r0);
        r0.setMListener(new d(this));
        this.j = r0;
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.service.familypartyactivity.d.class, new com.yy.hiyo.channel.component.familyparty.a(this));
        return;
    L8:
        r1 = false;
        goto L9
    }

    public final void uf() {
        com.yy.hiyo.channel.base.service.familypartyactivity.d r1 = (com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class);
        if (r1 == null) goto L9;
        FamilyPartyModuleData r2 = r1.N6();
        if (r2 == null) goto L9;
        Act r3 = r2.getActivity();
        if (r3 == null) goto L9;
        String r4 = r3.act_id;
    L10:
        if (r4 != null) goto L12;
        return;
    L12:
        ((com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class)).IA(r4, new b(this));
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().mode != 1) goto L15;
        com.yy.hiyo.channel.base.service.familypartyactivity.b r0 = com.yy.hiyo.channel.base.service.familypartyactivity.b.a;
        String r5 = "2";
    L16:
        r0.c(r5);
        return;
    L15:
        r0 = com.yy.hiyo.channel.base.service.familypartyactivity.b.a;
        r5 = "1";
    L9:
        r4 = null;
        goto L10
    }

    @Nullable
    public final View vf() {
        return this.k;
    }

    @Nullable
    public final View xf() {
        return this.j;
    }
}
