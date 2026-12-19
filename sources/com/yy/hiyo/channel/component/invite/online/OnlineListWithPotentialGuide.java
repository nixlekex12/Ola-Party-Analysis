package com.yy.hiyo.channel.component.invite.online;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class OnlineListWithPotentialGuide extends YYLinearLayout implements com.yy.hiyo.channel.component.invite.base.a {

    @NotNull
    private final View a;

    @Nullable
    private i b;

    @JvmOverloads
    public OnlineListWithPotentialGuide(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public OnlineListWithPotentialGuide(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setOrientation(1);
        View.inflate(r2, R.layout.layout_potential_guide, this);
        View r5 = findViewById(R.id.guide_layout);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById<View>(R.id.guide_layout)");
        this.a = r5;
        s();
    }

    public /* synthetic */ OnlineListWithPotentialGuide(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r(OnlineListWithPotentialGuide r0, View r1) {
        u(r0, r1);
    }

    private final void s() {
        int r1 = 0;
        if (d1.g("key_boolean_has_closed_potential_guide", false) == false) goto L5;
        View r0 = this.a;
        r1 = 8;
    L6:
        r0.setVisibility(r1);
        this.a.findViewById(R.id.iv_close).setOnClickListener(new m(this));
        return;
    L5:
        r0 = this.a;
        goto L6
    }

    private static final void u(OnlineListWithPotentialGuide r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d1.u("key_boolean_has_closed_potential_guide", true);
        r1.a.setVisibility(8);
        o.e();
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    @NotNull
    public View getPage() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onHide() {
        i r0 = this.b;
        if (r0 == null) goto L6;
        r0.onHide();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onShow() {
        i r0 = this.b;
        if (r0 == null) goto L6;
        r0.onShow();
        return;
    }
}
