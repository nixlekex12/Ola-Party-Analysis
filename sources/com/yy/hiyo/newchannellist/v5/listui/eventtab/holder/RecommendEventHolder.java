package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.databinding.s;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.p;
import com.yy.hiyo.newchannellist.v5.listui.holder.m;
import com.yy.hiyo.newchannellist.v5.listui.n;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecommendEventHolder extends m<p> {

    @NotNull
    private final s c;

    public RecommendEventHolder(@NotNull ViewGroup r2, @NotNull n r3, @NotNull s r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
        this.c = r4;
        YYTextView r6 = r4.i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvOnlineCount");
        k.H(r6);
    }

    public /* synthetic */ RecommendEventHolder(ViewGroup r1, n r2, s r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = s.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ s D(RecommendEventHolder r0) {
        return r0.c;
    }

    public void E(@NotNull p r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        RoundImageView r0 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        k.q(r0, r9.I(), 168, 93);
        this.c.i.setText(String.valueOf(r9.L()));
        this.c.h.setText(r9.N());
        this.c.f.setText(r9.M().toString());
        this.c.d.setText(r9.O());
        Boolean r1 = r9.J().act_info.is_official;
        Intrinsics.checkNotNullExpressionValue(r1, "data.detail.act_info.is_official");
        if (r1.booleanValue() == true) goto L5;
    L10:
        float r4 = 6;
        float r6 = 4;
        this.c.h.setPadding(w0.d(r4), w0.d(r6), w0.d(r4), w0.d(r6));
    L11:
        YYPlaceHolderView r2 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.actAward");
        List<AwardConfig> r10 = r9.J().act_info.award_config;
        Intrinsics.checkNotNullExpressionValue(r10, "data.detail.act_info.award_config");
        com.yy.hiyo.cactivity.base.view.a.b(r2, !r10.isEmpty(), 0, 2, null);
        return;
    L5:
        if (r9.K().length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L10;
        float r5 = 14;
        ChainSpan.b.c(ChainSpan.h, null, 1, null).r(r9.K(), w0.d(r5), w0.d(r5)).append(r9.N()).h(new AnonymousClass1(this));
        goto L11
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        E((p) r1);
    }
}
