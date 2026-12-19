package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.page;

import android.content.Context;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends YYTextView {

    @Nullable
    private Boolean a;

    public d(@Nullable Context r4) {
        super(r4);
        float r5 = 19;
        float r1 = 10;
        setPadding(w0.d(r5), w0.d(r1), w0.d(r5), w0.d(r1));
        setTextSize(13.0f);
        ViewGroup.MarginLayoutParams r6 = new ViewGroup.MarginLayoutParams(-2, -2);
        float r0 = 6;
        r6.setMarginStart(w0.d(r0));
        r6.setMarginEnd(w0.d(r0));
        setLayoutParams(r6);
    }

    public final void b(boolean r3) {
        if (Intrinsics.c(this.a, Boolean.valueOf(r3)) == false) goto L5;
        return;
    L5:
        this.a = Boolean.valueOf(r3);
        if (r3 == false) goto L8;
        setBackgroundResource(R.drawable.bg_ffc102_5);
        int r4 = -1;
    L9:
        setTextColor(r4);
        return;
    L8:
        setBackgroundResource(R.drawable.bg_f3f3f3_5);
        r4 = x0.b(R.color.color_999999);
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
