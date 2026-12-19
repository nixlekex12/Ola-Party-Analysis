package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CoinGradeMultipleView extends YYLinearLayout {

    @NotNull
    public static final a i = null;

    @Nullable
    private YYRecyclerView a;

    @Nullable
    private YYTextView b;

    @NotNull
    private List<String> c;

    @NotNull
    private Set<String> d;
    private int f;

    @Nullable
    private com.yy.hiyo.coins.gamecoins.interfaces.c g;

    @NotNull
    private final m h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b extends BaseItemBinder.ViewHolder<String> {

        @NotNull
        private final YYTextView b;

        public b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            View r3 = r2.findViewById(R.id.tv_multiple);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_multiple)");
            this.b = (YYTextView) r3;
        }

        @NotNull
        public final YYTextView s() {
            return this.b;
        }
    }

    public static final class c extends RecyclerView.l {
        final /* synthetic */ CoinGradeMultipleView a;

        c(CoinGradeMultipleView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (CoinGradeMultipleView.A(this.a).size() != 3) goto L10;
            float r7 = 10.0f;
            if (r6 == 0) goto L8;
            if (r6 != 2) goto L18;
        L14:
            r2.left = -com.scwang.smartrefresh.layout.util.b.b(r7);
            return;
        L18:
            return;
        L8:
            r2.right = -com.scwang.smartrefresh.layout.util.b.b(r7);
            return;
        L10:
            if (CoinGradeMultipleView.A(this.a).size() != 2) goto L17;
            r7 = 5.0f;
            if (r6 != 0) goto L14;
        }
    }

    public static final class d extends BaseItemBinder<String, b> {
        final /* synthetic */ CoinGradeMultipleView b;

        d(CoinGradeMultipleView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(CoinGradeMultipleView r0, String r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(CoinGradeMultipleView r1, String r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$item");
            com.yy.hiyo.coins.gamecoins.interfaces.c r4 = r1.getCallback();
            if (r4 == null) goto L5;
            r4.d(p1.V(r2));
        L5:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "dou_but_click").p("multiples", r2));
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((b) r1, (String) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, String r2) {
            r((b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull b r6, @NotNull final String r7) {
            Intrinsics.checkNotNullParameter(r6, "holder");
            Intrinsics.checkNotNullParameter(r7, "item");
            super.l(r6, r7);
            YYTextView r0 = r6.s();
            d0 r1 = d0.a;
            String r2 = x0.k(R.string.btn_coin_grade_multiple);
            Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.btn_coin_grade_multiple)");
            String r3 = String.format(r2, Arrays.copyOf(new Object[]{r7}, 1));
            Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
            r0.setText(r3);
            if (CoinGradeMultipleView.z(this.b).contains(r7) == false) goto L5;
            r6.itemView.setEnabled(true);
            r6.s().setTextColor(x0.b(R.color.color_782100));
            View r4 = r6.itemView;
            int r5 = R.drawable.bg_coin_grade_multiple;
        L6:
            r4.setBackgroundResource(r5);
            View r8 = r6.itemView;
            final CoinGradeMultipleView r9 = this.b;
            r8.setOnClickListener(new n(r9, r7));
            return;
        L5:
            r6.itemView.setEnabled(false);
            r6.s().setTextColor(x0.b(R.color.color_333333));
            r4 = r6.itemView;
            r5 = R.drawable.bg_coin_grade_multiple_grey;
            goto L6
        }

        @NotNull
        protected b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_coin_grade_multiple, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new b(r5);
        }
    }

    static {
        i = new a(null);
    }

    public CoinGradeMultipleView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public CoinGradeMultipleView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.c = new ArrayList();
        this.d = new LinkedHashSet();
        this.h = new m(this);
        initView();
    }

    public static final /* synthetic */ List A(CoinGradeMultipleView r0) {
        return r0.c;
    }

    public static final /* synthetic */ YYTextView B(CoinGradeMultipleView r0) {
        return r0.b;
    }

    public static final /* synthetic */ void C(CoinGradeMultipleView r0, int r1) {
        r0.f = r1;
    }

    private final void D(int r6, long r7) {
        this.d.clear();
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        String r1 = (String) r0.next();
        if ((p1.V(r1) * r6) > r7) goto L4;
        this.d.add(r1);
        goto L4
    L8:
        YYRecyclerView r8 = this.a;
        if (r8 == null) goto L19;
        RecyclerView.Adapter r9 = r8.getAdapter();
        if (r9 == null) goto L20;
        r9.notifyDataSetChanged();
        return;
    L20:
        return;
    }

    private static final void E(CoinGradeMultipleView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.H(0, 0, 0);
        com.yy.hiyo.coins.gamecoins.interfaces.c r4 = r2.g;
        if (r4 == null) goto L6;
        r4.d(1);
        return;
    }

    private final void F() {
        com.yy.hiyo.coins.gamecoins.interfaces.c r0 = this.g;
        if (r0 == null) goto L7;
        CoinGradeInfo r1 = r0.a();
        if (r1 == null) goto L7;
        List<Integer> r2 = r1.getMagnifications();
    L9:
        if (com.yy.base.utils.r.f(r2) == true) goto L21;
        this.c.clear();
        Intrinsics.e(r2);
        Iterator<T> r3 = r2.iterator();
    L12:
        if (r3.hasNext() == false) goto L14;
        int r4 = ((Number) r3.next()).intValue();
        this.c.add(String.valueOf(r4));
        goto L12
    L14:
        YYRecyclerView r5 = this.a;
        if (r5 == null) goto L22;
        RecyclerView.Adapter r6 = r5.getAdapter();
        if (r6 == null) goto L23;
        r6.notifyDataSetChanged();
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L7:
        r2 = null;
        goto L9
    }

    private static final void J(CoinGradeMultipleView r1, int r2, long r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.F();
        r1.D(r2, r3);
    }

    private final int getMultipleCountDownTime() {
        if (d1.g("key_gamecoins_double_show_guide", true) == false) goto L6;
        return 5;
    L6:
        return 3;
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_coin_grade_multiple, this);
        this.a = (YYRecyclerView) findViewById(R.id.rv_multiples);
        this.b = (YYTextView) findViewById(R.id.tv_countdown);
        YYRecyclerView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setLayoutManager(new LinearLayoutManager(getContext(), 0, e0.i()));
    L6:
        YYRecyclerView r1 = this.a;
        if (r1 == null) goto L9;
        r1.addItemDecoration(new c(this));
    L9:
        YYRecyclerView r2 = this.a;
        if (r2 == null) goto L13;
        me.drakeet.multitype.f r3 = new me.drakeet.multitype.f();
        r3.w(String.class, new d(this));
        r3.y(this.c);
        r2.setAdapter(r3);
    L13:
        YYTextView r4 = this.b;
        if (r4 == null) goto L17;
        r4.setOnClickListener(new k(this));
        return;
    }

    public static /* synthetic */ void r(CoinGradeMultipleView r0, int r1, long r2) {
        J(r0, r1, r2);
    }

    public static /* synthetic */ void s(CoinGradeMultipleView r0, View r1) {
        E(r0, r1);
    }

    public static final /* synthetic */ int u(CoinGradeMultipleView r0) {
        return r0.f;
    }

    public static final /* synthetic */ Set z(CoinGradeMultipleView r0) {
        return r0.d;
    }

    public final void H(final int r2, final long r3, int r5) {
        if (r5 != 0) goto L4;
    L11:
        this.f = 0;
        com.yy.weight.extensions.k.E(this);
        com.yy.base.taskexecutor.u.Y(this.h);
        return;
    L4:
        if (r5 != 1) goto L6;
        com.yy.base.taskexecutor.u.W(new l(this, r2, r3));
        this.f = getMultipleCountDownTime();
        com.yy.weight.extensions.k.Y(this);
        com.yy.base.taskexecutor.u.W(this.h);
        return;
    L6:
        if (r5 == 2) goto L11;
        if (r5 == 3) goto L11;
    }

    @Nullable
    public final com.yy.hiyo.coins.gamecoins.interfaces.c getCallback() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCallback(@Nullable com.yy.hiyo.coins.gamecoins.interfaces.c r1) {
        this.g = r1;
    }
}
