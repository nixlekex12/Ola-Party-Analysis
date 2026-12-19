package com.yy.hiyo.channel.component.notice.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelNoticeLayout extends YYFrameLayout {

    @Nullable
    private View.OnClickListener a;

    @Nullable
    private View.OnClickListener b;

    @Nullable
    private YYTextView c;

    public ChannelNoticeLayout(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public ChannelNoticeLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public ChannelNoticeLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        LayoutInflater.from(getContext()).inflate(R.layout.channel_notice_layout, this);
        this.c = (YYTextView) findViewById(R.id.tvNotice);
        findViewById(R.id.close).setOnClickListener(new a(this));
        setOnClickListener(new b(this));
    }

    public static /* synthetic */ void gc(ChannelNoticeLayout r0, View r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(ChannelNoticeLayout r0, View r1) {
        lc(r0, r1);
    }

    private static final void jc(ChannelNoticeLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r3 = r1.a;
        if (r3 == null) goto L6;
        r3.onClick(r2);
        return;
    }

    private static final void lc(ChannelNoticeLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r3 = r1.b;
        if (r3 == null) goto L6;
        r3.onClick(r2);
        return;
    }

    @Nullable
    public final View.OnClickListener getClickListener() {
        return this.b;
    }

    @Nullable
    public final View.OnClickListener getCloseClickListener() {
        return this.a;
    }

    @Nullable
    public final YYTextView getMTvNotice() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setClickListener(@Nullable View.OnClickListener r1) {
        this.b = r1;
    }

    public final void setCloseClickListener(@Nullable View.OnClickListener r1) {
        this.a = r1;
    }

    public final void setMTvNotice(@Nullable YYTextView r1) {
        this.c = r1;
    }

    public final void setNotice(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "notice");
        YYTextView r0 = this.c;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }
}
