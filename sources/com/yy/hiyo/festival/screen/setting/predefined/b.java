package com.yy.hiyo.festival.screen.setting.predefined;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.hiyo.channel.plugins.festival.databinding.g;
import com.yy.weight.extensions.k;
import com.yy.weight.image.NiceImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseVH<PredefinedBean> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final g d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.festival.screen.setting.predefined.b$a$a, reason: collision with other inner class name */
        public static final class C1817a extends BaseItemBinder<PredefinedBean, b> {
            final /* synthetic */ Function2<PredefinedBean, Integer, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1817a(Function2<? super PredefinedBean, ? super Integer, Unit> r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected b q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                g r4 = g.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new b(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<PredefinedBean, b> a(@Nullable Function2<? super PredefinedBean, ? super Integer, Unit> r2) {
            return new C1817a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull g r4, @Nullable final Function2<? super PredefinedBean, ? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r4.b().setOnClickListener(new com.yy.hiyo.festival.screen.setting.predefined.a(r5, this));
    }

    public static /* synthetic */ void w(Function2 r0, b r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(Function2 r1, b r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L6;
        PredefinedBean r4 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r1.invoke(r4, Integer.valueOf(r2.getBindingAdapterPosition()));
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((PredefinedBean) r1);
    }

    @KvoMethodAnnotation(name = "kvo_img", sourceClass = PredefinedBean.class)
    public final void updateImg(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "kvoEvent");
        Object r5 = r4.n("");
        Intrinsics.checkNotNullExpressionValue(r5, "kvoEvent.caseNewValue(\"\")");
        NiceImageView r0 = this.d.b;
        com.yy.base.imageloader.g.C(r0, (String) r5, 155, 82);
    }

    @KvoMethodAnnotation(name = "kvo_is_selected", sourceClass = PredefinedBean.class)
    public final void updateSelected(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEvent.caseNewValue(false)");
        if (((Boolean) r3).booleanValue() == false) goto L5;
        YYImageView r4 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ivSelected");
        k.Y(r4);
        this.d.b.setBorderColor(i.e("#ffef16"));
        NiceImageView r5 = this.d.d;
        float r0 = 1.5f;
    L6:
        r5.setBorderWidth(r0);
        return;
    L5:
        YYImageView r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.ivSelected");
        k.E(r6);
        this.d.b.setBorderColor(0);
        r5 = this.d.d;
        r0 = 0.0f;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_text", sourceClass = PredefinedBean.class)
    public final void updateText(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        Object r3 = r2.n("");
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEvent.caseNewValue(\"\")");
        YYTextView r0 = this.d.g;
        r0.setText((String) r3);
    }

    public void y(@NotNull PredefinedBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.f.a();
        this.f.d(r2);
    }
}
