package com.yy.weight.viewpager;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.Px;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.memoryrecycle.views.j;
import com.yy.base.memoryrecycle.views.k;
import com.yy.base.memoryrecycle.views.p;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;

/* JADX INFO: loaded from: classes10.dex */
public class ViewPagerFixed extends ViewPager implements g {
    private static b h;
    private boolean a;
    private YYViewPager.a b;
    private boolean c;
    private boolean d;
    private int f;
    private p g;

    class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ViewPagerFixed a;

        /* JADX INFO: renamed from: com.yy.weight.viewpager.ViewPagerFixed$a$a, reason: collision with other inner class name */
        class RunnableC2731a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ a b;

            RunnableC2731a(a r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == ViewPagerFixed.b(this.b.a)) goto L5;
                return;
            L5:
                if (this.b.a.isAttachToWindow() == false) goto L9;
                ViewPagerFixed r0 = this.b.a;
                ViewPagerFixed.d(r0, ViewPagerFixed.b(r0));
                return;
            }
        }

        a(ViewPagerFixed r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r3) {
            if (ViewPagerFixed.e() == null) goto L5;
            ViewPagerFixed.e().a(this.a, r3);
        L5:
            if (r3 != 0) goto L8;
            u.W(new RunnableC2731a(this, ViewPagerFixed.b(this.a)));
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r3, float r4, int r5) {
            if (ViewPagerFixed.e() == null) goto L6;
            ViewPagerFixed.e().b(this.a, r3, r4, r5);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            if (ViewPagerFixed.e() == null) goto L5;
            ViewPagerFixed.e().c(this.a, r3);
        L5:
            ViewPagerFixed.c(this.a, r3);
        }
    }

    public interface b {
        void a(ViewPagerFixed r1, int r2);

        void b(ViewPagerFixed r1, int r2, float r3, @Px int r4);

        void c(ViewPagerFixed r1, int r2);
    }

    public ViewPagerFixed(Context r2) {
        super(r2);
        this.c = isInEditMode();
        this.d = true;
        this.g = new p("ViewPagerFixed");
        h();
        SystemUtils.w();
    }

    public ViewPagerFixed(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.c = isInEditMode();
        this.d = true;
        this.g = new p("ViewPagerFixed");
        h();
        SystemUtils.w();
    }

    static /* bridge */ /* synthetic */ int b(ViewPagerFixed r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ void c(ViewPagerFixed r0, int r1) {
        r0.f = r1;
    }

    static /* bridge */ /* synthetic */ void d(ViewPagerFixed r0, int r1) {
        r0.l(r1);
    }

    static /* bridge */ /* synthetic */ b e() {
        return h;
    }

    private void h() {
        setTag(R.id.yy_view_pager_id, Boolean.TRUE);
        super.addOnPageChangeListener(new a(this));
    }

    private boolean i() {
        if (com.yy.weight.g.a.b() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.d == false) goto L7;
        return true;
    }

    private void j(View r5, boolean r6) {
        if (getCloseRecoveryBySelectFlag() == false) goto L6;
        return;
    L6:
        if ((r5 instanceof ViewGroup) == false) goto L18;
        ViewGroup r7 = (ViewGroup) r5;
        int r0 = r7.getChildCount();
        if (r0 <= 0) goto L16;
        int r1 = 0;
    L10:
        if (r1 >= r0) goto L24;
        View r2 = r7.getChildAt(r1);
        if ((r2 instanceof RecycleImageView) == false) goto L14;
        ((RecycleImageView) r2).j(!r6);
    L15:
        r1 = r1 + 1;
        goto L10
    L14:
        j(r2, r6);
        goto L15
    L24:
        return;
    L16:
        return;
    L18:
        if ((r5 instanceof RecycleImageView) == false) goto L25;
        ((RecycleImageView) r5).j(!r6);
        return;
    }

    private void k(View r5, boolean r6) {
        j(r5, r6);
        if ((r5 instanceof g) == true) goto L5;
        return;
    L5:
        if ((r5 instanceof ViewGroup) == true) goto L7;
        return;
    L7:
        if (isWindowInVisible() == true) goto L23;
        ViewGroup r0 = (ViewGroup) r5;
        if (i() == true) goto L11;
        return;
    L11:
        if (isWindowInVisible() == false) goto L13;
        return;
    L13:
        if (r6 == false) goto L17;
        k.b(r0);
        ((g) r5).onWindowRealVisible();
        if (SystemUtils.w() == false) goto L26;
        m.d("ViewPagerFixed", "onPageShown:%s, by pageSelected!", new Object[]{r5});
        return;
    L26:
        return;
    L17:
        k.a(r0);
        ((g) r5).onWindowInvisible();
        if (SystemUtils.w() == false) goto L28;
        m.d("ViewPagerFixed", "onPageHidden:%s, by pageSelected!", new Object[]{r5});
        return;
    L28:
        return;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private void l(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public static void setGlobalOnPageChangeListener(b r0) {
        h = r0;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(g.a r2) {
        this.g.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    public void f(boolean r1) {
        this.c = r1;
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        super.forceLayout();
        return;
    L5:
        if (j.a(r0.d(this)) == false) goto L7;
    }

    public View g(int r7) {
        int r0 = getCurrentItem();
        YYViewPager.a r1 = this.b;
        View r2 = null;
        if (r1 == null) goto L5;
        Object r3 = r1.d();
        int r4 = this.b.e();
    L7:
        if (r4 != r7) goto L14;
        if (r7 < 0) goto L14;
        if ((r3 instanceof View) == false) goto L14;
        r2 = (View) r3;
        View r5 = getChildAt(r0);
        if (SystemUtils.w() == false) goto L14;
        m.l("ViewPagerFixed", "pos:%d, curPrimaryItemPage:%s, subView:%s", new Object[]{Integer.valueOf(r7), r2, r5});
    L14:
        if (r2 == null) goto L16;
    L18:
        return r2;
    L16:
        if (SystemUtils.w() == false) goto L18;
        m.d("ViewPagerFixed", "onPageSelected, but get curpage failed!", new Object[0]);
        goto L18
    L5:
        r4 = -2;
        r3 = null;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public Drawable getBackgroundInner() {
        return super.getBackground();
    }

    public boolean getCloseRecoveryBySelectFlag() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public View getTheRealView() {
        return this;
    }

    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public void invalidate() {
        p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        super.invalidate();
        return;
    L5:
        if (j.a(r0.f(this)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(int r7, int r8, int r9, int r10) {
        p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r7, r8, r9, r10);
        return;
    L5:
        if (j.a(r0.g(this, r7, r8, r9, r10)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(Rect r2) {
        p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r2);
        return;
    L5:
        if (j.a(r0.h(this, r2)) == false) goto L7;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r2) {
        p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        super.invalidateDrawable(r2);
        return;
    L5:
        if (j.a(r0.i(this, r2)) == false) goto L7;
    }

    @Override // android.view.View
    public void invalidateOutline() {
        p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        super.invalidateOutline();
        return;
    L5:
        if (j.a(r0.j(this)) == false) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        return this.g.k();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        this.a = true;
        super.onAttachedToWindow();
        this.g.l(this);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.a = false;
        super.onDetachedFromWindow();
        this.g.m(this);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r5) {
        return super.onInterceptTouchEvent(r5);
    L6:
        e = move-exception;
        m.c("ViewPagerFixed", "onTouchEvent", e, new Object[0]);
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        return super.onTouchEvent(r5);
    L6:
        e = move-exception;
        m.c("ViewPagerFixed", "onTouchEvent", e, new Object[0]);
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        k.a(this);
        this.g.p(this);
        if (SystemUtils.w() == false) goto L6;
        m.d("ViewPagerFixed", "onPageHide, winndowInVisivle:%s!", new Object[]{this});
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        if (i() == false) goto L12;
        Object r0 = g(this.f);
        if ((r0 instanceof ViewGroup) == false) goto L12;
        if (SystemUtils.w() == false) goto L9;
        m.d("ViewPagerFixed", "onPageShown:%s, by WinndowVisivle!", new Object[]{r0});
    L9:
        k.b((ViewGroup) r0);
        if ((r0 instanceof g) == false) goto L13;
        ((g) r0).onWindowRealVisible();
    L13:
        this.g.q(this);
        if (SystemUtils.w() == false) goto L17;
        m.d("ViewPagerFixed", "onPageShown, winndowVisivle:%s!", new Object[]{this});
        return;
    L17:
        return;
    L12:
        k.b(this);
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(g.a r2) {
        this.g.s(r2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        super.requestLayout();
        return;
    L5:
        if (j.a(r0.t(this)) == false) goto L7;
    }

    public void setAdapter(YYViewPager.a r4) {
        this.b = r4;
        if (SystemUtils.w() == false) goto L6;
        m.l("ViewPagerFixed", " set ReversingAdapter:%s", new Object[]{this.b});
    L6:
        if (com.yy.base.g.f == true) goto L8;
    L12:
        super.setAdapter(r4);
        return;
    L8:
        if (u.O() == true) goto L12;
        throw new IllegalThreadStateException("请检查为什么在子线程设置Adapter");
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    public void setOpenPageVisibilityOpt(boolean r1) {
        this.d = r1;
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        this.g.w(this, r2);
    }

    @Override // android.view.View
    public void startAnimation(Animation r2) {
        super.startAnimation(r2);
        this.g.x(this, r2);
    }
}
