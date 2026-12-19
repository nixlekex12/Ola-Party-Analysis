package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class NetErrorTryAgainLayout extends YYLinearLayout {

    @NotNull
    private final YYTextView a;

    @NotNull
    private final YYTextView b;

    @NotNull
    private final YYImageView c;

    @Nullable
    private View.OnClickListener d;

    @NotNull
    private final j f;

    public NetErrorTryAgainLayout(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.f = k.b(NetErrorTryAgainLayout$mTopMargin$2.INSTANCE);
        View r5 = LayoutInflater.from(getContext()).inflate(R.layout.layout_loading_net_error_try_again, this);
        View r0 = r5.findViewById(R.id.try_again_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.try_again_tv)");
        YYTextView r1 = (YYTextView) r0;
        this.a = r1;
        View r2 = r5.findViewById(R.id.text_desc_tv);
        Intrinsics.checkNotNullExpressionValue(r2, "rootView.findViewById(R.id.text_desc_tv)");
        this.b = (YYTextView) r2;
        View r6 = r5.findViewById(R.id.net_error_iv);
        Intrinsics.checkNotNullExpressionValue(r6, "rootView.findViewById(R.id.net_error_iv)");
        YYImageView r7 = (YYImageView) r6;
        this.c = r7;
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(r7.getLayoutParams());
        r3.topMargin = getMTopMargin();
        r7.setLayoutParams(r3);
        r1.setOnClickListener(new c(this));
    }

    public NetErrorTryAgainLayout(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        this.f = k.b(NetErrorTryAgainLayout$mTopMargin$2.INSTANCE);
        View r5 = LayoutInflater.from(getContext()).inflate(R.layout.layout_loading_net_error_try_again, this);
        View r6 = r5.findViewById(R.id.try_again_tv);
        Intrinsics.checkNotNullExpressionValue(r6, "rootView.findViewById(R.id.try_again_tv)");
        YYTextView r7 = (YYTextView) r6;
        this.a = r7;
        View r0 = r5.findViewById(R.id.text_desc_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.text_desc_tv)");
        this.b = (YYTextView) r0;
        View r8 = r5.findViewById(R.id.net_error_iv);
        Intrinsics.checkNotNullExpressionValue(r8, "rootView.findViewById(R.id.net_error_iv)");
        YYImageView r9 = (YYImageView) r8;
        this.c = r9;
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(r9.getLayoutParams());
        r1.topMargin = getMTopMargin();
        r9.setLayoutParams(r1);
        r7.setOnClickListener(new c(this));
    }

    public NetErrorTryAgainLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.f = k.b(NetErrorTryAgainLayout$mTopMargin$2.INSTANCE);
        View r5 = LayoutInflater.from(getContext()).inflate(R.layout.layout_loading_net_error_try_again, this);
        View r6 = r5.findViewById(R.id.try_again_tv);
        Intrinsics.checkNotNullExpressionValue(r6, "rootView.findViewById(R.id.try_again_tv)");
        YYTextView r7 = (YYTextView) r6;
        this.a = r7;
        View r8 = r5.findViewById(R.id.text_desc_tv);
        Intrinsics.checkNotNullExpressionValue(r8, "rootView.findViewById(R.id.text_desc_tv)");
        this.b = (YYTextView) r8;
        View r9 = r5.findViewById(R.id.net_error_iv);
        Intrinsics.checkNotNullExpressionValue(r9, "rootView.findViewById(R.id.net_error_iv)");
        YYImageView r10 = (YYImageView) r9;
        this.c = r10;
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(r10.getLayoutParams());
        r11.topMargin = getMTopMargin();
        r10.setLayoutParams(r11);
        r7.setOnClickListener(new c(this));
    }

    private final int getMTopMargin() {
        return ((Number) this.f.getValue()).intValue();
    }

    public static /* synthetic */ void r(NetErrorTryAgainLayout r0, View r1) {
        s(r0, r1);
    }

    private static final void s(NetErrorTryAgainLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        View.OnClickListener r2 = r0.d;
        if (r2 == null) goto L6;
        r2.onClick(r0.a);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setDescription(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        if (r2.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.b.setText(r2);
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void setTryAgainListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }
}
