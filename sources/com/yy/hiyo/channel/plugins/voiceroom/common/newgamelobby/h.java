package com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby;

import android.content.Context;
import android.os.Message;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.TableListAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h extends YYConstraintLayout implements com.yy.appbase.basecontract.b {

    @NotNull
    public static final a p = null;

    @NotNull
    private final List<x1> d;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a f;

    @NotNull
    private final TableListAdapter g;

    @NotNull
    private final YYRecyclerView h;

    @NotNull
    private final GridLayoutManager i;

    @NotNull
    private final View j;

    @NotNull
    private final MoreBtnView k;

    @NotNull
    private final View l;

    @NotNull
    private final View m;

    @NotNull
    private final CreateGameGroupView n;

    @NotNull
    private final List<x1> o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull Context r9, @NotNull List<? extends x1> r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "dataList");
        super(r9);
        this.d = r10;
        ArrayList r3 = new ArrayList();
        this.o = r3;
        View.inflate(r9, R.layout.layout_channel_drawer_lobby_game_panel, this);
        setBackgroundColor(-1);
        setPadding(0, 0, 0, CommonExtensionsKt.d(15).intValue());
        View r11 = findViewById(R.id.gameListRv);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.gameListRv)");
        YYRecyclerView r12 = (YYRecyclerView) r11;
        this.h = r12;
        View r1 = findViewById(R.id.ivRank);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.ivRank)");
        this.j = r1;
        View r2 = findViewById(R.id.moreBtn);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.moreBtn)");
        this.k = (MoreBtnView) r2;
        View r4 = findViewById(R.id.createGame);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.createGame)");
        this.l = r4;
        View r5 = findViewById(R.id.createLayout);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.createLayout)");
        this.m = r5;
        View r6 = findViewById(R.id.emptyCreateGame);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.emptyCreateGame)");
        this.n = (CreateGameGroupView) r6;
        R3();
        TableListAdapter r7 = new TableListAdapter(r9, r3, 0, 4, null);
        this.g = r7;
        w3(this);
        GridLayoutManager r8 = new GridLayoutManager(r9, 1, 1, false);
        this.i = r8;
        r12.setLayoutManager(r8);
        r12.setAdapter(r7);
        z3();
        C3();
    }

    private static final void B3(h r8, BaseQuickAdapter r9, View r10, int r11) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        int r12 = r10.getId();
        if (r12 != R.id.btn_join) goto L22;
        Object r13 = r9.getItem(r11);
        if ((r13 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L39;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b r14 = (com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r13;
        boolean r15 = r14.c();
        String r4 = r14.a();
        if (r15 == true) goto L9;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r16 = r8.f;
        if (r16 == null) goto L44;
        r16.N2(r4, r14.z(), false, 2);
        return;
    L44:
        return;
    L9:
        if (com.yy.appbase.account.b.n() == r14.d()) goto L11;
    L15:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r17 = r8.f;
        if (r17 == null) goto L42;
        r17.C4(r4, r14.z(), 2);
        return;
    L42:
        return;
    L11:
        if (1 != r14.b()) goto L15;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r1 = r8.f;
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
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r19 = r8.f;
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
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r23 = r8.f;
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

    private final void C3() {
        this.j.setOnClickListener(new d(this));
        this.k.setOnClickListener(new e(this));
        this.l.setOnClickListener(new f(this));
        this.n.setOnClickListener(new g(this));
    }

    private static final void D3(h r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r4 = r2.f;
        if (r4 == null) goto L5;
        r4.V8();
    L5:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r5 = r2.f;
        if (r5 == null) goto L8;
        r5.p3();
    L8:
        com.yy.hiyo.channel.base.l r6 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        String r0 = null;
        if (r6 == null) goto L23;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r1 = r2.f;
        if (r1 == null) goto L13;
        String r7 = r1.p3();
    L14:
        com.yy.hiyo.channel.base.service.j r8 = r6.tm(r7);
        if (r8 == null) goto L23;
        y r9 = r8.x();
        if (r9 == null) goto L23;
        ChannelDetailInfo r10 = r9.a1();
        if (r10 == null) goto L23;
        ChannelInfo r11 = r10.baseInfo;
        if (r11 == null) goto L23;
        Boolean r12 = Boolean.valueOf(r11.isFamily());
    L24:
        boolean r13 = com.yy.appbase.extension.a.a(r12);
        i r14 = i.a;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r15 = r2.f;
        if (r15 == null) goto L27;
        r0 = r15.p3();
    L27:
        r14.f(r0, "0", r13);
        return;
    L13:
        r7 = null;
    L23:
        r12 = null;
        goto L24
    }

    private static final void H3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.y3();
        i r2 = i.a;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r3 = r0.f;
        if (r3 == null) goto L5;
        String r4 = r3.p3();
    L6:
        r2.e(r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    private static final void J3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.qc();
        return;
    }

    private static final void K3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.qc();
        return;
    }

    private final void L3() {
        R3();
        this.g.notifyDataSetChanged();
    }

    private final void R3() {
        this.o.clear();
        if (this.d.size() <= 2) goto L5;
        List<x1> r0 = this.o;
        List<x1> r1 = this.d.subList(0, 2);
    L6:
        r0.addAll(r1);
        return;
    L5:
        r0 = this.o;
        r1 = this.d;
        goto L6
    }

    public static /* synthetic */ void r3(h r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void s3(h r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void t3(h r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void u3(h r0, BaseQuickAdapter r1, View r2, int r3) {
        B3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void v3(h r0, View r1) {
        D3(r0, r1);
    }

    private static final void w3(final h r2) {
        r2.g.setOnItemChildClickListener(new c(r2));
        i r0 = i.a;
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r1 = r2.f;
        if (r1 == null) goto L5;
        String r3 = r1.p3();
    L6:
        r0.c(r3, r2.o.size());
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void y3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.Z0;
        r0.obj = this.f;
        v.r().v(r0);
    }

    private final void z3() {
        if (this.d.size() != 0) goto L5;
        this.g.notifyDataSetChanged();
        this.h.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        this.n.setVisibility(0);
        return;
    L5:
        this.h.setVisibility(0);
        this.l.setVisibility(0);
        this.m.setVisibility(0);
        this.n.setVisibility(8);
    }

    public void F4() {
        z3();
        L3();
    }

    public void M3(int r1) {
        L3();
    }

    public void N3(int r1) {
        L3();
    }

    public void O3(int r1) {
        z3();
        L3();
    }

    public void P3(int r1, int r2) {
        L3();
    }

    public void Q3(int r1) {
        L3();
    }

    public void S3(int r1) {
        L3();
    }

    @NotNull
    public final List<x1> getDataList() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void notifyItemRemoved(int r1) {
        z3();
        L3();
    }

    public void setPresenter(@Nullable com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r1) {
        this.f = r1;
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(Object r1) {
        setPresenter((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a) r1);
    }
}
