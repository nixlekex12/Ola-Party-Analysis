package com.yy.weight.reddot;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class RedDotView extends View {

    @NotNull
    public static final a b = null;
    private static final int c = 0;
    private static final int d = 0;

    @Nullable
    private Drawable a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        c = R.drawable.shape_red_point;
        d = w0.d(8);
    }

    @JvmOverloads
    public RedDotView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        if (this.a != null) goto L5;
        setBackgroundResource(c);
    L5:
        post(new f(this));
    }

    public static /* synthetic */ void a(RedDotView r0) {
        b(r0);
    }

    private static final void b(RedDotView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2.width <= 0) goto L5;
        return;
    L5:
        if (r2.height > 0) goto L9;
        int r0 = d;
        r2.width = r0;
        r2.height = r0;
        return;
    }

    @Override // android.view.View
    public void setBackground(@Nullable Drawable r1) {
        this.a = r1;
        super.setBackground(r1);
    }
}
