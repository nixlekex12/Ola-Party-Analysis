package com.yy.hiyo.channel.plugins.general.innerpresenter;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final Function0<Unit> a;

    public f(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void a(Dialog r0, f r1, View r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        c(r0, r1);
    }

    private static final void c(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void d(Dialog r0, f r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        r1.a.invoke();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.g1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        View r0 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_dialog_level_guide, null, false);
        r0.findViewById(R.id.icon_close).setOnClickListener(new d(r5));
        r0.findViewById(R.id.tv_view).setOnClickListener(new e(r5, this));
        r5.setContentView(r0);
    }
}
