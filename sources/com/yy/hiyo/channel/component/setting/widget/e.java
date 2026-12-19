package com.yy.hiyo.channel.component.setting.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.l2;
import com.yy.weight.extensions.k;
import com.yy.weight.rclayout.RCLinearLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e extends YYLinearLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final l2 a;
    private me.drakeet.multitype.f b;

    @NotNull
    private List<Object> c;

    @Nullable
    private com.yy.hiyo.channel.component.setting.manager.d.a d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.l {
        private final int a;
        private final int b;

        public b(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            int r7 = r5.getChildAdapterPosition(r4);
            int r8 = this.a;
            int r9 = this.b;
            int r0 = ((r9 + 1) * r8) / r9;
            int r10 = r7 % r9;
            int r11 = r10 + 1;
            r3.left = (r8 * r11) - (r10 * r0);
            r3.right = (r0 * r11) - (r8 * r11);
        }
    }

    public static final class c extends BaseItemBinder<com.yy.hiyo.channel.component.setting.data.d, com.yy.hiyo.channel.component.setting.adapter.viewholder.a> {
        final /* synthetic */ e b;

        c(e r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(e r0, View r1) {
            s(r0, r1);
        }

        private static final void s(e r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            com.yy.hiyo.channel.component.setting.manager.d.a r2 = e.u(r0);
            if (r2 == null) goto L6;
            r2.a();
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.component.setting.adapter.viewholder.a) r1, (com.yy.hiyo.channel.component.setting.data.d) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.component.setting.data.d r2) {
            r((com.yy.hiyo.channel.component.setting.adapter.viewholder.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.component.setting.adapter.viewholder.a r4, @NotNull com.yy.hiyo.channel.component.setting.data.d r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            int r6 = c(r4);
            RCLinearLayout r0 = (RCLinearLayout) r4.itemView.findViewById(R.id.rcRoot);
            if (r6 != 0) goto L5;
            r0.setTopLeftRadius(w0.d(5.0f));
            r0.setBottomLeftRadius(w0.d(5.0f));
        L5:
            me.drakeet.multitype.f r2 = e.s(this.b);
            if (r2 != null) goto L9;
            Intrinsics.x("mAdapter");
            r2 = null;
        L9:
            if (r6 != (r2.getItemCount() - 1)) goto L11;
            r0.setTopRightRadius(w0.d(5.0f));
            r0.setBottomRightRadius(w0.d(5.0f));
        L11:
            View r7 = r4.itemView;
            final e r8 = this.b;
            r7.setOnClickListener(new f(r8));
        }

        @NotNull
        protected com.yy.hiyo.channel.component.setting.adapter.viewholder.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_channel_setting_bbs_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…channel_setting_bbs_item)");
            return new com.yy.hiyo.channel.component.setting.adapter.viewholder.a(r5);
        }
    }

    static {
        f = new a(null);
    }

    public e(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l2 r6 = l2.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…ttingBbsBinding::inflate)");
        this.a = r6;
        this.c = new ArrayList();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "squre_pg_show").p("post_pg_source", "6"));
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = l2.b(r7, this);
        goto L7
    }

    private static final void A(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z();
        com.yy.hiyo.channel.component.setting.manager.d.a r2 = r0.d;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    public static /* synthetic */ void r(e r0, View r1) {
        A(r0, r1);
    }

    public static final /* synthetic */ me.drakeet.multitype.f s(e r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.manager.d.a u(e r0) {
        return r0.d;
    }

    public final void B(int r5) {
        YYLinearLayout r0 = this.a.c;
        if (r0 == null) goto L5;
        k.Y(r0);
    L5:
        YYTextView r1 = this.a.g;
        if (r1 == null) goto L8;
        k.Y(r1);
    L8:
        YYTextView r2 = this.a.g;
        if (r2 == null) goto L13;
        r2.setText(x0.l(R.string.channel_zoom_new_posts, new Object[]{Integer.valueOf(r5)}));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void initView() {
        setBackgroundColor(Color.parseColor("#ffffff"));
        setOrientation(1);
        this.a.b.setLayoutManager(new GridLayoutManager(getContext(), 4));
        this.a.b.addItemDecoration(new b(w0.d(2.0f), 4));
        this.a.b.setHasFixedSize(true);
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.b = r0;
        r0.y(this.c);
        me.drakeet.multitype.f r1 = this.b;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mAdapter");
        r1 = null;
    L5:
        r1.w(com.yy.hiyo.channel.component.setting.data.d.class, new c(this));
        YYRecyclerView r3 = this.a.b;
        me.drakeet.multitype.f r4 = this.b;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r3.setAdapter(r2);
        this.a.getRoot().setOnClickListener(new d(this));
        return;
    L8:
        r2 = r4;
        goto L9
    }

    public final void setData(@NotNull List<? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        if (r.f(r4) == true) goto L13;
        this.c.clear();
        this.c.clear();
        if (r4.size() <= 4) goto L7;
        List<Object> r0 = this.c;
        r4 = r4.subList(0, 4);
    L8:
        r0.addAll(r4);
        YYRecyclerView r5 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.imageList");
        k.Y(r5);
        me.drakeet.multitype.f r6 = this.b;
        if (r6 != null) goto L11;
        Intrinsics.x("mAdapter");
        r6 = null;
    L11:
        r6.notifyDataSetChanged();
        return;
    L7:
        r0 = this.c;
        goto L8
    }

    public final void setProfileBbsListener(@Nullable com.yy.hiyo.channel.component.setting.manager.d.a r1) {
        this.d = r1;
    }

    public final void z() {
        YYLinearLayout r0 = this.a.c;
        if (r0 == null) goto L5;
        k.E(r0);
    L5:
        YYTextView r1 = this.a.g;
        if (r1 == null) goto L9;
        k.E(r1);
        return;
    }
}
