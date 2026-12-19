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
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BaseItemBinder.ViewHolder<TagBean> {

    @NotNull
    public static final a d = null;

    @NotNull
    private RecycleImageView b;

    @NotNull
    private YYTextView c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.e$a$a, reason: collision with other inner class name */
        public static final class C1127a extends BaseItemBinder<TagBean, e> {
            C1127a() {
            }

            public static /* synthetic */ void q(TagBean r0, View r1) {
                s(r0, r1);
            }

            private static final void s(TagBean r5, View r6) {
                Intrinsics.checkNotNullParameter(r5, "$item");
                v.r().e(com.yy.appbase.a.s.a, new w0(r5.getMId(), 4, false));
                i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "square_top_module_click").p("tag_id", r5.getMId()));
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                r((e) r1, (TagBean) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, TagBean r2) {
                r((e) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return t(r1, r2);
            }

            protected void r(@NotNull e r2, @NotNull final TagBean r3) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "item");
                super.l(r2, r3);
                r2.itemView.setOnClickListener(new d(r3));
            }

            @NotNull
            protected e t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.square_item_square_tag, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "view");
                return new e(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<TagBean, e> a() {
            return new C1127a();
        }
    }

    static {
        d = new a(null);
    }

    public e(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.iconIv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iconIv)");
        this.b = (RecycleImageView) r0;
        View r4 = r3.findViewById(R.id.nameTv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.nameTv)");
        this.c = (YYTextView) r4;
    }

    public void s(@NotNull TagBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        g.R(this.b, r4.getMImage(), R.drawable.bba_tag_cover_default);
        this.c.setText(r4.getMText());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(TagBean r1) {
        s(r1);
    }
}
