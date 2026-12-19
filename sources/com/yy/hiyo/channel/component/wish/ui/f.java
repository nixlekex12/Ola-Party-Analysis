package com.yy.hiyo.channel.component.wish.ui;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.wish.data.WishItemInfo;
import com.yy.hiyo.channel.databinding.d5;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends WishItemView {

    @NotNull
    private final d5 i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;
    private final long k;
    private final long l;

    public f(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        d5 r7 = d5.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ressViewBinding::inflate)");
        this.i = r7;
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.k = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        this.l = 5000;
        YYTextView r8 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvWishContent");
        k.D(r8, FontUtils.FontType.HagoNumber);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = d5.c(r9, this, true);
        goto L7
    }

    private final void H3() {
        if (getWishItemInfo() != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.wish.data.b r0 = getWishItemInfo();
        Intrinsics.e(r0);
        long r1 = r0.c().getCurrent();
        com.yy.hiyo.channel.component.wish.data.b r2 = getWishItemInfo();
        Intrinsics.e(r2);
        long r3 = r2.c().getTarget();
        if (r3 > 0) goto L8;
        return;
    L8:
        com.yy.hiyo.channel.component.wish.data.b r4 = getWishItemInfo();
        boolean r5 = true;
        if (r4 == null) goto L15;
        WishItemInfo r6 = r4.c();
        if (r6 == null) goto L15;
        if (r6.getFinished() != true) goto L15;
    L17:
        if (r5 == false) goto L20;
        this.i.d.setText(x0.k(R.string.tips_wish_finish));
        this.i.c.setProgress(100);
        B3();
        return;
    L20:
        this.i.d.setSelected(false);
        StringBuilder r7 = new StringBuilder();
        r7.append(r1);
        r7.append('/');
        r7.append(r3);
        SpannableStringBuilder r8 = new SpannableStringBuilder(r7.toString());
        int r9 = kotlin.text.h.h0(r8, String.valueOf(r1), 0, false, 6, null);
        r8.setSpan(new ForegroundColorSpan(i.e("#ffef16")), r9, String.valueOf(r1).length() + r9, 17);
        this.i.d.setText(r8);
        this.i.c.setProgress((int) ((r1 * ((long) 100)) / r3));
        return;
    L15:
        r5 = false;
        goto L17
    }

    @NotNull
    public final d5 getBinding() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView
    public long getTime() {
        com.yy.hiyo.channel.component.wish.data.b r0 = getWishItemInfo();
        boolean r1 = true;
        if (r0 == null) goto L9;
        WishItemInfo r2 = r0.c();
        if (r2 == null) goto L9;
        if (r2.getFinished() != true) goto L9;
    L10:
        if (r1 == false) goto L13;
        return this.l;
    L13:
        return this.k;
    L9:
        r1 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.wish.ui.WishItemView
    public void setData(@NotNull com.yy.hiyo.channel.component.wish.data.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        RecycleImageView r0 = this.i.b;
        GiftItemInfo r1 = r5.b();
        if (r1 == null) goto L5;
        String r2 = r1.getStaticIcon();
    L6:
        float r3 = 30;
        com.yy.base.imageloader.g.C(r0, r2, w0.d(r3), w0.d(r3));
        this.j.a();
        this.j.d(r5.c());
        return;
    L5:
        r2 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_wish_current", sourceClass = WishItemInfo.class)
    public final void updateCurrent(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        H3();
    }

    @KvoMethodAnnotation(name = "kvo_wish_target", sourceClass = WishItemInfo.class)
    public final void updateTarget(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        H3();
    }
}
