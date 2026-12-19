package com.duowan.hago.virtualscene.list.module.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends PopupWindow {
    private final long a;

    @NotNull
    private Runnable b;

    public c(@NotNull Context r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(View.inflate(r3, R.layout.layout_toast_scene_purchase_success, null), -2, -2);
        this.a = r4;
        this.b = new a(this);
        YYTextView r5 = (YYTextView) getContentView().findViewById(R.id.tv_exp);
        StringBuilder r0 = new StringBuilder();
        r0.append('+');
        r0.append(r4);
        r5.setText(r0.toString());
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setOnDismissListener(new b(this));
    }

    public static /* synthetic */ void a(c r0) {
        d(r0);
    }

    public static /* synthetic */ void b(c r0) {
        c(r0);
    }

    private static final void c(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.Y(r1.b);
    }

    private static final void d(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.dismiss();
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(@Nullable View r1, int r2, int r3, int r4) {
        super.showAtLocation(r1, r2, r3, r4);
        u.X(this.b, 3000);
    }
}
