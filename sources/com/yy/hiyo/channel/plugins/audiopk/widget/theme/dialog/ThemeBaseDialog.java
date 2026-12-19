package com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import com.live.party.R;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import com.yy.hiyo.mvp.base.q;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ThemeBaseDialog implements com.yy.framework.core.ui.dialog.frame.f, n {

    @NotNull
    private final kotlin.j a;
    private Dialog b;
    private int c;
    private int d;

    @Nullable
    private String f;
    private ThemeImageView g;
    private TextView h;
    private boolean i;

    public ThemeBaseDialog() {
        this.a = k.b(new ThemeBaseDialog$lifecycleRegistry$2(this));
        TeamTheme r0 = TeamTheme.TEAM_THEME_NONE;
        this.c = r0.getValue();
        this.d = r0.getValue();
        this.i = true;
    }

    public static /* synthetic */ void a(ThemeBaseDialog r0, DialogInterface r1) {
        e(r0, r1);
    }

    private final void b() {
        h();
        d().o(Lifecycle.State.DESTROYED);
    }

    private final q d() {
        return (q) this.a.getValue();
    }

    private static final void e(ThemeBaseDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b();
    }

    private final void n() {
        String r0 = this.f;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        TextView r4 = null;
        ThemeImageView r5 = null;
        if (r1 == false) goto L19;
        TextView r2 = this.h;
        if (r2 != null) goto L14;
        Intrinsics.x("titleTv");
        r2 = null;
    L14:
        r2.setVisibility(8);
        ThemeImageView r3 = this.g;
        if (r3 != null) goto L17;
        Intrinsics.x("titleBg");
    L18:
        r5.setVisibility(8);
        return;
    L17:
        r5 = r3;
        goto L18
    L19:
        TextView r6 = this.h;
        if (r6 != null) goto L22;
        Intrinsics.x("titleTv");
        r6 = null;
    L22:
        r6.setVisibility(0);
        ThemeImageView r7 = this.g;
        if (r7 != null) goto L25;
        Intrinsics.x("titleBg");
        r7 = null;
    L25:
        r7.setVisibility(0);
        TextView r8 = this.h;
        if (r8 != null) goto L28;
        Intrinsics.x("titleTv");
    L29:
        r4.setText(this.f);
        return;
    L28:
        r4 = r8;
        goto L29
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    protected final void c() {
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        Dialog r0 = this.b;
        if (r0 != null) goto L7;
        Intrinsics.x("dialog");
        r0 = null;
    L7:
        r0.dismiss();
        return;
    }

    protected abstract void f(@NotNull View r1);

    @NotNull
    protected abstract View g(@NotNull ViewGroup r1);

    @Override // androidx.lifecycle.n
    @NotNull
    public Lifecycle getLifecycle() {
        return d();
    }

    protected abstract void h();

    protected abstract void i(@NotNull Dialog r1);

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.b = r3;
        d().o(Lifecycle.State.INITIALIZED);
        i(r3);
        r3.setOnDismissListener(new a(this));
        r3.setContentView(R.layout.dialog_pk_theme_base_dialog);
        if (this.i == true) goto L9;
        Window r0 = r3.getWindow();
        if (r0 == null) goto L9;
        r0.setDimAmount(0.0f);
    L9:
        View r1 = r3.findViewById(R.id.titleBg);
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.findViewById(R.id.titleBg)");
        this.g = (ThemeImageView) r1;
        View r2 = r3.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(r2, "dialog.findViewById(R.id.title)");
        this.h = (TextView) r2;
        n();
        FrameLayout r4 = (FrameLayout) r3.findViewById(R.id.contentView);
        Intrinsics.checkNotNullExpressionValue(r4, "this");
        View r5 = g(r4);
        r4.addView(r5);
        f(r5);
        d().o(Lifecycle.State.CREATED);
        j(this.c, this.d);
        d().o(Lifecycle.State.STARTED);
    }

    protected void j(int r3, int r4) {
        if (r3 != TeamTheme.TEAM_THEME_NONE.getValue()) goto L5;
        return;
    L5:
        ThemeImageView r5 = this.g;
        if (r5 != null) goto L8;
        Intrinsics.x("titleBg");
        r5 = null;
    L8:
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r0 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        r5.setThemeBuilder(r0.F(r0.h(), r3).d(this));
    }

    public final void k(boolean r1) {
        this.i = r1;
    }

    public final void l(int r3, int r4) {
        this.c = r3;
        this.d = r4;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L6;
        j(r3, r4);
        return;
    }

    public final void m(@Nullable String r2) {
        if (Intrinsics.c(r2, this.f) == false) goto L5;
        return;
    L5:
        this.f = r2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        n();
        return;
    }
}
