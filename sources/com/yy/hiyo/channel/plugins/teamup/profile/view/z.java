package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.app.Dialog;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class z implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final i a;

    public z(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void a(z r0, Dialog r1, View r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(z r0, Dialog r1, View r2) {
        c(r0, r1, r2);
    }

    private static final void c(z r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onEdit();
        r1.dismiss();
    }

    private static final void d(z r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a();
        r1.dismiss();
    }

    private final void e(Dialog r3) {
        if (r3 == null) goto L10;
        Window r0 = r3.getWindow();
        if (r0 == null) goto L6;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L7:
        if (r1 == null) goto L11;
        r1.gravity = 80;
        r1.width = -1;
        Window r4 = r3.getWindow();
        Intrinsics.e(r4);
        r4.setAttributes(r1);
        return;
    L11:
        return;
    L6:
        r1 = null;
        goto L7
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.Z0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r6) {
        if (r6 == null) goto L14;
        e(r6);
        r6.setContentView(R.layout.layout_game_card_menu_dialog);
        YYTextView r0 = (YYTextView) r6.findViewById(R.id.tv_edit);
        if (r0 == null) goto L6;
        r0.setOnClickListener(new x(this, r6));
    L6:
        YYTextView r1 = (YYTextView) r6.findViewById(R.id.tv_delete);
        if (r1 == null) goto L9;
        r1.setOnClickListener(new y(this, r6));
    L9:
        MaterialShapeDrawable r2 = new MaterialShapeDrawable();
        float r3 = 10;
        r2.setShapeAppearanceModel(ShapeAppearanceModel.builder().setTopLeftCorner(0, w0.d(r3)).setTopRightCorner(0, w0.d(r3)).build());
        r2.setTint(Color.parseColor("#ffffff"));
        View r7 = r6.findViewById(R.id.menu);
        if (r7 == null) goto L15;
        r7.setBackground(r2);
        return;
    L15:
        return;
    }
}
