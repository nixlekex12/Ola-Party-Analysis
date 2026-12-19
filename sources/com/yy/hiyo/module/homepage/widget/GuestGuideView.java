package com.yy.hiyo.module.homepage.widget;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.account.b;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.v;
import com.yy.framework.extension.c;
import com.yy.hiyo.home.databinding.f;
import com.yy.hiyo.login.s0;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GuestGuideView extends YYFrameLayout {
    private boolean a;

    @NotNull
    private final f b;

    @JvmOverloads
    public GuestGuideView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GuestGuideView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.a = true;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        f r8 = f.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Stu…uideViewBinding::inflate)");
        this.b = r8;
        setOnClickListener(new a());
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086809").p("function_id", "register_floating_window_show"));
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = f.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ GuestGuideView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(View r0) {
        hc(r0);
    }

    private static final void hc(View r3) {
        if (b.r() == false) goto L6;
        Message r4 = Message.obtain();
        r4.what = s0.a;
        Bundle r0 = new Bundle();
        r0.putInt("key_login_source", 0);
        r0.putString("key_guest_page_type", "guest");
        r4.setData(r0);
        v.r().v(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086809").p("function_id", "register_floating_window_click"));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
