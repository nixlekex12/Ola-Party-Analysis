package com.yy.hiyo.gamelist.home.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    @Nullable
    private View a;

    @NotNull
    private final Runnable b;

    public m() {
        this.b = new l(this);
    }

    public static /* synthetic */ void a(m r0) {
        d(r0);
    }

    private static final void d(m r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View r2 = r1.a;
        if (r2 == null) goto L7;
        r2.setVisibility(8);
        return;
    }

    public final void b(@NotNull FrameLayout r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        this.a = LayoutInflater.from(r3.getContext()).inflate(R.layout.home_layout_toast, r3).findViewById(R.id.flRoot);
    }

    public final void c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "tips");
        u.Y(this.b);
        View r0 = this.a;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        View r1 = this.a;
        if (r1 == null) goto L9;
        TextView r2 = (TextView) r1.findViewById(R.id.tvTips);
    L10:
        if (r2 == null) goto L13;
        r2.setText(r3);
    L13:
        u.X(this.b, 3000);
        return;
    L9:
        r2 = null;
        goto L10
    }
}
