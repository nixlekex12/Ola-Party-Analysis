package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.TeamUpCardItemList;
import com.yy.hiyo.channel.base.bean.z1;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpCardPanel implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a q = null;

    @NotNull
    private final Context a;

    @NotNull
    private final ITeamUpGameProfileService.d b;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j c;

    @Nullable
    private View d;

    @Nullable
    private Dialog f;

    @Nullable
    private YYTextView g;

    @Nullable
    private CreateTeamUpCardBtnView h;

    @Nullable
    private YYRecyclerView i;

    @Nullable
    private me.drakeet.multitype.f j;

    @NotNull
    private final m1 k;

    @NotNull
    private final kotlin.j l;
    private BottomSheetBehavior<YYConstraintLayout> m;

    @Nullable
    private YYConstraintLayout n;

    @Nullable
    private YYView o;

    @NotNull
    private final e p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BottomSheetBehavior.BottomSheetCallback {
        final /* synthetic */ TeamUpCardPanel a;

        b(TeamUpCardPanel r1) {
            this.a = r1;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(@NotNull View r1, float r2) {
            Intrinsics.checkNotNullParameter(r1, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(@NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "bottomSheet");
            if (r3 != 4) goto L8;
            Dialog r4 = TeamUpCardPanel.d(this.a);
            if (r4 == null) goto L9;
            r4.dismiss();
            return;
        L9:
            return;
        }
    }

    public static final class c extends BaseItemBinder<z1, TeamUpCardItemHolder> {
        final /* synthetic */ TeamUpCardPanel b;

        c(TeamUpCardPanel r1) {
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
            View r6 = k(r4, r5, R.layout.item_panel_team_up_card_layout);
            Intrinsics.checkNotNullExpressionValue(r6, "createItemView(inflater,…anel_team_up_card_layout)");
            return new TeamUpCardItemHolder(r6, TeamUpCardPanel.e(this.b), this.b.g(), true);
        }
    }

    public static final class d extends RecyclerView.l {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.set(0, 0, 0, w0.d(15.0f));
        }
    }

    public static final class e implements ITeamUpGameProfileService.d {
        final /* synthetic */ TeamUpCardPanel a;

        e(TeamUpCardPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
        public void Fa(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "title");
            Intrinsics.checkNotNullParameter(r3, "gid");
            Intrinsics.checkNotNullParameter(r4, "id");
            this.a.f().Fa(r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
        public void Nb(long r2) {
            this.a.f().Nb(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
        public void T6(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.a.f().T6(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
        public void q7() {
            this.a.f().q7();
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
        public void u3() {
            Dialog r0 = TeamUpCardPanel.d(this.a);
            if (r0 == null) goto L6;
            r0.dismiss();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
        public void v3(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.a.f().v3(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.d
        public void we(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.a.f().we(r2);
        }
    }

    static {
        q = new a(null);
    }

    public TeamUpCardPanel(@NotNull Context r2, @NotNull ITeamUpGameProfileService.d r3, @NotNull com.yy.hiyo.channel.base.service.j r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "channel");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        com.hgrouter.service.b r5 = ServiceManagerProxy.getService(m1.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getService(ITeamUpGameService::class.java)");
        this.k = (m1) r5;
        this.l = kotlin.k.b(new TeamUpCardPanel$mBinder$2(this));
        this.p = new e(this);
    }

    public static /* synthetic */ void a(Dialog r0, int r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void b(TeamUpCardPanel r0, DialogInterface r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void c(TeamUpCardPanel r0, View r1) {
        o(r0, r1);
    }

    public static final /* synthetic */ Dialog d(TeamUpCardPanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ e e(TeamUpCardPanel r0) {
        return r0.p;
    }

    private final com.yy.base.event.kvo.helper.a h() {
        return (com.yy.base.event.kvo.helper.a) this.l.getValue();
    }

    private final void i(final Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        View r1 = r0.getDecorView();
    L6:
        if (r1 == null) goto L9;
        r1.setSystemUiVisibility(2050);
    L9:
        Window r2 = r3.getWindow();
        if (r2 == null) goto L15;
        View r4 = r2.getDecorView();
        if (r4 == null) goto L16;
        r4.setOnSystemUiVisibilityChangeListener(new k(r3));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void j(Dialog r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Window r2 = r0.getWindow();
        if (r2 == null) goto L5;
        View r3 = r2.getDecorView();
    L6:
        if (r3 == null) goto L10;
        r3.setSystemUiVisibility(4354);
        return;
    L10:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void k() {
        com.yy.base.logger.m.l("TeamUpCardPanel", "hidePanel", new Object[0]);
        h().a();
    }

    private static final void l(TeamUpCardPanel r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.k();
    }

    private final void m() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.j = r0;
        r0.w(z1.class, new c(this));
        YYRecyclerView r1 = this.i;
        if (r1 == null) goto L6;
        r1.setLayoutManager(new LinearLayoutManager(this.a, 1, false));
    L6:
        YYRecyclerView r2 = this.i;
        if (r2 == null) goto L9;
        r2.addItemDecoration(new d());
    L9:
        YYRecyclerView r3 = this.i;
        if (r3 == null) goto L14;
        r3.setAdapter(this.j);
        return;
    }

    private final void n() {
        com.yy.base.logger.m.l("TeamUpCardPanel", "initData", new Object[0]);
        TeamUpCardItemList r1 = this.k.a().getTeamUpCardMap().get(this.c.e());
        if (r1 == null) goto L7;
        com.yy.base.event.kvo.list.a<z1> r2 = r1.getGameInfoList();
        if (r2 == null) goto L7;
        int r3 = r2.size();
    L8:
        YYTextView r4 = this.g;
        if (r4 == null) goto L12;
        r4.setText(x0.l(R.string.title_team_up_card_list, new Object[]{Integer.valueOf(r3)}));
    L12:
        m();
        m1 r0 = this.k;
        String r5 = this.c.e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        TeamUpCardItemList r6 = r0.wq(r5);
        t();
        h().d(r6);
        YYView r7 = this.o;
        if (r7 == null) goto L15;
        r7.setOnClickListener(new l(this));
    L15:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.y0(this.c.e(), r6.getSourceInfoList().size());
        return;
    L7:
        r3 = 0;
        goto L8
    }

    private static final void o(TeamUpCardPanel r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("TeamUpCardPanel", "outsideView onCLick", new Object[0]);
        BottomSheetBehavior<YYConstraintLayout> r4 = r2.m;
        if (r4 != null) goto L5;
        Intrinsics.x("bottomSheetBehavior");
        r4 = null;
    L5:
        r4.setState(4);
    }

    private final void p() {
        com.yy.base.logger.m.l("TeamUpCardPanel", "initView", new Object[0]);
        View r0 = this.d;
        YYView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tvTeamTip);
    L6:
        this.g = r2;
        View r3 = this.d;
        if (r3 == null) goto L9;
        CreateTeamUpCardBtnView r4 = (CreateTeamUpCardBtnView) r3.findViewById(R.id.noEmptyCreateBtn);
    L10:
        this.h = r4;
        View r5 = this.d;
        if (r5 == null) goto L13;
        YYRecyclerView r6 = (YYRecyclerView) r5.findViewById(R.id.cardListRv);
    L14:
        this.i = r6;
        View r7 = this.d;
        if (r7 == null) goto L17;
        r1 = (YYView) r7.findViewById(R.id.outsideView);
    L17:
        this.o = r1;
        return;
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void q(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -1;
        Window r2 = r3.getWindow();
        Intrinsics.e(r2);
        r2.setAttributes(r1);
    L8:
        Window r4 = r3.getWindow();
        if (r4 == null) goto L11;
        r4.clearFlags(131072);
    L11:
        Window r5 = r3.getWindow();
        if (r5 == null) goto L15;
        r5.setSoftInputMode(4);
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void t() {
        m1 r0 = this.k;
        String r1 = this.c.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        TeamUpCardItemList r2 = r0.wq(r1);
        me.drakeet.multitype.f r3 = this.j;
        if (r3 == null) goto L6;
        r3.y(r2.getGameInfoList());
    L6:
        me.drakeet.multitype.f r4 = this.j;
        if (r4 == null) goto L10;
        r4.notifyDataSetChanged();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final ITeamUpGameProfileService.d f() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.j g() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.a1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r5) {
        this.f = r5;
        if (r5 == null) goto L13;
        q(r5);
        BottomSheetBehavior<YYConstraintLayout> r2 = null;
        View r0 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_teamup_card_list_dialog, null);
        this.d = r0;
        Intrinsics.e(r0);
        YYConstraintLayout r1 = (YYConstraintLayout) r0.findViewById(R.id.panel_bg);
        this.n = r1;
        Intrinsics.e(r1);
        BottomSheetBehavior<YYConstraintLayout> r3 = BottomSheetBehavior.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(dragLayout!!)");
        this.m = r3;
        if (r3 != null) goto L7;
        Intrinsics.x("bottomSheetBehavior");
        r3 = null;
    L7:
        r3.setState(3);
        BottomSheetBehavior<YYConstraintLayout> r4 = this.m;
        if (r4 != null) goto L10;
        Intrinsics.x("bottomSheetBehavior");
    L11:
        r2.setBottomSheetCallback(new b(this));
        View r6 = this.d;
        Intrinsics.e(r6);
        r5.setContentView(r6);
        p();
        r5.setOnDismissListener(new j(this));
        i(r5);
        return;
    L10:
        r2 = r4;
        goto L11
    }

    @KvoMethodAnnotation(name = "kvo_team_up_card_list", sourceClass = TeamUpCardItemList.class)
    public final void onTeamUpCardsChange(@Nullable com.yy.base.event.kvo.b r1) {
        if (r1 == null) goto L5;
        t();
        return;
    }

    public final void r(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        CreateTeamUpCardBtnView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setCreateListener(r2);
        return;
    }

    public final void s() {
        if (this.f == null) goto L5;
        n();
    L5:
        Dialog r0 = this.f;
        if (r0 == null) goto L9;
        r0.show();
        return;
    }
}
