package com.yy.hiyo.channel.creator.page.threedparty;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseVH<com.duowan.hago.virtualscenelist.base.bean.c> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.f d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.page.threedparty.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1384a extends BaseItemBinder<com.duowan.hago.virtualscenelist.base.bean.c, b> {
            C1384a() {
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
            protected b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.creator.databinding.f r8 = com.yy.hiyo.channel.creator.databinding.f.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new b(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.channel.creator.databinding.f.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.duowan.hago.virtualscenelist.base.bean.c, b> a() {
            return new C1384a();
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull com.yy.hiyo.channel.creator.databinding.f r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYFrameLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.duowan.hago.virtualscenelist.base.bean.c) r1);
    }

    public void w(@NotNull com.duowan.hago.virtualscenelist.base.bean.c r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.d.b.setText(r5.b());
        GradientDrawable r6 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{com.yy.base.utils.i.e(r5.c()), com.yy.base.utils.i.e(r5.d())});
        r6.setCornerRadius(CommonExtensionsKt.d(2).floatValue());
        this.d.b.setBackground(r6);
    }
}
