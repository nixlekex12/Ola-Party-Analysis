package com.yy.hiyo.ktvtool.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.ktvtool.base.service.c;
import com.yy.hiyo.ktvtool.base.service.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KtvMedalView extends YYRelativeLayout {
    private long a;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final YYTextView d;

    public KtvMedalView(@Nullable Context r9, @Nullable AttributeSet r10) {
        super(r9, r10);
        RecycleImageView r11 = new RecycleImageView(getContext());
        this.b = r11;
        RecycleImageView r12 = new RecycleImageView(getContext());
        this.c = r12;
        YYTextView r0 = new YYTextView(getContext());
        this.d = r0;
        setOnClickListener(new a(this));
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, w0.d(16));
        r1.addRule(15, -1);
        r1.setMarginStart(w0.d(8));
        r1.addRule(19, R.id.ktv_medal_text);
        r1.addRule(18, R.id.ktv_medal_icon);
        r12.setScaleType(ImageView.ScaleType.FIT_XY);
        addView(r12, r1);
        float r2 = 20;
        addView(r11, new RelativeLayout.LayoutParams(w0.d(r2), w0.d(r2)));
        r11.setId(R.id.ktv_medal_icon);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-2, -2);
        r0.setTextSize(10.0f);
        r0.setTextColor(-1);
        r0.setId(R.id.ktv_medal_text);
        r13.addRule(15, -1);
        r13.addRule(17, R.id.ktv_medal_icon);
        r0.setPadding(w0.d(2), 0, w0.d(4), 0);
        addView(r0, r13);
    }

    public KtvMedalView(@Nullable Context r8, @Nullable AttributeSet r9, int r10) {
        super(r8, r9, r10);
        RecycleImageView r11 = new RecycleImageView(getContext());
        this.b = r11;
        RecycleImageView r12 = new RecycleImageView(getContext());
        this.c = r12;
        YYTextView r13 = new YYTextView(getContext());
        this.d = r13;
        setOnClickListener(new a(this));
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, w0.d(16));
        r0.addRule(15, -1);
        r0.setMarginStart(w0.d(8));
        r0.addRule(19, R.id.ktv_medal_text);
        r0.addRule(18, R.id.ktv_medal_icon);
        r12.setScaleType(ImageView.ScaleType.FIT_XY);
        addView(r12, r0);
        float r1 = 20;
        addView(r11, new RelativeLayout.LayoutParams(w0.d(r1), w0.d(r1)));
        r11.setId(R.id.ktv_medal_icon);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r13.setTextSize(10.0f);
        r13.setTextColor(-1);
        r13.setId(R.id.ktv_medal_text);
        r14.addRule(15, -1);
        r14.addRule(17, R.id.ktv_medal_icon);
        r13.setPadding(w0.d(2), 0, w0.d(4), 0);
        addView(r13, r14);
    }

    public static /* synthetic */ void S(KtvMedalView r0, View r1) {
        T(r0, r1);
    }

    private static final void T(KtvMedalView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((d) ServiceManagerProxy.getService(d.class)).Fo(r2.a);
    }

    public final void U(int r3, long r4) {
        this.a = r4;
        d r5 = (d) ServiceManagerProxy.getService(d.class);
        if (r5 == null) goto L10;
        c r6 = r5.Yg();
        if (r6 == null) goto L11;
        PopLevelAwardConfig r7 = r6.h(r3);
        if (r7 == null) goto L12;
        float r8 = 20;
        String r9 = x1.v(w0.d(r8), w0.d(r8), true);
        Intrinsics.checkNotNullExpressionValue(r9, "getThumbnailPostfixPx(20.dp, 20.dp, true)");
        g.Q(this.b, r7.icon_url + r9);
        g.Q(this.c, r7.background_url);
        this.d.setText(r7.background_text);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
