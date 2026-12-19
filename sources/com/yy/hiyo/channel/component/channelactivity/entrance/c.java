package com.yy.hiyo.channel.component.channelactivity.entrance;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.databinding.f1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends BaseVH<com.yy.hiyo.channel.component.channelactivity.entrance.a> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final f1 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.channelactivity.entrance.c$a$a, reason: collision with other inner class name */
        public static final class C1273a extends BaseItemBinder<com.yy.hiyo.channel.component.channelactivity.entrance.a, c> {
            final /* synthetic */ Function1<com.yy.hiyo.channel.component.channelactivity.entrance.a, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1273a(Function1<? super com.yy.hiyo.channel.component.channelactivity.entrance.a, Unit> r1) {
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
            protected c q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                f1 r4 = f1.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                int r5 = a.a(c.f, r3);
                if (r5 <= 0) goto L6;
                r4.b().getLayoutParams().width = r5;
            L6:
                return new c(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0, ViewGroup r1) {
            return r0.c(r1);
        }

        private final int c(ViewGroup r3) {
            if (r3.getMeasuredWidth() > 0) goto L5;
            return 0;
        L5:
            return (((r3.getMeasuredWidth() - r3.getPaddingStart()) - r3.getPaddingEnd()) - (CommonExtensionsKt.d(5).intValue() * 4)) / 5;
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.component.channelactivity.entrance.a, c> b(@Nullable Function1<? super com.yy.hiyo.channel.component.channelactivity.entrance.a, Unit> r2) {
            return new C1273a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull f1 r4, @Nullable final Function1<? super com.yy.hiyo.channel.component.channelactivity.entrance.a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        r4.b().setOnClickListener(new b(this, r5));
    }

    public static /* synthetic */ void w(c r0, Function1 r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(c r1, Function1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.b.setSelected(true);
        if (r2 == null) goto L6;
        com.yy.hiyo.channel.component.channelactivity.entrance.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r2.invoke(r4);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.component.channelactivity.entrance.a) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.component.channelactivity.entrance.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.C(this.d.c, r4.b(), 46, 46);
        this.d.d.setText(r4.c());
    }
}
