package com.yy.hiyo.channel.plugins.radio.video.live;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends YYFrameLayout {

    @NotNull
    public static final a b = null;

    @NotNull
    private CatonType a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public d(@Nullable Context r2, @NotNull final com.yy.hiyo.channel.plugins.radio.video.live.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2);
        this.a = CatonType.NETWORK;
        View.inflate(r2, R.layout.layout_anchor_caton_top_tip_view, this);
        ((YYTextView) findViewById(R.id.tvOpenTip)).setOnClickListener(new b(this, r3));
        ((YYImageView) findViewById(R.id.ivClose)).setOnClickListener(new c(r3));
    }

    public static /* synthetic */ void gc(d r0, com.yy.hiyo.channel.plugins.radio.video.live.a r1, View r2) {
        jc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(com.yy.hiyo.channel.plugins.radio.video.live.a r0, View r1) {
        lc(r0, r1);
    }

    private static final void jc(d r0, com.yy.hiyo.channel.plugins.radio.video.live.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$listener");
        CatonType r3 = r0.a;
        if (r3 != CatonType.NETWORK) goto L6;
        r1.b();
        return;
    L6:
        if (r3 != CatonType.ROBOT) goto L10;
        r1.a();
        return;
    }

    private static final void lc(com.yy.hiyo.channel.plugins.radio.video.live.a r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$listener");
        r0.c();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCatonType(@NotNull CatonType r2) {
        Intrinsics.checkNotNullParameter(r2, "catonType");
        this.a = r2;
    }
}
