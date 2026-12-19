package com.duowan.hiyo.dress.innner.business.page.moremenu;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.r;
import com.duowan.hiyo.dress.innner.business.hiido.e;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class DressMenuCommonHolder extends BaseItemBinder.ViewHolder<DressMenuItemData> {

    @NotNull
    private final r b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    public DressMenuCommonHolder(@NotNull ViewGroup r7, @NotNull r r8) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "vb");
        super(r8.b());
        this.b = r8;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        k.k(r8.b(), 0, new AnonymousClass1(this), 1, null);
    }

    public /* synthetic */ DressMenuCommonHolder(ViewGroup r1, r r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = r.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2);
    }

    private final void s() {
        DressMenuItemData r0 = getData();
        DressMenuId r1 = null;
        if (r0 == null) goto L5;
        DressMenuId r2 = r0.getId();
    L7:
        if (r2 != DressMenuId.AVATAR_SETTING) goto L9;
        e.a.R();
        return;
    L9:
        DressMenuItemData r3 = getData();
        if (r3 == null) goto L13;
        r1 = r3.getId();
    L13:
        if (r1 != DressMenuId.COUPONS) goto L17;
        e.a.K();
        return;
    L17:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(DressMenuItemData r1) {
        t(r1);
    }

    public void t(@NotNull DressMenuItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.c.d(r2);
        this.b.f.setText(r2.getTitle());
        YYTextView r3 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.redNum");
        k.H(r3);
    }

    @KvoMethodAnnotation(name = "redDot", sourceClass = DressMenuItemData.class, thread = 1)
    public final void updateRedDot(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        DressMenuItemData r7 = getData();
        if (r7 == null) goto L5;
        long r2 = r7.getRedNum();
    L7:
        if (r2 > 0) goto L22;
        DressMenuItemData r0 = getData();
        boolean r1 = true;
        if (r0 != null) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == false) goto L22;
        YYView r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.redDot");
        if (r4.getVisibility() == 0) goto L19;
        r1 = false;
    L19:
        if (r1 == true) goto L21;
        s();
    L21:
        YYTextView r5 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.redNum");
        k.E(r5);
        YYView r8 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.redDot");
        k.Y(r8);
        return;
    L11:
        if (r0.getRedDot() != true) goto L13;
        r3 = true;
    L22:
        YYView r9 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.redDot");
        k.E(r9);
        return;
    L5:
        r2 = 0;
        goto L7
    }

    @KvoMethodAnnotation(name = "redNum", sourceClass = DressMenuItemData.class, thread = 1)
    public final void updateRedNum(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        DressMenuItemData r7 = getData();
        if (r7 == null) goto L5;
        long r2 = r7.getRedNum();
    L6:
        YYTextView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.redNum");
        if (r2 > 0) goto L9;
        k.E(r0);
        return;
    L9:
        if (r0.getVisibility() != 0) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == true) goto L14;
        s();
    L14:
        YYTextView r3 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.redNum");
        k.Y(r3);
        YYView r8 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.redDot");
        k.E(r8);
        YYTextView r9 = this.b.c;
        DressMenuItemData r4 = getData();
        if (r4 == null) goto L17;
        Long r5 = Long.valueOf(r4.getRedNum());
    L18:
        r9.setText(String.valueOf(r5));
        return;
    L17:
        r5 = null;
        goto L18
    L11:
        r1 = false;
        goto L12
    L5:
        r2 = 0;
        goto L6
    }
}
