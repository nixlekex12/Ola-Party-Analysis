package com.yy.hiyo.channel.creator.channelcover;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends YYFrameLayout {
    private final int a;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final TextPaint d;

    public c(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        int r0 = w0.d(92.0f);
        this.a = r0;
        View.inflate(r3, R.layout.view_create_channel_cover, this);
        setLayoutParams(new ViewGroup.LayoutParams(r0, r0));
        View r4 = findViewById(R.id.iv_cover);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.iv_cover)");
        this.b = (RecycleImageView) r4;
        View r5 = findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tv_name)");
        YYTextView r6 = (YYTextView) r5;
        this.c = r6;
        TextPaint r7 = r6.getPaint();
        Intrinsics.checkNotNullExpressionValue(r7, "nameTv.paint");
        this.d = r7;
        r7.setAntiAlias(true);
    }

    private final String gc(String r9) {
        String r0 = TextUtils.ellipsize(r9, this.d, w0.d(80.0f), TextUtils.TruncateAt.END).toString();
        if (h.y(r0, "...", false, 2, null) == true) goto L5;
        return r9;
    L5:
        return r0.subSequence(0, h.h0(r0, "…", 0, false, 6, null)).toString();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void hc(@DrawableRes int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "channelName");
        this.b.setBackgroundResource(r2);
        this.c.setText(gc(r3));
        invalidate();
    }
}
