package com.yy.hiyo.channel.component.setting.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class j extends YYFrameLayout {
    private j(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    /* synthetic */ j(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public j(@NotNull Context r8, @NotNull com.yy.hiyo.channel.component.setting.data.i r9, @NotNull Function2<? super Integer, ? super com.yy.hiyo.channel.component.setting.data.i, Unit> r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "item");
        Intrinsics.checkNotNullParameter(r10, "callback");
        this(r8, null, 0, 6, null);
        lc(r9, r10);
    }

    public static /* synthetic */ void gc(Function2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        mc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(Function2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        pc(r0, r1, r2);
    }

    public static /* synthetic */ void jc(Function2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        qc(r0, r1, r2);
    }

    private final void lc(final com.yy.hiyo.channel.component.setting.data.i r8, final Function2<? super Integer, ? super com.yy.hiyo.channel.component.setting.data.i, Unit> r9) {
        YYLinearLayout r0 = new YYLinearLayout(getContext());
        r0.setOrientation(1);
        r0.setBackgroundResource(R.drawable.shape_channel_delete_role);
        addView(r0);
        ViewCompat.G0(r0, w0.d(2.0f));
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1;
        int r3 = w0.d(3.0f);
        r2.setMargins(r3, r3, r3, r3);
        r0.setLayoutParams(r2);
        ChannelUser r4 = r8.c().a();
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.roleType);
    L7:
        if (r5 == null) goto L14;
        if (r5.intValue() != 5) goto L14;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        String r7 = x0.k(R.string.btn_channel_remove_member);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.btn_channel_remove_member)");
        View r10 = uc(r6, r7);
        r0.addView(r10);
        View.OnClickListener r11 = new g(r9, r8);
    L12:
        r10.setOnClickListener(r11);
        return;
    L14:
        if (r5 != null) goto L17;
    L19:
        m.d("DeleteMemberLayout", "role error.", new Object[0]);
        return;
    L17:
        if (r5.intValue() != 10) goto L19;
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        String r13 = x0.k(R.string.short_title_delete_master);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.short_title_delete_master)");
        View r14 = uc(r12, r13);
        r0.addView(r14);
        r14.setOnClickListener(new h(r9, r8));
        Context r15 = getContext();
        Intrinsics.checkNotNullExpressionValue(r15, "context");
        String r16 = x0.k(R.string.btn_channel_remove_member);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.btn_channel_remove_member)");
        r10 = uc(r15, r16);
        r0.addView(r10);
        r11 = new i(r9, r8);
        goto L12
    L5:
        r5 = null;
        goto L7
    }

    private static final void mc(Function2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "$item");
        r0.invoke(1, r1);
    }

    private static final void pc(Function2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "$item");
        r0.invoke(5, r1);
    }

    private static final void qc(Function2 r0, com.yy.hiyo.channel.component.setting.data.i r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "$item");
        r0.invoke(1, r1);
    }

    private final View uc(Context r3, String r4) {
        View r5 = View.inflate(r3, R.layout.item_delete_role, null);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        YYTextView r6 = (YYTextView) r5;
        r6.setText(r4);
        return r6;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
