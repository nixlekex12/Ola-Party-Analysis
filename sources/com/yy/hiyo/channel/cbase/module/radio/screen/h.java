package com.yy.hiyo.channel.cbase.module.radio.screen;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.y;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class h implements com.yy.hiyo.channel.cbase.module.radio.screen.a {

    @NotNull
    public static final a g = null;

    @Nullable
    private View a;

    @Nullable
    private RelativeLayout b;

    @Nullable
    private View c;

    @Nullable
    private y d;

    @Nullable
    private b e;

    @Nullable
    private c f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public h() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.screen.a
    public void a(boolean r4) {
        m.l("ScreenSwipeHelper", "updateScreenState isClose: " + r4, new Object[0]);
        y r0 = this.d;
        if (r0 == null) goto L5;
        r0.D2("key_radio_screen_close", Boolean.valueOf(r4));
    L5:
        b r1 = this.e;
        if (r1 == null) goto L9;
        r1.a(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.screen.a
    public void b(int r8) {
        View r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof ViewGroup) == false) goto L25;
        ViewGroup r1 = (ViewGroup) r0;
        int r2 = r1.getChildCount();
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L26;
        View r4 = r1.getChildAt(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getChildAt(index)");
        if (r4.getVisibility() != 0) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L18;
        if (r4.getMeasuredHeight() <= 0) goto L18;
        if (r4.getBottom() >= (r1.getMeasuredHeight() / 2)) goto L18;
        r4.scrollTo(r8, 0);
    L18:
        r3 = r3 + 1;
        goto L7
    L11:
        r5 = false;
        goto L12
    L26:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.screen.a
    public void c() {
        View r0 = this.c;
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L7;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.screen.ScreenSwipeContainer");
        if (((ScreenSwipeContainer) r0).D3() == true) goto L7;
        return;
    L7:
        View r1 = this.a;
        if (r1 != null) goto L10;
        return;
    L10:
        if ((r1 instanceof ViewGroup) == false) goto L30;
        ViewGroup r2 = (ViewGroup) r1;
        int r3 = r2.getChildCount();
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L31;
        View r5 = r2.getChildAt(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "getChildAt(index)");
        if (r5.getVisibility() != 0) goto L16;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L23;
        if (r5.getMeasuredHeight() <= 0) goto L23;
        if (r5.getBottom() >= (r2.getMeasuredHeight() / 2)) goto L23;
        r5.scrollTo(0, 0);
    L23:
        r4 = r4 + 1;
        goto L12
    L16:
        r6 = false;
        goto L17
    L31:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.screen.a
    public void d(int r2) {
        c r0 = this.f;
        if (r0 == null) goto L9;
        if (r2 != 0) goto L6;
        boolean r3 = true;
    L7:
        r0.a(r3);
        return;
    L6:
        r3 = false;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.screen.a
    public void e(int r5) {
        m.l("ScreenSwipeHelper", "scrollTo x = " + r5, new Object[0]);
        View r0 = this.a;
        if (r0 == null) goto L5;
        r0.scrollTo(r5, 0);
    L5:
        RelativeLayout r1 = this.b;
        if (r1 == null) goto L9;
        r1.scrollTo(r5, 0);
        return;
    }

    public final boolean f() {
        View r0 = this.c;
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L5;
        ScreenSwipeContainer r1 = (ScreenSwipeContainer) r0;
    L7:
        if (r1 != null) goto L9;
        return true;
    L9:
        return true ^ r1.C3();
    L5:
        r1 = null;
        goto L7
    }

    public final void g(@Nullable Context r3, @Nullable View r4, @Nullable View r5, @NotNull RelativeLayout r6, @Nullable y r7) {
        Intrinsics.checkNotNullParameter(r6, "extLayer");
        m.l("ScreenSwipeHelper", "initSwipeView", new Object[0]);
        if (r4 == null) goto L10;
        if (r5 == null) goto L12;
        this.a = r4;
        this.b = r6;
        this.c = r5;
        this.d = r7;
        if ((r5 instanceof ScreenSwipeContainer) == false) goto L11;
        ((ScreenSwipeContainer) r5).setCallBack(this);
        return;
    L11:
        return;
    L12:
        return;
    }

    public final void h() {
        m.l("ScreenSwipeHelper", "onDestroy", new Object[0]);
        View r0 = this.c;
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L5;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.screen.ScreenSwipeContainer");
        ((ScreenSwipeContainer) r0).setCallBack(null);
    L5:
        this.c = null;
        this.a = null;
        this.b = null;
    }

    public final void i(boolean r5) {
        boolean r0 = f();
        m.l("ScreenSwipeHelper", "resetScreenSwipeContainerVisible " + hashCode() + ", visible: " + r0 + ", isReusePage: " + r5, new Object[0]);
        if (r0 == true) goto L10;
        k(true);
        if (r5 == false) goto L11;
        View r6 = this.a;
        if (r6 == null) goto L12;
        k.J(r6);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void j(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.e = r2;
    }

    public final void k(boolean r5) {
        m.l("ScreenSwipeHelper", "setScreenSwipeContainerVisible, " + hashCode() + " : " + r5, new Object[0]);
        View r0 = this.c;
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L6;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.screen.ScreenSwipeContainer");
        ScreenSwipeContainer.W3((ScreenSwipeContainer) r0, !r5, false, 2, null);
        return;
    }

    public final void l(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f = r2;
    }

    public final void m(boolean r4) {
        m.l("ScreenSwipeHelper", "videoModeChange videoMode: " + r4, new Object[0]);
        View r0 = this.c;
        if ((r0 instanceof ScreenSwipeContainer) == false) goto L6;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.screen.ScreenSwipeContainer");
        ((ScreenSwipeContainer) r0).X3(r4);
        return;
    }
}
