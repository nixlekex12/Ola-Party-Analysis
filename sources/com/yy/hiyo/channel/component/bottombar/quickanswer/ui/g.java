package com.yy.hiyo.channel.component.bottombar.quickanswer.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends RecyclerView.Adapter<b> {

    @NotNull
    public static final a l = null;

    @NotNull
    private static final String m = null;

    @NotNull
    private final List<String> i;
    private boolean j;

    @Nullable
    private c k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return g.s();
        }
    }

    public static final class b extends RecyclerView.a0 {

        @NotNull
        private final TextView b;

        @NotNull
        private final View c;

        public b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.tv_msg);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_msg)");
            this.b = (TextView) r0;
            View r4 = r3.findViewById(R.id.iv_msg_close);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iv_msg_close)");
            this.c = r4;
        }

        @NotNull
        public final View s() {
            return this.c;
        }

        @NotNull
        public final TextView t() {
            return this.b;
        }
    }

    static {
        l = new a(null);
        m = "_close_";
    }

    public g() {
        this.i = new ArrayList();
    }

    public static /* synthetic */ void r(String r0, g r1, int r2, View r3) {
        u(r0, r1, r2, r3);
    }

    public static final /* synthetic */ String s() {
        return m;
    }

    private static final void u(String r0, g r1, int r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$msg");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r0, m) == false) goto L8;
        c r4 = r1.k;
        if (r4 == null) goto L18;
        r4.c();
        return;
    L18:
        return;
    L8:
        if (r1.j == true) goto L10;
    L14:
        c r5 = r1.k;
        if (r5 == null) goto L22;
        r5.n(r0);
        return;
    L22:
        return;
    L10:
        if (r2 != r.o(r1.i)) goto L14;
        c r6 = r1.k;
        if (r6 == null) goto L20;
        r6.p();
        return;
    }

    private final void x(View r2, float r3, float r4) {
        ViewGroup.LayoutParams r5 = r2.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams r6 = (RecyclerView.LayoutParams) r5;
        ((ViewGroup.MarginLayoutParams) r6).leftMargin = w0.d(r3);
        ((ViewGroup.MarginLayoutParams) r6).rightMargin = w0.d(r4);
        r6.setMarginStart(w0.d(r3));
        r6.setMarginEnd(w0.d(r4));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public final void setData(@Nullable List<String> r4) {
        this.i.clear();
        boolean r0 = false;
        if (r4 != null) goto L6;
    L9:
        this.j = r0;
        notifyDataSetChanged();
        return;
    L6:
        if (r4.size() <= 6) goto L8;
        this.i.addAll(r4.subList(0, 6));
        List<String> r5 = this.i;
        String r1 = x0.k(R.string.short_title_quick_msg_more);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.short_title_quick_msg_more)");
        r5.add(r1);
        r0 = true;
        goto L9
    L8:
        this.i.addAll(r4);
        goto L9
    }

    public void t(@NotNull b r6, final int r7) {
        Intrinsics.checkNotNullParameter(r6, "holder");
        final String r0 = this.i.get(r7);
        r6.t().setText(r0);
        if (r7 != 0) goto L6;
        View r4 = r6.itemView;
        Intrinsics.checkNotNullExpressionValue(r4, "holder.itemView");
        x(r4, 10.0f, 5.0f);
    L10:
        if (Intrinsics.c(r0, m) == false) goto L12;
        r6.t().setVisibility(8);
        r6.s().setVisibility(0);
    L13:
        r6.itemView.setOnClickListener(new f(r0, this, r7));
        if (r7 == r.o(this.i)) goto L16;
    L18:
        r6.t().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        return;
    L16:
        if (this.j == false) goto L18;
        r6.t().setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_quick_msg_more_arrow, 0);
        return;
    L12:
        r6.t().setVisibility(0);
        r6.s().setVisibility(8);
        goto L13
    L6:
        if (r7 != r.o(this.i)) goto L8;
        View r5 = r6.itemView;
        Intrinsics.checkNotNullExpressionValue(r5, "holder.itemView");
        x(r5, 5.0f, 10.0f);
        goto L10
    L8:
        View r1 = r6.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "holder.itemView");
        x(r1, 5.0f, 5.0f);
        goto L10
    }

    @NotNull
    public b v(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.layout_quick_msg_list_item_channel, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "view");
        return new b(r5);
    }

    public final void w(@Nullable c r1) {
        this.k = r1;
    }
}
