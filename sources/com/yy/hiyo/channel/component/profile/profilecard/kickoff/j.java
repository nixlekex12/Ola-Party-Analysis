package com.yy.hiyo.channel.component.profile.profilecard.kickoff;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.databinding.u3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final u3 a;

    @NotNull
    private final View b;

    @Nullable
    private Dialog c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @NotNull
    private CharSequence g;

    public j() {
        u3 r0 = u3.c(LayoutInflater.from(com.yy.base.g.b));
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(LayoutInflater.f…ext.sApplicationContext))");
        this.a = r0;
        YYConstraintLayout r1 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        this.b = r1;
        this.g = "";
        b();
    }

    public static /* synthetic */ void a(j r0, View r1) {
        c(r0, r1);
    }

    private final void b() {
        this.d = (YYTextView) this.b.findViewById(R.id.tv_content);
        if (TextUtils.isEmpty(this.g) == true) goto L8;
        YYTextView r0 = this.d;
        if (r0 == null) goto L8;
        r0.setText(this.g);
    L8:
        YYTextView r1 = (YYTextView) this.b.findViewById(R.id.okBtn);
        this.f = r1;
        if (r1 == null) goto L12;
        r1.setOnClickListener(new i(this));
        return;
    }

    private static final void c(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.c;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void d(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        this.g = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        this.c = r2;
        if (r2 == null) goto L6;
        r2.setContentView(this.b);
        r2.setCancelable(true);
        r2.setCanceledOnTouchOutside(true);
        return;
    }
}
