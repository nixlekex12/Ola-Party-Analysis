package com.yy.appbase.push.tips;

import android.app.Dialog;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PushPermissionTipDialogNew implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private a a;
    private YYTextView b;
    private YYImageView c;
    private YYTextView d;

    @Nullable
    private String f;

    @Nullable
    private Integer g;

    public PushPermissionTipDialogNew(@Nullable String r2, @Nullable Integer r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r4;
        this.f = r2;
        this.g = r3;
    }

    public static /* synthetic */ void a(PushPermissionTipDialogNew r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(PushPermissionTipDialogNew r0, View r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ a c(PushPermissionTipDialogNew r0) {
        return r0.a;
    }

    public static final /* synthetic */ YYTextView d(PushPermissionTipDialogNew r0) {
        return r0.d;
    }

    private final void e(Window r4) {
        r4.findViewById(R.id.tv_permission_agree).setOnClickListener(new b(this));
        r4.findViewById(R.id.iv_push_tip_close).setOnClickListener(new c(this));
        View r0 = r4.findViewById(R.id.tv_scene_tips);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.tv_scene_tips)");
        YYTextView r1 = (YYTextView) r0;
        this.b = r1;
        String r2 = this.f;
        if (r2 == null) goto L7;
        if (r1 != null) goto L6;
        Intrinsics.x("tipTv");
        r1 = null;
    L6:
        r1.setText(r2);
    L7:
        View r3 = r4.findViewById(R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(r3, "view.findViewById(R.id.iv_icon)");
        this.c = (YYImageView) r3;
        Integer r5 = this.g;
        if (r5 == null) goto L13;
        int r6 = r5.intValue();
        YYImageView r7 = this.c;
        if (r7 != null) goto L12;
        Intrinsics.x("ivImg");
        r7 = null;
    L12:
        r7.setImageResource(r6);
    L13:
        View r8 = r4.findViewById(R.id.tv_no_ask_again);
        Intrinsics.checkNotNullExpressionValue(r8, "view.findViewById(R.id.tv_no_ask_again)");
        YYTextView r9 = (YYTextView) r8;
        this.d = r9;
        if (r9 != null) goto L16;
        Intrinsics.x("noAskAgain");
        r9 = null;
    L16:
        r9.setMovementMethod(LinkMovementMethod.getInstance());
        ChainSpan.b.c(ChainSpan.h, null, 1, null).e().append(x0.k(R.string.title_permisson_no_ask_again)).u(true, i.e("#006cff"), new PushPermissionTipDialogNew$createView$5(this)).g().a(new PushPermissionTipDialogNew$createView$6(this)).build();
    }

    private static final void f(PushPermissionTipDialogNew r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void g(PushPermissionTipDialogNew r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.onCanceled();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.g;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r3) {
        Intrinsics.checkNotNullParameter(r3, "dialog");
        Window r0 = r3.getWindow();
        if (r0 == null) goto L6;
        r0.setContentView(R.layout.layout_push_tip_dialog_new);
        r3.setCanceledOnTouchOutside(false);
        r0.setBackgroundDrawableResource(R.color.transparent);
        e(r0);
        r0.setWindowAnimations(R.style.DialogAnimation);
        return;
    }
}
