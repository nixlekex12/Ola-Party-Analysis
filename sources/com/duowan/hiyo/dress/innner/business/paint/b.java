package com.duowan.hiyo.dress.innner.business.paint;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.e2;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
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
    private final e2 b;

    @NotNull
    private final MallBaseItem c;

    @NotNull
    private final c d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public b(@NotNull ViewGroup r2, @NotNull e2 r3, @NotNull MallBaseItem r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        Intrinsics.checkNotNullParameter(r4, "mallItem");
        Intrinsics.checkNotNullParameter(r5, "behavior");
        super(r3.b());
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = new com.yy.base.event.kvo.helper.a(this);
    }

    public /* synthetic */ b(ViewGroup r1, e2 r2, MallBaseItem r3, c r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r2 = e2.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void s(String r0, b r1, SelectState r2, View r3) {
        u(r0, r1, r2, r3);
    }

    private static final void u(String r2, b r3, SelectState r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$colorState");
        m.l("ColorItemHolder", "holder itemClick " + r2, new Object[0]);
        r3.d.b(r3.c, r2, r4);
    }

    private final void v(boolean r2) {
        if (r2 == false) goto L5;
        RecycleImageView r3 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.paintIconSelect");
        k.Y(r3);
        return;
    L5:
        RecycleImageView r4 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.paintIconSelect");
        k.E(r4);
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = SelectState.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Boolean r3 = (Boolean) r2.o();
        if (r3 == null) goto L6;
        v(r3.booleanValue());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(String r1) {
        t(r1);
    }

    public void t(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        GradientDrawable r0 = new GradientDrawable();
        r0.setShape(1);
        r0.setColor(i.c(r4));
        this.b.b.setBackground(r0);
        final SelectState r1 = this.d.a().a(r4);
        this.itemView.setOnClickListener(new a(r4, this, r1));
        v(r1.getSelected());
        this.f.a();
        this.f.d(this.d.a().a(r4));
    }
}
