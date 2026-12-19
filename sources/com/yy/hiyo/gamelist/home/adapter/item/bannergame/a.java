package com.yy.hiyo.gamelist.home.adapter.item.bannergame;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.databinding.q;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.tag.m;
import com.yy.hiyo.gamelist.home.ui.k;
import com.yy.weight.image.RoundImageView;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends BaseGameHolder<BannerGame> {

    @NotNull
    private final q q;
    private final int r;
    private final String s;

    public a(@NotNull q r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYRelativeLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, 0, 2, null);
        this.q = r5;
        this.r = (k.d() * 80) / 360;
        this.s = x1.s(28);
    }

    private final YYTextView createTextView(String r6) {
        YYTextView r0 = new YYTextView(this.itemView.getContext());
        r0.setBackgroundColor(637534208);
        r0.setRadius(CommonExtensionsKt.d(4).floatValue());
        r0.setTextSize(10.0f);
        r0.setTextColor(-1);
        r0.setPadding(CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(2).intValue());
        r0.setText(r6);
        ViewGroup.MarginLayoutParams r7 = new ViewGroup.MarginLayoutParams(-2, -2);
        r7.setMarginEnd(CommonExtensionsKt.d(5).intValue());
        r0.setLayoutParams(r7);
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Y((BannerGame) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        X(r1, (BannerGame) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        Y((BannerGame) r1);
    }

    protected void X(@NotNull RoundImageView r3, @NotNull BannerGame r4) {
        Intrinsics.checkNotNullParameter(r3, "bgImageView");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        StringBuilder r0 = new StringBuilder();
        r0.append(r4.squareCover);
        int r5 = this.r;
        r0.append(x1.v(r5, r5, true));
        com.yy.weight.extensions.k.s(r3, r0.toString());
    }

    protected void Y(@NotNull BannerGame r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.Q(r6);
        this.q.c.setLoadingColor(i.c(r6.bgColor));
        this.q.d.removeAllViewsInLayout();
        Map<String, m> r0 = r6.tag;
        if (r0 == null) goto L33;
        if (r0 == null) goto L6;
        Collection<m> r1 = r0.values();
    L7:
        int r2 = 0;
        if (r1 != null) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == true) goto L33;
        Map<String, m> r4 = r6.tag;
        if (r4 == null) goto L35;
        Collection<m> r5 = r4.values();
        if (r5 == null) goto L35;
        Iterator<T> r7 = r5.iterator();
    L22:
        if (r7.hasNext() == false) goto L35;
        Object r8 = r7.next();
        int r9 = r2 + 1;
        if (r2 >= 0) goto L26;
        r.v();
    L26:
        m r10 = (m) r8;
        if (r2 > 1) goto L31;
        if (r10 == null) goto L31;
        this.q.d.addView(createTextView(r10.b()));
    L31:
        r2 = r9;
    L35:
        RoundImageView r11 = this.q.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.betaIcon");
        com.yy.weight.extensions.k.s(r11, r6.tagUrl + this.s);
        return;
    L10:
        if (r1.isEmpty() == true) goto L13;
        r3 = false;
        goto L14
    L6:
        r1 = null;
    L33:
        if (CommonExtensionsKt.k(r6.desc) == false) goto L35;
        this.q.d.addView(createTextView(r6.desc));
        goto L35
    }
}
