package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.l1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    public static final a b = null;

    @NotNull
    private final l1 a;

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

    public c(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, R.style.normal_yydialog);
        l1 r0 = l1.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(layoutInflater)");
        this.a = r0;
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams((w0.j(r4) * 5) / 6, -2);
        setContentView(r0.b(), r1);
        YYTextView r5 = r0.g;
        if (r5 == null) goto L6;
        r5.setOnClickListener(new b(this));
        return;
    }

    public static /* synthetic */ void p(c r0, View r1) {
        r(r0, r1);
    }

    private static final void r(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }
}
