package com.yy.hiyo.festival.screen.setting.text;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.plugins.festival.databinding.i;
import com.yy.weight.image.NiceImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends BaseVH<TextColorBean> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final i d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.festival.screen.setting.text.b$a$a, reason: collision with other inner class name */
        public static final class C1818a extends BaseItemBinder<TextColorBean, b> {
            final /* synthetic */ Function2<TextColorBean, Integer, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1818a(Function2<? super TextColorBean, ? super Integer, Unit> r1) {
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
                i r4 = i.c(r2, r3, false);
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
        public final BaseItemBinder<TextColorBean, b> a(@Nullable Function2<? super TextColorBean, ? super Integer, Unit> r2) {
            return new C1818a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull i r4, @Nullable final Function2<? super TextColorBean, ? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYFrameLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r4.b().setOnClickListener(new com.yy.hiyo.festival.screen.setting.text.a(r5, this));
    }

    @KvoMethodAnnotation(name = "kvo_is_locked", sourceClass = TextColorBean.class)
    private final void updateLock(com.yy.base.event.kvo.b r7) {
        YYImageView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivLocked");
        Boolean r1 = Boolean.FALSE;
        Object r2 = r7.n(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "kvoEvent.caseNewValue(false)");
        int r4 = 0;
        if (((Boolean) r2).booleanValue() == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        NiceImageView r5 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivIconMask");
        Object r8 = r7.n(r1);
        Intrinsics.checkNotNullExpressionValue(r8, "kvoEvent.caseNewValue(false)");
        if (((Boolean) r8).booleanValue() == true) goto L10;
        r4 = 8;
    L10:
        r5.setVisibility(r4);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_is_selected", sourceClass = TextColorBean.class)
    private final void updateSelect(com.yy.base.event.kvo.b r3) {
        YYFrameLayout r0 = this.d.b();
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "kvoEvent.caseNewValue(false)");
        r0.setSelected(((Boolean) r4).booleanValue());
    }

    public static /* synthetic */ void w(Function2 r0, b r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(Function2 r1, b r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L6;
        TextColorBean r4 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r1.invoke(r4, Integer.valueOf(r2.getBindingAdapterPosition()));
        return;
    }

    private final void z(TextColorBean r3) {
        int r1 = -1;
        if (r3.getColor() != (-1)) goto L5;
        NiceImageView r0 = this.d.b;
        r1 = -16777216;
    L6:
        r0.setBorderColor(r1);
        this.d.b.setImageDrawable(new ColorDrawable(r3.getColor()));
        return;
    L5:
        r0 = this.d.b;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((TextColorBean) r1);
    }

    public void y(@NotNull TextColorBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.f.a();
        this.f.d(r2);
        z(r2);
    }
}
