package com.yy.hiyo.channel.component.newcomer;

import android.app.Dialog;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements f {

    @Nullable
    private final a a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private RoundImageView d;
    public Dialog f;

    public interface a {
        void a();

        void b();

        @NotNull
        String getGiftIcon();
    }

    public c(@Nullable a r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(c r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(c r0, View r1) {
        f(r0, r1);
    }

    private final void d() {
        RecycleImageView r0 = this.b;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new com.yy.hiyo.channel.component.newcomer.a(this));
    L5:
        YYTextView r1 = this.c;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new b(this));
        return;
    }

    private static final void e(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c().dismiss();
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    private static final void f(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c().dismiss();
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private final void g() {
        RoundImageView r0 = this.d;
        a r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.getGiftIcon();
    L6:
        g.C(r0, r2, 90, 90);
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @NotNull
    public final Dialog c() {
        Dialog r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mDialog");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.r2;
    }

    public final void h(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        Intrinsics.e(r2);
        h(r2);
        r2.setContentView(R.layout.dialog_get_gift_layout);
        r2.setCancelable(true);
        this.b = (RecycleImageView) r2.findViewById(R.id.closedBtn);
        this.c = (YYTextView) r2.findViewById(R.id.sendBtn);
        this.d = (RoundImageView) r2.findViewById(R.id.giftIcon);
        g();
        d();
    }
}
