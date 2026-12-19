package com.yy.hiyo.plugintools.budredhead.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.plugintools.budredhead.callback.b a;

    @NotNull
    private final com.yy.hiyo.dyres.inner.d b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private RecycleImageView g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public o(@NotNull com.yy.hiyo.plugintools.budredhead.callback.b r2, @NotNull com.yy.hiyo.dyres.inner.d r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "dr");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(o r0, DialogInterface r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(o r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(o r0, View r1) {
        f(r0, r1);
    }

    private final void d(Dialog r6) {
        WindowManager.LayoutParams r2 = null;
        r6.setContentView(View.inflate(r6.getContext(), h(), null));
        Window r0 = r6.getWindow();
        if (r0 == null) goto L6;
        r2 = r0.getAttributes();
    L6:
        if (r2 == null) goto L9;
        r2.width = (int) (((double) a1.f().m()) * 0.778d);
    L9:
        if (r2 == null) goto L12;
        r2.height = (int) ((((double) a1.f().m()) * 0.778d) * 1.14d);
    L12:
        this.c = (YYTextView) r6.findViewById(R.id.recommendTitleTv);
        this.d = (YYTextView) r6.findViewById(R.id.contentTv);
        this.f = (YYTextView) r6.findViewById(R.id.bottom_tv);
        RecycleImageView r1 = (RecycleImageView) r6.findViewById(R.id.bgImg);
        this.g = r1;
        DyResLoader.a.f(r1, this.b);
        Window r3 = r6.getWindow();
        if (r3 == null) goto L15;
        r3.setGravity(17);
    L15:
        Window r4 = r6.getWindow();
        if (r4 == null) goto L19;
        r4.setAttributes(r2);
    L19:
        r6.findViewById(R.id.closeImg).setOnClickListener(new l(this));
        YYTextView r5 = this.f;
        if (r5 == null) goto L22;
        r5.setOnClickListener(new m(this));
    L22:
        r6.setOnDismissListener(new n(this));
    }

    private static final void e(o r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onClose();
    }

    private static final void f(o r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a();
    }

    private static final void g(o r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
    }

    private final int h() {
        return R.layout.layout_bud_redhead_upgrade_dialog;
    }

    private final void i() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.v2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r1) {
        if (r1 == null) goto L5;
        d(r1);
        return;
    }
}
