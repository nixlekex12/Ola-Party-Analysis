package com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog;

import android.app.Dialog;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f {

    @Nullable
    private a a;

    @Nullable
    private View b;

    public interface a {
        void a();

        void b(boolean r1);

        void c();
    }

    public d() {
    }

    public static /* synthetic */ void a(d r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(d r0, CompoundButton r1, boolean r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void c(d r0, View r1) {
        f(r0, r1);
    }

    private static final void d(d r0, CompoundButton r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r3 = r0.a;
        if (r3 == null) goto L6;
        r3.b(r2);
        return;
    }

    private static final void e(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void f(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public final void g(boolean r1) {
        if (r1 == false) goto L6;
        View r2 = this.b;
        if (r2 == null) goto L10;
        k.Y(r2);
        return;
    L10:
        return;
    L6:
        View r3 = this.b;
        if (r3 == null) goto L12;
        k.E(r3);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.u0;
    }

    public final void h(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r5) {
        if (r5 == null) goto L5;
        r5.setContentView(R.layout.dialog_multi_video_sit_down_invite);
        View r0 = r5.findViewById(R.id.checkbox);
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox r1 = (CheckBox) r0;
        View r2 = r5.findViewById(R.id.btn_ok);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        View r3 = r5.findViewById(R.id.btn_cancel);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.b = r5.findViewById(R.id.mask_check_layout);
        r1.setChecked(true);
        r1.setOnCheckedChangeListener(new com.yy.hiyo.channel.plugins.multivideo.business.seat.dialog.a(this));
        ((YYTextView) r2).setOnClickListener(new b(this));
        ((YYTextView) r3).setOnClickListener(new c(this));
        return;
    }
}
