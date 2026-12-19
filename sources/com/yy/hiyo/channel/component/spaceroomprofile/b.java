package com.yy.hiyo.channel.component.spaceroomprofile;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.e1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class b implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final String a;

    @NotNull
    private final e1 b;
    private final int c;

    public static final class a implements c {
        final /* synthetic */ Dialog a;

        a(Dialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.spaceroomprofile.c
        public void b() {
            this.a.dismiss();
        }
    }

    public b(@NotNull Context r2, @NotNull String r3, @NotNull e1 r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mCid");
        Intrinsics.checkNotNullParameter(r4, "mCurRoomLvMeta");
        this.a = r3;
        this.b = r4;
        this.c = r5;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.h;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r9) {
        Intrinsics.checkNotNullParameter(r9, "dialog");
        Window r0 = r9.getWindow();
        r9.setCancelable(true);
        r9.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L5;
        return;
    L5:
        Context r3 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "dialog.context");
        r0.setContentView(new SetSeatNumView(r3, this.a, new a(r9), this.b, this.c));
        WindowManager.LayoutParams r10 = r0.getAttributes();
        r10.width = -1;
        r10.height = -2;
        r0.setGravity(80);
        r0.setAttributes(r10);
        r0.setWindowAnimations(R.style.DialogAnimation);
    }
}
