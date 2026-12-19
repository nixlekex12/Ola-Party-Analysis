package com.yy.hiyo.channel.plugins.general.online;

import android.content.Context;
import android.os.Message;
import android.view.View;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.p0;
import com.yy.weight.YYPlaceHolderView;
import common.Page;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusReq;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusRes;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class OnlineBarPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private OnlineBarView h;

    public OnlineBarPresenter() {
    }

    public static final /* synthetic */ void jf(OnlineBarPresenter r0, long r1) {
        r0.nf(r1);
    }

    public static final /* synthetic */ void kf(OnlineBarPresenter r0, String r1, long r2) {
        r0.pf(r1, r2);
    }

    private final void nf(long r2) {
        com.yy.hiyo.user.base.b.a(r2, getChannel().e());
    }

    private final void pf(String r5, long r6) {
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        EnterParam r7 = EnterParam.of(r5).Z(211).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "2", "1")).o0("follow_uid", String.valueOf(r6)).U(e()).V();
        Intrinsics.checkNotNullExpressionValue(r7, "of(roomId)\n            .…lId)\n            .build()");
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.f;
        r8.obj = r7;
        v.r().v(r8);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void qf(YYPlaceHolderView r5) {
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        OnlineBarView r0 = new OnlineBarView(r1, null, 2, null);
        this.h = r0;
        Intrinsics.e(r0);
        com.yy.weight.extensions.k.E(r0);
        OnlineBarView r2 = this.h;
        Intrinsics.e(r2);
        r5.c(r2);
        OnlineBarView r6 = this.h;
        Intrinsics.e(r6);
        r6.setOnCollapsed(new OnlineBarPresenter$initView$1(this));
        OnlineBarView r7 = this.h;
        Intrinsics.e(r7);
        r7.setOnItemClick(new OnlineBarPresenter$initView$2(this));
        OnlineBarView r8 = this.h;
        Intrinsics.e(r8);
        r8.setOnMoreClick(new OnlineBarPresenter$initView$3(this));
    }

    private final void rf() {
        GetPartyOnlinesWithStatusReq r0 = new GetPartyOnlinesWithStatusReq.Builder().cid(e()).page(new Page.Builder().limit(20L).build()).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.mgr.a) ((com.yy.hiyo.proto.l) r2)).j(r0).a().a(new OnlineBarPresenter$refresh$1(this)).a(OnlineBarPresenter$refresh$2.INSTANCE);
    }

    public final void lf() {
        OnlineBarView r0 = this.h;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }

    public final void mf() {
        OnlineBarView r0 = this.h;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        rf();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.O3();
    }

    public final void sf(@NotNull GetPartyOnlinesWithStatusRes r3) {
        Intrinsics.checkNotNullParameter(r3, "res");
        OnlineBarView r0 = this.h;
        if (r0 == null) goto L6;
        List<MemberWithStatus> r4 = r3.members;
        Intrinsics.checkNotNullExpressionValue(r4, "res.members");
        r0.setData(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        qf((YYPlaceHolderView) r2);
    }
}
