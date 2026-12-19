package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.textview.MarqueeTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelRecommendKTVVH extends e1 {

    @NotNull
    public static final a G = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.d1 D;
    private boolean E;

    @NotNull
    private final kotlin.j F;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelRecommendKTVVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1504a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, ChannelRecommendKTVVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1504a(com.yy.appbase.common.event.c r1) {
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
            protected ChannelRecommendKTVVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.d1 r8 = com.yy.hiyo.channel.module.recommend.databinding.d1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ChannelRecommendKTVVH r9 = new ChannelRecommendKTVVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.d1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, ChannelRecommendKTVVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1504a(r2);
        }
    }

    static {
        G = new a(null);
    }

    public ChannelRecommendKTVVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.d1 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.D = r3;
        this.F = kotlin.k.b(new ChannelRecommendKTVVH$rotateAnim$2(this));
    }

    public static final /* synthetic */ void Q(ChannelRecommendKTVVH r0, boolean r1) {
        r0.E = r1;
    }

    private final Animation R() {
        return (Animation) this.F.getValue();
    }

    private final void S(com.yy.appbase.recommend.bean.g r8) {
        boolean r0 = p1.G(r8.getSong());
        int r1 = R.drawable.ic_ktv_music;
        if (r0 == false) goto L8;
        this.D.u.setText(com.yy.base.utils.x0.l(R.string.tips_singing, new Object[]{r8.getSong()}));
        MarqueeTextView r2 = this.D.u;
        if (r8.getKtvMode() != 1) goto L7;
        r1 = R.drawable.bottom_more_video;
    L7:
        r2.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, 0, 0, 0);
        return;
    L8:
        this.D.u.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_ktv_music, 0, 0, 0);
        this.D.u.setText(R.string.tips_to_be_singing);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        super.A();
        Animation r0 = R();
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        YYSvgaImageView r1 = this.D.k;
        if (r1 == null) goto L8;
        r1.I();
    L8:
        this.D.u.setMarquee(false);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    public void L(@NotNull com.yy.appbase.recommend.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.L(r2);
        S(r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1
    protected void O(@NotNull com.yy.appbase.recommend.bean.g r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        int r0 = com.yy.appbase.ui.utils.b.a((int) r5.getOwnerGender());
        StringBuilder r1 = new StringBuilder();
        if (r5.getAnchorAvatar().length() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        String r6 = r5.getOwnerAvatar();
    L9:
        r1.append(r6);
        r1.append(x1.s(75));
        String r7 = r1.toString();
        com.yy.base.imageloader.g.S(this.D.l, r7, r0, r0);
        this.D.q.setVisibility(0);
        return;
    L8:
        r6 = r5.getAnchorAvatar();
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.e1, com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        super.z();
        YYSvgaImageView r0 = this.D.k;
        if (r0 == null) goto L8;
        if (r0.m() == true) goto L8;
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.D.k;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.module.recommend.v.R;
        Intrinsics.checkNotNullExpressionValue(r3, "white_note");
        r1.m(r2, r3, true);
    L8:
        if (this.E == true) goto L12;
        CircleImageView r4 = this.D.q;
        if (r4 == null) goto L12;
        r4.startAnimation(R());
    L12:
        this.D.u.setMarquee(true);
    }
}
