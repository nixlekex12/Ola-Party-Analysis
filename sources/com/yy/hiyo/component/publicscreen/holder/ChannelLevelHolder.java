package com.yy.hiyo.component.publicscreen.holder;

import android.text.method.LinkMovementMethod;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelLevelBean;
import com.yy.hiyo.component.publicscreen.msg.ChannelLevelMsg;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ChannelLevelHolder extends d<ChannelLevelMsg> {

    @NotNull
    private final YYTextView r;

    public ChannelLevelHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, false);
        View r3 = r2.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_text)");
        YYTextView r4 = (YYTextView) r3;
        this.r = r4;
        r4.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static final /* synthetic */ YYTextView e0(ChannelLevelHolder r0) {
        return r0.r;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        f0((ChannelLevelMsg) r1);
    }

    public void f0(@NotNull final ChannelLevelMsg r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.P(r7);
        boolean r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r7.getCid()).t3().O(com.yy.appbase.account.b.n());
        final String r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r7.getCid()).x3();
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        if (r1 == false) goto L12;
        IChainSpan r2 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e();
        Object[] r3 = new Object[1];
        ChannelLevelBean r5 = r7.getBean();
        if (r5 == null) goto L10;
        int r6 = r5.getLevel();
    L11:
        r3[0] = Integer.valueOf(r6);
        r2.append(com.yy.base.utils.x0.l(R.string.tips_channel_level_result_owner, r3)).g().e().append(com.yy.base.utils.x0.k(R.string.tips_channel_level_result_owner_suffix)).u(false, com.yy.base.utils.i.e("#FBEC98"), new ChannelLevelHolder$setData$1(r7, r0)).g().a(new ChannelLevelHolder$setData$2(this)).build();
        return;
    L10:
        r6 = 0;
        goto L11
    L12:
        YYTextView r4 = this.r;
        Object[] r8 = new Object[1];
        ChannelLevelBean r9 = r7.getBean();
        if (r9 == null) goto L15;
        int r10 = r9.getLevel();
    L16:
        r8[0] = Integer.valueOf(r10);
        r4.setText(com.yy.base.utils.x0.l(R.string.tips_channel_level_result_member, r8));
        return;
    L15:
        r10 = 0;
        goto L16
    }
}
