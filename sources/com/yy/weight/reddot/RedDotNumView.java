package com.yy.weight.reddot;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class RedDotNumView extends AppCompatTextView {

    @NotNull
    public static final a c = null;
    private static final int d = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;

    @Nullable
    private Integer a;
    private boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
        d = R.drawable.shape_red_point;
        f = w0.d(16);
        g = w0.d(8);
        h = w0.d(4);
    }

    @JvmOverloads
    public RedDotNumView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        k.H(this);
        setIncludeFontPadding(false);
        setGravity(17);
        setBackgroundResource(d);
        setTextColor(-1);
        setTextSize(2, 12.0f);
    }

    private final void b(int r3) {
        Integer r0 = this.a;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r0.intValue() <= 0) goto L8;
        if (r3 <= 0) goto L8;
        return;
    L8:
        ViewGroup.LayoutParams r4 = getLayoutParams();
        if (r4 == null) goto L13;
        r4.width = -2;
        int r1 = f;
        r4.height = r1;
        setLayoutParams(r4);
        setMinWidth(r1);
        int r5 = h;
        setPadding(r5, getPaddingTop(), r5, getPaddingBottom());
        return;
    L13:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final void d() {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L7;
        int r1 = g;
        r0.width = r1;
        r0.height = r1;
        setLayoutParams(r0);
        setMinWidth(0);
        setPadding(0, 0, 0, 0);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Nullable
    public final Integer getRedCount() {
        return this.a;
    }

    public final void setRedCount(int r4) {
        Integer r0 = this.a;
        if (r0 != null) goto L6;
    L8:
        if (r4 >= 0) goto L10;
        k.E(this);
    L26:
        this.a = Integer.valueOf(r4);
        return;
    L10:
        String r1 = "";
        k.Y(this);
        if (r4 != 0) goto L13;
        d();
        this.b = true;
        setText("");
        goto L26
    L13:
        b(r4);
        this.b = true;
        if (r4 <= 99) goto L20;
        StringBuilder r2 = new StringBuilder();
        Integer r3 = 99;
        String r5 = r3.toString();
        if (r5 == null) goto L19;
        r1 = r5;
    L19:
        r2.append(r1);
        r2.append('+');
        CharSequence r6 = r2.toString();
    L25:
        setText(r6);
        goto L26
    L20:
        String r7 = Integer.valueOf(r4).toString();
        if (r7 == null) goto L24;
        r1 = r7;
    L24:
        r6 = r1;
        goto L25
    L6:
        if (r4 != r0.intValue()) goto L8;
    }
}
