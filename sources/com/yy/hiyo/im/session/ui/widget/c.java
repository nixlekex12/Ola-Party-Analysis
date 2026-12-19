package com.yy.hiyo.im.session.ui.widget;

import android.app.Dialog;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    @NotNull
    private final d a;

    public c(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void a(c r0, Dialog r1, View r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(c r0, Dialog r1, View r2) {
        c(r0, r1, r2);
    }

    private static final void c(c r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.b();
        r1.dismiss();
    }

    private static final void d(c r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a();
        r1.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.o0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        if (r3 == null) goto L4;
        r3.setContentView(R.layout.dialog_msg_delete_confirm);
    L4:
        if (r3 == null) goto L8;
        YYTextView r0 = (YYTextView) r3.findViewById(R.id.tvYes);
        if (r0 == null) goto L8;
        r0.setOnClickListener(new a(this, r3));
    L8:
        if (r3 == null) goto L13;
        YYTextView r1 = (YYTextView) r3.findViewById(R.id.tvNo);
        if (r1 == null) goto L14;
        r1.setOnClickListener(new b(this, r3));
        return;
    L14:
        return;
    }
}
