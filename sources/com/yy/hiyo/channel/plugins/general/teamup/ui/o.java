package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a j = null;
    private final boolean a;

    @NotNull
    private final String b;

    @NotNull
    private final ITeamUpGameProfileService.d c;

    @Nullable
    private View d;

    @Nullable
    private Dialog f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYView i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public o(boolean r2, @NotNull String r3, @NotNull ITeamUpGameProfileService.d r4) {
        Intrinsics.checkNotNullParameter(r3, "cardId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(o r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(o r0, View r1) {
        d(r0, r1);
    }

    private final void c() {
        int r0 = 0;
        com.yy.base.logger.m.l("TeamUpEditPanel", "initData", new Object[0]);
        YYTextView r1 = this.g;
        if (r1 == null) goto L5;
        r1.setOnClickListener(new m(this));
    L5:
        YYTextView r2 = this.h;
        if (r2 == null) goto L8;
        r2.setOnClickListener(new n(this));
    L8:
        YYTextView r3 = this.g;
        if (r3 != null) goto L12;
    L16:
        YYView r4 = this.i;
        if (r4 != null) goto L20;
        return;
    L20:
        if (this.a == true) goto L23;
        r0 = 8;
    L23:
        r4.setVisibility(r0);
        return;
    L12:
        if (this.a == false) goto L14;
        int r5 = 0;
    L15:
        r3.setVisibility(r5);
        goto L16
    L14:
        r5 = 8;
        goto L15
    }

    private static final void d(o r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.q7();
        Dialog r2 = r0.f;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private static final void e(o r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.T6(r1.b);
        Dialog r3 = r1.f;
        if (r3 == null) goto L6;
        r3.dismiss();
        return;
    }

    private final void f() {
        com.yy.base.logger.m.l("TeamUpEditPanel", "initView", new Object[0]);
        View r0 = this.d;
        YYView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tvEdit);
    L6:
        this.g = r2;
        View r3 = this.d;
        if (r3 == null) goto L9;
        YYTextView r4 = (YYTextView) r3.findViewById(R.id.tvCancel);
    L10:
        this.h = r4;
        View r5 = this.d;
        if (r5 == null) goto L13;
        r1 = (YYView) r5.findViewById(R.id.line);
    L13:
        this.i = r1;
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void g(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L9;
        r1.gravity = 80;
        r1.width = -1;
        Window r4 = r3.getWindow();
        Intrinsics.e(r4);
        r4.setAttributes(r1);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.b1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.f = r4;
        if (r4 == null) goto L6;
        g(r4);
        View r0 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_teamup_card_edit_dialog, null);
        this.d = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        f();
        c();
        return;
    }
}
