package com.yy.hiyo.channel.plugins.ktv.guide;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.n;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final Context a;
    private final View b;

    @Nullable
    private PopupWindow c;

    public b(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r3;
        this.b = View.inflate(r3, R.layout.layout_ktv_select_song_guide_bubble, null);
    }

    public static /* synthetic */ void a(PopupWindow.OnDismissListener r0) {
        d(r0);
    }

    private static final void d(PopupWindow.OnDismissListener r1) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        r1.onDismiss();
    }

    public final void b() {
        PopupWindow r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        r0.dismiss();
        return;
    }

    public final void c(@NotNull View r4, @NotNull final PopupWindow.OnDismissListener r5) {
        Intrinsics.checkNotNullParameter(r4, "anchor");
        Intrinsics.checkNotNullParameter(r5, "listener");
        PopupWindow r0 = this.c;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        return;
    L10:
        if (this.c != null) goto L12;
        PopupWindow r2 = new PopupWindow(this.b, -2, -2);
        r2.setOutsideTouchable(true);
        r2.setBackgroundDrawable(new ColorDrawable(0));
        r2.setOnDismissListener(new a(r5));
        this.c = r2;
    L12:
        PopupWindow r6 = this.c;
        Intrinsics.e(r6);
        n.c(r6, r4, CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(-32).intValue(), 8388629);
        return;
    L5:
        r1 = null;
        goto L7
    }
}
