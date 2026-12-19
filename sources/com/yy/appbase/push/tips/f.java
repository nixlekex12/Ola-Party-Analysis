package com.yy.appbase.push.tips;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private a a;
    private RecycleImageView b;
    private YYTextView c;

    @Nullable
    private PushPermissionTipManager.a d;

    public f(@NotNull String r2, @Nullable PushPermissionTipManager.a r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r4;
        this.d = r3;
    }

    public static /* synthetic */ void a(f r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(f r0, View r1) {
        d(r0, r1);
    }

    private final void c(Window r6) {
        View r0 = r6.findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.iv_avatar)");
        this.b = (RecycleImageView) r0;
        View r1 = r6.findViewById(R.id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.tv_user_name)");
        this.c = (YYTextView) r1;
        PushPermissionTipManager.a r2 = this.d;
        if (r2 == null) goto L19;
        RecycleImageView r3 = this.b;
        YYTextView r4 = null;
        if (r3 != null) goto L7;
        Intrinsics.x("ivIcon");
        r3 = null;
    L7:
        com.yy.base.imageloader.g.R(r3, r2.a(), R.drawable.icon_female_red);
        if (TextUtils.isEmpty(r2.b()) == false) goto L14;
        YYTextView r5 = this.c;
        if (r5 != null) goto L12;
        Intrinsics.x("tvUserName");
    L13:
        r4.setVisibility(8);
        goto L19
    L12:
        r4 = r5;
        goto L13
    L14:
        YYTextView r7 = this.c;
        if (r7 != null) goto L17;
        Intrinsics.x("tvUserName");
    L18:
        r4.setText(r2.b());
        goto L19
    L17:
        r4 = r7;
    L19:
        r6.findViewById(R.id.tv_permission_agree).setOnClickListener(new d(this));
        r6.findViewById(R.id.iv_push_tip_close).setOnClickListener(new e(this));
    }

    private static final void d(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void e(f r0, View r1) {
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
        r0.setContentView(R.layout.layout_push_tip_dialog_voice_room);
        r3.setCanceledOnTouchOutside(false);
        r0.setBackgroundDrawableResource(R.color.transparent);
        c(r0);
        r0.setWindowAnimations(R.style.DialogAnimation);
        return;
    }
}
