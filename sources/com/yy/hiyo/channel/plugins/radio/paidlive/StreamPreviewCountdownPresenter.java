package com.yy.hiyo.channel.plugins.radio.paidlive;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Message;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.service.a1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.paidlive.AuthorizationStatus;
import com.yy.hiyo.channel.plugins.radio.databinding.q;
import com.yy.hiyo.channel.v2;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.paidshow.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class StreamPreviewCountdownPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a o = null;

    @Nullable
    private View h;

    @Nullable
    private CountDownTimer i;

    @Nullable
    private TextView j;

    @Nullable
    private TextView k;

    @Nullable
    private ProgressBar l;

    @Nullable
    private YYTextView m;
    private long n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends CountDownTimer {
        final /* synthetic */ StreamPreviewCountdownPresenter a;
        final /* synthetic */ long b;

        b(StreamPreviewCountdownPresenter r1, long r2, long r4) {
            this.a = r1;
            this.b = r2;
            super(r4, 1000);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            View r0 = StreamPreviewCountdownPresenter.kf(this.a);
            if (r0 == null) goto L6;
            com.yy.weight.extensions.k.E(r0);
            return;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r4) {
            TextView r0 = StreamPreviewCountdownPresenter.nf(this.a);
            if (r0 == null) goto L6;
            r0.setText(String.valueOf(r4 / ((long) 1000)));
        L6:
            ProgressBar r1 = StreamPreviewCountdownPresenter.mf(this.a);
            if (r1 == null) goto L11;
            r1.setProgress((int) ((r4 * ((long) 100)) / this.b));
            return;
        }
    }

    public static final class c implements x {
        final /* synthetic */ StreamPreviewCountdownPresenter a;
        final /* synthetic */ View b;

        public static final class a implements com.yy.appbase.callback.b<Unit> {
            final /* synthetic */ StreamPreviewCountdownPresenter a;
            final /* synthetic */ View b;

            a(StreamPreviewCountdownPresenter r1, View r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Unit r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r2, @NotNull String r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
                Intrinsics.checkNotNullParameter(r4, "ext");
                if (r2 != ECode.MONEY_LOW.getValue()) goto L6;
                StreamPreviewCountdownPresenter.qf(this.a);
                return;
            L6:
                if (r2 == ECode.TICKET_PRICE_DIFFERENT.getValue()) goto L12;
                ToastUtils.l(this.b.getContext(), R.string.short_tip_recharge_result_fail);
                return;
            L12:
                ToastUtils.l(this.b.getContext(), R.string.tips_paid_live_price_changed);     // Catch: Exception -> L11
                StreamPreviewCountdownPresenter.pf(this.a, Long.parseLong(r3));     // Catch: Exception -> L11
                return;
            }

            public void a(@Nullable Unit r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
                z.i().l(y.a(v2.m));
            }
        }

        c(StreamPreviewCountdownPresenter r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            ((a1) ServiceManagerProxy.getService(a1.class)).LK(this.a.e(), StreamPreviewCountdownPresenter.lf(this.a), new a(this.a, this.b));
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().g();
        }
    }

    static {
        o = new a(null);
    }

    public StreamPreviewCountdownPresenter() {
    }

    public static /* synthetic */ void jf(StreamPreviewCountdownPresenter r0, View r1) {
        tf(r0, r1);
    }

    public static final /* synthetic */ View kf(StreamPreviewCountdownPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ long lf(StreamPreviewCountdownPresenter r2) {
        return r2.n;
    }

    public static final /* synthetic */ ProgressBar mf(StreamPreviewCountdownPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ TextView nf(StreamPreviewCountdownPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ void pf(StreamPreviewCountdownPresenter r0, long r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void qf(StreamPreviewCountdownPresenter r0) {
        r0.rf();
    }

    private final void rf() {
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

    private static final void tf(StreamPreviewCountdownPresenter r10, View r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r10.n <= 0) goto L11;
        com.yy.hiyo.channel.cbase.channelhiido.d.a.p(r10.e());
        e0 r0 = new e0();
        String r1 = x0.l(R.string.tips_confirm_paid_for_live, new Object[]{Long.valueOf(r10.n)});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(\n             …                        )");
        r0.w(r1);
        Long r2 = (Long) r10.getChannel().v().getExtra("ANCHOR_STREAMED_TIME", 0L);
        Intrinsics.checkNotNullExpressionValue(r2, "streamedTime");
        if (r2.longValue() <= 0) goto L9;
        long r3 = SystemClock.elapsedRealtime();
        Object r6 = r10.getChannel().v().getExtra("ANCHOR_STREAMED_TIME_UPDATE_TIME", Long.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r6, "channel\n                …ATE_TIME, curElapsedTime)");
        long r8 = r2.longValue() + ((r3 - ((Number) r6).longValue()) / ((long) 1000));
        if (r8 <= 60) goto L9;
        String r4 = x0.l(R.string.tips_streamed_duration, new Object[]{p1.z((int) (r8 / ((long) 60)), R.plurals.x_min_unit_plus)});
        Intrinsics.checkNotNullExpressionValue(r4, "getString(\n             …                        )");
        r0.q(r4);
    L9:
        String r5 = x0.k(R.string.btn_confirm);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.btn_confirm)");
        r0.s(r5);
        String r7 = x0.k(R.string.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.btn_cancel)");
        r0.o(r7);
        r0.n(new c(r10, r11));
        ((com.yy.hiyo.channel.cbase.context.c) r10.getMvpContext()).getDialogLinkManager().x(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        uf();
    }

    public final void sf(long r7, long r9, long r11) {
        m.l("StreamPreviewCountdownPresenter", "startCountdown duration=" + r7, new Object[0]);
        this.n = r11;
        if (r7 >= 1) goto L5;
        return;
    L5:
        CountDownTimer r12 = this.i;
        if (r12 == null) goto L8;
        r12.cancel();
    L8:
        View r13 = this.h;
        if (r13 != null) goto L11;
        return;
    L11:
        if ((r13 instanceof YYPlaceHolderView) == false) goto L15;
        YYPlaceHolderView r14 = (YYPlaceHolderView) r13;
        if (r14.f() == true) goto L15;
        LayoutInflater r0 = LayoutInflater.from(r14.getContext());
        ViewParent r2 = r14.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        q r1 = q.c(r0, (ViewGroup) r2, false);
        Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.f…rent as ViewGroup, false)");
        YYTextView r3 = r1.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.countDownTimer");
        com.yy.weight.extensions.k.H(r3);
        YYConstraintLayout r4 = r1.b();
        Intrinsics.checkNotNullExpressionValue(r4, "binding.root");
        r14.c(r4);
        this.h = r1.b();
    L15:
        getChannel().t3().a8().setLiveAuthorStatus(AuthorizationStatus.IN_TRIAL);
        com.yy.hiyo.channel.cbase.channelhiido.d.a.q(e());
        View r15 = this.h;
        TextView r5 = null;
        if (r15 == null) goto L18;
        TextView r16 = (TextView) r15.findViewById(R.id.count_down_timer);
    L19:
        this.k = r16;
        View r17 = this.h;
        if (r17 == null) goto L22;
        ProgressBar r18 = (ProgressBar) r17.findViewById(R.id.progress);
    L23:
        this.l = r18;
        View r19 = this.h;
        if (r19 == null) goto L26;
        YYTextView r110 = (YYTextView) r19.findViewById(R.id.btn_to_pay);
    L27:
        this.m = r110;
        View r111 = this.h;
        if (r111 == null) goto L30;
        r5 = (TextView) r111.findViewById(R.id.title);
    L30:
        this.j = r5;
        if (r5 == null) goto L34;
        r5.setText(x0.l(R.string.tips_preview_x_times, new Object[]{p1.z((int) r9, R.plurals.x_second_unit_plus)}));
    L34:
        com.yy.weight.extensions.k.Y(r13);
        long r112 = 1000;
        b r8 = new b(this, Math.max(r7, r9) * r112, r7 * r112);
        this.i = r8;
        r8.start();
        YYTextView r10 = this.m;
        if (r10 == null) goto L39;
        r10.setOnClickListener(new j(this));
        return;
    L39:
        return;
    L26:
        r110 = null;
        goto L27
    L22:
        r18 = null;
        goto L23
    L18:
        r16 = null;
        goto L19
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        this.h = r2;
    }

    public final void uf() {
        m.l("StreamPreviewCountdownPresenter", "stopCountdown", new Object[0]);
        CountDownTimer r0 = this.i;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        View r1 = this.h;
        if (r1 == null) goto L9;
        com.yy.weight.extensions.k.E(r1);
        return;
    }
}
