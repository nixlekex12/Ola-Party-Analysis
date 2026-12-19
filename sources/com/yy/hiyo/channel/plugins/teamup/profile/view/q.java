package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.TeamUpGameData;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class q implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a s = null;

    @Nullable
    private final String a;

    @Nullable
    private final ITeamUpGameProfileService.c b;

    @NotNull
    private final ITeamUpGameProfileService.OpenTeamUpSource c;

    @NotNull
    private final s d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYImageView g;

    @Nullable
    private YYTextView h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;
    private final int l;
    private final int m;

    @Nullable
    private Context n;

    @Nullable
    private View o;

    @Nullable
    private Dialog p;

    @Nullable
    private RecyclerView q;
    private int r;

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
        private final int c;
        final /* synthetic */ q d;

        b(q r1) {
            this.d = r1;
            this.a = w0.d(14.0f);
            this.b = w0.d(12.0f);
            this.c = w0.d(20.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            ViewGroup.LayoutParams r8 = r5.getLayoutParams();
            Intrinsics.f(r8, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            int r9 = ((GridLayoutManager.LayoutParams) r8).c();
            int r0 = q.h(this.d).getItemCount();
            int r10 = r6.getChildLayoutPosition(r5);
            int r11 = r0 / q.i(this.d);
            if ((r0 % q.i(this.d)) <= 0) goto L5;
            int r1 = 1;
        L7:
            if (r10 <= ((((r11 + r1) * q.i(this.d)) - q.i(this.d)) - 1)) goto L9;
            int r12 = 0;
        L10:
            if (r9 != 0) goto L14;
            int r13 = this.a;
            int r14 = this.b;
        L12:
            r4.set(r13, 0, r14, r12);
            return;
        L14:
            if (r9 != (q.i(this.d) - 1)) goto L16;
            r13 = this.b;
            r14 = this.a;
            goto L12
        L16:
            int r15 = this.b;
            r4.set(r15, 0, r15, r12);
            return;
        L9:
            r12 = this.c;
            goto L10
        L5:
            r1 = 0;
            goto L7
        }
    }

    static {
        s = new a(null);
    }

    public q(@Nullable String r2, @Nullable ITeamUpGameProfileService.c r3, @NotNull ITeamUpGameProfileService.OpenTeamUpSource r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new s();
        this.i = "";
        this.j = "";
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.l = w0.d(10.0f);
        this.m = w0.d(10.0f);
        this.r = 4;
    }

    private static final void A(q r3, GameInfo r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L5;
        String r1 = r4.gid;
    L6:
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        r3.i = r1;
        StringBuilder r2 = new StringBuilder();
        r2.append("onCLick gid:");
        if (r4 == null) goto L11;
        String r5 = r4.gid;
    L12:
        r2.append(r5);
        com.yy.base.logger.m.l("FillInTeamUpPanel", r2.toString(), new Object[0]);
        ((m1) ServiceManagerProxy.getService(m1.class)).F9(r3.i, null);
        return;
    L11:
        r5 = null;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    private static final void B(q r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        RecyclerView r0 = r1.q;
        if (r0 == null) goto L6;
        r0.smoothScrollToPosition(r1.d.t());
        return;
    }

    private final void D() {
        com.yy.base.logger.m.l("FillInTeamUpPanel", "unBindObserver", new Object[0]);
        this.k.a();
    }

    private final void E(String r4) {
        com.yy.base.logger.m.l("FillInTeamUpPanel", "updateData gid:" + r4, new Object[0]);
        this.j = r4;
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        YYTextView r0 = this.f;
        if (r0 == null) goto L10;
        r0.setText(m(r4));
        return;
    }

    private final void F() {
        WebEnvSettings r0 = new WebEnvSettings();
        boolean r1 = true;
        r0.hideTitleBar = true;
        r0.hideMinimizedRoomPanel = true;
        String r2 = this.j;
        Boolean r3 = Boolean.FALSE;
        Long r4 = Long.valueOf(com.yy.appbase.account.b.n());
        if (this.c == ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_MASTER_LIST_EDIT_PROFILE) goto L6;
        r1 = false;
    L6:
        r0.url = UriProvider.n1(r2, r3, r4, r1);
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r0);
        Dialog r5 = this.p;
        if (r5 == null) goto L9;
        r5.dismiss();
    L9:
        ITeamUpGameProfileService.c r6 = this.b;
        if (r6 == null) goto L13;
        r6.a(this.j);
        return;
    }

    public static /* synthetic */ void a(q r0, DialogInterface r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, int r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void c(q r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void d(q r0) {
        B(r0);
    }

    public static /* synthetic */ void e(q r0, GameInfo r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void f(q r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void g(q r0, View r1) {
        u(r0, r1);
    }

    public static final /* synthetic */ s h(q r0) {
        return r0.d;
    }

    public static final /* synthetic */ int i(q r0) {
        return r0.r;
    }

    private final void j() {
        com.yy.base.logger.m.l("FillInTeamUpPanel", "bindObserver", new Object[0]);
        this.k.d(((m1) ServiceManagerProxy.getService(m1.class)).a());
    }

    private final com.yy.hiyo.channel.base.service.j k() {
        return ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
    }

    private final String l(com.yy.hiyo.channel.base.service.j r2) {
        String r3 = r2.R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.pluginService.cu…ata\n            .pluginId");
        return r3;
    }

    private final String m(String r4) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        GameInfo r5 = r2.getGameInfoByGid(r4);
    L8:
        if (r5 == null) goto L10;
        r1 = r5.getGname();
    L10:
        if (r1 != null) goto L13;
        return "";
    L13:
        return r1;
    L7:
        r5 = null;
        goto L8
    }

    private final String n(com.yy.hiyo.channel.base.service.j r1) {
        return String.valueOf(r1.t3().d4());
    }

    private final void o(View r3) {
        if (r3 == null) goto L4;
        r3.requestFocus();
        com.yy.base.utils.a0.b(r3.getContext(), r3);
    L4:
        if (r3 != null) goto L11;
        Context r4 = this.n;
        if ((r4 instanceof Activity) == false) goto L12;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) r4).getCurrentFocus() != null) goto L13;
        View r5 = new View(this.n);
        q1.i(this.n).hideSoftInputFromWindow(r5.getWindowToken(), 0);
        return;
    L13:
        return;
    L12:
        return;
    }

    private final void p(final Dialog r3) {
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
        r4.setOnSystemUiVisibilityChangeListener(new p(r3));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void q(Dialog r0, int r1) {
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

    private final void r() {
        com.yy.base.logger.m.l("FillInTeamUpPanel", "hidePanel", new Object[0]);
        D();
        o(null);
        ITeamUpGameProfileService.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.onHide();
        return;
    }

    private static final void s(q r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.r();
    }

    private final void t() {
        com.yy.base.logger.m.l("FillInTeamUpPanel", "initData", new Object[0]);
        YYImageView r0 = this.g;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new j(this));
    L5:
        YYTextView r1 = this.h;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new k(this));
    L9:
        if (this.c != ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_IM) goto L14;
        YYTextView r2 = this.h;
        if (r2 == null) goto L20;
        int r3 = R.string.tip_cbase_team_up_game_panel_fill_in_confirm_and_save;
    L18:
        r2.setText(x0.k(r3));
        return;
    L20:
        return;
    L14:
        r2 = this.h;
        if (r2 == null) goto L21;
        r3 = R.string.tip_cbase_team_up_game_panel_fill_in_confirm;
        goto L18
    }

    private static final void u(q r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.p;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private static final void v(q r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.F();
        com.yy.hiyo.channel.base.service.j r5 = r3.k();
        if (r5 == null) goto L6;
        com.yy.hiyo.channel.cbase.module.teamup.a.a.l(r5.e(), r3.l(r5), r3.n(r5));
        return;
    }

    private final void w() {
        com.yy.base.logger.m.l("FillInTeamUpPanel", "initView", new Object[0]);
        View r0 = this.o;
        RecyclerView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tv_game_select);
    L6:
        this.f = r2;
        View r3 = this.o;
        if (r3 == null) goto L9;
        YYImageView r4 = (YYImageView) r3.findViewById(R.id.iv_colsed);
    L10:
        this.g = r4;
        View r5 = this.o;
        if (r5 == null) goto L13;
        YYTextView r6 = (YYTextView) r5.findViewById(R.id.btn_confirm);
    L14:
        this.h = r6;
        View r7 = this.o;
        if (r7 == null) goto L17;
        r1 = (RecyclerView) r7.findViewById(R.id.rv_list);
    L17:
        this.q = r1;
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

    private final void x(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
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

    private final boolean y(String r9, boolean r10) {
        boolean r1 = false;
        com.yy.base.logger.m.l("FillInTeamUpPanel", "setGameData gid:" + r9, new Object[0]);
        List<GameInfo> r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getCreateRoomOuterGameList();
        if (r10 == false) goto L19;
        com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r11 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList();
        ArrayList r5 = new ArrayList();
        Iterator<TeamUpGameInfoBean> r12 = r11.iterator();
    L6:
        if (r12.hasNext() == false) goto L8;
        r5.add(r12.next().getGid());
        goto L6
    L8:
        Intrinsics.checkNotNullExpressionValue(r0, "gameInfoList");
        ArrayList r13 = new ArrayList();
        Iterator r2 = r0.iterator();
    L10:
        if (r2.hasNext() == false) goto L15;
        Object r6 = r2.next();
        if ((!r5.contains(((GameInfo) r6).gid)) == false) goto L10;
        r13.add(r6);
        goto L10
    L15:
        if (r13.isEmpty() == false) goto L18;
        ToastUtils.m(com.yy.base.g.b, R.string.tip_cbase_not_new_game, 0);
        return false;
    L18:
        r0 = r13;
    L19:
        Intrinsics.checkNotNullExpressionValue(r0, "gameInfoList");
        ArrayList r14 = new ArrayList();
        Iterator r3 = r0.iterator();
    L21:
        if (r3.hasNext() == false) goto L26;
        Object r7 = r3.next();
        if (Intrinsics.c(((GameInfo) r7).gid, r9) == false) goto L21;
        r14.add(r7);
        goto L21
    L26:
        if (r14.isEmpty() == false) goto L35;
        if (r0 != null) goto L29;
    L32:
        boolean r4 = true;
    L33:
        if (r4 == true) goto L35;
        String r8 = r0.get(0).gid;
        Intrinsics.checkNotNullExpressionValue(r8, "gameInfoList[0].gid");
    L36:
        this.j = r8;
        if (r14.isEmpty() == false) goto L46;
        if (r0 != null) goto L40;
    L43:
        boolean r15 = true;
    L44:
        if (r15 == true) goto L46;
        String r16 = r0.get(0).gid;
        Intrinsics.checkNotNullExpressionValue(r16, "gameInfoList[0].gid");
    L47:
        this.i = r16;
        com.yy.base.logger.m.l("FillInTeamUpPanel", "set select gid:" + this.j, new Object[0]);
        RecyclerView r17 = this.q;
        if (r17 == null) goto L51;
        r17.setLayoutManager(new GridLayoutManager(this.n, this.r));
    L51:
        RecyclerView r18 = this.q;
        if (r18 != null) goto L54;
    L56:
        if (r1 == false) goto L60;
        RecyclerView r19 = this.q;
        if (r19 == null) goto L60;
        r19.addItemDecoration(new b(this));
    L60:
        RecyclerView r110 = this.q;
        if (r110 == null) goto L63;
        r110.setOnClickListener(new l(this));
    L63:
        RecyclerView r111 = this.q;
        if (r111 == null) goto L67;
        r111.setAdapter(this.d);
    L67:
        this.d.x(r9, r0);
        this.d.z(new m(this));
        com.yy.base.taskexecutor.u.W(new n(this));
        return true;
    L54:
        if (r18.getItemDecorationCount() != 0) goto L56;
        r1 = true;
        goto L56
    L40:
        if (r0.isEmpty() == true) goto L43;
        r15 = false;
    L46:
        r16 = r9;
        goto L47
    L29:
        if (r0.isEmpty() == true) goto L32;
        r4 = false;
    L35:
        r8 = r9;
        goto L36
    }

    private static final void z(q r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.o(r2);
    }

    public final void C(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        com.yy.base.logger.m.l("FillInTeamUpPanel", "showPanel gid:" + r4, new Object[0]);
        if (y(r4, r5) == true) goto L9;
        Dialog r6 = this.p;
        if (r6 == null) goto L15;
        r6.dismiss();
        return;
    L15:
        return;
    L9:
        if (this.p == null) goto L11;
        t();
        j();
        E(this.j);
    L11:
        com.yy.hiyo.channel.base.service.j r7 = k();
        if (r7 == null) goto L16;
        com.yy.hiyo.channel.cbase.module.teamup.a.a.m(r7.e(), l(r7), n(r7));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.L0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.p = r4;
        if (r4 == null) goto L6;
        this.n = r4.getContext();
        x(r4);
        View r0 = LayoutInflater.from(this.n).inflate(R.layout.teamup_game_classify_panel, null);
        this.o = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        w();
        r4.setOnDismissListener(new o(this));
        p(r4);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_select_team_up_game_gid", sourceClass = TeamUpGameData.class)
    public final void updatePanel(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (r4.i() == false) goto L5;
        return;
    L5:
        String r5 = (String) r4.o();
        if (r5 == null) goto L14;
        com.yy.base.logger.m.l("FillInTeamUpPanel", "updatePanel gid:" + r5 + " lastClickGid:" + this.i, new Object[0]);
        if (Intrinsics.c(r5, this.i) == true) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(r5) == true) goto L16;
        E(r5);
        return;
    L16:
        return;
    }
}
