package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f0 extends BaseAnimatableVH<com.yy.appbase.recommend.bean.g> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.l1 h;

    @NotNull
    private final String i;

    @NotNull
    private final ArrayList<RecycleImageView> j;

    @NotNull
    private final ArrayList<String> k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.f0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1515a extends BaseItemBinder<com.yy.appbase.recommend.bean.g, f0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1515a(com.yy.appbase.common.event.c r1) {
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
            protected f0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.l1 r8 = com.yy.hiyo.channel.module.recommend.databinding.l1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                f0 r9 = new f0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.l1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.g, f0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1515a(r2);
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ f0 a;

        b(f0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (this.a.x() == false) goto L6;
            this.a.C();
            return;
        }
    }

    static {
        l = new a(null);
    }

    public f0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.l1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.h = r4;
        this.i = "ChannelRoomKTVVH";
        ArrayList<RecycleImageView> r1 = new ArrayList(8);
        this.j = r1;
        this.k = new ArrayList(8);
        this.itemView.setOnClickListener(new e0(this));
        YYTextView r2 = r4.t;
        if (r2 == null) goto L5;
        com.yy.weight.extensions.k.H(r2);
    L5:
        YYTextView r3 = r4.s;
        if (r3 == null) goto L8;
        com.yy.weight.extensions.k.H(r3);
    L8:
        r1.add(r4.d);
        r1.add(r4.f);
        r1.add(r4.g);
        r1.add(r4.h);
        r1.add(r4.i);
        r1.add(r4.j);
        r1.add(r4.k);
        r1.add(r4.l);
    }

    public static /* synthetic */ void G(f0 r0, View r1) {
        H(r0, r1);
    }

    private static final void H(f0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.g r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private final void J(com.yy.appbase.recommend.bean.g r8) {
        if (r8.getCardLabelId() != 0) goto L5;
    L7:
        this.h.s.setVisibility(8);
        this.h.q.setVisibility(8);
        return;
    L5:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L7;
        this.h.s.setVisibility(0);
        this.h.s.setText(r8.getCardLabelMsg());
        this.h.q.setVisibility(0);
        String r1 = ChannelLabelBox.a.g(r8.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.h.q, CommonExtensionsKt.C(r1, 10, 0, false, 6, null));
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        YYSvgaImageView r0 = this.h.n;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    public void I(@NotNull com.yy.appbase.recommend.bean.g r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        this.k.clear();
        this.k.addAll(r11.getGirlsOnSeatAvatar());
        this.k.addAll(r11.getBoysOnSeatAvatar());
        StringBuilder r0 = new StringBuilder();
        boolean r2 = true;
        int r3 = 0;
        if (r11.getAnchorAvatar().length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        String r4 = r11.getOwnerAvatar();
    L9:
        r0.append(r4);
        r0.append(x1.s(75));
        com.yy.base.imageloader.g.S(this.h.c, r0.toString(), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a((int) r11.getOwnerGender()));
        Iterator<T> r5 = this.j.iterator();
        int r6 = 0;
    L11:
        if (r5.hasNext() == false) goto L20;
        Object r7 = r5.next();
        int r8 = r6 + 1;
        if (r6 >= 0) goto L15;
        kotlin.collections.r.v();
    L15:
        RecycleImageView r9 = (RecycleImageView) r7;
        String r10 = (String) kotlin.collections.r.k0(this.k, r6);
        if (p1.G(r10) == false) goto L18;
        r9.setVisibility(0);
        com.yy.base.imageloader.g.S(r9, r10 + x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(0));
    L19:
        r6 = r8;
        goto L11
    L18:
        r9.setVisibility(8);
        goto L19
    L20:
        this.h.r.setText(r11.getName());
        this.h.u.setText(r11.getSong());
        YYTextView r12 = this.h.u;
        if (r11.getSong().length() == 0) goto L24;
        r2 = false;
    L24:
        if (r2 == false) goto L26;
        r3 = 8;
    L26:
        r12.setVisibility(r3);
        this.h.t.setText(String.valueOf(r11.getPlayerNum()));
        this.h.n.setCallback(new b(this));
        J(r11);
        return;
    L8:
        r4 = r11.getAnchorAvatar();
        goto L9
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        I((com.yy.appbase.recommend.bean.g) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        String r2 = ChannelLabelBox.a.g(getData().getLabel());
        com.yy.base.logger.m.l(this.i, "loadLabel newLabel: " + r2 + ' ' + getData().getName(), new Object[0]);
        com.yy.base.imageloader.g.R(this.h.p, CommonExtensionsKt.C(r2, 35, 0, false, 6, null), -1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        YYSvgaImageView r0 = this.h.n;
        if (r0 == null) goto L6;
        DyResLoader r1 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.module.recommend.v.R;
        Intrinsics.checkNotNullExpressionValue(r2, "white_note");
        r1.m(r0, r2, true);
        return;
    }
}
