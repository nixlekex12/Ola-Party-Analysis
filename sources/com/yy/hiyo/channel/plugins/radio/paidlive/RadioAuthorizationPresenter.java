package com.yy.hiyo.channel.plugins.radio.paidlive;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.paidlive.AuthorizationData;
import com.yy.hiyo.channel.paidlive.AuthorizationStatus;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.bottom.LinkMicBottomPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioAuthorizationPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final kotlin.j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AuthorizationStatus.values().length];
            r0[AuthorizationStatus.NO_LIMIT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[AuthorizationStatus.IN_TRIAL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[AuthorizationStatus.PENDING_PAYMENT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        i = new a(null);
    }

    public RadioAuthorizationPresenter() {
        this.h = kotlin.k.b(new RadioAuthorizationPresenter$mBinder$2(this));
    }

    private final com.yy.base.event.kvo.helper.a jf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final RadioPage kf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        return (RadioPage) r0;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        jf().d(getChannel().t3().a8());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        jf().a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "need_to_pay", sourceClass = AuthorizationData.class, thread = 1)
    public final void onLiveAuthorizationUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        boolean r0 = false;
        m.l("RadioAuthorizationPresenter", "onLiveAuthorizationUpdate " + getChannel().t3().a8().getLiveAuthorStatus(), new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        LinkMicBottomPresenter r6 = (LinkMicBottomPresenter) getPresenter(LinkMicBottomPresenter.class);
        if (getChannel().t3().a8().getLiveAuthorStatus() != AuthorizationStatus.NO_LIMIT) goto L8;
        r0 = true;
    L8:
        r6.Ef(r0);
        int r7 = b.a[getChannel().t3().a8().getLiveAuthorStatus().ordinal()];
        if (r7 == 1) goto L17;
        if (r7 != 2) goto L13;
    L15:
        com.yy.weight.extensions.k.J(kf().v0());
        com.yy.weight.extensions.k.J(kf().c0());
        com.yy.weight.extensions.k.J(kf().u0());
        return;
    L13:
        if (r7 == 3) goto L15;
        return;
    L17:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L19;
        com.yy.weight.extensions.k.Y(kf().v0());
    L19:
        com.yy.weight.extensions.k.Y(kf().u0());
        com.yy.weight.extensions.k.Y(kf().c0());
    }
}
