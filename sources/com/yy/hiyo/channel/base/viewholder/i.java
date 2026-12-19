package com.yy.hiyo.channel.base.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends BaseVH<com.yy.hiyo.channel.base.g> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.h d;
    private final int f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.viewholder.i$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1227a extends BaseItemBinder<com.yy.hiyo.channel.base.g, i> {
            final /* synthetic */ int b;

            C1227a(int r1) {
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
            protected i q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.base.databinding.h r8 = com.yy.hiyo.channel.base.databinding.h.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new i(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.channel.base.databinding.h.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.base.g, i> a(int r2) {
            return new C1227a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public i(@NotNull com.yy.hiyo.channel.base.databinding.h r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
        this.itemView.setOnClickListener(new h(this));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    public static /* synthetic */ void w(i r0, View r1) {
        x(r0, r1);
    }

    private static final void x(i r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.hiyo.login.base.utils.a.a(9) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.bean.create.a r4 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.g);
        r4.t = r2.f;
        Intrinsics.checkNotNullExpressionValue(r4, "params");
        ChannelCreatorControllerEnter.e(r4, false, 2, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.base.g) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.base.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.b.setText(r2.a());
    }
}
