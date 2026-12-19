package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.m;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c extends g implements Animatable {
    private b b;
    private Context c;
    final Drawable.Callback d;

    class a implements Drawable.Callback {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable r1) {
            this.a.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable r1, Runnable r2, long r3) {
            this.a.scheduleSelf(r2, r3);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable r1, Runnable r2) {
            this.a.unscheduleSelf(r2);
        }
    }

    private static class b extends Drawable.ConstantState {
        int a;
        h b;
        AnimatorSet c;
        ArrayList<Animator> d;
        androidx.collection.a<Animator, String> e;

        public b(Context r3, b r4, Drawable.Callback r5, Resources r6) {
            if (r4 == null) goto L19;
            this.a = r4.a;
            h r7 = r4.b;
            int r0 = 0;
            if (r7 == null) goto L11;
            Drawable.ConstantState r8 = r7.getConstantState();
            if (r6 == null) goto L9;
            Drawable r9 = r8.newDrawable(r6);
        L10:
            this.b = (h) r9;
            h r10 = (h) this.b.mutate();
            this.b = r10;
            r10.setCallback(r5);
            this.b.setBounds(r4.b.getBounds());
            this.b.h(false);
            goto L11
        L9:
            r9 = r8.newDrawable();
        L11:
            ArrayList<Animator> r11 = r4.d;
            if (r11 == null) goto L20;
            int r12 = r11.size();
            this.d = new ArrayList(r12);
            this.e = new androidx.collection.a(r12);
        L14:
            if (r0 >= r12) goto L16;
            Animator r13 = r4.d.get(r0);
            Animator r14 = r13.clone();
            String r15 = r4.e.get(r13);
            r14.setTarget(this.b.d(r15));
            this.d.add(r14);
            this.e.put(r14, r15);
            r0 = r0 + 1;
            goto L14
        L16:
            a();
            return;
        L20:
            return;
        }

        public void a() {
            if (this.c != null) goto L5;
            this.c = new AnimatorSet();
        L5:
            this.c.playTogether(this.d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r2) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$c, reason: collision with other inner class name */
    @RequiresApi
    private static class C0092c extends Drawable.ConstantState {
        private final Drawable.ConstantState a;

        public C0092c(Drawable.ConstantState r1) {
            this.a = r1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            c r0 = new c();
            Drawable r1 = this.a.newDrawable();
            r0.a = r1;
            r1.setCallback(r0.d);
            return r0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r3) {
            c r0 = new c();
            Drawable r4 = this.a.newDrawable(r3);
            r0.a = r4;
            r4.setCallback(r0.d);
            return r0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r3, Resources.Theme r4) {
            c r0 = new c();
            Drawable r5 = this.a.newDrawable(r3, r4);
            r0.a = r5;
            r5.setCallback(r0.d);
            return r0;
        }
    }

    c() {
        this(null, null, null);
    }

    private c(@Nullable Context r2) {
        this(r2, null, null);
    }

    private c(@Nullable Context r3, @Nullable b r4, @Nullable Resources r5) {
        a r0 = new a(this);
        this.d = r0;
        this.c = r3;
        if (r4 == null) goto L5;
        this.b = r4;
        return;
    L5:
        this.b = new b(r3, r4, r0, r5);
    }

    public static c a(Context r1, Resources r2, XmlPullParser r3, AttributeSet r4, Resources.Theme r5) throws XmlPullParserException, IOException {
        c r0 = new c(r1);
        r0.inflate(r2, r3, r4, r5);
        return r0;
    }

    private void b(String r3, Animator r4) {
        r4.setTarget(this.b.b.d(r3));
        b r0 = this.b;
        if (r0.d != null) goto L5;
        r0.d = new ArrayList();
        b r1 = this.b;
        r1.e = new androidx.collection.a();
    L5:
        this.b.d.add(r4);
        this.b.e.put(r4, r3);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.a(r0, r2);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return androidx.core.graphics.drawable.a.b(r0);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.draw(r2);
        return;
    L6:
        this.b.b.draw(r2);
        if (this.b.c.isStarted() == false) goto L10;
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return androidx.core.graphics.drawable.a.d(r0);
    L7:
        return this.b.b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getChangingConfigurations();
    L7:
        return super.getChangingConfigurations() | this.b.a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return androidx.core.graphics.drawable.a.e(r0);
    L7:
        return this.b.b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.a != null) goto L5;
        return null;
    L5:
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        return null;
    L7:
        return new C0092c(this.a.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getIntrinsicHeight();
    L7:
        return this.b.b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getIntrinsicWidth();
    L7:
        return this.b.b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getOpacity();
    L7:
        return this.b.b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect r1) {
        return super.getPadding(r1);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources r2, XmlPullParser r3, AttributeSet r4) throws XmlPullParserException, IOException {
        inflate(r2, r3, r4, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources r7, XmlPullParser r8, AttributeSet r9, Resources.Theme r10) throws XmlPullParserException, IOException {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.g(r0, r7, r8, r9, r10);
        return;
    L6:
        int r1 = r8.getEventType();
        int r2 = r8.getDepth() + 1;
    L7:
        if (r1 == 1) goto L33;
        if (r8.getDepth() >= r2) goto L13;
        if (r1 == 3) goto L33;
    L13:
        if (r1 != 2) goto L32;
        String r3 = r8.getName();
        if ("animated-vector".equals(r3) == false) goto L24;
        TypedArray r4 = m.k(r7, r10, r9, androidx.vectordrawable.graphics.drawable.a.e);
        int r5 = r4.getResourceId(0, 0);
        if (r5 == 0) goto L22;
        h r6 = h.b(r7, r5, r10);
        r6.h(false);
        r6.setCallback(this.d);
        h r11 = this.b.b;
        if (r11 == null) goto L21;
        r11.setCallback(null);
    L21:
        this.b.b = r6;
    L22:
        r4.recycle();
        goto L32
    L24:
        if ("target".equals(r3) == false) goto L32;
        r4 = r7.obtainAttributes(r9, androidx.vectordrawable.graphics.drawable.a.f);
        String r12 = r4.getString(0);
        int r13 = r4.getResourceId(1, 0);
        if (r13 == 0) goto L22;
        Context r14 = this.c;
        if (r14 == null) goto L30;
        b(r12, e.i(r14, r13));
        goto L22
    L30:
        r4.recycle();
        throw new IllegalStateException("Context can't be null when inflating animators");
    L32:
        r1 = r8.next();
    L33:
        this.b.a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return androidx.core.graphics.drawable.a.h(r0);
    L7:
        return this.b.b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return ((AnimatedVectorDrawable) r0).isRunning();
    L7:
        return this.b.c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.isStateful();
    L7:
        return this.b.b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable r0 = this.a;
        if (r0 == null) goto L5;
        r0.mutate();
    L5:
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.setBounds(r2);
        return;
    L6:
        this.b.b.setBounds(r2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.setLevel(r2);
    L7:
        return this.b.b.setLevel(r2);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.setState(r2);
    L7:
        return this.b.b.setState(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.setAlpha(r2);
        return;
    L6:
        this.b.b.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.j(r0, r2);
        return;
    L6:
        this.b.b.setAutoMirrored(r2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int r1) {
        super.setChangingConfigurations(r1);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int r1, PorterDuff.Mode r2) {
        super.setColorFilter(r1, r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.setColorFilter(r2);
        return;
    L6:
        this.b.b.setColorFilter(r2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean r1) {
        super.setFilterBitmap(r1);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float r1, float r2) {
        super.setHotspot(r1, r2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int r1, int r2, int r3, int r4) {
        super.setHotspotBounds(r1, r2, r3, r4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] r1) {
        return super.setState(r1);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.n(r0, r2);
        return;
    L6:
        this.b.b.setTint(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.o(r0, r2);
        return;
    L6:
        this.b.b.setTintList(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.p(r0, r2);
        return;
    L6:
        this.b.b.setTintMode(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r2, boolean r3) {
        Drawable r0 = this.a;
        if (r0 != null) goto L5;
        this.b.b.setVisible(r2, r3);
        return super.setVisible(r2, r3);
    L5:
        return r0.setVisible(r2, r3);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        ((AnimatedVectorDrawable) r0).start();
        return;
    L7:
        if (this.b.c.isStarted() == false) goto L9;
        return;
    L9:
        this.b.c.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        ((AnimatedVectorDrawable) r0).stop();
        return;
    L6:
        this.b.c.end();
    }
}
