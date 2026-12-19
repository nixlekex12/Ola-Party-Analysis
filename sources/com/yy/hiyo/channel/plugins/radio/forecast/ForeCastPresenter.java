package com.yy.hiyo.channel.plugins.radio.forecast;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import biz.SourceEntry;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.f0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.module.main.enter.p;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.mediaservice.d0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.carousel.ShowStartNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ForeCastPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements com.yy.hiyo.channel.plugins.radio.service.notify.c {

    public static final class a implements com.yy.appbase.common.c {
        final /* synthetic */ ForeCastPresenter a;
        final /* synthetic */ String b;

        a(ForeCastPresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            ForeCastPresenter.jf(this.a, this.b, null);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Bitmap> {
        final /* synthetic */ ForeCastPresenter a;
        final /* synthetic */ String b;

        b(ForeCastPresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Bitmap r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ForeCastPresenter.jf(this.a, this.b, null);
        }

        public void a(@Nullable Bitmap r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ForeCastPresenter.jf(this.a, this.b, r2);
        }
    }

    public ForeCastPresenter() {
    }

    public static final /* synthetic */ void jf(ForeCastPresenter r0, String r1, Bitmap r2) {
        r0.kf(r1, r2);
    }

    private final void kf(String r1, Bitmap r2) {
        rf(r2);
        mf(r1);
    }

    private final void lf(String r3) {
        ((d0) ServiceManagerProxy.getService(d0.class)).O5(new b(this, r3));
    }

    private final void mf(String r8) {
        EnterParam r0 = getChannel().v();
        if (r0 == null) goto L5;
        int r1 = r0.entry;
    L6:
        EnterParam r9 = EnterParam.of(r8).Z(r1).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "9", null, 4, null)).o0("auto_changed_live_room", Boolean.TRUE).V();
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        r2.obj = r9;
        v.r().v(r2);
        return;
    L5:
        r1 = SourceEntry.SE_SUB_CHANNEL_PAGE.getValue();
        goto L6
    }

    private final ForeCastTipView nf() {
        View r0 = bf().m(R.id.foreCastTipViewHolder);
        if ((r0 instanceof YYPlaceHolderView) == false) goto L10;
        StatusBarManager r1 = StatusBarManager.INSTANCE;
        if (r1.isTranslucent() == false) goto L7;
        Context r2 = ef().getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        r1.offsetView((Activity) r2, r0);
    L7:
        FragmentActivity r4 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext.context");
        ForeCastTipView r3 = new ForeCastTipView(r4, null, 0, 6, null);
        ((YYPlaceHolderView) r0).c(r3);
        return r3;
    L10:
        if ((r0 instanceof ForeCastTipView) == true) goto L12;
        return null;
    L12:
        return (ForeCastTipView) r0;
    }

    private final void qf(com.yy.appbase.common.c r4) {
        String r0 = (String) getChannel().v().getExtra("live_cover_url", "");
        if (TextUtils.isEmpty(r0) == false) goto L9;
        UserInfoKS r1 = ((RadioSeatPresenter) getPresenter(RadioSeatPresenter.class)).Wg();
        if (r1 == null) goto L7;
        r0 = r1.avatar;
        goto L9
    L7:
        r0 = null;
    L9:
        if (TextUtils.isEmpty(r0) == true) goto L11;
        p.d(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r0, r4);
        return;
    L11:
        r4.onFinish();
    }

    private final void rf(Bitmap r7) {
        if (l.x0 == false) goto L5;
        return;
    L5:
        l.x0 = true;
        int r1 = 0;
        m.l("ForeCastPresenter", "showLoadingPage", new Object[0]);
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.G0;
        String r5 = "";
        String r3 = (String) getChannel().v().getExtra("live_cover_url", "");
        if (TextUtils.isEmpty(r3) == false) goto L14;
        UserInfoKS r4 = ((RadioSeatPresenter) getPresenter(RadioSeatPresenter.class)).Wg();
        if (r4 == null) goto L13;
        String r6 = r4.avatar;
        if (r6 == null) goto L13;
        r5 = r6;
    L13:
        r3 = r5;
    L14:
        UserInfoKS r0 = ((RadioSeatPresenter) getPresenter(RadioSeatPresenter.class)).Wg();
        if (r0 == null) goto L17;
        r1 = r0.sex;
    L17:
        boolean r8 = getChannel().t3().N();
        Intrinsics.checkNotNullExpressionValue(r3, "avatarUrl");
        r2.obj = new f0(r8, r3, r1, r7);
        v.r().v(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
    public void bd(long r4) {
        String r0 = x0.l(R.string.radio_auto_show_remind, new Object[]{Long.valueOf(r4)});
        ForeCastTipView r1 = nf();
        if (r1 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r0, "text");
        r1.s3(r0, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
    public void ea(@NotNull ShowStartNotify r1, @Nullable String r2) {
        com.yy.hiyo.channel.plugins.radio.service.notify.c.a.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        View r0 = bf().m(R.id.foreCastTipViewHolder);
        if ((r0 instanceof ForeCastTipView) == false) goto L6;
        ((ForeCastTipView) r0).destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
    public void p4(long r4) {
        String r0 = x0.l(R.string.radio_stop_show_remind, new Object[]{Long.valueOf(r4)});
        ForeCastTipView r1 = nf();
        if (r1 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r0, "text");
        r1.s3(r0, r4);
        return;
    }

    public final void pf() {
        if (l.x0 == true) goto L5;
        return;
    L5:
        l.x0 = false;
        m.l("ForeCastPresenter", "hideLoadingPage", new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.H0;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.service.notify.c
    public void ze(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (getChannel().t().baseInfo.isLoopMicRoom() == false) goto L10;
        if (getChannel().t3().N() == true) goto L10;
        if (r5 == com.yy.appbase.account.b.n()) goto L10;
        return;
    L10:
        if (getChannel().t3().N() == false) goto L12;
        lf(r4);
        return;
    L12:
        qf(new a(this, r4));
    }
}
