package com.yy.hiyo.channel.component.profile.profilecard.kickoff;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.databinding.x3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class m extends com.yy.framework.core.ui.l {

    @NotNull
    public static final a f = null;

    @NotNull
    private final b a;
    private final int b;

    @Nullable
    private DefaultWindow c;

    @NotNull
    private final x3 d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public m(@Nullable Context r3, @NotNull b r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3);
        this.a = r4;
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        x3 r8 = x3.c(r7, this, false);     // Catch: Exception -> L5
    L7:
        this.d = r8;
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -2);
        r9.addRule(12);
        setContent(r8.b(), r9);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = x3.c(r10, this, false);
        goto L7
    }

    public static /* synthetic */ void U(m r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void V(m r0, View r1) {
        Z(r0, r1);
    }

    private final void W() {
        com.yy.base.logger.m.l("ReportGuidePanel", "clickBtn1 type:" + this.b, new Object[0]);
        if (this.b != 1) goto L5;
        this.a.b();
    L6:
        Y();
        return;
    L5:
        this.a.a();
        goto L6
    }

    private final void X() {
        com.yy.base.logger.m.l("ReportGuidePanel", "clickBtn2 type:" + this.b, new Object[0]);
        if (this.b != 1) goto L5;
        this.a.a();
    L6:
        Y();
        return;
    L5:
        this.a.b();
        goto L6
    }

    private static final void Z(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.W();
    }

    private static final void b0(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X();
    }

    private final void initView() {
        this.d.b.setOnClickListener(new k(this));
        this.d.c.setOnClickListener(new l(this));
        int r0 = this.b;
        if (r0 != 1) goto L7;
        this.d.f.setText(x0.k(R.string.kick_off_success_tip1_content));
        this.d.b.setText(x0.k(R.string.btn_report_tips));
        YYTextView r1 = this.d.c;
        String r2 = x0.k(R.string.short_tips_turn_off);
    L5:
        r1.setText(r2);
        return;
    L7:
        if (r0 != 2) goto L10;
    L8:
        this.d.f.setText(x0.k(R.string.kick_off_success_tip2_content));
        this.d.b.setText(x0.k(R.string.kick_off_btn_ignore));
        r1 = this.d.c;
        r2 = x0.k(R.string.btn_add_shortcut_setting);
        goto L5
    L10:
        if (r0 == 3) goto L8;
    }

    public final void Y() {
        com.yy.base.logger.m.l("ReportGuidePanel", "hidePanel type:" + this.b, new Object[0]);
        DefaultWindow r0 = this.c;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this, true);
    L7:
        this.c = null;
    }

    public final void c0(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        com.yy.base.logger.m.l("ReportGuidePanel", "showPanel type:" + this.b, new Object[0]);
        this.c = r4;
        r4.getPanelLayer().xc(this, true);
        showBlackMask(true);
    }

    @NotNull
    public final b getCallback() {
        return this.a;
    }

    public final int getType() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
