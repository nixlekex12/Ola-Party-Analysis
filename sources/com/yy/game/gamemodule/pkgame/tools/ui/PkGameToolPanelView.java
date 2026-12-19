package com.yy.game.gamemodule.pkgame.tools.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.game.databinding.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.ymicro.srv.gamemall.GamePropType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGameToolPanelView extends FrameLayout {

    @NotNull
    private final c0 a;
    private int b;
    private int c;

    @NotNull
    private final me.drakeet.multitype.f d;

    public static final class a extends GridLayoutManager.b {
        final /* synthetic */ PkGameToolPanelView a;

        a(PkGameToolPanelView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r3) {
            Object r4 = PkGameToolPanelView.b(this.a).s().get(r3);
            if ((r4 instanceof com.yy.game.gamemodule.pkgame.tools.h) == false) goto L6;
            return 6;
        L6:
            if ((r4 instanceof com.yy.game.gamemodule.pkgame.tools.g) == true) goto L11;
            m.d("PkGameToolPanelView", "getSpanSize error, item:" + r4, new Object[0]);
            return 2;
        L11:
            return ((com.yy.game.gamemodule.pkgame.tools.g) r4).j();
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        final /* synthetic */ PkGameToolPanelView a;

        b(PkGameToolPanelView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            super.getItemOffsets(r3, r4, r5, r6);
            int r7 = r5.getChildAdapterPosition(r4);
            Object r8 = PkGameToolPanelView.b(this.a).s().get(r7);
            if ((r8 instanceof com.yy.game.gamemodule.pkgame.tools.g) == false) goto L8;
            float r9 = 2;
            r3.top = w0.d(r9);
            r3.bottom = w0.d(r9);
            r3.left = w0.d(r9);
            r3.right = w0.d(r9);
            RecyclerView.m r10 = PkGameToolPanelView.c(this.a).b.getLayoutManager();
            Intrinsics.f(r10, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            if (((GridLayoutManager) r10).o().getSpanGroupIndex(r7, 6) != 0) goto L8;
            r3.top = w0.d(10);
        L8:
            if ((r8 instanceof com.yy.game.gamemodule.pkgame.tools.h) == false) goto L13;
            float r11 = 2;
            r3.left = w0.d(r11);
            r3.right = w0.d(r11);
            if (r7 != (PkGameToolPanelView.b(this.a).s().size() - 1)) goto L14;
            r3.bottom = w0.d(4);
            return;
        L14:
            return;
        }
    }

    @JvmOverloads
    public PkGameToolPanelView(@NotNull Context r10, @Nullable AttributeSet r11) {
        Intrinsics.checkNotNullParameter(r10, "context");
        super(r10, r11);
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        LayoutInflater r1 = LayoutInflater.from(r12);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        c0 r13 = c0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Pkg…oolPanelBinding::inflate)");
        this.a = r13;
        this.b = w0.d(142);
        this.c = w0.d(252);
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.d = r0;
        CommonExtensionsKt.s(r0, com.yy.game.gamemodule.pkgame.tools.g.class, AnonymousClass1.INSTANCE);
        CommonExtensionsKt.s(r0, com.yy.game.gamemodule.pkgame.tools.h.class, AnonymousClass2.INSTANCE);
        r13.b.setAdapter(r0);
        RecyclerView.m r2 = r13.b.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r2).t(new a(this));
        r13.b.addItemDecoration(new b(this));
        List<com.yy.game.gamemodule.pkgame.tools.f> r14 = ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M().getTools();
        d(r14);
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r14.iterator();
        int r5 = 0;
    L9:
        if (r4.hasNext() == false) goto L18;
        Object r6 = r4.next();
        int r7 = r5 + 1;
        if (r5 >= 0) goto L13;
        r.v();
    L13:
        com.yy.game.gamemodule.pkgame.tools.f r8 = (com.yy.game.gamemodule.pkgame.tools.f) r6;
        List<com.yy.game.gamemodule.pkgame.tools.g> r9 = r8.c();
        if (r5 >= (r14.size() - 1)) goto L16;
        boolean r15 = true;
    L17:
        r.A(r3, r.B0(r9, new com.yy.game.gamemodule.pkgame.tools.h(r8, r15)));
        r5 = r7;
        goto L9
    L16:
        r15 = false;
        goto L17
    L18:
        setData(r3);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r12, e);
        LayoutInflater r16 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r13 = c0.c(r16, this, true);
        goto L7
    }

    public /* synthetic */ PkGameToolPanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(PkGameToolPanelView r0) {
        g(r0);
    }

    public static final /* synthetic */ me.drakeet.multitype.f b(PkGameToolPanelView r0) {
        return r0.d;
    }

    public static final /* synthetic */ c0 c(PkGameToolPanelView r0) {
        return r0.a;
    }

    private final void d(List<com.yy.game.gamemodule.pkgame.tools.f> r8) {
        int r0 = w0.d(14);
        int r1 = (r8.size() - 1) * w0.d((float) 0.5d);
        ArrayList r2 = new ArrayList(r.w(r8, 10));
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L10;
        com.yy.game.gamemodule.pkgame.tools.f r3 = (com.yy.game.gamemodule.pkgame.tools.f) r9.next();
        GamePropType r4 = r3.d();
        GamePropType r5 = GamePropType.EGPT_EMOJI;
        float r6 = r3.c().size();
        if (r4 != r5) goto L8;
        int r7 = (int) Math.ceil(r6 / 3.0f);
        int r10 = 36;
    L9:
        r2.add(Integer.valueOf((((w0.d(r10) * r7) + (w0.d(8) * (r7 - 1))) + w0.d(20)) + w0.d(5)));
        goto L4
    L8:
        r7 = (int) Math.ceil(r6 / 2.0f);
        r10 = 44;
        goto L9
    L10:
        this.c = (r.L0(r2) + r0) + r1;
        this.b = (int) (Math.min(w0.i(), w0.f()) * 0.4f);
        this.a.b.getLayoutParams().width = this.b;
        m.l("PkGameToolPanelView", "calculatePanelSize panelWidth.panelHeight:" + this.b + 'x' + this.c + ", measured:" + getMeasuredWidth() + 'x' + getMeasuredHeight(), new Object[0]);
    }

    private final Pair<Integer, Integer> e(FrameLayout r10, RecycleImageView r11) {
        int r0 = w0.d(12);
        int[] r2 = new int[2];
        r11.getLocationInWindow(r2);
        int[] r1 = new int[2];
        r10.getLocationInWindow(r1);
        StringBuilder r3 = new StringBuilder();
        r3.append("getTargetPosition entryIconLocation:");
        String r4 = Arrays.toString(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "toString(this)");
        r3.append(r4);
        r3.append(", parentLocation:");
        String r5 = Arrays.toString(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "toString(this)");
        r3.append(r5);
        r3.append(", parent:");
        r3.append(r10.getMeasuredHeight());
        r3.append('x');
        r3.append(r10.getMeasuredWidth());
        r3.append(", icon:");
        r3.append(r11.getMeasuredHeight());
        r3.append('x');
        r3.append(r11.getMeasuredWidth());
        r3.append(", space:");
        r3.append(r0);
        r3.append(", panel.measured:");
        r3.append(this.a.b.getMeasuredWidth());
        r3.append('x');
        r3.append(this.a.b.getMeasuredHeight());
        r3.append(", panelWidth*panelHeight: ");
        r3.append(this.b);
        r3.append('x');
        r3.append(this.c);
        m.l("PkGameToolPanelView", r3.toString(), new Object[0]);
        if ((r2[1] + this.c) >= (r1[1] + r10.getMeasuredHeight())) goto L5;
        int r6 = r2[1] + r11.getMeasuredHeight();
        m.l("PkGameToolPanelView", "在 icon 下方, targetY:" + r6, new Object[0]);
    L7:
        if (((r2[0] + r11.getMeasuredWidth()) + this.b) >= (r1[0] + r10.getMeasuredWidth())) goto L9;
        int r7 = (r2[0] + r11.getMeasuredWidth()) + r0;
        m.l("PkGameToolPanelView", "在 icon 右边, targetX:" + r7, new Object[0]);
    L11:
        if (e0.f() == false) goto L13;
        Integer r12 = Integer.valueOf(r7);
    L15:
        return o.a(r12, Integer.valueOf(r6));
    L13:
        r12 = Integer.valueOf((r10.getMeasuredWidth() - r7) - this.b);
        goto L15
    L9:
        r7 = (r2[0] - this.b) - r0;
        m.l("PkGameToolPanelView", "在 icon 左方, targetX:" + r7, new Object[0]);
        goto L11
    L5:
        r6 = (r2[1] + r11.getMeasuredHeight()) - this.c;
        m.l("PkGameToolPanelView", "在 icon 上方, targetY:" + r6, new Object[0]);
        goto L7
    }

    private static final void g(PkGameToolPanelView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private final void i(FrameLayout r3) {
        setAlpha(0.0f);
        if (getParent() != null) goto L5;
    L13:
        r3.addView(this);
        ViewCompat.e(this).b(1.0f).o();
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private final void j(FrameLayout r4, RecycleImageView r5) {
        Pair<Integer, Integer> r6 = e(r4, r5);
        int r7 = r6.component1().intValue();
        int r8 = r6.component2().intValue();
        m.l("PkGameToolPanelView", "updatePanelLocation, targetX:" + r7 + ", targetY:" + r8, new Object[0]);
        ViewGroup.LayoutParams r0 = this.a.b.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
        r1.setMarginStart(r7);
        r1.topMargin = r8;
        this.a.b.setLayoutParams(r1);
    }

    public final void f() {
        m.l("PkGameToolPanelView", "hide panel", new Object[0]);
        ViewCompat.e(this).b(0.0f).r(new i(this)).o();
    }

    public final void h(@NotNull FrameLayout r2, @NotNull RecycleImageView r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "entryIcon");
        j(r2, r3);
        i(r2);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133185").e("game_prop_show").p("gid", ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M().getPkInfo().a()));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setData(@NotNull List<? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        m.l("PkGameToolPanelView", "setData data:" + r4, new Object[0]);
        this.d.y(r4);
        this.d.notifyDataSetChanged();
    }
}
