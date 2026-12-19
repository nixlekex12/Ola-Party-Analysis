package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.newchannellist.databinding.t;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.j;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.n;
import com.yy.hiyo.newchannellist.v5.listui.holder.m;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.BookCancelRes;
import net.ihago.channel.srv.callact.BookRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PreviewEventSmallHolder extends m<n> {

    @NotNull
    private final t c;

    public static final class a implements com.yy.appbase.callback.b<BookRes> {
        final /* synthetic */ n a;
        final /* synthetic */ PreviewEventSmallHolder b;

        a(n r1, PreviewEventSmallHolder r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(BookRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("PreviewEventSmallHolder", "requestBook onFail: " + r2 + ", " + r3, new Object[0]);
            ToastUtils.r(x0.k(R.string.unknown_error_occurred));
        }

        public void a(@Nullable BookRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("PreviewEventSmallHolder", "requestBook onSuccess", new Object[0]);
            this.a.O(true);
            PreviewEventSmallHolder.F(this.b, true);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<BookCancelRes> {
        final /* synthetic */ n a;
        final /* synthetic */ PreviewEventSmallHolder b;

        b(n r1, PreviewEventSmallHolder r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(BookCancelRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("PreviewEventSmallHolder", "cancelBook onFail: " + r2 + ", " + r3, new Object[0]);
            ToastUtils.r(x0.k(R.string.unknown_error_occurred));
        }

        public void a(@Nullable BookCancelRes r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("PreviewEventSmallHolder", "cancelBook onSuccess", new Object[0]);
            this.a.O(false);
            PreviewEventSmallHolder.F(this.b, false);
        }
    }

    public PreviewEventSmallHolder(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r3, @NotNull t r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
        this.c = r4;
    }

    public /* synthetic */ PreviewEventSmallHolder(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, t r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = t.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void D(n r0, PreviewEventSmallHolder r1, View r2) {
        J(r0, r1, r2);
    }

    public static final /* synthetic */ t E(PreviewEventSmallHolder r0) {
        return r0.c;
    }

    public static final /* synthetic */ void F(PreviewEventSmallHolder r0, boolean r1) {
        r0.K(r1);
    }

    private final void G(n r4) {
        com.yy.hiyo.cactivity.base.service.h r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        String r1 = r4.J().act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r1, "data.detail.act_info.act_id");
        r0.g(r1, new a(r4, this));
    }

    private final void H(n r4) {
        com.yy.hiyo.cactivity.base.service.h r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        String r1 = r4.J().act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r1, "data.detail.act_info.act_id");
        r0.a(r1, new b(r4, this));
    }

    private static final void J(n r17, PreviewEventSmallHolder r18, View r19) {
        Intrinsics.checkNotNullParameter(r17, "$data");
        Intrinsics.checkNotNullParameter(r18, "this$0");
        if (r17.N() == false) goto L5;
        r18.H(r17);
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "activity_cancel_click", r17.g(), r17.H(), ActItemSource.PartyEventTabList.getValue(), null, 16, null);
        return;
    L5:
        r18.G(r17);
        com.yy.hiyo.cactivity.base.report.a.a.k("activity_join_click", r17.g(), r17.H(), ActItemSource.PartyEventTabList.getValue(), com.yy.hiyo.cactivity.base.bean.b.c(r17.J().act_info));
    }

    private final void K(boolean r2) {
        if (r2 == false) goto L4;
        this.c.f.setText(x0.k(R.string.ca_status_booked));
        YYTextView r3 = this.c.f;
        int r0 = -789257;
    L5:
        r3.setBackgroundColor(r0);
        return;
    L4:
        this.c.f.setText(x0.k(R.string.ca_status_book));
        r3 = this.c.f;
        r0 = -4330;
        goto L5
    }

    public void I(@NotNull final n r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        RoundImageView r0 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        k.q(r0, r9.I(), 100, 100);
        this.c.i.setText(r9.L());
        YYTextView r1 = this.c.g;
        ActInfo r2 = r9.J().act_info;
        Intrinsics.checkNotNullExpressionValue(r2, "data.detail.act_info");
        r1.setText(j.h(r2, true));
        this.c.d.setText(r9.M());
        this.c.f.setOnClickListener(new h(r9, this));
        Boolean r3 = r9.J().act_info.is_official;
        Intrinsics.checkNotNullExpressionValue(r3, "data.detail.act_info.is_official");
        if (r3.booleanValue() == true) goto L5;
    L10:
        float r4 = 6;
        float r6 = 4;
        this.c.i.setPadding(w0.d(r4), w0.d(r6), w0.d(r4), w0.d(r6));
    L11:
        K(r9.N());
        YYPlaceHolderView r5 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.actAward");
        List<AwardConfig> r10 = r9.J().act_info.award_config;
        Intrinsics.checkNotNullExpressionValue(r10, "data.detail.act_info.award_config");
        com.yy.hiyo.cactivity.base.view.a.b(r5, !r10.isEmpty(), 0, 2, null);
        return;
    L5:
        if (r9.K().length() <= 0) goto L7;
        boolean r7 = true;
    L8:
        if (r7 == false) goto L10;
        float r8 = 14;
        ChainSpan.b.c(ChainSpan.h, null, 1, null).r(r9.K(), w0.d(r8), w0.d(r8)).append(r9.L()).h(new AnonymousClass2(this));
        goto L11
    L7:
        r7 = false;
        goto L8
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        I((n) r1);
    }
}
