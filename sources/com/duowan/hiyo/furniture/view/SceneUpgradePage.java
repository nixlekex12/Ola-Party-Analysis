package com.duowan.hiyo.furniture.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.duowan.hiyo.furniture.databinding.e;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SceneUpgradePage extends YYConstraintLayout {

    @NotNull
    private final e d;

    @Nullable
    private Function0<Unit> f;

    public SceneUpgradePage(@NotNull final Context r18) {
        Intrinsics.checkNotNullParameter(r18, "context");
        super(r18);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        LayoutInflater r0 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        e r1 = e.b(r0, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(this, Pag…eUpgradeBinding::inflate)");
        this.d = r1;
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        k.k(r1.c, 0, new AnonymousClass1(this), 1, null);
        k.k(r1.f, 0, new AnonymousClass2(r18), 1, null);
        StatusBarManager.INSTANCE.offsetView(r18, r1.c);
        YYTextView r2 = r1.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvProgress");
        k.H(r2);
        YYTextView r3 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvExp");
        k.H(r3);
        YYTextView r5 = r1.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvFurnitureTicket");
        k.H(r5);
        return;
    L5:
        e = move-exception;
        c.b.a(r4, e);
        LayoutInflater r6 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r1 = e.b(r6, this);
        goto L7
    }

    @Nullable
    public final Function0<Unit> getOnBackClick() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(int r3, int r4) {
        if (e0.f() == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(r3);
        r0.append('/');
        r0.append(r4);
    L6:
        String r1 = r0.toString();
        this.d.j.setText(r1);
        this.d.g.setMax(r4);
        this.d.g.setProgress(r3);
        return;
    L5:
        r0 = new StringBuilder();
        r0.append(r4);
        r0.append('/');
        r0.append(r3);
        goto L6
    }

    public final void s3(long r2) {
        this.d.i.setText(String.valueOf(r2));
    }

    public final void setOnBackClick(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void t3(long r3, long r5) {
        if (e0.f() == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(r3);
        r0.append('/');
        r0.append(r5);
    L6:
        String r4 = r0.toString();
        this.d.h.setText(r4);
        return;
    L5:
        r0 = new StringBuilder();
        r0.append(r5);
        r0.append('/');
        r0.append(r3);
        goto L6
    }
}
