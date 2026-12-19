package com.yy.hiyo.channel.module.main.enter.upgard.ui;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.q1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private com.yy.hiyo.channel.module.main.enter.upgard.c a;

    public f() {
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void b(f r0, Dialog r1, View r2) {
        d(r0, r1, r2);
    }

    private static final void c(Dialog r0, View r1) {
        RoomTrack.INSTANCE.reportMoveFailPopLaterClick();
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    private static final void d(f r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.module.main.enter.upgard.c r3 = r0.a;
        if (r3 == null) goto L5;
        r3.a();
    L5:
        if (r1 == null) goto L8;
        r1.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void e(@NotNull com.yy.hiyo.channel.module.main.enter.upgard.c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r5) {
        if (r5 == null) goto L5;
        Window r1 = r5.getWindow();
    L7:
        if (r5 == null) goto L9;
        r5.setCancelable(true);
    L9:
        if (r5 == null) goto L11;
        r5.setCanceledOnTouchOutside(true);
    L11:
        if (r1 != null) goto L13;
        return;
    L13:
        View r0 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_upgard_fail, null);
        r1.setContentView(r0);
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.alpha = 0.9f;
        r2.gravity = 80;
        r2.width = q1.r(r5.getContext()).getDefaultDisplay().getWidth();
        r1.setAttributes(r2);
        ((YYTextView) r0.findViewById(R.id.tv_later)).setOnClickListener(new d(r5));
        ((YYTextView) r0.findViewById(R.id.tv_retry)).setOnClickListener(new e(this, r5));
        return;
    L5:
        r1 = null;
        goto L7
    }
}
