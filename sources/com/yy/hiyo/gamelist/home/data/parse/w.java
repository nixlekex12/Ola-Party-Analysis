package com.yy.hiyo.gamelist.home.data.parse;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.FixedViewFlipper;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class w extends com.yy.hiyo.gamelist.home.adapter.item.b<FlipperEntry> {

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.j f;

    @NotNull
    private final Function1<FlipperEntry, Unit> g;

    @NotNull
    private final Function1<FlipperEntry, Unit> h;

    /* JADX WARN: Multi-variable type inference failed */
    public w(@NotNull com.yy.hiyo.gamelist.databinding.j r3, @NotNull Function1<? super FlipperEntry, Unit> r4, @NotNull Function1<? super FlipperEntry, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "dataProvider");
        Intrinsics.checkNotNullParameter(r5, "onClickAction");
        super(r3.b());
        this.f = r3;
        this.g = r4;
        this.h = r5;
        com.yy.weight.press.d.c(this.itemView);
        FixedViewFlipper r6 = r3.c;
        r6.setInAnimation(this.itemView.getContext(), R.anim.loop_view_flip_in);
        r6.getInAnimation().setDuration(600);
        r6.setOutAnimation(this.itemView.getContext(), R.anim.loop_view_flip_out);
        r6.getOutAnimation().setDuration(600);
    }

    private final void L(FlipperEntry r5) {
        com.yy.base.logger.m.l("HomeUiParse_channel_bbs_entry", "updateFlips: " + r5.getFlips(), new Object[0]);
        this.f.c.removeAllViews();
        Iterator<T> r6 = r5.getFlips().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        String r0 = (String) r6.next();
        YYTextView r2 = new YYTextView(this.itemView.getContext());
        r2.setTextSize(10.0f);
        r2.setTextColor(-1);
        r2.setPadding(0, 0, 0, 0);
        r2.setText(r0);
        this.f.c.addView(r2);
        goto L4
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((FlipperEntry) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        J((FlipperEntry) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        K((FlipperEntry) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.f.c.startFlipping();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        this.f.c.stopFlipping();
    }

    protected void I(@NotNull FlipperEntry r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.A(r5);
        com.yy.base.logger.m.l("HomeUiParse_channel_bbs_entry", "onBindView " + r5, new Object[0]);
        if (r5.getFlips().isEmpty() == false) goto L5;
        this.g.invoke(r5);
    L5:
        RoundImageView r0 = this.f.b;
        String r1 = r5.bgColor;
        if (r5.viewType() != 20024) goto L8;
        int r2 = -9888274;
    L9:
        r0.setLoadingColor(com.yy.base.utils.i.f(r1, r2));
        RoundImageView r3 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.cover");
        com.yy.weight.extensions.k.s(r3, r5.bgImgUrl);
        this.f.d.setText(r5.title);
        L(r5);
        return;
    L8:
        r2 = -13411585;
        goto L9
    }

    protected void J(@NotNull FlipperEntry r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.C(r2);
        this.h.invoke(r2);
    }

    protected void K(@NotNull FlipperEntry r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.D(r2);
        L(r2);
    }
}
