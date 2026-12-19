package com.yy.hiyo.channel.plugins.radio.lunmic.topcard;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.plugins.radio.lunmic.bottom.AnchorLoopMicTabPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.LoopMicProgramPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import com.yy.hiyo.channel.plugins.radio.lunmic.utils.LoopMicReportTrack;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.hiyo.channel.plugins.radio.w;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.follow.EFollowPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicTopCardPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final kotlin.j h;

    @Nullable
    private LoopMicTopCardView i;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c j;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ LoopMicTopCardPresenter a;

        a(LoopMicTopCardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            this.a.vf();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ Function1<UserInfoKS, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super UserInfoKS, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
            this.a.invoke(null);
            com.yy.base.logger.m.l("LoopMicTopCardPresenter", "getUserInfo is Empty!", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 != null) goto L5;
        L7:
            this.a.invoke(null);
            com.yy.base.logger.m.l("LoopMicTopCardPresenter", "getUserInfo is Empty!", new Object[0]);
            return;
        L5:
            if ((!r3.isEmpty()) == false) goto L7;
            this.a.invoke(r3.get(0));
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class c implements com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a {
        final /* synthetic */ LoopMicTopCardPresenter a;

        c(LoopMicTopCardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a
        public void c() {
            ((LoopMicProgramPresenter) this.a.getPresenter(LoopMicProgramPresenter.class)).qf(LoopMicTopCardPresenter.kf(this.a));
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a
        public void d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            LoopMicTopCardPresenter.jf(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a
        public void e() {
            ((AnchorLoopMicTabPresenter) this.a.getPresenter(AnchorLoopMicTabPresenter.class)).Af();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ LoopMicTopCardPresenter a;
        final /* synthetic */ Long b;

        public d(LoopMicTopCardPresenter r1, Long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isDestroyed() == true) goto L10;
            LoopMicTopCardView r0 = LoopMicTopCardPresenter.lf(this.a);
            if (r0 == null) goto L9;
            Intrinsics.checkNotNullExpressionValue(this.b, "it");
            r0.B3(this.b.longValue());
            return;
        L9:
            return;
        }
    }

    public LoopMicTopCardPresenter() {
        this.h = kotlin.k.b(new LoopMicTopCardPresenter$mBinder$2(this));
    }

    public static final /* synthetic */ void jf(LoopMicTopCardPresenter r0, String r1) {
        r0.pf(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c kf(LoopMicTopCardPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ LoopMicTopCardView lf(LoopMicTopCardPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ void mf(LoopMicTopCardPresenter r0, com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r1) {
        r0.j = r1;
    }

    private final YYPlaceHolderView nf() {
        if (ff() == true) goto L5;
        return null;
    L5:
        View r0 = ((RadioTopBarPresenter) getPresenter(RadioTopBarPresenter.class)).Kg();
        if ((r0 instanceof YYPlaceHolderView) == false) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r0 == null) goto L16;
        if (r2 == true) goto L17;
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        YYPlaceHolderView r1 = new YYPlaceHolderView(r3);
        w.a.b(r0, r1);
        return r1;
    L17:
        return null;
    L16:
        return null;
    L8:
        if ((r0 instanceof LoopMicTopCardView) == true) goto L11;
        r2 = false;
        goto L12
    }

    private final void pf(String r4) {
        ((com.yy.hiyo.channel.follow.room.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class)).Xh(r4, EFollowPath.PATH_SHOW_CAROUSEL, new a(this));
    }

    private final View qf() {
        YYPlaceHolderView r0 = nf();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return ((RadioTopBarPresenter) getPresenter(RadioTopBarPresenter.class)).Kg();
    }

    private final com.yy.base.event.kvo.helper.a rf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final void sf(long r3, Function1<? super UserInfoKS, Unit> r5) {
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r3, new b(r5));
    }

    public static /* synthetic */ void uf(LoopMicTopCardPresenter r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.tf(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        rf().d(((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        rf().a();
        if (ff() == false) goto L7;
        LoopMicTopCardView r0 = this.i;
        if (r0 == null) goto L7;
        r0.ec();
    L7:
        this.i = null;
        this.j = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        super.onMyRoleChanged(r1, r2);
        boolean r3 = ((AnchorLoopMicTabPresenter) getPresenter(AnchorLoopMicTabPresenter.class)).yf();
        LoopMicTopCardView r4 = this.i;
        if (r4 == null) goto L6;
        r4.D3(r3);
        return;
    }

    public final void tf(boolean r9) {
        View r0 = qf();
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof YYPlaceHolderView) == false) goto L9;
        YYPlaceHolderView r1 = (YYPlaceHolderView) r0;
        Context r3 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "placeHolder.context");
        LoopMicTopCardView r2 = new LoopMicTopCardView(r3, null, 0, 6, null);
        this.i = r2;
        Intrinsics.e(r2);
        r1.c(r2);
    L16:
        LoopMicTopCardView r4 = this.i;
        if (r4 == null) goto L19;
        com.yy.weight.extensions.k.Y(r4);
    L19:
        LoopMicTopCardView r5 = this.i;
        if (r5 == null) goto L22;
        r5.setClickListener(new c(this));
    L22:
        ChannelDetailInfo r6 = getChannel().x().a1();
        if (r6 == null) goto L37;
        final ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L37;
        if (TextUtils.isEmpty(r7.roomAvatar) == false) goto L34;
        if (r9 == false) goto L34;
        LoopMicTopCardView r10 = this.i;
        if (r10 == null) goto L33;
        int r8 = r7.carouselType;
        String r11 = r7.name;
        Intrinsics.checkNotNullExpressionValue(r11, "it.name");
        String r12 = r7.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r12, "it.channelId");
        r10.C3(new com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c(r8, "", r11, r12));
    L33:
        sf(r7.ownerUid, new LoopMicTopCardPresenter$initTopCardView$2$1(this, r7));
    L34:
        int r13 = r7.carouselType;
        String r14 = r7.roomAvatar;
        Intrinsics.checkNotNullExpressionValue(r14, "it.roomAvatar");
        String r15 = r7.name;
        Intrinsics.checkNotNullExpressionValue(r15, "it.name");
        String r16 = r7.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r16, "it.channelId");
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c r17 = new com.yy.hiyo.channel.plugins.radio.lunmic.topcard.c(r13, r14, r15, r16);
        this.j = r17;
        LoopMicTopCardView r18 = this.i;
        if (r18 == null) goto L37;
        Intrinsics.e(r17);
        r18.C3(r17);
    L37:
        boolean r19 = ((AnchorLoopMicTabPresenter) getPresenter(AnchorLoopMicTabPresenter.class)).yf();
        LoopMicTopCardView r20 = this.i;
        if (r20 == null) goto L40;
        r20.D3(r19);
    L40:
        LoopMicReportTrack.a.y(getChannel());
        return;
    L9:
        if (ff() == true) goto L11;
        return;
    L11:
        if (this.i == null) goto L14;
        return;
    L14:
        if ((r0 instanceof LoopMicTopCardView) == false) goto L16;
        com.yy.hiyo.channel.cbase.utils.a.a(r0.getClass());
        this.i = (LoopMicTopCardView) r0;
        goto L16
    }

    @KvoMethodAnnotation(name = "kvo_isHasPermission", sourceClass = LoopMicModuleData.class)
    public final void updateAnchorPermission(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L8;
        return;
    L8:
        if (r3.booleanValue() == false) goto L10;
    L13:
        boolean r4 = true;
    L14:
        LoopMicTopCardView r0 = this.i;
        if (r0 == null) goto L19;
        r0.D3(r4);
        return;
    L19:
        return;
    L10:
        if (((AnchorLoopMicTabPresenter) getPresenter(AnchorLoopMicTabPresenter.class)).e0() == true) goto L13;
        r4 = false;
        goto L14
    }

    @KvoMethodAnnotation(name = "kvo_waitingCount", sourceClass = LoopMicModuleData.class)
    public final void updateWaitListCount(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        Long r5 = (Long) r4.o();
        if (r5 == null) goto L6;
        u.X(new d(this, r5), 0);
        return;
    }

    public final void vf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        SpannableString r0 = new SpannableString(x0.k(R.string.short_follow_room_screen));
        PureTextMsg r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().Q(e(), r0, getChannel().t3().d4());
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r2 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r2 == null) goto L9;
        r2.w6(r1);
        return;
    }
}
