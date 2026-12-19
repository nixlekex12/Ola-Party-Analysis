package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.newchannellist.databinding.q;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PreviewEventHolder extends m<n> {

    @NotNull
    private final q c;

    public PreviewEventHolder(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r3, @NotNull q r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r5 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root");
        super(r5, r3);
        this.c = r4;
    }

    public /* synthetic */ PreviewEventHolder(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, q r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = q.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ q D(PreviewEventHolder r0) {
        return r0.c;
    }

    public void E(@NotNull n r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        RoundImageView r0 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        k.q(r0, r9.I(), 168, 93);
        this.c.j.setText(r9.L());
        YYTextView r1 = this.c.h;
        ActInfo r2 = r9.J().act_info;
        Intrinsics.checkNotNullExpressionValue(r2, "data.detail.act_info");
        r1.setText(j.h(r2, true));
        this.c.f.setText(r9.M());
        this.c.g.setText(x0.l(R.string.paipai_participate_count, new Object[]{r9.J().book_total}));
        Boolean r3 = r9.J().act_info.is_official;
        Intrinsics.checkNotNullExpressionValue(r3, "data.detail.act_info.is_official");
        if (r3.booleanValue() == true) goto L5;
    L10:
        float r4 = 6;
        float r6 = 4;
        this.c.j.setPadding(w0.d(r4), w0.d(r6), w0.d(r4), w0.d(r6));
    L11:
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
        ChainSpan.b.c(ChainSpan.h, null, 1, null).r(r9.K(), w0.d(r8), w0.d(r8)).append(r9.L()).h(new AnonymousClass1(this));
        goto L11
    L7:
        r7 = false;
        goto L8
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        E((n) r1);
    }
}
