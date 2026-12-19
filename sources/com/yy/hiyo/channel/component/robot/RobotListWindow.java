package com.yy.hiyo.channel.component.robot;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.databinding.g4;
import com.yy.weight.LoadingView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RobotListWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final c a;

    @NotNull
    private final g4 b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final me.drakeet.multitype.f d;

    public static final class a extends BaseItemBinder<r, com.yy.hiyo.channel.component.robot.viewholder.a> {
        final /* synthetic */ RobotListWindow b;

        a(RobotListWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(RobotListWindow r0, r r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(RobotListWindow r0, r r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            RobotListWindow.wc(r0).jh(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.component.robot.viewholder.a) r1, (r) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, r r2) {
            r((com.yy.hiyo.channel.component.robot.viewholder.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.component.robot.viewholder.a r3, @NotNull final r r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final RobotListWindow r0 = this.b;
            r3.u(new h(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.component.robot.viewholder.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_added_robot);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout.item_added_robot)");
            return new com.yy.hiyo.channel.component.robot.viewholder.a(r5);
        }
    }

    public static final class b extends BaseItemBinder<r, com.yy.hiyo.channel.component.robot.viewholder.c> {
        final /* synthetic */ RobotListWindow b;

        public static final class a implements com.yy.hiyo.channel.component.robot.viewholder.c.a {
            final /* synthetic */ RobotListWindow a;
            final /* synthetic */ r b;

            a(RobotListWindow r1, r r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.component.robot.viewholder.c.a
            public void s1(@NotNull r r2) {
                Intrinsics.checkNotNullParameter(r2, "robotInfo");
                RobotListWindow.wc(this.a).s1(this.b);
            }
        }

        b(RobotListWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(RobotListWindow r0, r r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(RobotListWindow r0, r r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            RobotListWindow.wc(r0).jh(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.component.robot.viewholder.c) r1, (r) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, r r2) {
            r((com.yy.hiyo.channel.component.robot.viewholder.c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.component.robot.viewholder.c r3, @NotNull final r r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final RobotListWindow r0 = this.b;
            r3.u(new i(r0, r4));
            r3.y(new a(this.b, r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.component.robot.viewholder.c t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_unadded_robot);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ayout.item_unadded_robot)");
            return new com.yy.hiyo.channel.component.robot.viewholder.c(r5);
        }
    }

    public RobotListWindow(@Nullable Context r5, @NotNull c r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r6, "iPresenter");
        super(r5, r6, r7);
        this.a = r6;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        g4 r11 = g4.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…stWindowBinding::inflate)");
        this.b = r11;
        this.c = new me.drakeet.multitype.f();
        this.d = new me.drakeet.multitype.f();
        initView();
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = g4.c(r12, r8, r10);
        goto L15
    }

    private static final void Ac(RobotListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.lm();
    }

    private final void initView() {
        LoadingView r1 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mRobotListLoadingView");
        if (r1.getVisibility() == 0) goto L5;
        r1.setVisibility(0);
    L5:
        SimpleTitleBar r2 = this.b.h;
        r2.setLeftTitle(x0.k(R.string.robot_list_channel_group_window_title));
        r2.C3(R.drawable.icon_nav_back, new g(this));
        this.c.w(r.class, new a(this));
        this.b.c.setAdapter(this.c);
        this.b.c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.d.w(r.class, new b(this));
        this.b.j.setAdapter(this.d);
        this.b.j.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    public static /* synthetic */ void uc(RobotListWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static final /* synthetic */ c wc(RobotListWindow r0) {
        return r0.a;
    }

    private final void xc(boolean r5) {
        YYTextView r0 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mAddTitle");
        int r3 = r0.getVisibility();
        if (r5 == false) goto L6;
        if (r3 == 0) goto L8;
        r0.setVisibility(0);
    L8:
        YYRecyclerView r1 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mAddedRobotList");
        if (r5 == false) goto L14;
        if (r1.getVisibility() == 0) goto L17;
        r1.setVisibility(0);
        return;
    L17:
        return;
    L14:
        if (r1.getVisibility() == 8) goto L19;
        r1.setVisibility(8);
        return;
    L19:
        return;
    L6:
        if (r3 == 8) goto L8;
        r0.setVisibility(8);
        goto L8
    }

    public final void Bc(boolean r3) {
        LoadingView r0 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mRobotListLoadingView");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    public void Cc(@NotNull List<r> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        LoadingView r0 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mRobotListLoadingView");
        if (r0.getVisibility() == 8) goto L6;
        r0.setVisibility(8);
    L6:
        if ((!r4.isEmpty()) == false) goto L8;
        this.c.y(r4);
        this.c.notifyDataSetChanged();
        xc(true);
        return;
    L8:
        xc(false);
    }

    public void Ec(@NotNull List<r> r6) {
        Intrinsics.checkNotNullParameter(r6, "list");
        LoadingView r0 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mRobotListLoadingView");
        if (r0.getVisibility() == 8) goto L5;
        r0.setVisibility(8);
    L5:
        YYTextView r1 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mUnAddTitle");
        if (r1.getVisibility() == 0) goto L9;
        r1.setVisibility(0);
    L9:
        if ((!r6.isEmpty()) == false) goto L16;
        YYRecyclerView r2 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mUnAddedRobotList");
        if (r2.getVisibility() == 0) goto L13;
        r2.setVisibility(0);
    L13:
        this.d.y(r6);
        this.d.notifyDataSetChanged();
        YYLinearLayout r7 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mEmptyRobotListLayout");
        if (r7.getVisibility() == 8) goto L23;
        r7.setVisibility(8);
        return;
    L23:
        return;
    L16:
        YYRecyclerView r8 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mUnAddedRobotList");
        if (r8.getVisibility() == 8) goto L19;
        r8.setVisibility(8);
    L19:
        YYLinearLayout r9 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mEmptyRobotListLayout");
        if (r9.getVisibility() == 0) goto L25;
        r9.setVisibility(0);
        return;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
