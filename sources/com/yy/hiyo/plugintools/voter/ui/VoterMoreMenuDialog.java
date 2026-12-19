package com.yy.hiyo.plugintools.voter.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.voter.data.VoterData;
import com.yy.hiyo.plugintools.voter.data.VoterStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VoterMoreMenuDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final com.yy.hiyo.plugintools.voter.callback.a b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @Nullable
    private Dialog f;

    @Nullable
    private View g;

    @Nullable
    private Context h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private YYView k;

    @Nullable
    private YYTextView l;

    public static final class a implements x {
        final /* synthetic */ VoterMoreMenuDialog a;

        a(VoterMoreMenuDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            this.a.e().l();
            this.a.i();
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    public VoterMoreMenuDialog(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull com.yy.hiyo.plugintools.voter.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.b(new VoterMoreMenuDialog$mService$2(this));
        this.d = kotlin.k.b(new VoterMoreMenuDialog$mBinder$2(this));
    }

    public static /* synthetic */ void a(Dialog r0, int r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void b(VoterMoreMenuDialog r0, View r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void c(VoterMoreMenuDialog r0, View r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void d(DialogInterface r0) {
        l(r0);
    }

    private final com.yy.base.event.kvo.helper.a g() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final com.yy.hiyo.plugintools.voter.service.a h() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mService>(...)");
        return (com.yy.hiyo.plugintools.voter.service.a) r0;
    }

    private final void j(final Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        View r1 = r0.getDecorView();
    L6:
        if (r1 == null) goto L9;
        r1.setSystemUiVisibility(2050);
    L9:
        Window r2 = r3.getWindow();
        if (r2 == null) goto L15;
        View r4 = r2.getDecorView();
        if (r4 == null) goto L16;
        r4.setOnSystemUiVisibilityChangeListener(new j(r3));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void k(Dialog r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Window r2 = r0.getWindow();
        if (r2 == null) goto L5;
        View r3 = r2.getDecorView();
    L6:
        if (r3 == null) goto L10;
        r3.setSystemUiVisibility(4354);
        return;
    L10:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void l(DialogInterface r0) {
    }

    private final void m() {
        YYTextView r0 = this.i;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new h(this));
    L5:
        YYTextView r1 = this.l;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new i(this));
        return;
    }

    private static final void n(VoterMoreMenuDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.j();
        r0.i();
    }

    private static final void o(VoterMoreMenuDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.r();
    }

    private final void p() {
        View r0 = this.g;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.endVoter);
    L6:
        this.i = r2;
        View r3 = this.g;
        if (r3 == null) goto L9;
        YYTextView r4 = (YYTextView) r3.findViewById(R.id.endVoterTip);
    L10:
        this.j = r4;
        View r5 = this.g;
        if (r5 == null) goto L13;
        YYView r6 = (YYView) r5.findViewById(R.id.line);
    L14:
        this.k = r6;
        View r7 = this.g;
        if (r7 == null) goto L17;
        r1 = (YYTextView) r7.findViewById(R.id.closeVoter);
    L17:
        this.l = r1;
        return;
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private final void q(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        Window r2 = r3.getWindow();
        Intrinsics.e(r2);
        r2.setAttributes(r1);
    L8:
        Window r4 = r3.getWindow();
        if (r4 == null) goto L11;
        r4.clearFlags(131072);
    L11:
        Window r5 = r3.getWindow();
        if (r5 == null) goto L15;
        r5.setSoftInputMode(4);
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void r() {
        Dialog r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getContext() == null) goto L13;
        Dialog r1 = this.f;
        if (r1 == null) goto L9;
        Context r2 = r1.getContext();
    L10:
        com.yy.framework.core.ui.dialog.frame.h r3 = new com.yy.framework.core.ui.dialog.frame.h(r2);
        e0 r4 = new e0();
        String r5 = x0.k(R.string.tips_menu_close_voter);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_menu_close_voter)");
        r4.q(r5);
        String r6 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.dialog_ok)");
        r4.s(r6);
        String r7 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.dialog_btn_no)");
        r4.o(r7);
        r4.n(new a(this));
        r3.x(r4);
        return;
    L9:
        r2 = null;
        goto L10
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final com.yy.hiyo.plugintools.voter.callback.a e() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.j f() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.l2;
    }

    public final void i() {
        Dialog r0 = this.f;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        g().a();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.f = r4;
        if (r4 == null) goto L6;
        this.h = r4.getContext();
        q(r4);
        View r0 = LayoutInflater.from(this.h).inflate(R.layout.layout_voter_more_menu_dialog, null);
        this.g = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        p();
        m();
        g().d(h().getData());
        r4.setOnDismissListener(new g());
        j(r4);
        return;
    }

    @KvoMethodAnnotation(name = "key_voter_status_key", sourceClass = VoterData.class)
    public final void onVoteStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (h().getData().getStatus() != VoterStatus.CLOSED) goto L7;
        i();
        return;
    L7:
        if (h().getData().getStatus() != VoterStatus.END) goto L19;
        YYTextView r3 = this.i;
        int r0 = 8;
        if (r3 == null) goto L12;
        r3.setVisibility(8);
    L12:
        YYTextView r4 = this.j;
        if (r4 == null) goto L16;
        r4.setVisibility(8);
    L16:
        YYView r5 = this.k;
        if (r5 == null) goto L32;
    L30:
        r5.setVisibility(r0);
        return;
    L32:
        return;
    L19:
        YYTextView r6 = this.i;
        r0 = 0;
        if (r6 == null) goto L23;
        r6.setVisibility(0);
    L23:
        YYTextView r7 = this.j;
        if (r7 == null) goto L27;
        r7.setVisibility(0);
    L27:
        r5 = this.k;
        if (r5 != null) goto L30;
    }
}
