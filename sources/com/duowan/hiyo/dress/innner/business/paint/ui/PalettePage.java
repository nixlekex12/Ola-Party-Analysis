package com.duowan.hiyo.dress.innner.business.paint.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.f2;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.duowan.hiyo.virtualmall.resource.CommodityPalette;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class PalettePage extends YYFrameLayout {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.paint.c a;

    @NotNull
    private final MallBaseItem b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final f2 f;

    @JvmOverloads
    public PalettePage(@NotNull Context r4, @Nullable AttributeSet r5, @NotNull com.duowan.hiyo.dress.innner.business.paint.c r6, @NotNull MallBaseItem r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, "behavior");
        Intrinsics.checkNotNullParameter(r7, "mallItem");
        super(r4, r5);
        this.a = r6;
        this.b = r7;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = new me.drakeet.multitype.f();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        f2 r10 = f2.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Pal…ListPageBinding::inflate)");
        this.f = r10;
        CommonExtensionsKt.s(this.d, String.class, new AnonymousClass1(this));
        r10.b.setAdapter(this.d);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = f2.b(r11, this);
        goto L7
    }

    public /* synthetic */ PalettePage(Context r1, AttributeSet r2, com.duowan.hiyo.dress.innner.business.paint.c r3, MallBaseItem r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.innner.business.paint.c gc(PalettePage r0) {
        return r0.a;
    }

    private final void hc() {
        Map<String, SelectState> r0 = this.a.a().b();
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<Map.Entry<String, SelectState>> r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L7;
        r1.add(Boolean.valueOf(r2.next().getValue().getSelected()));
        goto L4
    L7:
        if ((!r1.isEmpty()) == false) goto L10;
        return;
    L10:
        if (CommonExtensionsKt.k(this.b.getColor()) == false) goto L14;
        this.a.a().a(this.b.getColor()).setSelected(true);
        return;
    }

    @KvoMethodAnnotation(name = "colors", sourceClass = CommodityPalette.class, thread = 1)
    private final void onColorsChange(com.yy.base.event.kvo.b r2) {
        List<?> r3 = (List) r2.o();
        hc();
        if (r3 == null) goto L6;
        this.d.y(r3);
        this.d.notifyDataSetChanged();
        return;
    }

    @NotNull
    public final me.drakeet.multitype.f getAdapter() {
        return this.d;
    }

    @NotNull
    public final MallBaseItem getMallItem() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.a();
    }

    public final void setData(@NotNull com.duowan.hiyo.virtualmall.resource.c r5) {
        Intrinsics.checkNotNullParameter(r5, "makeup");
        this.c.a();
        CommodityItem r6 = (CommodityItem) r.k0(com.duowan.hiyo.virtualmall.resource.b.a.b((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class), r.r(new com.duowan.hiyo.virtualmall.resource.a[]{r5.a()}), false, 2, null), 0);
        if (r6 == null) goto L6;
        this.c.d(r6.getPalette());
        return;
    }
}
