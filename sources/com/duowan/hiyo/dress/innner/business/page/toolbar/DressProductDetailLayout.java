package com.duowan.hiyo.dress.innner.business.page.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.u0;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressProductDetailLayout extends YYConstraintLayout {

    @NotNull
    private final u0 d;

    @Nullable
    private MallBaseItem f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @JvmOverloads
    public DressProductDetailLayout(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        u0 r7 = u0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…EntranceBinding::inflate)");
        this.d = r7;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = u0.b(r8, this);
        goto L7
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.Notification.ICON, sourceClass = MallBaseItem.class, thread = 1)
    private final void onIconChanged(com.yy.base.event.kvo.b r4) {
        RoundImageView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.goodsIcon");
        MallBaseItem r0 = this.f;
        if (r0 == null) goto L6;
        String r1 = r0.getIcon();
        if (r1 == null) goto L6;
    L7:
        float r2 = 28;
        HgImageLoader.t(r5).l(r1).y(w0.d(r2), w0.d(r2)).m();
        return;
    L6:
        r1 = "";
        goto L7
    }

    @Nullable
    public final MallBaseItem getItemData() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@Nullable MallBaseItem r2) {
        MallBaseItem r0 = this.f;
        if (r0 != null) goto L5;
    L6:
        if (r2 != null) goto L8;
    L7:
        this.g.a();
    L8:
        this.f = r2;
        if (r2 == null) goto L12;
        this.g.d(r2);
        return;
    L12:
        return;
    L5:
        if (Intrinsics.c(r2, r0) == false) goto L7;
        goto L6
    }

    public final void setItemData(@Nullable MallBaseItem r1) {
        this.f = r1;
    }
}
