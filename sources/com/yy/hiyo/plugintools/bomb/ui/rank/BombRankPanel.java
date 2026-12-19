package com.yy.hiyo.plugintools.bomb.ui.rank;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombRankPanel extends YYConstraintLayout {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.callback.a d;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.b f;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.d g;

    @NotNull
    private final j h;

    @NotNull
    private me.drakeet.multitype.f i;

    @NotNull
    private final j j;

    @Nullable
    private ViewGroup k;
    private int l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    @JvmOverloads
    public BombRankPanel(@NotNull final Context r4, @NotNull com.yy.hiyo.plugintools.bomb.callback.a r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4, r6);
        this.d = r5;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.b r8 = com.yy.hiyo.plugintools.databinding.b.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ankPanelBinding::inflate)");
        this.f = r8;
        com.yy.hiyo.plugintools.bomb.d r0 = this.d.Z8();
        this.g = r0;
        this.h = k.b(new BombRankPanel$binder$2(this));
        this.i = new me.drakeet.multitype.f();
        this.j = k.b(new BombRankPanel$dialogManager$2(r4));
        this.l = -2;
        r8.f.setOnClickListener(new com.yy.hiyo.plugintools.bomb.ui.rank.a(this));
        getBinder().d(r0.Zh());
        LinearLayoutManager r2 = new LinearLayoutManager(r4, 1, false);
        r8.c.setLayoutManager(r2);
        this.i.w(com.yy.hiyo.plugintools.base.bomb.a.class, h.h.a(this.d));
        r8.c.setAdapter(this.i);
        r8.d.setOnClickListener(new b(this));
        r8.b.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.plugintools.databinding.b.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ BombRankPanel(Context r1, com.yy.hiyo.plugintools.bomb.callback.a r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.j.getValue();
    }

    public static /* synthetic */ void r3(BombRankPanel r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(BombRankPanel r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void t3(BombRankPanel r0, View r1) {
        w3(r0, r1);
    }

    private static final void u3(BombRankPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.y3();
    }

    private static final void v3(BombRankPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getDialogManager().x(new e());
    }

    private static final void w3(BombRankPanel r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.X(com.yy.appbase.account.b.n());
    }

    @NotNull
    public final com.yy.hiyo.plugintools.bomb.d getService() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_my_rank", sourceClass = BombModuleData.class)
    public final void onMyRankChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (this.g.Zh().getMyRank().c() <= 0) goto L5;
        this.f.b.r3(this.g.Zh().getMyRank());
        MyRankView r3 = this.f.b;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = this.f.b;
        r0 = 8;
        goto L6
    }

    @KvoMethodAnnotation(name = "key_rank_list", sourceClass = BombModuleData.class)
    public final void onRankChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if ((!this.g.Zh().getRankList().isEmpty()) == false) goto L6;
        this.i.y(this.g.Zh().getRankList());
        this.i.notifyDataSetChanged();
        return;
    }

    public final void y3() {
        ViewGroup r0 = this.k;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        if (r1 == null) goto L10;
        r1.height = this.l;
    L10:
        if (getParent() != null) goto L12;
    L20:
        setVisibility(8);
        this.k = null;
        return;
    L12:
        if ((getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r2 = getParent();     // Catch: Exception -> L15
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r2).removeView(this);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    L5:
        r1 = null;
        goto L6
    }

    public final void z3(@NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        this.k = r3;
        this.l = r3.getLayoutParams().height;
        if (getParent() == null) goto L14;
        if ((getParent() instanceof ViewGroup) == false) goto L14;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L14;
        throw e;
    L14:
        if (getParent() != null) goto L16;
        r3.addView(this, new ViewGroup.LayoutParams(-1, -1));
    L16:
        com.yy.weight.extensions.k.Y(this);
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        r4.height = w0.d(480.0f);
        com.yy.hiyo.plugintools.bomb.c.a.p();
    }
}
