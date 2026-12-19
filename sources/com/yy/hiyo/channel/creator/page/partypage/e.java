package com.yy.hiyo.channel.creator.page.partypage;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.creator.databinding.r;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends YYFrameLayout {

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final com.yy.hiyo.dyres.inner.d b;

    @NotNull
    private final r c;
    private int d;
    private boolean f;

    @NotNull
    private final b g;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;

        public a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            RecyclerView.Adapter r7 = r4.getAdapter();
            if (r7 == null) goto L5;
            int r8 = r7.getItemCount();
        L6:
            int r9 = this.b / 2;
            if (r6 != 0) goto L10;
            r2.left = this.a;
            r2.right = r9;
        L14:
            if (e0.i() == false) goto L17;
            int r10 = r2.left;
            r2.left = r2.right;
            r2.right = r10;
            return;
        L17:
            return;
        L10:
            if (r6 != (r8 - 1)) goto L12;
            r2.left = r9;
            r2.right = this.a;
            goto L14
        L12:
            r2.right = r9;
            r2.left = r9;
            goto L14
        L5:
            r8 = 0;
            goto L6
        }
    }

    public e(@NotNull FragmentActivity r4, @NotNull com.yy.hiyo.dyres.inner.d r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "drSource");
        super(r4);
        this.a = r4;
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        r r7 = r.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…TypePageBinding::inflate)");
        this.c = r7;
        this.d = 10;
        this.g = new b();
        DyResLoader.a.m(r7.g, this.b, true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = r.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(e r0) {
        setGameData$lambda$0(r0);
    }

    private final boolean jc() {
        m.l("PartyTypePage", "height:" + w0.g(g.b) + "width:" + w0.j(g.b), new Object[0]);
        if ((w0.g(g.b) / w0.j(g.b)) >= 1.8f) goto L6;
        return true;
    L6:
        return false;
    }

    private static final void setGameData$lambda$0(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.f.smoothScrollToPosition(r1.g.t());
    }

    public final int getType() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean hc() {
        if (this.c.c.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void lc() {
        if (com.yy.hiyo.channel.creator.bean.g.h.a(this.d) == true) goto L5;
        return;
    L5:
        if (jc() == false) goto L7;
    L10:
        this.c.b.setTextSize(45.0f);
        YYLinearLayout r0 = this.c.c;
        if (r0 == null) goto L13;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L14:
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        r2.bottomMargin = w0.d(370.0f);
        this.c.c.setLayoutParams(r2);
        return;
    L13:
        r1 = null;
        goto L14
    L7:
        if (e0.k() == true) goto L10;
        if (e0.g() == true) goto L10;
    }

    public final void mc(@NotNull List<? extends GameInfo> r5, @NotNull com.yy.hiyo.channel.base.play.game.b r6) {
        Intrinsics.checkNotNullParameter(r5, "gameList");
        Intrinsics.checkNotNullParameter(r6, "listener");
        if (r5.isEmpty() == false) goto L6;
        YYLinearLayout r7 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.gameListContainer");
        k.E(r7);
        return;
    L6:
        YYLinearLayout r0 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.gameListContainer");
        k.Y(r0);
        this.c.f.setLayoutManager(new LinearLayoutManager(this.a, 0, false));
        this.c.f.addItemDecoration(new a(CommonExtensionsKt.d(15).intValue(), CommonExtensionsKt.d(15).intValue()));
        this.c.f.setAdapter(this.g);
        this.g.setData(r5);
        this.g.y(r6);
        u.W(new d(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.g.A();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.g.I();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r2) {
        if (this.f == true) goto L5;
    L7:
        return false;
    L5:
        if (super.onInterceptTouchEvent(r2) == false) goto L7;
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r2) {
        if (this.f == true) goto L5;
    L7:
        return false;
    L5:
        if (super.onTouchEvent(r2) == false) goto L7;
        return true;
    }

    public final void setBg(int r2) {
        this.c.d.setBackground(x0.e(r2));
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.c.b.setText(r2);
        this.c.b.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
    }

    public final void setType(int r1) {
        this.d = r1;
    }
}
