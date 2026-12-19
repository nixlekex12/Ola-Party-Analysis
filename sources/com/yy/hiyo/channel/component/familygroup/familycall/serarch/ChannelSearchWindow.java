package com.yy.hiyo.channel.component.familygroup.familycall.serarch;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.yy.architecture.LifecycleWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.databinding.j2;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelSearchWindow extends LifecycleWindow {

    @Nullable
    private g c;

    @NotNull
    private final j2 d;

    @NotNull
    private final j f;

    public ChannelSearchWindow(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull g0 r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callbacks");
        super(r3, r4, "SearchChannelWindow");
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j2 r7 = j2.c(r6);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …archPageBinding::inflate)");
        this.d = r7;
        this.f = k.a(LazyThreadSafetyMode.NONE, ChannelSearchWindow$listAdapter$2.INSTANCE);
        Bc();
        Cc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = j2.c(r8);
        goto L7
    }

    public static /* synthetic */ void Ac(ChannelSearchWindow r0, View r1) {
        Ec(r0, r1);
    }

    private final void Bc() {
        getBaseLayer().addView(this.d.b());
        this.d.f.setAdapter(getListAdapter());
        getListAdapter().w(new ChannelSearchWindow$createView$1(this));
    }

    private final void Cc() {
        this.d.b.setOnClickListener(new d(this));
        this.d.c.setOnClickListener(new e(this));
        this.d.d.setOnEditorActionListener(new f(this));
    }

    private static final void Ec(ChannelSearchWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        g r2 = r0.c;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    private static final void Fc(ChannelSearchWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.d.setText("");
    }

    private static final boolean Ic(ChannelSearchWindow r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != 3) goto L16;
        Editable r4 = r0.d.d.getText();
        if (r4 == null) goto L10;
        String r5 = r4.toString();
        if (r5 == null) goto L10;
        String r6 = kotlin.text.h.f1(r5).toString();
        if (r6 == null) goto L10;
    L11:
        g r7 = r0.c;
        if (r7 == null) goto L17;
        r7.Tw(r6);
        return true;
    L17:
        return true;
    L10:
        r6 = "";
        goto L11
    L16:
        return true;
    }

    private final c getListAdapter() {
        return (c) this.f.getValue();
    }

    public static /* synthetic */ void wc(ChannelSearchWindow r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ boolean xc(ChannelSearchWindow r0, TextView r1, int r2, KeyEvent r3) {
        return Ic(r0, r1, r2, r3);
    }

    public final void Jc(@NotNull List<a> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        if (r2.isEmpty() == false) goto L5;
        this.d.g.showNoDataCenter();
        return;
    L5:
        this.d.g.hideAllStatus();
        getListAdapter().v(r2);
    }

    @Nullable
    public final g getSearchCallback() {
        return this.c;
    }

    public final void setSearchCallback(@Nullable g r1) {
        this.c = r1;
    }
}
