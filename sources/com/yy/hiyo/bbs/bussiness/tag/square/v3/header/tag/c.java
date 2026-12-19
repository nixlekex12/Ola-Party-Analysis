package com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.b1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends BaseItemBinder.ViewHolder<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a> {

    @NotNull
    public static final a h = null;

    @NotNull
    private RecycleImageView b;

    @NotNull
    private RecycleImageView c;

    @NotNull
    private RecycleImageView d;

    @NotNull
    private RecycleImageView f;

    @NotNull
    private YYTextView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.c$a$a, reason: collision with other inner class name */
        public static final class C1126a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a, c> {
            C1126a() {
            }

            public static /* synthetic */ void q(View r0) {
                s(r0);
            }

            private static final void s(View r11) {
                v.r().e(com.yy.appbase.a.s.l, new b1(FromType.DISCOVERY_FROM, null, false, null, null, null, 62, null));
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((c) r1, (com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a r2) {
                r((c) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull c r2, @NotNull com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a r3) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "item");
                super.l(r2, r3);
                r2.itemView.setOnClickListener(new b());
            }

            @NotNull
            protected c t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.square_item_square_all_tag, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "view");
                return new c(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a, c> a() {
            return new C1126a();
        }
    }

    static {
        h = new a(null);
    }

    public c(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.iconIv1);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iconIv1)");
        this.b = (RecycleImageView) r0;
        View r1 = r3.findViewById(R.id.iconIv2);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.iconIv2)");
        this.c = (RecycleImageView) r1;
        View r2 = r3.findViewById(R.id.iconIv3);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.iconIv3)");
        this.d = (RecycleImageView) r2;
        View r4 = r3.findViewById(R.id.iconIv4);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iconIv4)");
        this.f = (RecycleImageView) r4;
        View r5 = r3.findViewById(R.id.nameTv);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.nameTv)");
        this.g = (YYTextView) r5;
    }

    public void s(@NotNull com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        int r0 = r7.a().size();
        if (r0 <= 3) goto L6;
        g.Q(this.b, r7.a().get(0));
        g.Q(this.c, r7.a().get(1));
        g.Q(this.d, r7.a().get(2));
        RecycleImageView r1 = this.f;
        String r8 = r7.a().get(3);
    L5:
        g.Q(r1, r8);
    L12:
        this.g.setText(x0.k(R.string.btn_all_tag));
        return;
    L6:
        if (r0 <= 2) goto L8;
        g.Q(this.b, r7.a().get(0));
        g.Q(this.c, r7.a().get(1));
        r1 = this.d;
        r8 = r7.a().get(2);
        goto L5
    L8:
        if (r0 <= 1) goto L10;
        g.Q(this.b, r7.a().get(0));
        r1 = this.c;
        r8 = r7.a().get(1);
        goto L5
    L10:
        if (r0 <= 0) goto L12;
        r1 = this.b;
        r8 = r7.a().get(0);
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.a r1) {
        s(r1);
    }
}
