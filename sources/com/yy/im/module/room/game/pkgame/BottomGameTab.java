package com.yy.im.module.room.game.pkgame;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.im.databinding.v;
import com.yy.weight.DotProgressBar;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BottomGameTab extends YYFrameLayout implements d, c, com.yy.im.module.room.game.panel.a {

    @NotNull
    private final String a;

    @NotNull
    private final List<GameInfo> b;

    @NotNull
    private final e c;

    @Nullable
    private com.yy.im.module.room.game.a d;

    @NotNull
    private com.yy.im.ui.adapter.a f;

    @NotNull
    private final Map<String, Object> g;
    private int h;

    @NotNull
    private final GridLayoutManager i;
    private boolean j;
    private int k;

    @NotNull
    private final Runnable l;
    private int m;

    @NotNull
    private final v n;

    @NotNull
    private final View o;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ BottomGameTab a;

        a(BottomGameTab r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            BottomGameTab r4 = this.a;
            if (r3 != 0) goto L5;
            BottomGameTab.lc(r4);
        L6:
            BottomGameTab.qc(this.a, r3);
            return;
        L5:
            BottomGameTab.mc(r4);
            goto L6
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            BottomGameTab r5 = this.a;
            if (BottomGameTab.jc(r5) >= r4) goto L5;
            boolean r6 = true;
        L6:
            BottomGameTab.uc(r5, r6);
            BottomGameTab.pc(this.a, r4);
            return;
        L5:
            r6 = false;
            goto L6
        }
    }

    public BottomGameTab(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        this.a = "BottomGameTab";
        ArrayList r6 = new ArrayList();
        this.b = r6;
        this.c = new e(this);
        this.f = new com.yy.im.ui.adapter.a(r6, 1);
        this.g = new LinkedHashMap();
        this.i = new GridLayoutManager(getContext(), 4);
        this.l = new com.yy.im.module.room.game.pkgame.a(this);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        v r9 = v.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…istPanelBinding::inflate)");
        this.n = r9;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        wc();
        Fc(true);
        this.c.a();
        this.o = this;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = v.b(r10, this);
        goto L7
    }

    public BottomGameTab(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.a = "BottomGameTab";
        ArrayList r6 = new ArrayList();
        this.b = r6;
        this.c = new e(this);
        this.f = new com.yy.im.ui.adapter.a(r6, 1);
        this.g = new LinkedHashMap();
        this.i = new GridLayoutManager(getContext(), 4);
        this.l = new com.yy.im.module.room.game.pkgame.a(this);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        v r9 = v.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…istPanelBinding::inflate)");
        this.n = r9;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        wc();
        Fc(true);
        this.c.a();
        this.o = this;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = v.b(r10, this);
        goto L7
    }

    private static final void Ac(BottomGameTab r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ec(1);
    }

    private final void Bc() {
        postDelayed(this.l, 1000);
    }

    private final void Cc() {
        removeCallbacks(this.l);
    }

    private final void Ec(int r7) {
        int r1 = Math.max(0, this.i.findFirstVisibleItemPosition());     // Catch: Exception -> L19
        int r2 = Math.max(0, this.i.findLastCompletelyVisibleItemPosition());     // Catch: Exception -> L19
        ArrayList r3 = new ArrayList();     // Catch: Exception -> L19
        r3.addAll(this.b);     // Catch: Exception -> L19
        StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L19
        if (r1 > r2) goto L10;
    L5:
        r4.append(((GameInfo) r3.get(r1)).gid);     // Catch: Exception -> L19
        if (r1 == r2) goto L8;
        r4.append(",");     // Catch: Exception -> L19
    L8:
        if (r1 == r2) goto L10;
        r1 = r1 + 1;     // Catch: Exception -> L19
    L10:
        if (r7 != 0) goto L14;
        com.yy.im.module.room.game.d r8 = com.yy.im.module.room.game.d.a;     // Catch: Exception -> L19
        int r5 = this.m;     // Catch: Exception -> L19
        String r6 = r4.toString();     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r6, "gidBuilder.toString()");     // Catch: Exception -> L19
        r8.b(r5, r6);     // Catch: Exception -> L19
        return;
    L14:
        if (this.j == false) goto L17;
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_content_slither_up").p("gid", r4.toString());     // Catch: Exception -> L19
    L16:
        i.O(r9);     // Catch: Exception -> L19
        return;
    L17:
        r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_content_slither_down").p("gid", r4.toString());     // Catch: Exception -> L19
    L19:
        e = move-exception;
        m.d("BottomGameTab", "error: " + e, new Object[0]);
    }

    private final void Fc(boolean r3) {
        DotProgressBar r0 = this.n.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mEmojiLoadingView");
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

    public static /* synthetic */ void gc(BottomGameTab r0, GameInfo r1, int r2, int r3, int r4) {
        xc(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void hc(BottomGameTab r0) {
        Ac(r0);
    }

    public static final /* synthetic */ int jc(BottomGameTab r0) {
        return r0.k;
    }

    public static final /* synthetic */ void lc(BottomGameTab r0) {
        r0.Bc();
    }

    public static final /* synthetic */ void mc(BottomGameTab r0) {
        r0.Cc();
    }

    public static final /* synthetic */ void pc(BottomGameTab r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void qc(BottomGameTab r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void uc(BottomGameTab r0, boolean r1) {
        r0.j = r1;
    }

    private final void wc() {
        this.f.K(new b(this));
        this.n.c.setAdapter(this.f);
        this.n.c.setLayoutManager(this.i);
        this.n.c.addOnScrollListener(new a(this));
    }

    private static final void xc(BottomGameTab r7, GameInfo r8, int r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.im.module.room.game.a r1 = r7.d;
        if (r1 == null) goto L6;
        r1.y6(r8, r9, r10, r11, false);
        return;
    }

    @Override // com.yy.im.module.room.game.pkgame.c
    public void Db(@Nullable String r2, boolean r3) {
        this.f.L(r2, r3);
    }

    @Override // com.yy.im.module.room.game.pkgame.d
    public void O1(@NotNull List<? extends GameInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "gameList");
        if ((!r2.isEmpty()) == false) goto L5;
        this.b.clear();
        this.b.addAll(r2);
        this.f.N(this.b);
    L5:
        Fc(this.b.isEmpty());
    }

    @Override // com.yy.im.module.room.game.pkgame.c
    public void bb(@Nullable BasicGameInfo r2) {
        this.f.x(r2);
    }

    @Override // com.yy.im.module.room.game.pkgame.c
    public void f4(@Nullable GameInfo r2) {
        this.f.M(r2);
    }

    @Override // com.yy.im.module.room.game.pkgame.c
    @NotNull
    public Map<String, Object> getExtendInfo() {
        return this.g;
    }

    @Nullable
    public final com.yy.im.module.room.game.a getGameOperationListener() {
        return this.d;
    }

    @Override // com.yy.im.module.room.game.panel.a
    @NotNull
    public View getPage() {
        return this.o;
    }

    public final int getSource() {
        return this.m;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.im.module.room.game.panel.a
    public void onHide() {
        m.l(this.a, "onHide", new Object[0]);
    }

    @Override // com.yy.im.module.room.game.pkgame.c
    public void pa(@Nullable GameInfo r2) {
        this.f.y(r2);
    }

    public final void setGameOperationListener(@Nullable com.yy.im.module.room.game.a r1) {
        this.d = r1;
    }

    public final void setSource(int r1) {
        this.m = r1;
    }
}
