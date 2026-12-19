package com.yy.hiyo.channel.plugins.pickme.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.pickme.databinding.i;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PickMeStageView extends YYFrameLayout {

    @NotNull
    private final i a;

    @Nullable
    private com.yy.hiyo.channel.plugins.pickme.ui.base.g b;
    private int c;
    private boolean d;

    @JvmOverloads
    public PickMeStageView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PickMeStageView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        i r8 = i.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…kMeStageBinding::inflate)");
        this.a = r8;
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setBackgroundResource(R.drawable.bg_pickme_stage_normal);
        YYTextView r9 = r8.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tipView");
        k.H(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = i.b(r10, this);
        goto L7
    }

    public /* synthetic */ PickMeStageView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @SuppressLint({"SetTextI18n"})
    public final void gc(int r6, boolean r7) {
        this.d = false;
        if (r6 != 4) goto L5;
        int r1 = R.drawable.bg_pickme_stage_cp;
    L6:
        setBackgroundResource(r1);
        String r2 = "3.";
        String r3 = "2.";
        switch(r6) {
            case 1: goto L28;
            case 2: goto L23;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L13;
            case 6: goto L10;
            default: goto L8;
        };
    L8:
        setVisibility(8);
    L31:
        this.c = r6;
        return;
    L13:
        setVisibility(0);
        if (r7 == false) goto L16;
        r2 = "4.";
    L16:
        YYTextView r8 = this.a.b;
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        int r4 = R.string.pickme_status_cp_show;
    L29:
        r0.append(x0.k(r4));
        String r5 = r0.toString();
    L30:
        r8.setText(r5);
        goto L31
    L17:
        setVisibility(0);
        r8 = this.a.b;
        r5 = x0.k(R.string.pickme_status_cp_gift_common);
        goto L30
    L18:
        setVisibility(0);
        if (r7 == true) goto L22;
        r2 = "2.";
    L22:
        r8 = this.a.b;
        r0 = new StringBuilder();
        r0.append(r2);
        r4 = R.string.title_announce;
        goto L29
    L23:
        setVisibility(0);
        if (r7 == true) goto L27;
        r3 = "1.";
    L27:
        r8 = this.a.b;
        r0 = new StringBuilder();
        r0.append(r3);
        r4 = R.string.title_pick_me;
        goto L29
    L28:
        setVisibility(0);
        r8 = this.a.b;
        r0 = new StringBuilder();
        r0.append("1.");
        r4 = R.string.title_pick_me_introduce;
        goto L29
    L10:
        if (this.c == 0) goto L8;
        m.l("PickMeStageView", "renderUI, last:" + this.c + ", new: " + r6, new Object[0]);
        goto L31
    L5:
        r1 = R.drawable.bg_pickme_stage_normal;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(long r6) {
        if (r6 >= 0) goto L5;
        this.a.b.setText(x0.k(R.string.pickme_status_cp_gift_common));
        this.d = false;
        return;
    L5:
        this.a.b.setText(x0.l(R.string.pickme_status_cp_gift_user, new Object[]{Long.valueOf(r6)}));
        if (this.d == true) goto L8;
        jc(true);
    L8:
        this.d = true;
    }

    public final void jc(boolean r3) {
        YYTextView r0 = this.a.b;
        if (r3 == false) goto L5;
        r0.requestFocus();
    L6:
        m.l("PickMeStageView", "updateFocus:" + r3, new Object[0]);
        return;
    L5:
        r0.clearFocus();
        goto L6
    }

    public final void setCallback(@NotNull com.yy.hiyo.channel.plugins.pickme.ui.base.g r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }
}
