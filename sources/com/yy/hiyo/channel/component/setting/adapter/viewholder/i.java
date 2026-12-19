package com.yy.hiyo.channel.component.setting.adapter.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.setting.callback.l;
import com.yy.hiyo.channel.databinding.n0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends BaseVH<com.yy.hiyo.channel.component.setting.data.h> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final n0 d;

    @Nullable
    private l f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.adapter.viewholder.i$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1347a extends BaseItemBinder<com.yy.hiyo.channel.component.setting.data.h, i> {
            final /* synthetic */ l b;

            C1347a(l r1) {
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
                n0 r8 = n0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…lackListBinding::inflate)");
                i r9 = new i(r8);
                i.x(r9, this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = n0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.component.setting.data.h, i> a(@Nullable l r2) {
            return new C1347a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public i(@NotNull n0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    private final void A(com.yy.hiyo.channel.component.setting.data.h r7) {
        if (r7 == null) goto L13;
        this.d.i.setText(r7.d());
        com.yy.base.imageloader.g.K(this.d.c, r7.a(), R.drawable.icon_avatar_default_female);
        if (TextUtils.isEmpty(r7.c()) == true) goto L6;
        String r0 = r7.c();
    L7:
        this.d.b.setText(x0.l(R.string.hint_member_info_age_local, new Object[]{Integer.valueOf(m.e(r7.b())), r0}));
        if (r7.g() != 0) goto L10;
        YYImageView r8 = this.d.d;
        int r1 = R.drawable.icon_round_female;
    L11:
        r8.setImageResource(r1);
        return;
    L10:
        r8 = this.d.d;
        r1 = R.drawable.icon_round_male;
        goto L11
    L6:
        r0 = x0.k(R.string.profile_no_location);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.profile_no_location)");
        goto L7
    }

    public static /* synthetic */ void w(i r0, com.yy.hiyo.channel.component.setting.data.h r1, View r2) {
        z(r0, r1, r2);
    }

    public static final /* synthetic */ void x(i r0, l r1) {
        r0.f = r1;
    }

    private static final void z(i r0, com.yy.hiyo.channel.component.setting.data.h r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        l r3 = r0.f;
        if (r3 == null) goto L6;
        r3.a(r1, r0.getAdapterPosition());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.component.setting.data.h) r1);
    }

    public void y(@NotNull final com.yy.hiyo.channel.component.setting.data.h r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        A(r8);
        int r0 = r8.f();
        int r2 = 8;
        if (r0 != 5) goto L5;
        YYImageView r1 = this.d.f;
        int r3 = R.drawable.icon_group_member;
    L12:
        r1.setImageDrawable(x0.e(r3));
    L13:
        YYImageView r4 = this.d.h;
        if (r8.e() != 1) goto L16;
        r2 = 0;
    L16:
        r4.setVisibility(r2);
        this.d.g.setText(x0.k(R.string.btn_black_memeber_remove));
        this.d.g.setOnClickListener(new h(this, r8));
        return;
    L5:
        if (r0 != 10) goto L7;
        r1 = this.d.f;
        r3 = R.drawable.icon_group_administrator;
        goto L12
    L7:
        if (r0 == 15) goto L9;
        this.d.f.setVisibility(8);
        goto L13
    L9:
        r1 = this.d.f;
        r3 = R.drawable.icon_group_host;
        goto L12
    }
}
