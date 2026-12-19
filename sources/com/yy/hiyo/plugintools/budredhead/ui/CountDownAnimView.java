package com.yy.hiyo.plugintools.budredhead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CountDownAnimView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.j d;
    private boolean f;
    private boolean g;

    @Nullable
    private Function0<Unit> h;

    @NotNull
    private final kotlin.j i;

    public CountDownAnimView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.j r6 = com.yy.hiyo.plugintools.databinding.j.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…AnimViewBinding::inflate)");
        this.d = r6;
        this.g = true;
        this.i = kotlin.k.b(new CountDownAnimView$timer$2(this));
        FontUtils.d(r6.d, FontUtils.b(FontUtils.FontType.HagoTitle));
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.plugintools.databinding.j.b(r7, this);
        goto L7
    }

    private final com.yy.hiyo.channel.pk.b getTimer() {
        return (com.yy.hiyo.channel.pk.b) this.i.getValue();
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.databinding.j r3(CountDownAnimView r0) {
        return r0.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.h = r2;
    }

    public final void t3() {
        this.g = true;
        y3();
    }

    public final boolean u3() {
        if (this.f == false) goto L5;
    L8:
        return true;
    L5:
        if (this.g == true) goto L8;
        return false;
    }

    public final void v3() {
        this.g = false;
    }

    public final void w3(@NotNull String r2, int r3, @NotNull ViewGroup r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r4, "parent");
        this.f = true;
        this.g = false;
        this.d.f.setImageResource(r3);
        this.d.c.setText(r2);
        YYTextView r6 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.countDownTv");
        com.yy.weight.extensions.k.E(r6);
        YYImageView r7 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.playsImg");
        com.yy.weight.extensions.k.Y(r7);
        YYTextView r8 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.contentTv");
        com.yy.weight.extensions.k.Y(r8);
        getTimer().g(r5);
        if (getParent() != null) goto L5;
    L13:
        r4.addView(this);
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r9 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r9).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    public final void y3() {
        Function0<Unit> r0 = this.h;
        if (r0 == null) goto L5;
        r0.invoke();
    L5:
        getTimer().i();
        if (getParent() != null) goto L8;
    L16:
        this.f = false;
        this.h = null;
        return;
    L8:
        if ((getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(this);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    }
}
