package com.yy.hiyo.channel.module.selectgroup;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.databinding.d1;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends BaseVH<com.yy.hiyo.channel.module.selectgroup.data.a> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final d1 d;
    private boolean f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.selectgroup.d$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1537a extends BaseItemBinder<com.yy.hiyo.channel.module.selectgroup.data.a, d> {
            final /* synthetic */ com.yy.hiyo.channel.module.selectgroup.callback.b b;

            C1537a(com.yy.hiyo.channel.module.selectgroup.callback.b r1) {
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
            protected d q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                d1 r8 = d1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                return new d(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = d1.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.selectgroup.data.a, d> a(@NotNull com.yy.hiyo.channel.module.selectgroup.callback.b r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C1537a(r2);
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            public static final a a = null;

            static {
                a = new a();
            }

            private a() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public d(@NotNull d1 r6, @NotNull final com.yy.hiyo.channel.module.selectgroup.callback.b r7) {
        Intrinsics.checkNotNullParameter(r6, "binding");
        Intrinsics.checkNotNullParameter(r7, "callback");
        YYConstraintLayout r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r6;
        Drawable r1 = androidx.core.graphics.drawable.a.r(x0.e(R.drawable.icon_group_total_people));
        Intrinsics.checkNotNullExpressionValue(r1, "wrap(ResourceUtils.getDr…icon_group_total_people))");
        androidx.core.graphics.drawable.a.n(r1, i.e("#FFC102"));
        r1.setBounds(0, 0, CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue());
        r6.h.setCompoundDrawablesRelative(r1, null, null, null);
        this.itemView.setOnClickListener(new com.yy.hiyo.channel.module.selectgroup.b(r7, this));
        r6.g.setOnClickListener(new c(this, r7));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    private final void C(boolean r2) {
        YYImageView r0 = this.d.g;
        if (r2 == false) goto L5;
        int r3 = R.drawable.icon_on;
    L6:
        r0.setBackgroundResource(r3);
        return;
    L5:
        r3 = R.drawable.icon_off;
        goto L6
    }

    public static /* synthetic */ void w(com.yy.hiyo.channel.module.selectgroup.callback.b r0, d r1, View r2) {
        y(r0, r1, r2);
    }

    public static /* synthetic */ void x(d r0, com.yy.hiyo.channel.module.selectgroup.callback.b r1, View r2) {
        z(r0, r1, r2);
    }

    private static final void y(com.yy.hiyo.channel.module.selectgroup.callback.b r0, d r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.module.selectgroup.data.a r3 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r0.b(r3);
    }

    private static final void z(d r2, com.yy.hiyo.channel.module.selectgroup.callback.b r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$callback");
        boolean r5 = !r2.f;
        int r0 = r2.getAdapterPosition();
        com.yy.hiyo.channel.module.selectgroup.data.a r6 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r3.a(r0, r6, r5);
    }

    public void A(@Nullable com.yy.hiyo.channel.module.selectgroup.data.a r3, @Nullable List<Object> r4) {
        super.onPartialUpdate(r3, r4);
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L16;
        if (r3 != null) goto L13;
        return;
    L13:
        if (Intrinsics.c(r4.get(0), b.a.a) == false) goto L17;
        C(r3.j());
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    public void B(@NotNull com.yy.hiyo.channel.module.selectgroup.data.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.f = r5.j();
        com.yy.base.imageloader.g.R(this.d.c, r5.b() + x1.s(75), R.drawable.ico_default_channel_cover);
        this.d.d.setText(r5.e());
        if (r5.i() <= 0) goto L5;
        YYTextView r0 = this.d.h;
        StringBuilder r2 = new StringBuilder();
        r2.append(r5.i());
        r2.append('/');
        r2.append(r5.d());
        r0.setText(r2.toString());
        YYTextView r1 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.selectChannelTotalPeopleTv");
        k.Y(r1);
    L6:
        GroupChatClassificationData r3 = ((l) ServiceManagerProxy.getService(l.class)).Lg(r5.h());
        this.d.b.setVisibility(8);
        if (r3 == null) goto L9;
        this.d.b.setVisibility(0);
        this.d.b.setText(r3.getName());
        this.d.b.setTextColor(i.e(r3.getTextColor()));
        this.d.b.setBackground(p.c(w0.d(2.0f), i.e(r3.getBgColor())));
    L9:
        C(r5.j());
        return;
    L5:
        YYTextView r4 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.selectChannelTotalPeopleTv");
        k.E(r4);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        A((com.yy.hiyo.channel.module.selectgroup.data.a) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.hiyo.channel.module.selectgroup.data.a) r1);
    }
}
