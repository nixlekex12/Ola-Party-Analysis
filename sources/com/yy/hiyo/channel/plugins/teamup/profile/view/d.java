package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.TeamUpGameData;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {

    @NotNull
    public static final a r = null;

    @Nullable
    private final String d;

    @Nullable
    private final DefaultWindow f;

    @NotNull
    private final ITeamUpGameProfileService.OpenTeamUpSource g;

    @Nullable
    private final ITeamUpGameProfileService.b h;

    @Nullable
    private YYImageView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private com.yy.framework.core.ui.l l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;

    @NotNull
    private final com.yy.hiyo.channel.plugins.teamup.profile.view.a n;

    @NotNull
    private String o;

    @Nullable
    private z p;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@Nullable String r1);

        void b(@Nullable String r1);

        void c(@Nullable String r1);
    }

    @SourceDebugExtension
    public static final class c extends RecyclerView.l {
        final /* synthetic */ YYRecyclerView a;

        c(YYRecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (this.a.getChildAdapterPosition(r3) != 0) goto L5;
            double r6 = 10.0d;
        L6:
            r2.top = w0.d((float) r6);
            return;
        L5:
            r6 = 15.0d;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.teamup.profile.view.d$d, reason: collision with other inner class name */
    public static final class C1655d implements b {
        final /* synthetic */ d a;

        C1655d(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.profile.view.d.b
        public void a(@Nullable String r2) {
            d r0 = this.a;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            d.y3(r0, r2);
            d.B3(this.a);
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.profile.view.d.b
        public void b(@Nullable String r5) {
            ITeamUpGameProfileService.b r0 = this.a.getCallback();
            if (r0 == null) goto L5;
            r0.V1(r5);
        L5:
            d.w3(this.a);
            com.yy.hiyo.channel.base.service.j r1 = d.t3(this.a);
            if (r1 == null) goto L9;
            d r2 = this.a;
            com.yy.hiyo.channel.cbase.module.teamup.a.a.o(r1.e(), r5, d.v3(r2, r1));
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.profile.view.d.b
        public void c(@Nullable String r2) {
            d r0 = this.a;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            d.y3(r0, r2);
            d.B3(this.a);
        }
    }

    public static final class e implements i {
        final /* synthetic */ d a;

        e(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.profile.view.i
        public void a() {
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a.getMDialogLinkManager();
            if (r0 == null) goto L5;
            r0.a();
        L5:
            ITeamUpGameProfileService.b r1 = this.a.getCallback();
            if (r1 == null) goto L9;
            r1.U1(d.u3(this.a));
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.profile.view.i
        public void onEdit() {
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a.getMDialogLinkManager();
            if (r0 == null) goto L5;
            r0.a();
        L5:
            d.w3(this.a);
            ITeamUpGameProfileService.b r1 = this.a.getCallback();
            if (r1 == null) goto L9;
            r1.T1(d.u3(this.a));
            return;
        }
    }

    public static final class f extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ d a;

        f(d r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            d.z3(this.a, null);
            ITeamUpGameProfileService.b r3 = this.a.getCallback();
            if (r3 == null) goto L6;
            r3.onHide();
            return;
        }
    }

    static {
        r = new a(null);
    }

    public d(@Nullable String r2, @NotNull Context r3, @Nullable DefaultWindow r4, @NotNull ITeamUpGameProfileService.OpenTeamUpSource r5, @Nullable ITeamUpGameProfileService.b r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "type");
        super(r3);
        this.d = r2;
        this.f = r4;
        this.g = r5;
        this.h = r6;
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.n = new com.yy.hiyo.channel.plugins.teamup.profile.view.a(r5);
        this.o = "";
        View.inflate(r3, R.layout.layout_game_card_list_panel, this);
        N3();
    }

    public static final /* synthetic */ void B3(d r0) {
        r0.O3();
    }

    private final void C3() {
        com.yy.base.logger.m.l("GameCardListPanel", "bindObserver", new Object[0]);
        this.m.d(((m1) ServiceManagerProxy.getService(m1.class)).a());
    }

    private final String D3(com.yy.hiyo.channel.base.service.j r2) {
        String r3 = r2.R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.pluginService.cu…                .pluginId");
        return r3;
    }

    private final String H3(com.yy.hiyo.channel.base.service.j r1) {
        return String.valueOf(r1.t3().d4());
    }

    private final void J3() {
        com.yy.base.logger.m.l("GameCardListPanel", "hidePanel", new Object[0]);
        if (this.l == null) goto L10;
        DefaultWindow r0 = this.f;
        if (r0 == null) goto L9;
        com.yy.framework.core.ui.e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(this.l, true);
    L9:
        this.l = null;
    L10:
        Q3();
    }

    private final void K3() {
        YYImageView r0 = this.i;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new com.yy.hiyo.channel.plugins.teamup.profile.view.b(this));
    L5:
        YYTextView r1 = this.j;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new com.yy.hiyo.channel.plugins.teamup.profile.view.c(this));
        return;
    }

    private static final void L3(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.J3();
    }

    private static final void M3(d r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ITeamUpGameProfileService.b r5 = r3.h;
        if (r5 == null) goto L5;
        r5.S1();
    L5:
        com.yy.hiyo.channel.base.service.j r6 = r3.getChannel();
        if (r6 == null) goto L8;
        com.yy.hiyo.channel.cbase.module.teamup.a.a.i(r6.e(), r3.D3(r6), r3.H3(r6));
    L8:
        r3.J3();
    }

    private final void N3() {
        this.i = (YYImageView) findViewById(R.id.iv_closed);
        this.j = (YYTextView) findViewById(R.id.btn_add_game);
        this.k = (YYTextView) findViewById(R.id.title_count);
        FontUtils.d(this.j, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
    }

    private final void O3() {
        if (this.p != null) goto L5;
        this.p = new z(new e(this));
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.q;
        if (r0 == null) goto L9;
        r0.a();
    L9:
        if (this.q != null) goto L11;
        this.q = new com.yy.framework.core.ui.dialog.frame.h(getContext());
    L11:
        com.yy.framework.core.ui.dialog.frame.h r1 = this.q;
        if (r1 == null) goto L15;
        r1.x(this.p);
        return;
    }

    private final void Q3() {
        com.yy.base.logger.m.l("GameCardListPanel", "unBindObserver", new Object[0]);
        this.m.a();
    }

    private final com.yy.hiyo.channel.base.service.j getChannel() {
        return ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.d);
    }

    public static /* synthetic */ void r3(d r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void s3(d r0, View r1) {
        M3(r0, r1);
    }

    private final void setGameData(List<TeamUpGameInfoBean> r7) {
        YYRecyclerView r0 = (YYRecyclerView) findViewById(R.id.rv_list);
        com.yy.base.logger.m.l("GameCardListPanel", "setGameData", new Object[0]);
        if (r0 != null) goto L6;
        return;
    L6:
        if ((!r7.isEmpty()) == false) goto L11;
        YYTextView r2 = this.k;
        if (r2 == null) goto L16;
        String r4 = " (" + r7.size() + ')';
    L15:
        r2.setText(r4);
    L16:
        r0.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        if (r0.getItemDecorationCount() != 0) goto L19;
        r0.addItemDecoration(new c(r0));
    L19:
        this.n.v(new C1655d(this));
        r0.setAdapter(this.n);
        this.n.setData(r7);
        return;
    L11:
        r2 = this.k;
        if (r2 == null) goto L16;
        r4 = "";
        goto L15
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j t3(d r0) {
        return r0.getChannel();
    }

    public static final /* synthetic */ String u3(d r0) {
        return r0.o;
    }

    public static final /* synthetic */ String v3(d r0, com.yy.hiyo.channel.base.service.j r1) {
        return r0.H3(r1);
    }

    public static final /* synthetic */ void w3(d r0) {
        r0.J3();
    }

    public static final /* synthetic */ void y3(d r0, String r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void z3(d r0, com.yy.framework.core.ui.l r1) {
        r0.l = r1;
    }

    public final void P3() {
        com.yy.base.logger.m.l("GameCardListPanel", "showPanel", new Object[0]);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.l != null) goto L5;
        com.yy.appbase.ui.panel.a r1 = new com.yy.appbase.ui.panel.a(getContext());
        this.l = r1;
        Intrinsics.e(r1);
        com.yy.framework.core.ui.l r2 = this.l;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        com.yy.framework.core.ui.l r3 = this.l;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.l r4 = this.l;
        Intrinsics.e(r4);
        r3.setHideAnim(r4.createBottomHideAnimation());
        com.yy.framework.core.ui.l r5 = this.l;
        Intrinsics.e(r5);
        r5.setListener(new f(this));
    L5:
        com.yy.framework.core.ui.l r6 = this.l;
        Intrinsics.e(r6);
        r6.setContent(this, r0);
        DefaultWindow r7 = this.f;
        if (r7 == null) goto L10;
        com.yy.framework.core.ui.e0 r8 = r7.getPanelLayer();
        if (r8 == null) goto L10;
        r8.xc(this.l, true);
    L10:
        ((m1) ServiceManagerProxy.getService(m1.class)).qg(com.yy.appbase.account.b.n(), null);
        C3();
        K3();
        com.yy.hiyo.channel.base.service.j r9 = getChannel();
        if (r9 == null) goto L14;
        com.yy.hiyo.channel.cbase.module.teamup.a.a.n(r9.e(), D3(r9), H3(r9));
        return;
    }

    @Nullable
    public final ITeamUpGameProfileService.b getCallback() {
        return this.h;
    }

    @Nullable
    public final com.yy.framework.core.ui.dialog.frame.h getMDialogLinkManager() {
        return this.q;
    }

    @NotNull
    public final ITeamUpGameProfileService.OpenTeamUpSource getType() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q3();
    }

    public final void setMDialogLinkManager(@Nullable com.yy.framework.core.ui.dialog.frame.h r1) {
        this.q = r1;
    }

    @KvoMethodAnnotation(name = "kvo_team_up_game_card_list", sourceClass = TeamUpGameData.class)
    public final void updateGameInfoValue(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("GameCardListPanel", "updateGameInfoValue", new Object[0]);
        setGameData(((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList());
    }
}
