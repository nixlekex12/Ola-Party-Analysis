package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o2 extends g0 {

    @NotNull
    public static final a n = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.j m;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.o2$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1475a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, o2> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1475a(com.yy.appbase.common.event.c r1) {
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
            protected o2 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.j r8 = com.yy.hiyo.channel.module.recommend.databinding.j.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                o2 r9 = new o2(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.j.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, o2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1475a(r2);
        }
    }

    static {
        n = new a(null);
    }

    public o2(@NotNull com.yy.hiyo.channel.module.recommend.databinding.j r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.m = r3;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.g0, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.g0
    @SuppressLint({"SetTextI18n"})
    public void z(@NotNull com.yy.appbase.recommend.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.z(r4);
        this.m.h.setVisibility(0);
        Drawable r0 = com.yy.base.utils.x0.e(R.drawable.ic_channel_list_location);
        int r2 = com.yy.base.utils.w0.d(12.0f);
        r0.setBounds(0, 0, r2, r2);
        this.m.h.setCompoundDrawables(r0, null, null, null);
        this.m.h.setText(com.yy.appbase.util.e.a(r4.getDistance()));
        YYTextView r5 = this.m.g;
        if (r5 == null) goto L6;
        com.yy.weight.extensions.k.H(r5);
        return;
    }
}
