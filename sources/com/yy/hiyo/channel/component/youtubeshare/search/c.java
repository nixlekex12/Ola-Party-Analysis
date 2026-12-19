package com.yy.hiyo.channel.component.youtubeshare.search;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.databinding.o4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends androidx.fragment.app.c {
    private final int h;

    @Nullable
    private o4 i;

    @Nullable
    private Function0<String> j;

    public c(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        this.h = r3;
    }

    public static /* synthetic */ void a(c r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(c r0, View r1) {
        e(r0, r1);
    }

    private final o4 c() {
        o4 r0 = this.i;
        Intrinsics.e(r0);
        return r0;
    }

    private final void d() {
        c().c.setOnClickListener(new a(this));
        c().b.setOnClickListener(new b(this));
    }

    private static final void e(c r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_copylink_click").p("user_role", String.valueOf(r2.h)));
        Function0<String> r4 = r2.j;
        if (r4 == null) goto L6;
        String r5 = r4.invoke();
        if (r5 == null) goto L6;
    L8:
        if (r5.length() != 0) goto L10;
        boolean r0 = true;
    L11:
        if (r0 == false) goto L13;
        ToastUtils.l(r2.getContext(), R.string.title_share_link_copy_link_fail);
    L14:
        r2.dismiss();
        return;
    L13:
        com.yy.base.utils.h.a(r5);
        goto L14
    L10:
        r0 = false;
    L6:
        r5 = "";
        goto L8
    }

    private static final void f(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }

    public final void g(@Nullable Function0<String> r1) {
        this.j = r1;
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        setStyle(0, android.R.style.Theme.Material.Light.NoActionBar.Fullscreen);
    }

    @Override // androidx.fragment.app.c
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle r4) {
        Dialog r5 = super.onCreateDialog(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "super.onCreateDialog(savedInstanceState)");
        r5.setCanceledOnTouchOutside(true);
        r5.requestWindowFeature(1);
        Window r0 = r5.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.dimAmount = 0.5f;
        r0.setAttributes(r1);
        r0.addFlags(2);
        r0.setLayout(-1, CommonExtensionsKt.d(150).intValue());
        r0.setGravity(80);
        r0.setWindowAnimations(R.style.popupWindowAnim);
    L5:
        return r5;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater r1, @Nullable ViewGroup r2, @Nullable Bundle r3) {
        Intrinsics.checkNotNullParameter(r1, "inflater");
        this.i = o4.c(r1, r2, false);
        return c().b();
    }

    @Override // androidx.fragment.app.c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View r2, @Nullable Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super.onViewCreated(r2, r3);
        d();
    }
}
