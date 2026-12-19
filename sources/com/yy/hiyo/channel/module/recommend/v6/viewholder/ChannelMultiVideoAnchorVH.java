package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.animation.Animator;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x1;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelMultiVideoAnchorVH extends BaseAnimatableVH<com.yy.appbase.recommend.bean.l> {

    @NotNull
    public static final a k = null;
    private static final String l = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.x0 h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final StyleSpan j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelMultiVideoAnchorVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1501a extends BaseItemBinder<com.yy.appbase.recommend.bean.l, ChannelMultiVideoAnchorVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1501a(com.yy.appbase.common.event.c r1) {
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
            protected ChannelMultiVideoAnchorVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.x0 r8 = com.yy.hiyo.channel.module.recommend.databinding.x0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ChannelMultiVideoAnchorVH r9 = new ChannelMultiVideoAnchorVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.x0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.l, ChannelMultiVideoAnchorVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1501a(r2);
        }
    }

    static {
        k = new a(null);
        l = x1.s(75);
    }

    public ChannelMultiVideoAnchorVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.x0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.h = r3;
        this.i = kotlin.k.b(new ChannelMultiVideoAnchorVH$animator$2(this));
        this.itemView.setOnClickListener(new p(this));
        this.j = new StyleSpan(1);
    }

    public static /* synthetic */ void G(ChannelMultiVideoAnchorVH r0, View r1) {
        H(r0, r1);
    }

    private static final void H(ChannelMultiVideoAnchorVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.l r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private final Animator I() {
        Object r0 = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-animator>(...)");
        return (Animator) r0;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        Animator r0 = I();
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        com.yy.hiyo.channel.module.recommend.databinding.x0 r1 = this.h;
        if (r1 == null) goto L8;
        YYView r2 = r1.k;
    L9:
        if (r2 == null) goto L13;
        r2.setAlpha(1.0f);
        return;
    L13:
        return;
    L8:
        r2 = null;
        goto L9
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.x0 J() {
        return this.h;
    }

    public void K(@NotNull com.yy.appbase.recommend.bean.l r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        Iterator<T> r0 = r9.getUserOnSeats().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((com.yy.appbase.recommend.bean.s) r1).g() == false) goto L4;
    L9:
        com.yy.appbase.recommend.bean.s r2 = (com.yy.appbase.recommend.bean.s) r1;
        if (r2 == null) goto L13;
        String r3 = r2.a();
        if (r3 == null) goto L13;
    L14:
        com.yy.base.imageloader.g.R(this.h.f, r3 + l, R.drawable.icon_avatar_default_male);
        if (r2 == null) goto L17;
        long r4 = r2.d();
    L18:
        long r5 = r4 / ((long) 1000);
        if (r5 <= 0) goto L21;
        this.h.m.setText(r9.getChannelOnlineCount() + ", " + r5 + "KM");
    L27:
        if (r2 == null) goto L30;
        String r6 = r2.f();
        if (r6 == null) goto L30;
    L31:
        SpannableString r7 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_multi_video_anchor, new Object[]{r6}));
        r7.setSpan(this.j, 0, r6.length(), 17);
        this.h.l.setText(r7);
        if (r2 == null) goto L34;
        long r8 = r2.e();
    L36:
        if (r8 != 1) goto L38;
        this.h.j.setImageResource(R.drawable.icon_channel_multi_video_male);
        RecycleImageView r10 = this.h.h;
        int r11 = R.drawable.bg_multivideo_anchor_male;
    L39:
        r10.setImageResource(r11);
        return;
    L38:
        this.h.j.setImageResource(R.drawable.icon_channel_multi_video_female);
        r10 = this.h.h;
        r11 = R.drawable.bg_multivideo_anchor_female;
        goto L39
    L34:
        r8 = r9.getOwnerGender();
    L30:
        r6 = r9.getOwnerNick();
        goto L31
    L21:
        YYTextView r12 = this.h.m;
        StringBuilder r13 = new StringBuilder();
        r13.append(r9.getChannelOnlineCount());
        r13.append(", ");
        com.yy.appbase.util.i0 r14 = com.yy.appbase.util.i0.a;
        if (r2 == null) goto L25;
        String r15 = r2.b();
        if (r15 == null) goto L25;
    L26:
        r13.append(r14.a(r15));
        r12.setText(r13.toString());
    L25:
        r15 = r9.getOwnerBirthday();
        goto L26
    L17:
        r4 = r9.getDistance();
    L13:
        r3 = r9.getOwnerAvatar();
        goto L14
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        K((com.yy.appbase.recommend.bean.l) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        Animator r0 = I();
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
