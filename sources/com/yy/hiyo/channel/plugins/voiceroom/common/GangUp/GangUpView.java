package com.yy.hiyo.channel.plugins.voiceroom.common.GangUp;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GangUpView extends YYRelativeLayout {
    private YYRelativeLayout a;
    private YYImageView b;
    private YYImageView c;

    @NotNull
    private String d;

    @NotNull
    private String f;

    @Nullable
    private a g;

    public interface a {
        void U1();
    }

    public GangUpView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.d = "#008BFF";
        this.f = "#FFDE00";
        createView(r2);
    }

    public GangUpView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.d = "#008BFF";
        this.f = "#FFDE00";
        createView(r2);
    }

    public static /* synthetic */ void S(GangUpView r0, View r1) {
        U(r0, r1);
    }

    private static final void U(GangUpView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.g;
        if (r2 == null) goto L6;
        r2.U1();
        return;
    }

    private final void V() {
        YYImageView r0 = this.b;
        YYImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("ivKaihei");
        r0 = null;
    L5:
        r0.setVisibility(0);
        YYImageView r2 = this.b;
        if (r2 != null) goto L8;
        Intrinsics.x("ivKaihei");
    L9:
        ObjectAnimator r3 = g.c(r1, "backgroundColor", new int[]{Color.parseColor(this.d), Color.parseColor(this.f)});
        r3.setDuration(300);
        r3.setEvaluator(new ArgbEvaluator());
        r3.start();
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private final void W() {
        YYImageView r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("ivKaiheiLink");
        r0 = null;
    L5:
        ObjectAnimator r1 = g.b(r0, "alpha", new float[]{0.5f, 1.0f});
        r1.setDuration(100);
        r1.start();
    }

    private final void X() {
        YYImageView r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("ivKaiheiLink");
        r0 = null;
    L5:
        ObjectAnimator r1 = g.b(r0, "alpha", new float[]{1.0f, 0.5f});
        r1.setDuration(100);
        r1.start();
    }

    private final void Y() {
        YYImageView r0 = this.b;
        YYImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("ivKaihei");
        r0 = null;
    L5:
        r0.setVisibility(0);
        YYImageView r2 = this.b;
        if (r2 != null) goto L8;
        Intrinsics.x("ivKaihei");
    L9:
        ObjectAnimator r3 = g.c(r1, "backgroundColor", new int[]{Color.parseColor(this.f), Color.parseColor(this.d)});
        r3.setDuration(300);
        r3.setEvaluator(new ArgbEvaluator());
        r3.start();
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private final void createView(Context r2) {
        View.inflate(r2, R.layout.layout_kaihei_deeplink_channel, this);
        View r3 = findViewById(R.id.rl_kaihei_Layout);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.rl_kaihei_Layout)");
        this.a = (YYRelativeLayout) r3;
        View r4 = findViewById(R.id.iv_kaihei_circle);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.iv_kaihei_circle)");
        this.b = (YYImageView) r4;
        View r5 = findViewById(R.id.iv_kaihei_link);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_kaihei_link)");
        YYImageView r6 = (YYImageView) r5;
        this.c = r6;
        if (r6 != null) goto L5;
        Intrinsics.x("ivKaiheiLink");
        r6 = null;
    L5:
        r6.setOnClickListener(new c(this));
    }

    public final void T() {
        X();
        Y();
    }

    public final void Z() {
        V();
        W();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setLinkClickCallBack(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callBack");
        this.g = r2;
    }
}
