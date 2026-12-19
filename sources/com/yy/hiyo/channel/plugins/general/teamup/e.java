package com.yy.hiyo.channel.plugins.general.teamup;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.z1;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.general.teamup.ui.CreateNoTeamUpPanelView;
import com.yy.hiyo.channel.plugins.general.teamup.ui.CreateTeamUpCardPanelView;
import com.yy.hiyo.channel.plugins.general.teamup.ui.TeamUpCardItemHolder;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends YYConstraintLayout {

    @NotNull
    public static final a k = null;

    @NotNull
    private final ITeamUpGameProfileService.d d;

    @NotNull
    private final j f;

    @Nullable
    private CreateNoTeamUpPanelView g;

    @Nullable
    private CreateTeamUpCardPanelView h;

    @Nullable
    private YYRecyclerView i;

    @Nullable
    private me.drakeet.multitype.f j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<z1, TeamUpCardItemHolder> {
        final /* synthetic */ e b;

        b(e r1) {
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
        protected TeamUpCardItemHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
            Intrinsics.checkNotNullParameter(r4, "inflater");
            Intrinsics.checkNotNullParameter(r5, "parent");
            View r6 = k(r4, r5, R.layout.item_team_up_card_layout);
            Intrinsics.checkNotNullExpressionValue(r6, "createItemView(inflater,…item_team_up_card_layout)");
            return new TeamUpCardItemHolder(r6, this.b.getCallback(), this.b.getChannel(), false);
        }
    }

    public static final class c extends RecyclerView.l {
        c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.set(w0.d(10.0f), 0, 0, 0);
        }
    }

    static {
        k = new a(null);
    }

    public e(@NotNull Context r2, @NotNull ITeamUpGameProfileService.d r3, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "channel");
        super(r2);
        this.d = r3;
        this.f = r4;
        u3();
    }

    public static /* synthetic */ void r3(e r0) {
        setCardListData$lambda$0(r0);
    }

    public static /* synthetic */ void s3(Runnable r0) {
        setCardListData$lambda$1(r0);
    }

    private static final void setCardListData$lambda$0(e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        me.drakeet.multitype.f r3 = r2.j;     // Catch: IllegalStateException -> L7
        if (r3 == null) goto L12;
        r3.notifyDataSetChanged();     // Catch: IllegalStateException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        m.d("MakeTeamUpCardPanelView", "setCardListData IllegalStateException", new Object[0]);
    }

    private static final void setCardListData$lambda$1(Runnable r1) {
        Intrinsics.checkNotNullParameter(r1, "$runnable");
    }

    private final void t3() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.j = r0;
        r0.w(z1.class, new b(this));
        YYRecyclerView r1 = this.i;
        if (r1 == null) goto L6;
        r1.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
    L6:
        YYRecyclerView r2 = this.i;
        if (r2 == null) goto L9;
        r2.addItemDecoration(new c());
    L9:
        YYRecyclerView r3 = this.i;
        if (r3 == null) goto L14;
        r3.setAdapter(this.j);
        return;
    }

    private final void u3() {
        View.inflate(getContext(), R.layout.layout_make_team_up_card_panel, this);
        setBackground(x0.e(R.drawable.bg_create_team_up_card_top));
        this.g = (CreateNoTeamUpPanelView) findViewById(R.id.bgNoTeamUp);
        this.h = (CreateTeamUpCardPanelView) findViewById(R.id.createOneBtn);
        this.i = (YYRecyclerView) findViewById(R.id.cardListRv);
        t3();
    }

    @NotNull
    public final ITeamUpGameProfileService.d getCallback() {
        return this.d;
    }

    @NotNull
    public final j getChannel() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCardListData(@NotNull List<z1> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        setCardsSize(Integer.valueOf(r4.size()));
        me.drakeet.multitype.f r0 = this.j;
        if (r0 == null) goto L6;
        r0.y(r4);
    L6:
        final Runnable r5 = new com.yy.hiyo.channel.plugins.general.teamup.c(this);
        YYRecyclerView r1 = this.i;
        boolean r2 = true;
        if (r1 != null) goto L9;
    L11:
        r2 = false;
    L12:
        if (r2 == false) goto L16;
        YYRecyclerView r3 = this.i;
        if (r3 == null) goto L18;
        r3.post(new d(r5));
        return;
    L18:
        return;
    L16:
        r5.run();
        return;
    L9:
        if (r1.isComputingLayout() != true) goto L11;
        goto L11
    }

    public final void setCardsSize(@Nullable Integer r4) {
        if (r4 != null) goto L5;
    L24:
        CreateNoTeamUpPanelView r5 = this.g;
        if (r5 == null) goto L28;
        r5.setVisibility(0);
    L28:
        setCreateOneBtnVisible(false);
        YYRecyclerView r6 = this.i;
        if (r6 == null) goto L36;
        r6.setVisibility(8);
        return;
    L36:
        return;
    L5:
        if (r4.intValue() == 0) goto L24;
        if (r4.intValue() != 1) goto L16;
        CreateNoTeamUpPanelView r7 = this.g;
        if (r7 == null) goto L13;
        r7.setVisibility(8);
    L13:
        setCreateOneBtnVisible(true);
        YYRecyclerView r8 = this.i;
        if (r8 == null) goto L34;
    L23:
        r8.setVisibility(0);
        return;
    L34:
        return;
    L16:
        CreateNoTeamUpPanelView r9 = this.g;
        if (r9 == null) goto L20;
        r9.setVisibility(8);
    L20:
        setCreateOneBtnVisible(false);
        r8 = this.i;
        if (r8 != null) goto L23;
    }

    public final void setCreateListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        CreateNoTeamUpPanelView r0 = this.g;
        if (r0 == null) goto L5;
        r0.setCreateListener(r2);
    L5:
        CreateTeamUpCardPanelView r1 = this.h;
        if (r1 == null) goto L9;
        r1.setCreateListener(r2);
        return;
    }

    public final void setCreateOneBtnVisible(boolean r10) {
        CreateTeamUpCardPanelView r0 = this.h;
        ViewParent r1 = null;
        if (r0 == null) goto L5;
        ViewParent r2 = r0.getParent();
    L7:
        if ((r2 instanceof YYConstraintLayout) == false) goto L29;
        androidx.constraintlayout.widget.b r3 = new androidx.constraintlayout.widget.b();
        CreateTeamUpCardPanelView r4 = this.h;
        if (r4 == null) goto L11;
        ViewParent r5 = r4.getParent();
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYConstraintLayout");
        r3.l((YYConstraintLayout) r5);
        r3.j(R.id.createOneBtn, 6);
        if (r10 == false) goto L19;
        CreateTeamUpCardPanelView r11 = this.h;
        if (r11 == null) goto L18;
        r11.setVisibility(0);
    L18:
        int r6 = R.id.createOneBtn;
        int r7 = 6;
        int r8 = 0;
        int r9 = 6;
        float r12 = 230.0f;
    L24:
        r3.o(r6, r7, r8, r9, w0.d(r12));
        CreateTeamUpCardPanelView r13 = this.h;
        if (r13 == null) goto L27;
        r1 = r13.getParent();
    L27:
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYConstraintLayout");
        r3.d((YYConstraintLayout) r1);
        return;
    L19:
        CreateTeamUpCardPanelView r14 = this.h;
        if (r14 == null) goto L23;
        r14.setVisibility(8);
    L23:
        r6 = R.id.createOneBtn;
        r7 = 6;
        r8 = 0;
        r9 = 7;
        r12 = 0.0f;
        goto L24
    L11:
        r5 = null;
        goto L12
    L29:
        return;
    L5:
        r2 = null;
        goto L7
    }
}
