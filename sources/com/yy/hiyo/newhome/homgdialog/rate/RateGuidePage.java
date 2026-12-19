package com.yy.hiyo.newhome.homgdialog.rate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RateGuidePage extends YYFrameLayout {

    @Nullable
    private a a;

    @NotNull
    private TextView b;

    @NotNull
    private TextView c;

    @Nullable
    private TextView d;

    @Nullable
    private RecycleImageView f;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public RateGuidePage(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public RateGuidePage(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        View.inflate(r2, R.layout.layout_rate_guide, this);
        this.f = (RecycleImageView) findViewById(R.id.rate_icon);
        this.d = (TextView) findViewById(R.id.rate_tip);
        View r4 = findViewById(R.id.rate_icon_text);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.rate_icon_text)");
        TextView r5 = (TextView) r4;
        this.b = r5;
        r5.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        View r6 = findViewById(R.id.rate_on_play);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.rate_on_play)");
        TextView r7 = (TextView) r6;
        this.c = r7;
        r7.setOnClickListener(new q(this));
        findViewById(R.id.rate_complain).setOnClickListener(new r(this));
        findViewById(R.id.rate_close).setOnClickListener(new s(this));
    }

    public /* synthetic */ RateGuidePage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(RateGuidePage r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(RateGuidePage r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void jc(RateGuidePage r0, View r1) {
        lc(r0, r1);
    }

    private static final void lc(RateGuidePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.wd();
        return;
    }

    private static final void mc(RateGuidePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.W1();
        return;
    }

    private static final void pc(RateGuidePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.onClose();
        return;
    }

    private final void setRateIcon(com.yy.hiyo.dyres.inner.d r3) {
        DyResLoader.a.f(this.f, r3);
    }

    private final void setRateTips(String r2) {
        TextView r0 = this.d;
        Intrinsics.e(r0);
        r0.setText(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setGuideCallback(@Nullable a r1) {
        this.a = r1;
    }

    public final void setIsDefaultText(boolean r2) {
        if (r2 == true) goto L5;
        this.b.setText(x0.k(R.string.rate_icon_text));
        this.c.setText(x0.k(R.string.rate_on_play_lowercase));
        return;
    }

    public final void setShowScene(int r2) {
        Pair<com.yy.hiyo.dyres.inner.d, String> r3 = t.a(r2);
        setRateIcon(r3.getFirst());
        setRateTips(r3.getSecond());
    }
}
