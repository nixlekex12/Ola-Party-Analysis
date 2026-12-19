package com.yy.hiyo.relation.findfriend.v2.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CenterIconAuthButton extends YYLinearLayout {

    @NotNull
    private final RecycleImageView a;

    @NotNull
    private final YYTextView b;

    @JvmOverloads
    public CenterIconAuthButton(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public CenterIconAuthButton(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.view_center_icon_btn, this);
        setOrientation(0);
        setGravity(17);
        View r5 = findViewById(R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_icon)");
        this.a = (RecycleImageView) r5;
        View r6 = findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_title)");
        this.b = (YYTextView) r6;
        r(r3);
    }

    public /* synthetic */ CenterIconAuthButton(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void r(AttributeSet r3) {
        TypedArray r4 = getContext().obtainStyledAttributes(r3, new int[]{R.attr.center_auth_btn_icon, R.attr.center_auth_btn_title});
        Intrinsics.checkNotNullExpressionValue(r4, "context.obtainStyledAttr…ble.CenterIconAuthButton)");
        Drawable r0 = r4.getDrawable(0);
        String r1 = r4.getString(1);
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r4.recycle();
        this.a.setImageDrawable(r0);
        this.b.setText(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
