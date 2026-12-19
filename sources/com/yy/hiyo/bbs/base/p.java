package com.yy.hiyo.bbs.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class p {
    private final boolean a;

    @Nullable
    private com.yy.hiyo.bbs.base.databinding.a b;

    @Nullable
    private View c;
    private boolean d;

    @Nullable
    private View e;

    @NotNull
    private final Runnable f;

    public p(boolean r1) {
        this.a = r1;
        this.d = true;
        this.f = new o(this);
    }

    public /* synthetic */ p(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        this(r1);
    }

    public static /* synthetic */ void a(p r0) {
        e(r0);
    }

    private static final void e(p r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        View r0 = r2.c;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        View r1 = r2.e;
        if (r1 == null) goto L10;
        Intrinsics.e(r1);
        String r3 = r1.getContext().getString(R.string.tips_post_list_refresh_updated);
        Intrinsics.checkNotNullExpressionValue(r3, "view!!.context.getString…ost_list_refresh_updated)");
        r2.c(r3);
        return;
    }

    public final void b(@NotNull FrameLayout r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.base.databinding.a r7 = com.yy.hiyo.bbs.base.databinding.a.c(r3, r6, true);     // Catch: Exception -> L5
    L7:
        this.b = r7;
        if (r7 == null) goto L10;
        YYFrameLayout r8 = r7.b;
    L11:
        this.c = r8;
        return;
    L10:
        r8 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r2 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        r7 = com.yy.hiyo.bbs.base.databinding.a.c(r2, r6, true);
        goto L7
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        com.yy.hiyo.bbs.base.databinding.a r0 = this.b;
        if (r0 == null) goto L5;
        YYTextView r1 = r0.c;
    L6:
        if (r1 == null) goto L10;
        r1.setText(r2);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void d() {
        if (this.d == false) goto L7;
        this.d = false;
        if (this.a == true) goto L7;
        return;
    L7:
        com.yy.base.taskexecutor.u.Y(this.f);
        View r0 = this.c;
        if (r0 == null) goto L11;
        r0.setVisibility(0);
    L11:
        com.yy.base.taskexecutor.u.X(this.f, 3000);
    }
}
