package com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.LobbyGameData;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.TableListAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class LobbyGameWindow extends DefaultWindow {

    @NotNull
    public static final a k = null;

    @Nullable
    private final com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.a a;

    @Nullable
    private final com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final YYRecyclerView d;

    @NotNull
    private final YYConstraintLayout f;

    @NotNull
    private final YYConstraintLayout g;

    @NotNull
    private final TableListAdapter h;

    @NotNull
    private final GridLayoutManager i;

    @NotNull
    private final SimpleTitleBar j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public LobbyGameWindow(@NotNull Context r5, @Nullable com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.a r6, @Nullable com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, "lobbyGameWindow");
        this.a = r6;
        this.b = r7;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater.from(r5).inflate(R.layout.window_lobby_game_list, getBaseLayer(), true);
        View r8 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.title_bar)");
        this.j = (SimpleTitleBar) r8;
        View r9 = findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.rv_list)");
        YYRecyclerView r10 = (YYRecyclerView) r9;
        this.d = r10;
        View r0 = findViewById(R.id.bg_rank);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.bg_rank)");
        this.f = (YYConstraintLayout) r0;
        View r1 = findViewById(R.id.clCreateBtn);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.clCreateBtn)");
        this.g = (YYConstraintLayout) r1;
        TableListAdapter r2 = new TableListAdapter(r5, getDataList(), 1);
        this.h = r2;
        Bc(this);
        GridLayoutManager r3 = new GridLayoutManager(r5, 1, 1, false);
        this.i = r3;
        r10.setLayoutManager(r3);
        r10.setAdapter(r2);
        Mc();
        Fc();
        i r11 = i.a;
        if (r7 == null) goto L5;
        String r12 = r7.p3();
    L6:
        r11.d(r12, getDataList().size());
        return;
    L5:
        r12 = null;
        goto L6
    }

    public static /* synthetic */ void Ac(LobbyGameWindow r0, View r1) {
        Kc(r0, r1);
    }

    private static final void Bc(final LobbyGameWindow r2) {
        r2.h.setOnItemChildClickListener(new m(r2));
    }

    private final void Cc() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L9;
        r1.d3().a();
        this.c.d(r1.d3().a());
        return;
    L9:
        return;
    }

    private static final void Ec(LobbyGameWindow r8, BaseQuickAdapter r9, View r10, int r11) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        int r12 = r10.getId();
        if (r12 != R.id.btn_join) goto L22;
        Object r13 = r9.getItem(r11);
        if ((r13 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L39;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b r14 = (com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r13;
        boolean r15 = r14.c();
        String r4 = r14.a();
        if (r15 == true) goto L9;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r16 = r8.b;
        if (r16 == null) goto L44;
        r16.N2(r4, r14.z(), false, 2);
        return;
    L44:
        return;
    L9:
        if (com.yy.appbase.account.b.n() == r14.d()) goto L11;
    L15:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r17 = r8.b;
        if (r17 == null) goto L42;
        r17.C4(r4, r14.z(), 2);
        return;
    L42:
        return;
    L11:
        if (1 != r14.b()) goto L15;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r1 = r8.b;
        if (r1 == null) goto L40;
        r1.Y3(r14.d(), r4, r14.z(), 2, 2);
        return;
    L40:
        return;
    L39:
        return;
    L22:
        if (r12 != R.id.iv_close) goto L29;
        Object r18 = r9.getItem(r11);
        if ((r18 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L46;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r19 = r8.b;
        if (r19 == null) goto L47;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b r20 = (com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r18;
        r19.C4(r20.a(), r20.z(), 2);
        return;
    L47:
        return;
    L46:
        return;
    L29:
        if (r12 != R.id.btn_challenge) goto L49;
        Object r21 = r9.getItem(r11);
        if ((r21 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == false) goto L50;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r22 = (com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) r21;
        long r110 = r22.c();
        long r0 = com.yy.appbase.account.b.n();
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r23 = r8.b;
        if (r110 != r0) goto L36;
        if (r23 == null) goto L51;
        r23.R8(r22);
        return;
    L51:
        return;
    L36:
        if (r23 == null) goto L53;
        r23.Se(r22);
        return;
    L53:
        return;
    L50:
        return;
    }

    private final void Fc() {
        this.f.setOnClickListener(new j(this));
        this.g.setOnClickListener(new k(this));
        this.j.setNavOnClickListener(new l(this));
    }

    private static final void Ic(LobbyGameWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r4 = r2.b;
        if (r4 == null) goto L5;
        r4.V8();
    L5:
        i r5 = i.a;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r6 = r2.b;
        if (r6 == null) goto L8;
        String r7 = r6.p3();
    L9:
        r5.f(r7, "1", false);
        return;
    L8:
        r7 = null;
        goto L9
    }

    private static final void Jc(LobbyGameWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r2 = r0.b;
        if (r2 == null) goto L5;
        r2.qc();
    L5:
        com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.a r3 = r0.a;
        if (r3 == null) goto L9;
        r3.onBack();
        return;
    }

    private static final void Kc(LobbyGameWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    private final void Mc() {
        this.h.notifyDataSetChanged();
        if (getDataList().size() != 0) goto L5;
        TextView r0 = this.j.getLeftTextView();
        String r1 = x0.k(R.string.tip_lobby_game_window_title);
    L6:
        r0.setText(r1);
        return;
    L5:
        r0 = this.j.getLeftTextView();
        r1 = x0.l(R.string.tip_lobby_game_window_num_title, new Object[]{Integer.valueOf(getDataList().size())});
        goto L6
    }

    private final void Nc() {
        this.c.a();
    }

    public static /* synthetic */ void uc(LobbyGameWindow r0, View r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void wc(LobbyGameWindow r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void xc(LobbyGameWindow r0, BaseQuickAdapter r1, View r2, int r3) {
        Ec(r0, r1, r2, r3);
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.a getCallBacks() {
        return this.a;
    }

    @NotNull
    public final List<x1> getDataList() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 == null) goto L9;
        return r1.d3().a().getGameList();
    L9:
        return new ArrayList();
    L11:
        return new ArrayList();
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a getPresenter() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        Cc();
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        Nc();
    }

    @KvoMethodAnnotation(name = "kvo_lobby_game_data_list", sourceClass = LobbyGameData.class)
    public final void updatePageData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        Mc();
    }
}
