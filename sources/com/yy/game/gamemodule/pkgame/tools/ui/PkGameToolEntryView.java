package com.yy.game.gamemodule.pkgame.tools.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.game.databinding.b0;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGameToolEntryView extends FrameLayout {

    @NotNull
    private final b0 a;
    private boolean b;
    private final int c;

    @NotNull
    private final kotlin.j d;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.tools.ui.PkGameToolEntryView$1, reason: invalid class name */
    static final class AnonymousClass1 extends Lambda implements Function1<RecycleImageView, Unit> {
        final /* synthetic */ PkGameToolEntryView this$0;

        AnonymousClass1(PkGameToolEntryView r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(PkGameToolEntryView r0, View r1) {
            invoke$lambda$0(r0, r1);
        }

        private static final void invoke$lambda$0(PkGameToolEntryView r3, View r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            m.l("PkGameToolEntryView", "toolPanel out side click, hide panel", new Object[0]);
            PkGameToolEntryView.g(r3, false);
            PkGameToolEntryView.e(r3).f();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RecycleImageView r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull RecycleImageView r4) {
            Intrinsics.checkNotNullParameter(r4, "it");
            m.l("PkGameToolEntryView", "toolEntryIcon click, isShowPanel:" + PkGameToolEntryView.f(this.this$0), new Object[0]);
            if (PkGameToolEntryView.f(this.this$0) == false) goto L5;
            PkGameToolEntryView.g(this.this$0, false);
            PkGameToolEntryView.e(this.this$0).f();
            return;
        L5:
            PkGameToolEntryView.g(this.this$0, true);
            PkGameToolPanelView r5 = PkGameToolEntryView.e(this.this$0);
            YYFrameLayout r0 = PkGameToolEntryView.d(this.this$0).b();
            Intrinsics.checkNotNullExpressionValue(r0, "bind.root");
            RecycleImageView r1 = PkGameToolEntryView.d(this.this$0).b;
            Intrinsics.checkNotNullExpressionValue(r1, "bind.toolEntryIcon");
            r5.h(r0, r1);
            PkGameToolPanelView r6 = PkGameToolEntryView.e(this.this$0);
            final PkGameToolEntryView r2 = this.this$0;
            r6.setOnClickListener(new g(r2));
        }
    }

    @JvmOverloads
    public PkGameToolEntryView(@NotNull final Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        b0 r10 = b0.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Pkg…oolEntryBinding::inflate)");
        this.a = r10;
        this.c = w0.d(8);
        this.d = kotlin.k.b(new PkGameToolEntryView$panel$2(r7));
        com.yy.weight.extensions.k.k(r10.b, 0, new AnonymousClass1(this), 1, null);
        RecycleImageView r11 = r10.b;
        Intrinsics.checkNotNullExpressionValue(r11, "bind.toolEntryIcon");
        com.yy.weight.extensions.k.q(r11, com.yy.game.a.b0.f(), 50, 50);
        if (e0.i() == false) goto L10;
        r10.b.post(new e(this));
    L10:
        h();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = b0.c(r12, this, true);
        goto L7
    }

    public /* synthetic */ PkGameToolEntryView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(PkGameToolEntryView r0) {
        c(r0);
    }

    public static /* synthetic */ boolean b(Ref$IntRef r0, Ref$IntRef r1, Ref$BooleanRef r2, PkGameToolEntryView r3, View r4, MotionEvent r5) {
        return i(r0, r1, r2, r3, r4, r5);
    }

    private static final void c(PkGameToolEntryView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ViewGroup.LayoutParams r0 = r3.a.b.getLayoutParams();
        if ((r0 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
    L6:
        if (r1 == null) goto L9;
        r1.setMarginEnd((r3.a.b().getMeasuredWidth() - r3.a.b.getMeasuredWidth()) - r1.getMarginEnd());
        r3.a.b.setLayoutParams(r1);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static final /* synthetic */ b0 d(PkGameToolEntryView r0) {
        return r0.a;
    }

    public static final /* synthetic */ PkGameToolPanelView e(PkGameToolEntryView r0) {
        return r0.getPanel();
    }

    public static final /* synthetic */ boolean f(PkGameToolEntryView r0) {
        return r0.b;
    }

    public static final /* synthetic */ void g(PkGameToolEntryView r0, boolean r1) {
        r0.b = r1;
    }

    private final PkGameToolPanelView getPanel() {
        return (PkGameToolPanelView) this.d.getValue();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void h() {
        final Ref$IntRef r0 = new Ref$IntRef();
        final Ref$IntRef r1 = new Ref$IntRef();
        final Ref$BooleanRef r2 = new Ref$BooleanRef();
        this.a.b.setOnTouchListener(new f(r0, r1, r2, this));
    }

    private static final boolean i(Ref$IntRef r8, Ref$IntRef r9, Ref$BooleanRef r10, PkGameToolEntryView r11, View r12, MotionEvent r13) {
        Intrinsics.checkNotNullParameter(r8, "$touchX");
        Intrinsics.checkNotNullParameter(r9, "$touchY");
        Intrinsics.checkNotNullParameter(r10, "$isMove");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        int r14 = r13.getAction();
        boolean r2 = false;
        if (r14 == 0) goto L35;
        if (r14 != 1) goto L6;
        m.l("PkGameToolEntryView", "onTouch ACTION_UP", new Object[0]);
        if (r10.element == true) goto L36;
        r11.a.b.performClick();
    L36:
        return true;
    L6:
        if (r14 == 2) goto L8;
        m.l("PkGameToolEntryView", "onTouch else", new Object[0]);
        r10.element = false;
        r8.element = 0;
        r9.element = 0;
        goto L36
    L8:
        m.l("PkGameToolEntryView", "onTouch ACTION_MOVE", new Object[0]);
        int r15 = ((int) r13.getRawX()) - r8.element;
        int r0 = ((int) r13.getRawY()) - r9.element;
        float r3 = r11.a.b.getTranslationX() + r15;
        float r4 = r11.a.b.getTranslationY() + r0;
        int r6 = (int) r3;
        if ((r11.a.b.getLeft() + r6) >= 0) goto L11;
    L13:
        boolean r5 = false;
    L14:
        int r7 = (int) r4;
        if ((r11.a.b.getTop() + r7) >= 0) goto L17;
    L19:
        boolean r16 = false;
    L20:
        if (r5 == false) goto L22;
        r11.a.b.setTranslationX(r3);
    L22:
        if (r16 == false) goto L24;
        r11.a.b.setTranslationY(r4);
    L24:
        r8.element = (int) r13.getRawX();
        r9.element = (int) r13.getRawY();
        if (r10.element == false) goto L27;
    L30:
        r2 = true;
    L31:
        r10.element = r2;
        goto L36
    L27:
        if (Math.abs(r15) > r11.c) goto L30;
        if (Math.abs(r0) <= r11.c) goto L31;
    L17:
        if ((r11.a.b.getBottom() + r7) > r11.getHeight()) goto L19;
        r16 = true;
        goto L20
    L11:
        if ((r11.a.b.getRight() + r6) > r11.getWidth()) goto L13;
        r5 = true;
        goto L14
    L35:
        r8.element = (int) r13.getRawX();
        r9.element = (int) r13.getRawY();
        r10.element = false;
        m.l("PkGameToolEntryView", "onTouch ACTION_DOWN, touchX:" + r8.element + ", touchY:" + r9.element, new Object[0]);
        goto L36
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133185").e("game_prop_button_show").p("gid", ((com.yy.game.gamemodule.pkgame.tools.c) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.c.class)).M().getPkInfo().a()));
    }
}
