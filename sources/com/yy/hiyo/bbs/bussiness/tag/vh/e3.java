package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e3 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.q> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.b0 d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.e3$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1152a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.q, e3> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1152a(com.yy.appbase.common.event.c r1) {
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
            protected e3 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.b0 r8 = com.yy.hiyo.bbs.databinding.b0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                e3 r9 = new e3(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.b0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.q, e3> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1152a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public e3(@NotNull com.yy.hiyo.bbs.databinding.b0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    public static /* synthetic */ void w(e3 r0, com.yy.hiyo.bbs.bussiness.tag.bean.q r1, View r2) {
        y(r0, r1, r2);
    }

    private static final void y(e3 r2, com.yy.hiyo.bbs.bussiness.tag.bean.q r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        com.yy.appbase.common.event.b r5 = r2.t();
        if (r5 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r5, new com.yy.hiyo.bbs.bussiness.tag.event.d(r3.m()), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.bbs.bussiness.tag.bean.q) r1);
    }

    public void x(@NotNull final com.yy.hiyo.bbs.bussiness.tag.bean.q r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.d.b.setVisibility(0);
        this.d.d.setVisibility(0);
        this.d.c.setVisibility(0);
        com.yy.base.imageloader.g.R(this.d.b, r4.g(), R.drawable.icon_avatar_default_male);
        this.d.d.setText(r4.h());
        if (r4.f() == false) goto L5;
        YYTextView r0 = this.d.c;
        String r1 = com.yy.appbase.util.x.b(r4.e(), 10);
    L6:
        r0.setText(r1);
        this.d.b.setOnClickListener(new d3(this, r4));
        return;
    L5:
        r0 = this.d.c;
        r1 = com.yy.base.utils.x0.k(R.string.short_tips_detail_user);
        goto L6
    }
}
