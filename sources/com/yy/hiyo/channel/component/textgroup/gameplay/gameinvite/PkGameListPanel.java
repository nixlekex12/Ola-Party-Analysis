package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.GridLayoutManager;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.databinding.n3;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PkGameListPanel extends YYConstraintLayout {

    @NotNull
    private final n3 d;

    @NotNull
    private final j f;

    @Nullable
    private Function1<? super GameInfo, Unit> g;

    @NotNull
    private String h;

    public PkGameListPanel(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        n3 r6 = n3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r6;
        this.f = k.b(PkGameListPanel$adapter$2.INSTANCE);
        this.h = "";
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 4);
        r6.b.setLayoutManager(r0);
        r6.c.showLoading();
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = n3.b(r7, this);
        goto L7
    }

    private final me.drakeet.multitype.f getAdapter() {
        return (me.drakeet.multitype.f) this.f.getValue();
    }

    public static /* synthetic */ void r3(PkGameListPanel r0, int r1) {
        w3(r0, r1);
    }

    public static final /* synthetic */ String s3(PkGameListPanel r0) {
        return r0.h;
    }

    private final void u3() {
        getAdapter().w(GameInfo.class, new PkGameListPanel$initAdapter$1(this));
        this.d.b.setAdapter(getAdapter());
    }

    private static final void w3(PkGameListPanel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getAdapter().notifyItemChanged(r2, "GameHighLight");
    }

    @Nullable
    public final Function1<GameInfo, Unit> getPanelCallback() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setGameHighLight(final int r4) {
        if (r4 >= getAdapter().s().size()) goto L14;
        Object r0 = getAdapter().s().get(r4);
        String r2 = null;
        if ((r0 instanceof GameInfo) == false) goto L7;
        GameInfo r1 = (GameInfo) r0;
    L8:
        if (r1 == null) goto L10;
        r2 = r1.gid;
    L10:
        if (r2 != null) goto L12;
        r2 = "";
    L12:
        this.h = r2;
        u.W(new b(this, r4));
        return;
    L7:
        r1 = null;
        goto L8
    }

    public final void setPanelCallback(@Nullable Function1<? super GameInfo, Unit> r1) {
        this.g = r1;
    }

    public final void showError() {
        this.d.c.showError();
    }

    public final void showLoading() {
        this.d.c.showLoading();
    }

    public final void t3() {
        this.d.c.hideAllStatus();
    }

    public final void v3(int r2) {
        if (r2 >= getAdapter().s().size()) goto L6;
        this.d.b.scrollToPosition(r2);
        return;
    }

    public final void y3() {
        this.d.c.showNoData();
    }

    public final void z3(@NotNull List<? extends GameInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfoList");
        getAdapter().y(r2);
        getAdapter().notifyDataSetChanged();
    }
}
