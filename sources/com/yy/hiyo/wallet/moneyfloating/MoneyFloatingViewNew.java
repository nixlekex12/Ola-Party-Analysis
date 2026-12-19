package com.yy.hiyo.wallet.moneyfloating;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.CircleProgressView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MoneyFloatingViewNew extends BaseMoneyFloatingView {

    @Nullable
    private View j;

    @Nullable
    private a k;

    @Nullable
    private YYImageView l;

    @Nullable
    private YYTextView m;

    @JvmOverloads
    public MoneyFloatingViewNew(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MoneyFloatingViewNew(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        V();
    }

    public /* synthetic */ MoneyFloatingViewNew(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void T(MoneyFloatingViewNew r0, View r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void U(MoneyFloatingViewNew r0, View r1) {
        X(r0, r1);
    }

    private static final void W(MoneyFloatingViewNew r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.base.bean.bean.b r2 = r0.getMMsgItem();
        if (r2 == null) goto L9;
        a r3 = r0.k;
        if (r3 == null) goto L7;
        r3.b(r2);
    L7:
        com.yy.hiyo.wallet.moneyfloating.hiido.a.a.d(r2.h());
        return;
    }

    private static final void X(MoneyFloatingViewNew r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.base.bean.bean.b r2 = r0.getMMsgItem();
        if (r2 == null) goto L9;
        a r3 = r0.k;
        if (r3 == null) goto L7;
        r3.a(r2);
    L7:
        com.yy.hiyo.wallet.moneyfloating.hiido.a.a.c(r2.h());
        return;
    }

    public final void V() {
        View.inflate(getContext(), R.layout.money_floating_new_window, this);
        setTransitionSvga((SVGAImageView) findViewById(R.id.transitionSvga));
        setBgIv((CircleImageView) findViewById(R.id.bgIv));
        setBodyIv((CircleImageView) findViewById(R.id.bodyIv));
        setBodySvga((SVGAImageView) findViewById(R.id.bodySvga));
        setProgressView((CircleProgressView) findViewById(R.id.progressView));
        this.j = findViewById(R.id.img_avatar);
        this.l = (YYImageView) findViewById(R.id.img_close);
        this.m = (YYTextView) findViewById(R.id.tv_content);
        YYImageView r0 = this.l;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new d(this));
    L5:
        setOnClickListener(new e(this));
    }

    @Override // com.yy.hiyo.wallet.moneyfloating.BaseMoneyFloatingView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.moneyfloating.BaseMoneyFloatingView
    public void setData(@NotNull com.yy.hiyo.channel.base.bean.bean.b r3) {
        Intrinsics.checkNotNullParameter(r3, "msgItem");
        super.setData(r3);
        com.yy.hiyo.channel.base.bean.bean.c r4 = r3.e();
        if (r4 == null) goto L17;
        YYTextView r0 = this.m;
        if (r0 == null) goto L9;
        r0.setText(r4.b());
    L9:
        if (r.e(r4.a()) == true) goto L13;
        YYTextView r1 = this.m;
        if (r1 == null) goto L18;
        r1.setTextColor(i.e(r4.a()));
        return;
    L18:
        return;
    L13:
        YYTextView r5 = this.m;
        if (r5 == null) goto L20;
        r5.setTextColor(x0.b(R.color.color_black_19));
        return;
    L20:
        return;
    }

    public final void setFloatingWindowListener(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "iFloatingWindowListener");
        this.k = r2;
    }
}
