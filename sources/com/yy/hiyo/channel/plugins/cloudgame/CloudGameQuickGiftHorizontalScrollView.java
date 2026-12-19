package com.yy.hiyo.channel.plugins.cloudgame;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import com.yy.hiyo.channel.cbase.module.radio.screen.ScreenSwipeContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CloudGameQuickGiftHorizontalScrollView extends HorizontalScrollView {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public CloudGameQuickGiftHorizontalScrollView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public CloudGameQuickGiftHorizontalScrollView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r6) {
        ViewParent r0 = null;
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.getAction());
    L6:
        boolean r2 = true;
        if (r1 == null) goto L22;
        if (r1.intValue() != 0) goto L22;
        ViewParent r3 = getParent();
        if (r3 == null) goto L19;
        ViewParent r4 = r3.getParent();
        if (r4 == null) goto L19;
        ViewParent r5 = r4.getParent();
        if (r5 == null) goto L19;
        r0 = r5.getParent();
    L19:
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L46;
        ((ScreenSwipeContainer) r0).setChildIntercept(true);
    L46:
        return super.onInterceptTouchEvent(r6);
    L22:
        if (r1 == null) goto L28;
        if (r1.intValue() != 1) goto L28;
    L34:
        if (r2 == false) goto L46;
        ViewParent r7 = getParent();
        if (r7 == null) goto L43;
        ViewParent r8 = r7.getParent();
        if (r8 == null) goto L43;
        ViewParent r9 = r8.getParent();
        if (r9 == null) goto L43;
        r0 = r9.getParent();
    L43:
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L46;
        ((ScreenSwipeContainer) r0).setChildIntercept(false);
    L28:
        if (r1 != null) goto L31;
    L33:
        r2 = false;
        goto L34
    L31:
        if (r1.intValue() != 3) goto L33;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r6) {
        ViewParent r0 = null;
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.getAction());
    L6:
        boolean r3 = true;
        if (r1 == null) goto L13;
        if (r1.intValue() != 1) goto L13;
    L19:
        if (r3 == false) goto L31;
        ViewParent r2 = getParent();
        if (r2 == null) goto L28;
        ViewParent r4 = r2.getParent();
        if (r4 == null) goto L28;
        ViewParent r5 = r4.getParent();
        if (r5 == null) goto L28;
        r0 = r5.getParent();
    L28:
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L31;
        ((ScreenSwipeContainer) r0).setChildIntercept(false);
    L31:
        return super.onTouchEvent(r6);
    L13:
        if (r1 != null) goto L16;
    L18:
        r3 = false;
        goto L19
    L16:
        if (r1.intValue() != 3) goto L18;
    L5:
        r1 = null;
        goto L6
    }
}
