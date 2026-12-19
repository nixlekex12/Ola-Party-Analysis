package com.yy.hiyo.channel.module.roomrecordpage.watchlist.userbackflow;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h0;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.databinding.l0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.user.api.recall.GetRedPointDataRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BackflowEntranceView extends YYFrameLayout {

    @NotNull
    private final l0 a;

    @Nullable
    private final String b;
    private boolean c;

    @NotNull
    private String d;

    public BackflowEntranceView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public BackflowEntranceView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        l0 r8 = l0.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Ite…owModuleBinding::inflate)");
        this.a = r8;
        h0 r9 = (h0) UnifyConfig.INSTANCE.getConfigDataBySpecifiedType(BssCode.BACKFLOW_ENTRANCE_CONFIG);
        if (r9 == null) goto L10;
        String r10 = r9.b();
    L11:
        this.b = r10;
        this.d = "";
        setBackgroundColor(x0.b(R.color.common_window_grey_bg));
        setOnClickListener(new a(this));
        return;
    L10:
        r10 = null;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = l0.c(r11, this, true);
        goto L7
    }

    public /* synthetic */ BackflowEntranceView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(BackflowEntranceView r0, View r1) {
        hc(r0, r1);
    }

    private static final void hc(BackflowEntranceView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        String r3 = CommonExtensionsKt.h(r1.d);
        if (r3 == null) goto L6;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r3);
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recall_entrance_click");
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(\"200288… \"recall_entrance_click\")");
        e.b(r4);
        return;
    }

    private final void jc(boolean r3) {
        findViewById(R.id.redPointView);
        if (r3 == false) goto L5;
        YYView r4 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.redPointView");
        k.Y(r4);
        MaterialShapeDrawable r5 = new MaterialShapeDrawable();
        r5.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(new RoundedCornerTreatment()).setAllCornerSizes(w0.d(50)).build());
        r5.setTint(Color.parseColor("#FF4A6D"));
        r5.setPaintStyle(Paint.Style.FILL_AND_STROKE);
        r5.setStrokeWidth(w0.d(1));
        r5.setStrokeColor(ContextCompat.getColorStateList(g.b, R.color.white));
        this.a.f.setBackground(r5);
        return;
    L5:
        YYView r6 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.redPointView");
        k.E(r6);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@NotNull GetRedPointDataRes r10) {
        Intrinsics.checkNotNullParameter(r10, "info");
        boolean r0 = false;
        setVisibility(0);
        if (TextUtils.isEmpty(this.b) == true) goto L5;
        com.yy.base.imageloader.g.Q(this.a.d, this.b);
    L6:
        String r1 = r10.link;
        Intrinsics.checkNotNullExpressionValue(r1, "link");
        this.d = r1;
        Long r2 = r10.gift_num;
        Intrinsics.checkNotNullExpressionValue(r2, "gift_num");
        long r3 = r2.longValue();
        YYTextView r4 = this.a.g;
        if (r3 <= 0) goto L9;
        r4.setText(x0.k(R.string.backflow_desc_have_new_reward));
        YYTextView r5 = this.a.c;
        int r6 = R.string.backflow_btn_get;
    L10:
        r5.setText(x0.k(r6));
        Long r11 = r10.gift_num;
        Intrinsics.checkNotNullExpressionValue(r11, "gift_num");
        if (r11.longValue() <= 0) goto L13;
        r0 = true;
    L13:
        jc(r0);
        return;
    L9:
        r4.setText(x0.l(R.string.backflow_desc_normal, new Object[]{r10.wait_recall_num}));
        r5 = this.a.c;
        r6 = R.string.backflow_btn_join;
        goto L10
    L5:
        this.a.d.setImageResource(R.drawable.icon_reward);
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.c == false) goto L5;
        return;
    L5:
        this.c = true;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recall_entrance_show");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"200288…, \"recall_entrance_show\")");
        e.b(r0);
    }
}
