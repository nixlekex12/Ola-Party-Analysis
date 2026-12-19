package com.yy.im.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.im.module.room.utils.e;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ImTimeTextView extends YYTextView {
    public ImTimeTextView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        setTextColor(i.e("#666666"));
        setTextSize(11.0f);
        setMaxLines(1);
        setGravity(1);
        if (e.a() == false) goto L6;
        setBackgroundResource(R.drawable.bg_time_message);
        setPadding(w0.d(10.0f), w0.d(5.0f), w0.d(10.0f), w0.d(5.0f));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
