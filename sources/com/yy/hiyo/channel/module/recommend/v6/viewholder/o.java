package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.textview.MarqueeTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends e1 {

    @NotNull
    public static final a E = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.v0 D;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.o$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1522a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, o> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1522a(com.yy.appbase.common.event.c r1) {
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
            protected o q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.v0 r8 = com.yy.hiyo.channel.module.recommend.databinding.v0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                o r9 = new o(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.v0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, o> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1522a(r2);
        }
    }

    static {
        E = new a(null);
    }

    public o(@NotNull com.yy.hiyo.channel.module.recommend.databinding.v0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.D = r3;
    }

    private final void Q(com.yy.appbase.recommend.bean.g r8) {
        boolean r0 = p1.G(r8.getSong());
        int r1 = R.drawable.ic_ktv_music_black;
        if (r0 == false) goto L8;
        this.D.s.setText(com.yy.base.utils.x0.l(R.string.tips_singing, new Object[]{r8.getSong()}));
        MarqueeTextView r2 = this.D.s;
        if (r8.getKtvMode() != 1) goto L7;
        r1 = R.drawable.ic_ktv_video_black;
    L7:
        r2.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, 0, 0, 0);
        return;
    L8:
        this.D.s.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_ktv_music_black, 0, 0, 0);
        this.D.s.setText(R.string.tips_to_be_singing);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        super.A();
        this.D.s.setMarquee(false);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void K() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    public void L(@NotNull com.yy.appbase.recommend.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.L(r2);
        Q(r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void N(@NotNull com.yy.appbase.recommend.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void O(@NotNull com.yy.appbase.recommend.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        int r0 = com.yy.appbase.ui.utils.b.a((int) r4.getOwnerGender());
        StringBuilder r1 = new StringBuilder();
        if (r4.getAnchorAvatar().length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        String r5 = r4.getOwnerAvatar();
    L9:
        r1.append(r5);
        r1.append(x1.s(75));
        String r6 = r1.toString();
        com.yy.base.imageloader.g.S(this.D.k, r6, r0, r0);
        return;
    L8:
        r5 = r4.getAnchorAvatar();
        goto L9
    L5:
        r2 = false;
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

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        YYSvgaImageView r0 = this.D.j;
        if (r0 == null) goto L5;
        DyResLoader r2 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.module.recommend.v.g;
        Intrinsics.checkNotNullExpressionValue(r3, "blue_note");
        r2.m(r0, r3, true);
    L5:
        this.D.s.setMarquee(true);
    }
}
