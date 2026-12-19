package com.yy.hiyo.channel.plugins.cloudgame;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ViewFlipper;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CloudGameTipsView extends ViewFlipper {
    public CloudGameTipsView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        setAutoStart(false);
    }

    private final void setData(List<String> r6) {
        int r0 = r6.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        String r2 = r6.get(r1);
        if (r2 == null) goto L6;
        YYTextView r3 = new YYTextView(getContext());
        r3.setTextSize(13.0f);
        r3.setTextColor(x0.b(R.color.common_color_9));
        r3.setLineHeight(w0.d(20.0f));
        r3.setText(r2);
        r3.setGravity(1);
        r3.setMaxLines(2);
        r3.setEllipsize(TextUtils.TruncateAt.END);
        addView(r3);
        r1 = r1 + 1;
        goto L3
    L6:
        return;
    }
}
