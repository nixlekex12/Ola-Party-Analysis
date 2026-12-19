package com.yy.hiyo.channel.component.barrage.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.channel.component.barrage.h;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.utils.f;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.comnotify.ResourceType;
import net.ihago.money.api.roommsg.RichTxt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends com.yy.hiyo.channel.component.barrage.ui.a<com.yy.hiyo.channel.base.bean.barrage.b> {

    @NotNull
    public static final a n = null;

    @NotNull
    private final NinePatchImageView h;

    @NotNull
    private final CircleImageView i;

    @NotNull
    private final YYTextView j;
    private final int k;
    private int l;
    private long m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.barrage.ui.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1249b extends AnimatorListenerAdapter {
        final /* synthetic */ b a;

        C1249b(b r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            b r4 = this.a;
            if (r4.getParent() != null) goto L5;
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L18;
            throw e;
        L18:
            return;
        }
    }

    static {
        n = new a(null);
    }

    public b(@NotNull Context r2, @NotNull ViewGroup r3, @NotNull h r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "layer");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.k = a1.f().m();
        this.m = 1200;
        View.inflate(r2, R.layout.layout_barrage_view_common, this);
        setLayoutParams(new ViewGroup.LayoutParams(-2, w0.d(30)));
        View r5 = findViewById(R.id.npiv_bg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.npiv_bg)");
        this.h = (NinePatchImageView) r5;
        View r6 = findViewById(R.id.civ_start_icon);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.civ_start_icon)");
        this.i = (CircleImageView) r6;
        View r7 = findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_content)");
        this.j = (YYTextView) r7;
    }

    private final ObjectAnimator getStartEnterAnim() {
        float r0 = this.l;
        float r1 = this.k;
        if (e0.i() == false) goto L5;
        r0 = -this.l;
        r1 = -this.k;
    L5:
        ObjectAnimator r2 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r1, -r0})});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(\n… start, -trans)\n        )");
        r2.setInterpolator(new LinearInterpolator());
        r2.setDuration(((long) (this.k + this.l)) * 3);
        r2.addListener(new C1249b(this));
        return r2;
    }

    @Override // com.yy.hiyo.channel.component.barrage.ui.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.barrage.ui.a
    public long r3() {
        getMLayer().addView(this);
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L10;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.topMargin = getMCallback().getMarginTop();
        setLayoutParams(r1);
        ObjectAnimator r2 = getStartEnterAnim();
        if (r2 == null) goto L8;
        r2.start();
    L8:
        return this.m;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // com.yy.hiyo.channel.component.barrage.ui.a
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.base.bean.barrage.a r1) {
        setData((com.yy.hiyo.channel.base.bean.barrage.b) r1);
    }

    public void setData(@NotNull com.yy.hiyo.channel.base.bean.barrage.b r18) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.DATA);
        super.setData(r18);
        String r1 = r18.f().normal.bg_res.res_value;
        Intrinsics.checkNotNullExpressionValue(r1, "data.bulletScreen.normal.bg_res.res_value");
        if (r1.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L12;
        NinePatchImageView r3 = this.h;
        ViewGroup.LayoutParams r6 = r3.getLayoutParams();
        if (r6 == null) goto L11;
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) r6;
        ((ViewGroup.MarginLayoutParams) r7).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) r7).bottomMargin = 0;
        r3.setLayoutParams(r7);
        NinePatchImageView r4 = this.h;
        String r8 = r18.f().normal.bg_res.res_value;
        Intrinsics.checkNotNullExpressionValue(r8, "data.bulletScreen.normal.bg_res.res_value");
        r4.q(r8, R.drawable.bg_66000000_15);
        goto L12
    L11:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L12:
        String r5 = r18.f().normal.left_res.res_value;
        Intrinsics.checkNotNullExpressionValue(r5, "data.bulletScreen.normal.left_res.res_value");
        if (r5.length() <= 0) goto L15;
        boolean r9 = true;
    L16:
        if (r9 == false) goto L18;
        int r10 = w0.d(20);
        k.Y(this.i);
        com.yy.base.imageloader.g.Q(this.i, r18.f().normal.left_res.res_value);
    L19:
        SpannableStringBuilder r11 = new SpannableStringBuilder(r18.f().normal.body);
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        Resources r13 = getResources();
        Intrinsics.checkNotNullExpressionValue(r13, "resources");
        f r14 = new f(r12, r13);
        Iterator<RichTxt> r15 = r18.f().normal.rich_txts.iterator();
    L21:
        if (r15.hasNext() == false) goto L44;
        RichTxt r16 = r15.next();
        Integer r17 = r16.value.res_type;
        int r19 = ResourceType.kResTypeTxt.getValue();
        if (r17 == null) goto L38;
        if (r17.intValue() != r19) goto L38;
        String r20 = r16.key;
        Intrinsics.checkNotNullExpressionValue(r20, "textHighLight.key");
        String r21 = r16.value.res_value;
        Intrinsics.checkNotNullExpressionValue(r21, "textHighLight.value.res_value");
        String r22 = r16.color;
        if (r22 != null) goto L30;
    L33:
        boolean r23 = true;
    L34:
        if (r23 == false) goto L36;
        String r24 = "#ffffff";
    L37:
        Intrinsics.checkNotNullExpressionValue(r24, "if (textHighLight.color.…      textHighLight.color");
        r14.r(r20, r21, r24, r11);
        goto L21
    L36:
        r24 = r16.color;
        goto L37
    L30:
        if (r22.length() == 0) goto L33;
        r23 = false;
    L38:
        Integer r25 = r16.value.res_type;
        int r26 = ResourceType.kResTypeJPG.getValue();
        if (r25 == null) goto L21;
        if (r25.intValue() != r26) goto L21;
        String r27 = r16.key;
        Intrinsics.checkNotNullExpressionValue(r27, "textHighLight.key");
        String r110 = r16.value.res_value;
        Intrinsics.checkNotNullExpressionValue(r110, "textHighLight.value.res_value");
        f.n(r14, r27, r11, r110, this.j, false, 16, null);
        goto L21
    L44:
        this.j.setText(r11);
        int r28 = Math.max((int) (this.j.getPaint().measureText(r18.f().normal.body.toString()) + r10), this.k);
        this.l = r28;
        this.m = (((long) r28) * 3) + ((long) 500);
        return;
    L18:
        r10 = 0;
        goto L19
    L15:
        r9 = false;
        goto L16
    L5:
        r2 = false;
        goto L6
    }
}
