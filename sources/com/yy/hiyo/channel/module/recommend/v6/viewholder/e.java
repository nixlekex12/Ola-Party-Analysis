package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends e1 {

    @NotNull
    public static final a E = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.p0 D;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.e$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1513a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, e> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1513a(com.yy.appbase.common.event.c r1) {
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
            protected e q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.p0 r8 = com.yy.hiyo.channel.module.recommend.databinding.p0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                e r9 = new e(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.p0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, e> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1513a(r2);
        }
    }

    static {
        E = new a(null);
    }

    public e(@NotNull com.yy.hiyo.channel.module.recommend.databinding.p0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.D = r3;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void K() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void N(@NotNull com.yy.appbase.recommend.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void O(@NotNull com.yy.appbase.recommend.bean.g r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        int r1 = (int) r6.getOwnerGender();
        String r0 = r6.getOwnerAvatar() + x1.s(75);
        int r3 = com.yy.appbase.ui.utils.b.a(r1);
        com.yy.base.imageloader.g.S(this.D.k, r0, r3, r3);
        int r2 = 1;
        if (r1 != 1) goto L5;
        List<String> r7 = r6.getGirlsOnSeatAvatar();
    L6:
        String r8 = (String) kotlin.collections.r.j0(r7);
        if (r1 != 1) goto L9;
        r2 = 0;
    L9:
        int r4 = com.yy.appbase.ui.utils.b.a(r2);
        if (p1.E(r8) == false) goto L12;
        CircleImageView r9 = this.D.p;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ivSmallAvatar");
        com.yy.weight.extensions.k.E(r9);
        return;
    L12:
        CircleImageView r5 = this.D.p;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivSmallAvatar");
        com.yy.weight.extensions.k.Y(r5);
        com.yy.base.imageloader.g.S(this.D.p, r8 + x1.s(75), r4, r4);
        return;
    L5:
        r7 = r6.getBoysOnSeatAvatar();
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void P(int r2) {
        Drawable r3 = this.itemView.getBackground();
        if ((r3 instanceof GradientDrawable) == false) goto L5;
        GradientDrawable r4 = (GradientDrawable) r3;
    L6:
        if (r4 == null) goto L9;
        r4.setColor(-1);
        return;
    L9:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        YYSvgaImageView r0 = this.D.j;
        if (r0 == null) goto L6;
        DyResLoader r1 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.module.recommend.v.r;
        Intrinsics.checkNotNullExpressionValue(r2, "floating_heart");
        r1.m(r0, r2, true);
        return;
    }
}
