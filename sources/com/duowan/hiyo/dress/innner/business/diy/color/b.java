package com.duowan.hiyo.dress.innner.business.diy.color;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.databinding.f;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.i;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.ViewHolder<String> {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.a b;

    @NotNull
    private final f c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public b(@NotNull ViewGroup r2, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.a r3, @NotNull f r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "vb");
        super(r4.b());
        this.b = r3;
        this.c = r4;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.itemView.setOnClickListener(new a(this));
        RecycleImageView r5 = r4.c;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.paintIconSelect");
        k.E(r5);
    }

    public /* synthetic */ b(ViewGroup r1, com.duowan.hiyo.dress.innner.business.diy.callback.a r2, f r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = f.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.duowan.hiyo.dress.innner.business.diy.callback.a r3 = r1.b;
        String r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.j(r4);
    }

    private final void v(boolean r2) {
        if (r2 == false) goto L5;
        RecycleImageView r3 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.paintIconSelect");
        k.Y(r3);
        return;
    L5:
        RecycleImageView r4 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.paintIconSelect");
        k.E(r4);
    }

    @KvoMethodAnnotation(name = "kvo_select_color", sourceClass = DiyModuleData.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        String r3 = (String) r2.o();
        if (r3 == null) goto L6;
        v(Intrinsics.c(r3, getData()));
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(String r1) {
        u(r1);
    }

    public void u(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        GradientDrawable r0 = new GradientDrawable();
        r0.setShape(1);
        r0.setColor(i.c(r3));
        this.c.b.setBackground(r0);
        this.d.a();
        this.d.d(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData());
    }
}
