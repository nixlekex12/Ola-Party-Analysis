package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.image.RoundConerImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class s extends d<com.yy.hiyo.channel.module.recommend.base.bean.g> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.g f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.s$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1479a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.g, s> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1479a(com.yy.appbase.common.event.c r1) {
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
            protected s q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.g r8 = com.yy.hiyo.channel.module.recommend.databinding.g.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                s r9 = new s(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.g.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.g, s> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1479a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public s(@NotNull com.yy.hiyo.channel.module.recommend.databinding.g r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r3;
    }

    private static final void A(s r1, com.yy.hiyo.channel.module.recommend.base.bean.g r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$familyEntrance");
        com.yy.appbase.common.event.b r4 = r1.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.f(r2), null, 2, null);
        return;
    }

    public static /* synthetic */ void x(s r0, com.yy.hiyo.channel.module.recommend.base.bean.g r1, View r2) {
        A(r0, r1, r2);
    }

    private final RoundConerImageView y(Context r2) {
        RoundConerImageView r0 = new RoundConerImageView(r2);
        r0.setBorderColor(-1);
        r0.setBorderWidth(com.yy.base.utils.w0.d(1.5f));
        r0.setRoundConerRadius(com.yy.base.utils.w0.d(4.0f));
        return r0;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.channel.module.recommend.base.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
    }

    public void z(@NotNull final com.yy.hiyo.channel.module.recommend.base.bean.g r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        YYTextView r0 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleView");
        com.yy.weight.extensions.k.D(r0, FontUtils.FontType.HagoTitle);
        YYTextView r1 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.descriptionView");
        com.yy.weight.extensions.k.D(r1, FontUtils.FontType.HagoNumber);
        this.f.b.removeAllViews();
        List<com.yy.appbase.recommend.bean.c> r2 = r8.a();
        int r3 = 0;
        if (r2.size() <= 3) goto L5;
        r2 = r2.subList(0, 3);
    L5:
        Iterator<T> r4 = r2.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        Object r5 = r4.next();
        int r6 = r3 + 1;
        if (r3 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        Context r7 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.context");
        RoundConerImageView r9 = y(r7);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(com.yy.base.utils.w0.d(35.0f), com.yy.base.utils.w0.d(35.0f));
        r10.gravity = 16;
        float r11 = 6;
        r10.setMarginStart(com.yy.base.utils.w0.d(r11));
        r10.setMarginEnd(com.yy.base.utils.w0.d(r11));
        this.f.b.addView(r9, r10);
        com.yy.base.imageloader.g.R(r9, ((com.yy.appbase.recommend.bean.c) r5).getOwnerAvatar() + com.yy.base.utils.x1.s(75), R.drawable.icon_default_photo);
        r3 = r6;
        goto L7
    L12:
        this.itemView.setOnClickListener(new r(this, r8));
    }
}
