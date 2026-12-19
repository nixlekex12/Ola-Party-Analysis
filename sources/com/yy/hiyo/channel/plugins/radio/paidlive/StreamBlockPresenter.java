package com.yy.hiyo.channel.plugins.radio.paidlive;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.service.a1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.paidlive.AuthorizationStatus;
import com.yy.hiyo.channel.v2;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.paidshow.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StreamBlockPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a n = null;

    @Nullable
    private View h;

    @Nullable
    private View i;

    @Nullable
    private YYTextView j;

    @Nullable
    private YYTextView k;

    @NotNull
    private Runnable l;
    private long m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements x {
        final /* synthetic */ StreamBlockPresenter a;
        final /* synthetic */ View b;

        public static final class a implements com.yy.appbase.callback.b<Unit> {
            final /* synthetic */ StreamBlockPresenter a;
            final /* synthetic */ View b;

            a(StreamBlockPresenter r1, View r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Unit r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r3, @NotNull String r4, @NotNull Object... r5) {
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
                Intrinsics.checkNotNullParameter(r5, "ext");
                if (r3 != ECode.MONEY_LOW.getValue()) goto L6;
                StreamBlockPresenter.pf(this.a);
                return;
            L6:
                if (r3 == ECode.TICKET_PRICE_DIFFERENT.getValue()) goto L12;
                ToastUtils.l(this.b.getContext(), R.string.short_tip_recharge_result_fail);
                return;
            L12:
                ToastUtils.l(this.b.getContext(), R.string.tips_paid_live_price_changed);     // Catch: Exception -> L11
                StreamBlockPresenter r6 = this.a;     // Catch: Exception -> L11
                Context r7 = this.b.getContext();     // Catch: Exception -> L11
                Intrinsics.checkNotNullExpressionValue(r7, "it.context");     // Catch: Exception -> L11
                StreamBlockPresenter.nf(r6, r7, Long.parseLong(r4));     // Catch: Exception -> L11
                return;
            }

            public void a(@Nullable Unit r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
                z.i().l(y.a(v2.m));
            }
        }

        b(StreamBlockPresenter r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            ((a1) ServiceManagerProxy.getService(a1.class)).LK(this.a.e(), StreamBlockPresenter.mf(this.a), new a(this.a, this.b));
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().g();
        }
    }

    static {
        n = new a(null);
    }

    public StreamBlockPresenter() {
        this.l = new g(this);
    }

    public static /* synthetic */ void jf(StreamBlockPresenter r0) {
        sf(r0);
    }

    public static /* synthetic */ void kf(StreamBlockPresenter r0) {
        rf(r0);
    }

    public static /* synthetic */ void lf(StreamBlockPresenter r0, View r1) {
        xf(r0, r1);
    }

    public static final /* synthetic */ long mf(StreamBlockPresenter r2) {
        return r2.m;
    }

    public static final /* synthetic */ void nf(StreamBlockPresenter r0, Context r1, long r2) {
        r0.vf(r1, r2);
    }

    public static final /* synthetic */ void pf(StreamBlockPresenter r0) {
        r0.yf();
    }

    private static final void rf(StreamBlockPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wf();
    }

    private static final void sf(StreamBlockPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wf();
    }

    private final void vf(Context r4, long r5) {
        this.m = r5;
        SpannableStringBuilder r0 = new SpannableStringBuilder(x0.l(R.string.tips_ticket_cost, new Object[]{Long.valueOf(r5)}));
        Resources r6 = r4.getResources();
        Intrinsics.checkNotNullExpressionValue(r6, "context.resources");
        com.yy.weight.utils.f r7 = new com.yy.weight.utils.f(r4, r6);
        r7.u(com.yy.appbase.f.s);
        r7.l("{picture}", r0, R.drawable.icon_diamond_36);
        r7.r(String.valueOf(this.m), String.valueOf(this.m), "#FFEF16", r0);
        YYTextView r8 = this.j;
        if (r8 == null) goto L7;
        r8.setText(r0);
        return;
    }

    private final void wf() {
        View r0 = this.h;
        if (r0 == null) goto L24;
        getChannel().t3().a8().setLiveAuthorStatus(AuthorizationStatus.PENDING_PAYMENT);
        if ((r0 instanceof YYPlaceHolderView) == false) goto L7;
        YYPlaceHolderView r1 = (YYPlaceHolderView) r0;
        LayoutInflater r2 = LayoutInflater.from(r1.getContext());
        ViewParent r3 = r1.getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        com.yy.hiyo.channel.plugins.radio.databinding.k r4 = com.yy.hiyo.channel.plugins.radio.databinding.k.c(r2, (ViewGroup) r3, false);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(LayoutInflater.f…rent as ViewGroup, false)");
        YYConstraintLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        r1.c(r5);
        this.h = r4.b();
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.d.a.o(e());
        View r6 = this.h;
        YYTextView r7 = null;
        if (r6 == null) goto L10;
        YYTextView r8 = (YYTextView) r6.findViewById(R.id.tips_cost);
    L11:
        this.j = r8;
        View r9 = this.h;
        if (r9 == null) goto L14;
        r7 = (YYTextView) r9.findViewById(R.id.btn_to_pay);
    L14:
        this.k = r7;
        Context r10 = r0.getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "it.context");
        vf(r10, this.m);
        View r11 = this.h;
        if (r11 == null) goto L17;
        com.yy.weight.extensions.k.Y(r11);
    L17:
        ((StreamPreviewCountdownPresenter) getPresenter(StreamPreviewCountdownPresenter.class)).uf();
        z.i().l(y.a(v2.l));
        YYTextView r12 = this.k;
        if (r12 == null) goto L20;
        r12.setOnClickListener(new i(this));
    L20:
        View r13 = this.i;
        if (r13 == null) goto L25;
        com.yy.weight.extensions.k.Y(r13);
        return;
    L25:
        return;
    L10:
        r8 = null;
        goto L11
    }

    private static final void xf(StreamBlockPresenter r10, View r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r10.m <= 0) goto L11;
        com.yy.hiyo.channel.cbase.channelhiido.d.a.n(r10.e());
        e0 r0 = new e0();
        String r1 = x0.l(R.string.tips_confirm_paid_for_live, new Object[]{Long.valueOf(r10.m)});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…irm_paid_for_live, price)");
        r0.w(r1);
        Long r2 = (Long) r10.getChannel().v().getExtra("ANCHOR_STREAMED_TIME", 0L);
        Intrinsics.checkNotNullExpressionValue(r2, "streamedTime");
        if (r2.longValue() <= 0) goto L9;
        long r3 = SystemClock.elapsedRealtime();
        Object r5 = r10.getChannel().v().getExtra("ANCHOR_STREAMED_TIME_UPDATE_TIME", Long.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r5, "channel\n                …ATE_TIME, curElapsedTime)");
        long r4 = (r3 - ((Number) r5).longValue()) / ((long) 1000);
        long r6 = r2.longValue() + r4;
        m.l("StreamBlockPresenter", "streamedTime=" + r2 + ",interval=" + r4, new Object[0]);
        if (r6 <= 60) goto L9;
        String r7 = x0.l(R.string.tips_streamed_duration, new Object[]{p1.z((int) (r6 / ((long) 60)), R.plurals.x_min_unit_plus)});
        Intrinsics.checkNotNullExpressionValue(r7, "getString(\n             …                        )");
        r0.q(r7);
    L9:
        String r8 = x0.k(R.string.btn_confirm);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.btn_confirm)");
        r0.s(r8);
        String r9 = x0.k(R.string.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.btn_cancel)");
        r0.o(r9);
        r0.n(new b(r10, r11));
        ((com.yy.hiyo.channel.cbase.context.c) r10.getMvpContext()).getDialogLinkManager().x(r0);
        return;
    }

    private final void yf() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("gid", cf());
        r1.putString("gameId", cf());
        r1.putString("roomId", e());
        r1.putInt("plugin_type", getChannel().R2().yf().mode);
        r1.putBoolean("is_on_seat", getChannel().T2().W8());
        r1.putBoolean("crystal_tab", getChannel().R2().yf().isParty3D());
        r1.putInt("fromType", AdError.INTERNAL_ERROR_2003);
        r1.putInt("recharge_dialog_act_type", 1);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        zf();
    }

    public final void qf(long r9, long r11, long r13) {
        m.l("StreamBlockPresenter", "blockVideoStream delay=" + r9, new Object[0]);
        this.m = r13;
        if (r9 > 2) goto L5;
        u.W(new h(this));
        return;
    L5:
        zf();
        ((StreamPreviewCountdownPresenter) getPresenter(StreamPreviewCountdownPresenter.class)).sf(r9, r11, r13);
        u.X(this.l, r9 * ((long) 1000));
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        this.h = r2;
    }

    public final boolean tf() {
        View r0 = this.h;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() == 0) goto L7;
        return false;
    L7:
        return true;
    }

    public final void uf(@Nullable View r1) {
        this.i = r1;
    }

    public final void zf() {
        m.l("StreamBlockPresenter", "unblockVideoStream", new Object[0]);
        u.Y(this.l);
        View r0 = this.h;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        View r1 = this.i;
        if (r1 == null) goto L9;
        com.yy.weight.extensions.k.E(r1);
        return;
    }
}
