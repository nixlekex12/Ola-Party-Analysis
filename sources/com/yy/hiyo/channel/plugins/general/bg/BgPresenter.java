package com.yy.hiyo.channel.plugins.general.bg;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class BgPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @Nullable
    private RecycleImageView h;
    private final int i;
    private final int j;

    public BgPresenter() {
        if (g.a() != 1) goto L7;
        this.i = a1.f().m() / 5;
        int r0 = a1.f().e() / 5;
    L5:
        this.j = r0;
        return;
    L7:
        if (g.a() != 2) goto L9;
        this.i = a1.f().m() / 3;
        r0 = a1.f().e() / 3;
        goto L5
    L9:
        this.i = a1.f().m() / 2;
        r0 = a1.f().e() / 2;
        goto L5
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        kf();
    }

    public final void jf(@Nullable String r5) {
        RecycleImageView r0 = this.h;
        if (r0 == null) goto L6;
        com.yy.base.imageloader.g.s0(r0, CommonExtensionsKt.D(r5, a1.f().m(), a1.f().e(), false)).w(true).y(this.i, this.j).m();
        return;
    }

    public final void kf() {
        if (Ze().baseInfo.isCrawler() == false) goto L8;
        RecycleImageView r0 = this.h;
        if (r0 == null) goto L13;
        r0.setBackgroundColor(i.e("#fe9088"));
        return;
    L13:
        return;
    L8:
        if (TextUtils.isEmpty(Ze().baseInfo.chatBg) == true) goto L10;
        View r1 = bf().o().findViewById(R.id.chatBgMask);
        int r2 = 0;
    L11:
        r1.setVisibility(r2);
        bf().o().findViewById(R.id.bg_shade).setVisibility(r2);
        jf(Ze().baseInfo.chatBg);
        return;
    L10:
        r1 = bf().o().findViewById(R.id.chatBgMask);
        r2 = 8;
        goto L11
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        RecycleImageView r0 = new RecycleImageView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r0;
        r0.setAdjustViewBounds(true);
        RecycleImageView r1 = this.h;
        if (r1 == null) goto L9;
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
    L9:
        RecycleImageView r2 = this.h;
        if (r2 == null) goto L12;
        r2.l(false);
    L12:
        RecycleImageView r3 = this.h;
        if (r3 == null) goto L16;
        r3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    L16:
        RecycleImageView r5 = this.h;
        Intrinsics.e(r5);
        ((YYPlaceHolderView) r4).c(r5);
        kf();
    }
}
