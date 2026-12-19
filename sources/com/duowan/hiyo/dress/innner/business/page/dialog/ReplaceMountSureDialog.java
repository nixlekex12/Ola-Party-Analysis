package com.duowan.hiyo.dress.innner.business.page.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.live.party.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class ReplaceMountSureDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final Context a;

    @Nullable
    private Function1<? super Integer, Unit> b;

    public ReplaceMountSureDialog(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    public static /* synthetic */ void a(ReplaceMountSureDialog r0, DialogInterface r1) {
        c(r0, r1);
    }

    private static final void c(ReplaceMountSureDialog r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Integer, Unit> r3 = r1.b;
        if (r3 == null) goto L5;
        r3.invoke(0);
    L5:
        r1.b = null;
    }

    @Nullable
    public final Function1<Integer, Unit> b() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void d(@Nullable Function1<? super Integer, Unit> r1) {
        this.b = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.G1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        r8.setContentView(R.layout.layout_dress_replace_mount_dialog);
        r8.setCancelable(true);
        r8.setCanceledOnTouchOutside(true);
        com.yy.weight.extensions.k.k(r8.findViewById(R.id.cancel), 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r8.findViewById(R.id.ok), 0, new AnonymousClass2(this), 1, null);
        r8.setOnDismissListener(new l(this));
    }
}
