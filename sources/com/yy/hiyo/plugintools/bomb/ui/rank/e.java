package com.yy.hiyo.plugintools.bomb.ui.rank;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a b = null;

    @Nullable
    private YYTextView a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public e() {
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        b(r0, r1);
    }

    private static final void b(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.w2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r8) {
        if (r8 == null) goto L23;
        WindowManager.LayoutParams r2 = null;
        View r0 = View.inflate(r8.getContext(), R.layout.layout_rank_rule_dialog, null);
        r8.setContentView(r0);
        Window r1 = r8.getWindow();
        if (r1 == null) goto L6;
        r2 = r1.getAttributes();
    L6:
        if (r2 == null) goto L9;
        r2.width = (int) (((double) a1.f().m()) * 0.861d);
    L9:
        if (r2 == null) goto L12;
        r2.height = -2;
    L12:
        Window r3 = r8.getWindow();
        if (r3 == null) goto L15;
        r3.setGravity(17);
    L15:
        Window r4 = r8.getWindow();
        if (r4 == null) goto L19;
        r4.setAttributes(r2);
    L19:
        YYTextView r5 = (YYTextView) r0.findViewById(R.id.okBtn);
        this.a = r5;
        if (r5 == null) goto L24;
        r5.setOnClickListener(new d(r8));
        return;
    L24:
        return;
    }
}
