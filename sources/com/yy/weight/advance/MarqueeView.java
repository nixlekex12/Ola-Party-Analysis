package com.yy.weight.advance;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ViewFlipper;
import com.live.party.R;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class MarqueeView<VIEW extends View, DATA> extends ViewFlipper implements Observer {
    private final int a;
    private final int b;

    @Nullable
    private b<VIEW, DATA> c;
    private boolean d;

    @Nullable
    private final d<VIEW, DATA> f;

    @NotNull
    private final j g;

    public static final class a extends com.yy.weight.advance.a {
        final /* synthetic */ MarqueeView<VIEW, DATA> a;

        a(MarqueeView<VIEW, DATA> r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.advance.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            super.onAnimationEnd(r2);
            this.a.c();
            if (r2 == null) goto L6;
            r2.setAnimationListener(null);
            return;
        }
    }

    @JvmOverloads
    public MarqueeView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        this.a = R.anim.marquee_view_in_bottom;
        this.b = R.anim.marquee_view_out_top;
        this.d = true;
        this.g = k.b(new MarqueeView$onClickListener$2(this));
        if (getInAnimation() != null) goto L5;
    L6:
        setInAnimation(r5, R.anim.marquee_view_in_bottom);
        setOutAnimation(r5, R.anim.marquee_view_out_top);
    L7:
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.marqueeAnimDuration});
        Intrinsics.checkNotNullExpressionValue(r7, "context.obtainStyledAttr… R.styleable.MarqueeView)");
        if (r7.hasValue(0) == false) goto L10;
        long r1 = r7.getInt(0, -1);
        getInAnimation().setDuration(r1);
        getOutAnimation().setDuration(r1);
    L10:
        r7.recycle();
        setOnClickListener(getOnClickListener());
        return;
    L5:
        if (getOutAnimation() != null) goto L7;
        goto L6
    }

    public static final /* synthetic */ b a(MarqueeView r0) {
        return r0.c;
    }

    public static final /* synthetic */ d b(MarqueeView r0) {
        return r0.f;
    }

    private final View.OnClickListener getOnClickListener() {
        return (View.OnClickListener) this.g.getValue();
    }

    protected void c() {
        if (getChildCount() <= 0) goto L5;
        removeAllViews();
    L5:
        b<VIEW, DATA> r0 = this.c;
        if (r0 == null) goto L15;
        List<VIEW> r1 = r0.f();
        if (r1 == null) goto L15;
        Iterator<VIEW> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L13;
        addView(r2.next());
        goto L11
    L13:
        return;
    L15:
        throw new RuntimeException("MarqueeFactory can not be null,please set factory.");
    }

    @Nullable
    public final b<VIEW, DATA> getMarqueeFactory() {
        return this.c;
    }

    public final void setMarqueeFactory(@NotNull b<VIEW, DATA> r2) {
        Intrinsics.checkNotNullParameter(r2, "factory");
        this.c = r2;
        r2.a(this);
        c();
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r2) {
        if (this.d == false) goto L5;
        super.setOnClickListener(r2);
        this.d = false;
        return;
    L5:
        if (r2 != null) goto L8;
        return;
    L8:
        throw new UnsupportedOperationException("This setOnClickListener method is not supported,please use setOnItemClickListener method.");
    }

    @Override // java.util.Observer
    public void update(@Nullable Observable r1, @Nullable Object r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c("UPDATE_DATA", r2.toString()) == false) goto L13;
        Animation r3 = getInAnimation();
        if (r3 != null) goto L9;
    L11:
        c();
        return;
    L9:
        if (r3.hasStarted() == false) goto L11;
        r3.setAnimationListener(new a(this));
        return;
    }
}
