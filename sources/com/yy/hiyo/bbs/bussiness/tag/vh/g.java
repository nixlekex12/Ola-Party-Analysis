package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends BaseVH<com.yy.hiyo.bbs.base.bean.e> {

    @NotNull
    public static final a l = null;

    @NotNull
    private CircleImageView d;

    @NotNull
    private YYTextView f;

    @NotNull
    private View g;

    @NotNull
    private RoundedImageView h;

    @NotNull
    private RoundedImageView i;

    @NotNull
    private RoundedImageView j;

    @NotNull
    private YYTextView k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.g$a$a, reason: collision with other inner class name */
        public static final class C1153a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.e, g> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1153a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((g) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((g) r1);
            }

            @NotNull
            protected g q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_bbs_discover_people, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                g r6 = new g(r5);
                r6.v(this.b);
                return r6;
            }

            protected void r(@NotNull g r8) {
                Intrinsics.checkNotNullParameter(r8, "holder");
                super.p(r8);
                com.yy.hiyo.bbs.bussiness.tag.square.g1.a.o(r8.getData().d(), r8.getData().b(), r8.getAdapterPosition() + 1, r8.getData().g());
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.e, g> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1153a(r2);
        }
    }

    static {
        l = new a(null);
    }

    public g(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.mHeader);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mHeader)");
        this.d = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.mNick);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.mNick)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.mAlbumLayout);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.mAlbumLayout)");
        this.g = r2;
        View r4 = r3.findViewById(R.id.mImageFirst);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.mImageFirst)");
        this.h = (RoundedImageView) r4;
        View r5 = r3.findViewById(R.id.mImageSecond);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.mImageSecond)");
        this.i = (RoundedImageView) r5;
        View r6 = r3.findViewById(R.id.mImageThird);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.mImageThird)");
        this.j = (RoundedImageView) r6;
        View r7 = r3.findViewById(R.id.mTagTv);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.mTagTv)");
        this.k = (YYTextView) r7;
        r3.setOnClickListener(new f(this));
    }

    public static /* synthetic */ void w(g r0, View r1) {
        x(r0, r1);
    }

    private static final void x(g r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.bbs.base.bean.e r6 = r4.getData();
        if (r6 == null) goto L9;
        com.yy.appbase.common.event.b r7 = r4.t();
        if (r7 == null) goto L7;
        com.yy.appbase.common.event.b.a.a(r7, new com.yy.hiyo.bbs.bussiness.tag.event.s(r6.g()), null, 2, null);
    L7:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.p(r6.d(), r6.b(), r6.g());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.bbs.base.bean.e) r1);
    }

    public void y(@NotNull com.yy.hiyo.bbs.base.bean.e r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.setData(r12);
        com.yy.base.imageloader.g.R(this.d, r12.c() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
        this.f.setText(r12.e());
        if (r12.a() != null) goto L5;
    L17:
        this.g.setVisibility(8);
    L18:
        int r13 = r12.f();
        if (r13 == 1) goto L25;
        if (r13 != 2) goto L22;
    L24:
        com.yy.weight.extensions.k.J(this.k);
        return;
    L22:
        if (r13 == 4) goto L24;
        com.yy.weight.extensions.k.Y(this.k);
        this.k.setText(com.yy.base.utils.x0.k(R.string.game_master));
        this.k.setBackgroundResource(R.drawable.shape_ff4a60_8_corner);
        int r14 = R.drawable.icon_discover_game;
    L26:
        this.k.setCompoundDrawablesRelativeWithIntrinsicBounds(com.yy.base.utils.x0.e(r14), null, null, null);
        return;
    L25:
        com.yy.weight.extensions.k.Y(this.k);
        this.k.setText(com.yy.base.utils.x0.k(R.string.friend));
        this.k.setBackgroundResource(R.drawable.shape_2e71ff_8_cornor);
        r14 = R.drawable.icon_discover_facebook;
        goto L26
    L5:
        if (r12.a().size() == 0) goto L17;
        this.g.setVisibility(0);
        if (r12.a().size() != 1) goto L12;
        this.h.setVisibility(0);
        this.h.o(com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f));
        this.i.setVisibility(8);
        this.j.setVisibility(8);
        RoundedImageView r0 = this.h;
        StringBuilder r4 = new StringBuilder();
        String r5 = r12.a().get(0);
    L10:
        r4.append(r5);
        r4.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.R(r0, r4.toString(), R.drawable.tag_location_default);
        goto L18
    L12:
        if (r12.a().size() != 2) goto L15;
        this.h.setVisibility(0);
        this.h.o(com.yy.base.utils.w0.d(3.0f), 0.0f, 0.0f, com.yy.base.utils.w0.d(3.0f));
        this.i.setVisibility(0);
        this.i.o(0.0f, com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), 0.0f);
        this.j.setVisibility(8);
        com.yy.base.imageloader.g.R(this.h, r12.a().get(0) + com.yy.base.utils.x1.s(75), R.drawable.tag_location_default);
        r0 = this.i;
        r4 = new StringBuilder();
        r5 = r12.a().get(1);
        goto L10
    L15:
        if (r12.a().size() < 3) goto L18;
        this.h.setVisibility(0);
        this.i.setVisibility(0);
        this.j.setVisibility(0);
        this.h.o(com.yy.base.utils.w0.d(3.0f), 0.0f, 0.0f, com.yy.base.utils.w0.d(3.0f));
        this.i.o(0.0f, 0.0f, 0.0f, 0.0f);
        this.j.o(0.0f, com.yy.base.utils.w0.d(3.0f), com.yy.base.utils.w0.d(3.0f), 0.0f);
        com.yy.base.imageloader.g.R(this.h, r12.a().get(0) + com.yy.base.utils.x1.s(75), R.drawable.tag_location_default);
        com.yy.base.imageloader.g.R(this.i, r12.a().get(1) + com.yy.base.utils.x1.s(75), R.drawable.tag_location_default);
        r0 = this.j;
        r4 = new StringBuilder();
        r5 = r12.a().get(2);
        goto L10
    }
}
