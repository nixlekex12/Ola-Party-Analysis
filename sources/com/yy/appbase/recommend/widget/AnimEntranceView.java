package com.yy.appbase.recommend.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.databinding.f;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class AnimEntranceView extends YYFrameLayout implements View.OnClickListener {

    @NotNull
    public static final a f = null;

    @Nullable
    private b a;
    private int b;
    private boolean c;

    @NotNull
    private final f d;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface TypeInt {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();

        void b();
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ AnimEntranceView a;

        c(AnimEntranceView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            AnimEntranceView.gc(this.a).b.setVisibility(8);
            AnimEntranceView.gc(this.a).f.setVisibility(8);
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ AnimEntranceView a;

        d(AnimEntranceView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            AnimEntranceView.gc(this.a).b.setVisibility(0);
            AnimEntranceView.gc(this.a).f.setVisibility(0);
        }
    }

    static {
        f = new a(null);
    }

    public AnimEntranceView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        f r7 = f.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…EntranceBinding::inflate)");
        this.d = r7;
        r7.c.setOnClickListener(this);
        r7.b.setOnClickListener(this);
        r7.f.setOnClickListener(this);
        setType(0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f.b(r8, this);
        goto L7
    }

    public AnimEntranceView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        f r7 = f.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…EntranceBinding::inflate)");
        this.d = r7;
        r7.c.setOnClickListener(this);
        r7.b.setOnClickListener(this);
        r7.f.setOnClickListener(this);
        setType(0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ f gc(AnimEntranceView r0) {
        return r0.d;
    }

    private final void hc() {
        this.c = false;
        AnimatorSet r1 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r1, this, "");
        r1.playTogether(new Animator[]{g.b(this.d.d, "rotation", new float[]{-45.0f, 0.0f}), g.b(this.d.b, "translationY", new float[]{-w0.d(140.0f), 0.0f}), g.b(this.d.b, "alpha", new float[]{1.0f, 0.0f}), g.b(this.d.f, "translationY", new float[]{-w0.d(70.0f), 0.0f}), g.b(this.d.f, "alpha", new float[]{1.0f, 0.0f})});
        r1.addListener(new c(this));
        r1.setDuration(150);
        r1.start();
    }

    private final void jc() {
        this.c = true;
        AnimatorSet r1 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r1, this, "");
        r1.playTogether(new Animator[]{g.b(this.d.d, "rotation", new float[]{0.0f, -45.0f}), g.b(this.d.b, "translationY", new float[]{0.0f, -w0.d(140.0f)}), g.b(this.d.b, "alpha", new float[]{0.0f, 1.0f}), g.b(this.d.f, "translationY", new float[]{0.0f, -w0.d(70.0f)}), g.b(this.d.f, "alpha", new float[]{0.0f, 1.0f})});
        r1.addListener(new d(this));
        r1.setDuration(150);
        r1.start();
    }

    private final void lc() {
        this.b = 0;
        this.d.c.setVisibility(8);
        this.d.d.setVisibility(8);
        this.d.b.setVisibility(8);
        this.d.f.setVisibility(8);
        this.c = false;
        this.d.d.setRotation(0.0f);
        this.d.b.setTranslationY(0.0f);
        this.d.b.setAlpha(1.0f);
        this.d.f.setTranslationY(0.0f);
        this.d.f.setAlpha(1.0f);
    }

    @Nullable
    public final b getBtnClickListener() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        boolean r1 = false;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        if (r5 != null) goto L18;
    L20:
        boolean r3 = false;
    L21:
        if (r3 == false) goto L28;
        b r6 = this.a;
        if (r6 == null) goto L26;
        r6.b();
    L26:
        if (this.b != 1) goto L41;
    L14:
        hc();
        return;
    L41:
        return;
    L28:
        if (r5 != null) goto L30;
    L32:
        if (r1 == false) goto L42;
        b r7 = this.a;
        if (r7 == null) goto L37;
        r7.a();
    L37:
        if (this.b == 1) goto L14;
        return;
    L42:
        return;
    L30:
        if (r5.getId() != R.id.ivPost) goto L32;
        r1 = true;
        goto L32
    L18:
        if (r5.getId() != R.id.ivChannel) goto L20;
        r3 = true;
        goto L21
    L10:
        if (this.b == 1) goto L13;
        return;
    L13:
        if (this.c == true) goto L14;
        jc();
        return;
    L5:
        if (r5.getId() != R.id.ivOpenBg) goto L7;
        r2 = true;
        goto L8
    }

    public final void setBtnClickListener(@Nullable b r1) {
        this.a = r1;
    }

    public final void setType(int r4) {
        lc();
        if (r4 != 1) goto L5;
        this.d.c.setVisibility(0);
        this.d.d.setVisibility(0);
        this.d.b.setVisibility(8);
    L12:
        this.d.f.setVisibility(8);
    L13:
        this.b = r4;
        return;
    L5:
        if (r4 != 2) goto L7;
        this.d.c.setVisibility(8);
        this.d.d.setVisibility(8);
        this.d.b.setVisibility(0);
        goto L12
    L7:
        if (r4 != 3) goto L13;
        this.d.c.setVisibility(8);
        this.d.d.setVisibility(8);
        this.d.b.setVisibility(8);
        this.d.f.setVisibility(0);
        goto L13
    }
}
