package com.yy.game.gamemodule.activity.mpl.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.game.gamemodule.activity.mpl.e;
import java.util.Random;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MplRankGameResultItemView extends YYRelativeLayout {

    @NotNull
    public static final a q = null;

    @NotNull
    private final YYTextView a;

    @NotNull
    private final YYTextView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYImageView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final ViewFlipper k;

    @NotNull
    private final ViewFlipper l;

    @NotNull
    private final ViewFlipper m;

    @NotNull
    private final RecycleImageView n;

    @NotNull
    private final ConstraintLayout o;
    private boolean p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animation.AnimationListener {
        final /* synthetic */ ViewFlipper a;
        final /* synthetic */ Random b;
        final /* synthetic */ int c;

        b(ViewFlipper r1, Random r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@NotNull Animation r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@NotNull Animation r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            if (this.a.isFlipping() == false) goto L6;
            View r4 = this.a.getCurrentView();
            Intrinsics.f(r4, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) r4).setText(String.valueOf(this.b.nextInt(this.c)));
            return;
        }
    }

    static {
        q = new a(null);
    }

    @JvmOverloads
    public MplRankGameResultItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MplRankGameResultItemView(@NotNull Context r8, @Nullable AttributeSet r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9, r10);
        View.inflate(r8, R.layout.mpl_game_result_rank_item, this);
        View r0 = findViewById(R.id.tv_score_value);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.tv_score_value)");
        this.b = (YYTextView) r0;
        View r1 = findViewById(R.id.tv_rank_value);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.tv_rank_value)");
        this.c = (YYTextView) r1;
        View r2 = findViewById(R.id.tv_award_value);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.tv_award_value)");
        this.d = (YYTextView) r2;
        View r3 = findViewById(R.id.tv_score_title);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.tv_score_title)");
        YYTextView r4 = (YYTextView) r3;
        this.f = r4;
        View r5 = findViewById(R.id.tv_rank_title);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tv_rank_title)");
        this.g = (YYTextView) r5;
        View r6 = findViewById(R.id.tv_award_title);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_award_title)");
        YYTextView r7 = (YYTextView) r6;
        this.h = r7;
        View r11 = findViewById(R.id.flipper_score);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.flipper_score)");
        this.k = (ViewFlipper) r11;
        View r12 = findViewById(R.id.flipper_rank);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.flipper_rank)");
        this.l = (ViewFlipper) r12;
        View r13 = findViewById(R.id.flipper_award);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.flipper_award)");
        this.m = (ViewFlipper) r13;
        View r14 = findViewById(R.id.cl_main);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.cl_main)");
        ConstraintLayout r15 = (ConstraintLayout) r14;
        this.o = r15;
        View r16 = findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.iv_avatar)");
        this.j = (RecycleImageView) r16;
        View r17 = findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.tv_name)");
        YYTextView r18 = (YYTextView) r17;
        this.a = r18;
        View r19 = findViewById(R.id.iv_reward_ico);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.iv_reward_ico)");
        this.i = (YYImageView) r19;
        View r20 = findViewById(R.id.iv_stroke_avatar);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.iv_stroke_avatar)");
        RecycleImageView r21 = (RecycleImageView) r20;
        this.n = r21;
        TypedArray r22 = r8.obtainStyledAttributes(r9, new int[]{R.attr.isMe, R.attr.title}, r10, 0);
        Intrinsics.checkNotNullExpressionValue(r22, "context.obtainStyledAttr…temView, defStyleAttr, 0)");
        boolean r23 = r22.getBoolean(0, false);
        this.p = r23;
        if (r23 == false) goto L5;
        String r24 = "#543512";
    L6:
        int r25 = Color.parseColor(r24);
        r4.setTextColor(r25);
        r7.setTextColor(r25);
        if (this.p == false) goto L9;
        r18.setBackgroundResource(R.drawable.bg_mpl_rank_page_name_me);
        r15.setBackgroundResource(R.drawable.bg_mpl_game_result_rank_me);
        int r26 = R.drawable.bg_mpl_rank_avatar_circle_me;
    L10:
        r21.setImageResource(r26);
        r22.recycle();
        return;
    L9:
        r18.setBackgroundResource(R.drawable.bg_mpl_rank_page_name_other);
        r15.setBackgroundResource(R.drawable.bg_mpl_game_result_rank_opponent);
        r26 = R.drawable.bg_mpl_rank_avatar_circle_other;
        goto L10
    L5:
        r24 = "#8a3a22";
        goto L6
    }

    public /* synthetic */ MplRankGameResultItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void U(ViewFlipper r6, int r7) {
        Random r0 = new Random();
        View r1 = r6.getChildAt(0);
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.TextView");
        TextView r2 = (TextView) r1;
        YYTextView r3 = new YYTextView(getContext());
        r3.setTextColor(r2.getTextColors());
        r3.setTextSize(2, 21.0f);
        r3.setTypeface(Typeface.DEFAULT_BOLD);
        r3.setGravity(17);
        r6.addView(r3, -2, -2);
        r2.setText(String.valueOf(r0.nextInt(r7)));
        r3.setText(String.valueOf(r0.nextInt(r7)));
        r6.setFlipInterval(150);
        r6.setInAnimation(getContext(), R.anim.result_rank_mpl_flipper_in);
        r6.setOutAnimation(getContext(), R.anim.result_rank_mpl_flipper_out);
        r6.getInAnimation().setAnimationListener(new b(r6, r0, r7));
        r6.startFlipping();
    }

    private final void V(e r4) {
        YYTextView r0 = this.b;
        String r2 = "---";
        if (r4.e() == 0) goto L5;
        String r1 = String.valueOf(r4.e());
    L6:
        r0.setText(r1);
        YYTextView r3 = this.c;
        if (r4.c() == 0) goto L9;
        String r5 = String.valueOf(r4.c());
    L10:
        r3.setText(r5);
        YYTextView r6 = this.d;
        if (r4.d() == 0) goto L13;
        String r7 = String.valueOf(r4.d());
    L14:
        r6.setText(r7);
        YYTextView r8 = this.a;
        if (p1.G(r4.b()) == false) goto L17;
        r2 = r4.b();
    L17:
        r8.setText(r2);
        if (p1.G(r4.a()) == false) goto L20;
        g.Q(this.j, r4.a());
        return;
    L20:
        this.j.setImageResource(R.drawable.icon_avatar_default_male);
        return;
    L13:
        r7 = "---";
        goto L14
    L9:
        r5 = "---";
        goto L10
    L5:
        r1 = "---";
        goto L6
    }

    public final void S(@NotNull e r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "result");
        if (r3.d() != 0) goto L5;
        YYImageView r0 = this.i;
        int r1 = 8;
    L6:
        r0.setVisibility(r1);
        if (r4 != 2) goto L10;
        this.i.setImageResource(R.drawable.ico_mpl_rupee);
    L10:
        if (this.p == false) goto L12;
        this.k.stopFlipping();
        this.l.stopFlipping();
        this.m.stopFlipping();
        this.k.removeAllViews();
        this.l.removeAllViews();
        this.m.removeAllViews();
        this.k.addView(this.b);
        this.l.addView(this.c);
        this.m.addView(this.d);
        this.b.setText(String.valueOf(r3.e()));
        this.c.setText(String.valueOf(r3.c()));
        this.d.setText(String.valueOf(r3.d()));
        this.a.setText(r3.b());
        g.Q(this.j, r3.a());
        return;
    L12:
        V(r3);
        return;
    L5:
        r0 = this.i;
        r1 = 0;
        goto L6
    }

    public final void T() {
        U(this.k, 1000);
        U(this.l, 10);
        U(this.m, 100);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
