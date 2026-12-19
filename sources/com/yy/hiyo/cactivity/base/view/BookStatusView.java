package com.yy.hiyo.cactivity.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.cactivity.base.databinding.b;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BookStatusView extends YYLinearLayout {

    @NotNull
    private final b a;
    private boolean b;

    @JvmOverloads
    public BookStatusView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        b r7 = b.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…atusViewBinding::inflate)");
        this.a = r7;
        setGravity(17);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = b.b(r8, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r(boolean r3) {
        View r0 = this.a.getRoot();
        if (r3 == false) goto L5;
        r0.setBackgroundResource(R.drawable.ca_bg_f3f4f7_5_corner);
        this.a.b.setImageResource(R.drawable.ca_icon_booked);
        YYTextView r1 = this.a.c;
        int r2 = R.string.ca_status_booked;
    L6:
        r1.setText(x0.k(r2));
        this.b = r3;
        return;
    L5:
        r0.setBackgroundResource(R.drawable.bg_ffef16_corner_5);
        this.a.b.setImageResource(R.drawable.ca_icon_book);
        r1 = this.a.c;
        r2 = R.string.ca_status_book;
        goto L6
    }
}
