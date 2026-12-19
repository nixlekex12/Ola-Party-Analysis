package com.yy.hiyo.module.homeplan;

import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements f {
    private long a;

    public e() {
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        c(r0, r1);
    }

    private final void b(final Dialog r3) {
        r3.setCancelable(true);
        r3.setCanceledOnTouchOutside(true);
        r3.setContentView(R.layout.dialog_minor_tip);
        TextView r0 = (TextView) r3.findViewById(R.id.tv_ok);
        if (r0 == null) goto L6;
        r0.setOnClickListener(new d(r3));
        return;
    }

    private static final void c(Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "$dialog");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "act_pop_click").p("activity_id", "minors"));
        r2.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void d(long r1) {
        this.a = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.a0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        b(r2);
    }
}
