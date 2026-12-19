package com.yy.hiyo.channel.plugins.multivideo.business.top;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.topbar.TopView;
import com.yy.hiyo.channel.component.topbar.VoiceRoomTopPresenter;
import com.yy.hiyo.channel.component.topbar.g;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoPresenter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoTopPresenter extends VoiceRoomTopPresenter implements j1 {
    private int A;
    private int B;
    private final long C;

    @NotNull
    private final a D;
    private long z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TopStatus {
    }

    public static final class a implements Runnable {
        final /* synthetic */ MultiVideoTopPresenter a;

        a(MultiVideoTopPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((MultiVideoTopPresenter.zg(this.a) instanceof MultiVideoTopBar) == false) goto L6;
            g r0 = MultiVideoTopPresenter.zg(this.a);
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.multivideo.business.top.MultiVideoTopBar");
            ((MultiVideoTopBar) r0).V3();
            u.Z(this);
            u.X(this, MultiVideoTopPresenter.Ag(this.a));
            return;
        }
    }

    public MultiVideoTopPresenter() {
        this.z = -1;
        this.B = 12;
        this.C = 5000;
        this.D = new a(this);
    }

    public static final /* synthetic */ long Ag(MultiVideoTopPresenter r2) {
        return r2.C;
    }

    private final void Bg() {
        u.Z(this.D);
        if (C8() == false) goto L5;
    L20:
        this.A = 1;
        g r0 = yf();
        if (r0 == null) goto L23;
        r0.setChangeRoomVisibly(false);
    L23:
        Hg();
        if (getChannel().T2().Fa(b.n()) == false) goto L29;
        g r1 = yf();
        if (r1 == null) goto L28;
        r1.A1();
    L28:
        u.X(this.D, 3000);
        return;
    L29:
        g r2 = yf();
        if (r2 == null) goto L36;
        r2.I5();
        return;
    L36:
        return;
    L5:
        if (N() == true) goto L20;
        if (getChannel().T2().Fa(b.n()) == false) goto L13;
        g r3 = yf();
        if (r3 == null) goto L12;
        r3.setChangeRoomVisibly(false);
    L12:
        this.A = 1;
        Hg();
        return;
    L13:
        this.A = 2;
        g r4 = yf();
        if (r4 == null) goto L16;
        r4.setChangeRoomVisibly(true);
    L16:
        g r5 = yf();
        if (r5 == null) goto L19;
        r5.setContentLayoutStatus(false);
        r5.setSingleOnlineVisibly(false);
    L19:
        Gg();
    }

    private final MultiVideoTopBar Eg() {
        g r0 = yf();
        if ((r0 instanceof MultiVideoTopBar) == true) goto L7;
        return null;
    L7:
        return (MultiVideoTopBar) r0;
    }

    private final void Gg() {
        g r0 = yf();
        if (r0 == null) goto L5;
        r0.setAudienceOnlineVisibly(true);
    L5:
        long r1 = this.z;
        g r2 = yf();
        if (r1 != (-1)) goto L14;
        if (r2 == null) goto L18;
        ChannelDetailInfo r3 = Ze();
        if (r3 == null) goto L13;
        ChannelDynamicInfo r4 = r3.dynamicInfo;
        if (r4 == null) goto L13;
        long r5 = r4.onlines;
    L16:
        r2.setAudienceOnlineText(r5);
        return;
    L13:
        r5 = 0;
        goto L16
    L18:
        return;
    L14:
        if (r2 == null) goto L19;
        r5 = this.z;
        goto L16
    }

    private final void Hg() {
        g r0 = yf();
        if (r0 == null) goto L5;
        r0.setContentLayoutStatus(true);
    L5:
        g r1 = yf();
        if (r1 == null) goto L8;
        r1.setSingleOnlineVisibly(false);
    L8:
        g r2 = yf();
        if (r2 == null) goto L11;
        r2.setAudienceOnlineVisibly(false);
    L11:
        long r3 = this.z;
        g r4 = yf();
        if (r3 != (-1)) goto L20;
        if (r4 == null) goto L24;
        ChannelDetailInfo r5 = Ze();
        if (r5 == null) goto L19;
        ChannelDynamicInfo r6 = r5.dynamicInfo;
        if (r6 == null) goto L19;
        long r7 = r6.onlines;
    L22:
        r4.setSingleOnlineText(r7);
        return;
    L19:
        r7 = 0;
        goto L22
    L24:
        return;
    L20:
        if (r4 == null) goto L25;
        r7 = this.z;
        goto L22
    }

    public static final /* synthetic */ g zg(MultiVideoTopPresenter r0) {
        return r0.yf();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public /* bridge */ /* synthetic */ g Cf() {
        return Dg();
    }

    public final void Cg() {
        Ef();
    }

    @NotNull
    protected MultiVideoTopBar Dg() {
        FragmentActivity r1 = ((c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new MultiVideoTopBar(r1, null, 0, 6, null);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        Bg();
        getChannel().T2().o2(this);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void Ff() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        EnterParam r0 = EnterParam.of("multivideo", -1, null).Z(114).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "8", null, 4, null)).o0("pluginType", 15).V();
        t r1 = (t) ServiceManagerProxy.getService(t.class);
        if (r1 == null) goto L9;
        r1.zd(r0);
        return;
    }

    public final void Fg() {
        ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).Bf();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        super.Hc(r2, r3);
        this.z = r3;
        if (this.A > 1) goto L7;
        g r4 = yf();
        if (r4 == null) goto L7;
        r4.setSingleOnlineText(r3);
    L7:
        g r5 = yf();
        if (r5 == null) goto L11;
        r5.setAudienceOnlineText(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void If() {
        if (C8() == true) goto L7;
        if (N() == true) goto L7;
    L9:
        super.If();
        return;
    L7:
        if (getChannel().T2().Fa(b.n()) == false) goto L9;
        Fg();
        com.yy.hiyo.channel.cbase.channelhiido.c.a.D();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void cg() {
        g r0 = yf();
        if (r0 == null) goto L6;
        r0.N1(R.drawable.icon_multi_video_top_more);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void fg(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof MultiVideoTopBar) == false) goto L6;
        kg((g) r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.VoiceRoomTopPresenter, com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void initView() {
        super.initView();
        if ((yf() instanceof TopView) == false) goto L12;
        MultiVideoTopBar r0 = Eg();
        if (r0 == null) goto L7;
        r0.setTopSetting(R.drawable.icon_multi_video_top_setting);
    L7:
        MultiVideoTopBar r1 = Eg();
        if (r1 == null) goto L10;
        r1.W3();
    L10:
        Bg();
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void lg(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void mg(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(this.D);
        getChannel().T2().Q6(this);
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r1) {
        Bg();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        if ((yf() instanceof TopView) == false) goto L6;
        g r3 = yf();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.component.topbar.TopView");
        ((TopView) r3).hideBackBtn();
        return;
    }
}
