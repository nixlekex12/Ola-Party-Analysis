package com.yy.hiyo.channel.component.teamup.match;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.databinding.u4;
import com.yy.hiyo.channel.x2;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e extends YYConstraintLayout {

    @NotNull
    private final u4 d;

    @Nullable
    private a f;

    public interface a {
        void a();

        void b();
    }

    public e(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        u4 r6 = u4.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…acthViewBinding::inflate)");
        this.d = r6;
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = u4.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void r3(e r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(e r0, View r1) {
        w3(r0, r1);
    }

    private final void u3() {
        this.d.d.setOnClickListener(new c(this));
        this.d.g.setOnClickListener(new d(this));
    }

    private static final void v3(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void w3(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void z3(e r0, boolean r1, Function0 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.y3(r1, r2);
    }

    @Nullable
    public final a getClickCallback() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setClickCallback(@Nullable a r1) {
        this.f = r1;
    }

    public final void t3(boolean r4) {
        if (r4 == false) goto L21;
        YYTextView r5 = this.d.h;
        if (r5 == null) goto L8;
        r5.setText(x0.k(R.string.btn_assist_game_cancel_match));
    L8:
        RecycleImageView r6 = this.d.b;
        if (r6 == null) goto L12;
        r6.setVisibility(0);
    L12:
        RecycleImageView r7 = this.d.c;
        if (r7 == null) goto L16;
        r7.setVisibility(8);
    L16:
        YYSvgaImageView r8 = this.d.f;
        if (r8 == null) goto L20;
        r8.setVisibility(0);
    L20:
        i.n(this.d.f, x2.b.f(), true, R.drawable.icon_teamup_game_match, R.drawable.icon_teamup_game_match);
        return;
    L21:
        YYTextView r9 = this.d.h;
        if (r9 == null) goto L25;
        r9.setText(x0.k(R.string.btn_assist_game_quick_match));
    L25:
        RecycleImageView r10 = this.d.b;
        if (r10 == null) goto L29;
        r10.setVisibility(8);
    L29:
        RecycleImageView r11 = this.d.c;
        if (r11 == null) goto L33;
        r11.setVisibility(0);
    L33:
        YYSvgaImageView r12 = this.d.f;
        if (r12 == null) goto L39;
        r12.setVisibility(8);
        return;
    }

    public final void y3(boolean r2, @Nullable Function0<Unit> r3) {
        if (r2 == false) goto L12;
        YYLinearLayout r4 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.modifyLayout");
        if (r4.getVisibility() != 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 == true) goto L11;
        if (r3 == null) goto L11;
        r3.invoke();
    L11:
        YYLinearLayout r6 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.modifyLayout");
        k.Y(r6);
        return;
    L7:
        r5 = false;
        goto L8
    L12:
        YYLinearLayout r7 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.modifyLayout");
        k.E(r7);
    }
}
