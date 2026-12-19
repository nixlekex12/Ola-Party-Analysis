package com.yy.hiyo.user.interest.ui;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.CommonTitleBar;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GamePreferSettingWindow extends DefaultWindow {

    @NotNull
    private final a a;

    @Nullable
    private LoadingStatusLayout b;

    @Nullable
    private YYRecyclerView c;

    @Nullable
    private CommonTitleBar d;

    @Nullable
    private YYTextView f;

    @NotNull
    private me.drakeet.multitype.f g;

    @NotNull
    private Set<String> h;
    private int i;

    public interface a extends g0 {
        @NotNull
        List<com.yy.hiyo.user.interest.b> Wl();

        @NotNull
        List<com.yy.hiyo.user.interest.b> Wq();

        void closeWindow(boolean r1);

        void m0(@NotNull List<String> r1);
    }

    public final class b extends RecyclerView.l {
        final /* synthetic */ GamePreferSettingWindow a;

        public b(GamePreferSettingWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r6, @NotNull View r7, @NotNull RecyclerView r8, @NotNull RecyclerView.x r9) {
            Intrinsics.checkNotNullParameter(r6, "outRect");
            Intrinsics.checkNotNullParameter(r7, "view");
            Intrinsics.checkNotNullParameter(r8, "parent");
            Intrinsics.checkNotNullParameter(r9, "state");
            super.getItemOffsets(r6, r7, r8, r9);
            RecyclerView.m r10 = r8.getLayoutManager();
            Intrinsics.e(r10);
            int r11 = r10.getItemCount();
            int r0 = r.t(GamePreferSettingWindow.Ac(this.a).Wl());
            int r1 = r.t(GamePreferSettingWindow.Ac(this.a).Wq());
            int r12 = r8.getChildAdapterPosition(r7);
            if (r12 <= 0) goto L8;
            if (r12 >= (r0 + 1)) goto L8;
            int r13 = r12 - 1;
            int r14 = w0.d(15.0f);
        L12:
            if (r13 == (-1)) goto L33;
            if (r0 == (-1)) goto L36;
            if (r13 <= 2) goto L17;
            r6.top = GamePreferSettingWindow.Bc(this.a);
        L17:
            int r2 = r13 % 3;
            if (r2 != 0) goto L20;
            r6.left = GamePreferSettingWindow.Bc(this.a) * 2;
        L20:
            if (r2 != 1) goto L22;
            r6.left = GamePreferSettingWindow.Bc(this.a);
            r6.right = GamePreferSettingWindow.Bc(this.a);
        L22:
            if (r2 != 2) goto L24;
            r6.right = GamePreferSettingWindow.Bc(this.a) * 2;
        L24:
            int r15 = r0 % 3;
            if (r15 == 0) goto L27;
        L28:
            if (r15 != 0) goto L30;
            return;
        L30:
            if (r13 < (r0 - r15)) goto L35;
        L31:
            r6.bottom = r14;
            return;
        L35:
            return;
        L27:
            if (r13 >= (r0 - 3)) goto L31;
        L36:
            return;
        L33:
            return;
        L8:
            if (r12 < (r0 + 2)) goto L11;
            if (r12 >= r11) goto L11;
            r13 = (r12 - r0) - 2;
            r14 = w0.d(68.0f);
            r0 = r1;
        L11:
            r14 = 0;
            r13 = -1;
            r0 = -1;
            goto L12
        }
    }

    public static final class c extends BaseItemBinder<com.yy.hiyo.user.interest.b, com.yy.hiyo.user.interest.ui.a> {
        final /* synthetic */ GamePreferSettingWindow b;

        c(GamePreferSettingWindow r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.user.interest.ui.a) r1, (com.yy.hiyo.user.interest.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.user.interest.b r2) {
            q((com.yy.hiyo.user.interest.ui.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.user.interest.ui.a r3, @NotNull com.yy.hiyo.user.interest.b r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            int r0 = r3.getAdapterPosition();
            r3.u().setText(r4.c());
            if (r0 != 0) goto L7;
            r3.s().setVisibility(8);
            int r1 = r.t(GamePreferSettingWindow.Ac(this.b).Wl());
            YYTextView r5 = r3.t();
            if (r1 != 0) goto L8;
            r5.setVisibility(0);
            return;
        L8:
            r5.setVisibility(8);
            return;
        L7:
            r3.s().setVisibility(0);
            r5 = r3.t();
            goto L8
        }

        @NotNull
        protected com.yy.hiyo.user.interest.ui.a r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.layout_sub_header_game_prefer_setting, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new com.yy.hiyo.user.interest.ui.a(r5);
        }
    }

    public static final class d extends BaseItemBinder<com.yy.hiyo.user.interest.b, g> {
        final /* synthetic */ GamePreferSettingWindow b;

        d(GamePreferSettingWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(g r0, GamePreferSettingWindow r1, com.yy.hiyo.user.interest.b r2, View r3) {
            s(r0, r1, r2, r3);
        }

        private static final void s(g r1, GamePreferSettingWindow r2, com.yy.hiyo.user.interest.b r3, View r4) {
            Intrinsics.checkNotNullParameter(r1, "$holder");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$item");
            r1.s().setSelected(!r1.s().isSelected());
            r1.v().setSelected(!r1.v().isSelected());
            GamePreferSettingWindow.Fc(r2, r3.b());
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((g) r1, (com.yy.hiyo.user.interest.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.user.interest.b r2) {
            r((g) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull final g r4, @NotNull final com.yy.hiyo.user.interest.b r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            r4.s().setSelected(GamePreferSettingWindow.Ec(this.b, r5.b()));
            r4.v().setSelected(GamePreferSettingWindow.Ec(this.b, r5.b()));
            r4.u().setText(r5.c());
            com.yy.base.imageloader.g.Q(r4.t(), r5.a());
            View r0 = r4.itemView;
            final GamePreferSettingWindow r1 = this.b;
            r0.setOnClickListener(new com.yy.hiyo.user.interest.ui.e(r4, r1, r5));
        }

        @NotNull
        protected g t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_interest_label, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new g(r5);
        }
    }

    public static final class e extends GridLayoutManager.b {
        final /* synthetic */ GamePreferSettingWindow a;

        e(GamePreferSettingWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            if (GamePreferSettingWindow.Cc(this.a, r2) == false) goto L6;
            return 3;
        L6:
            return 1;
        }
    }

    public GamePreferSettingWindow(@NotNull Context r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3, "GamePreferWindow");
        this.a = r3;
        this.g = new me.drakeet.multitype.f();
        this.h = new LinkedHashSet();
        View r4 = LayoutInflater.from(r2).inflate(R.layout.window_game_prefer_setting, getBaseLayer());
        this.i = (int) (a1.f().m() * 0.027777778f);
        Intrinsics.checkNotNullExpressionValue(r4, "view");
        Kc(r4);
    }

    public static final /* synthetic */ a Ac(GamePreferSettingWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ int Bc(GamePreferSettingWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean Cc(GamePreferSettingWindow r0, int r1) {
        return r0.Oc(r1);
    }

    public static final /* synthetic */ boolean Ec(GamePreferSettingWindow r0, String r1) {
        return r0.Sc(r1);
    }

    public static final /* synthetic */ void Fc(GamePreferSettingWindow r0, String r1) {
        r0.Uc(r1);
    }

    private final void Ic() {
        this.g.v(com.yy.hiyo.user.interest.b.class).c(new me.drakeet.multitype.d[]{new c(this), new d(this)}).a(new com.yy.hiyo.user.interest.ui.d());
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 3);
        r0.t(new e(this));
        YYRecyclerView r1 = this.c;
        Intrinsics.e(r1);
        r1.addItemDecoration(new b(this));
        YYRecyclerView r2 = this.c;
        Intrinsics.e(r2);
        r2.setLayoutManager(r0);
        YYRecyclerView r3 = this.c;
        Intrinsics.e(r3);
        r3.setAdapter(this.g);
    }

    private static final int Jc(int r0, com.yy.hiyo.user.interest.b r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        return !TextUtils.isEmpty(r1.b()) ? 1 : 0;
    }

    private final void Kc(View r7) {
        this.d = (CommonTitleBar) r7.findViewById(R.id.ctv_title);
        this.b = (LoadingStatusLayout) r7.findViewById(R.id.lsl_loading);
        this.c = (YYRecyclerView) r7.findViewById(R.id.tv_labels);
        this.f = (YYTextView) r7.findViewById(R.id.tv_btn_sure);
        CommonTitleBar r0 = this.d;
        Intrinsics.e(r0);
        r0.qc(R.drawable.icon_nav_back, x0.k(R.string.title_game_prefer_setting), -1, "", 8388611);
        CommonTitleBar r8 = this.d;
        Intrinsics.e(r8);
        r8.lc(new com.yy.hiyo.user.interest.ui.b(this), null, null);
        YYTextView r9 = this.f;
        Intrinsics.e(r9);
        r9.setOnClickListener(new com.yy.hiyo.user.interest.ui.c(this));
        Ic();
    }

    private static final void Mc(GamePreferSettingWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.closeWindow(true);
    }

    private static final void Nc(GamePreferSettingWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r.t(r1.h) >= 2) goto L5;
        ToastUtils.m(r1.getContext(), R.string.toast_choose_interest_label_limit, 0);
        return;
    L5:
        a r3 = r1.a;
        if (r3 == null) goto L10;
        r3.m0(kotlin.collections.r.U0(r1.h));
        return;
    }

    private final boolean Oc(int r3) {
        List<?> r0 = this.g.s();
        Intrinsics.checkNotNullExpressionValue(r0, "mAdapter.items");
        if (r3 >= 0) goto L5;
        return false;
    L5:
        if (r3 >= r.t(r0)) goto L10;
        Object r4 = r0.get(r3);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.user.interest.InterestLabelBean");
        return TextUtils.isEmpty(((com.yy.hiyo.user.interest.b) r4).b());
    L10:
        return false;
    }

    private final boolean Sc(String r2) {
        return this.h.contains(r2);
    }

    private final void Uc(String r2) {
        if (Sc(r2) == false) goto L5;
        this.h.remove(r2);
        return;
    L5:
        this.h.add(r2);
    }

    public static /* synthetic */ void uc(GamePreferSettingWindow r0, View r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ int wc(int r0, com.yy.hiyo.user.interest.b r1) {
        return Jc(r0, r1);
    }

    public static /* synthetic */ void xc(GamePreferSettingWindow r0, View r1) {
        Nc(r0, r1);
    }

    public final void Tc(@Nullable List<com.yy.hiyo.user.interest.b> r4) {
        Iterator<T> r0 = this.a.Wl().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.user.interest.b r1 = (com.yy.hiyo.user.interest.b) r0.next();
        this.h.add(r1.b());
        goto L4
    L6:
        if (r4 == null) goto L10;
        this.g.y(r4);
        this.g.notifyDataSetChanged();
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.d;
    }

    public final void hideLoading() {
        LoadingStatusLayout r0 = this.b;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public final void showLoading() {
        LoadingStatusLayout r0 = this.b;
        if (r0 == null) goto L7;
        r0.setVisibility(0);
        return;
    }
}
