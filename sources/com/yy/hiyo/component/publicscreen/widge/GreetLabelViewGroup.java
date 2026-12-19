package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GreetLabelViewGroup extends YYLinearLayout {
    @JvmOverloads
    public GreetLabelViewGroup(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GreetLabelViewGroup(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setOrientation(0);
        setGravity(16);
    }

    public /* synthetic */ GreetLabelViewGroup(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        super.onLayout(r3, r4, r5, r6, r7);
        int r8 = r6 - r4;
        int r9 = getChildCount();
        int r10 = 0;
        int r11 = 0;
    L3:
        if (r10 >= r9) goto L8;
        View r12 = getChildAt(r10);
        r11 = r11 + (r12.getMeasuredWidth() + CommonExtensionsKt.d(6).intValue());
        if (r11 <= r8) goto L7;
        Intrinsics.checkNotNullExpressionValue(r12, "child");
        k.E(r12);
    L7:
        r10 = r10 + 1;
        goto L3
    }

    public final void r(@NotNull List<? extends ProfileLabel> r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        removeAllViews();
        Iterator<T> r8 = r6.iterator();
        int r0 = 0;
    L4:
        if (r8.hasNext() == false) goto L12;
        Object r1 = r8.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        r.v();
    L8:
        ProfileLabel r3 = (ProfileLabel) r1;
        if (r0 != 0) goto L11;
        YYImageView r4 = new YYImageView(getContext());
        r4.setImageResource(R.drawable.icon_greet_msg_label);
        addView(r4, new LinearLayout.LayoutParams(-2, -2));
    L11:
        YYTextView r5 = new YYTextView(getContext());
        r5.setText(r3.getName());
        r5.setTextSize(12.0f);
        r5.setGravity(17);
        r5.setPaddingRelative(CommonExtensionsKt.d(9).intValue(), 0, CommonExtensionsKt.d(9).intValue(), 0);
        r5.setBackgroundResource(R.drawable.bg_greet_label_item);
        r5.setTextColor(Color.parseColor("#0B0505"));
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-2, CommonExtensionsKt.d(20).intValue());
        r9.setMarginStart(CommonExtensionsKt.d(6).intValue());
        Unit r10 = Unit.a;
        addView(r5, r9);
        r0 = r2;
        goto L4
    }
}
