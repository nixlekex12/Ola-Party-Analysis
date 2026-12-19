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
public final class h extends YYFrameLayout {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public h(@Nullable Context r2, @NotNull final e r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2);
        View.inflate(r2, R.layout.layout_hd_tip_top, this);
        ((YYTextView) findViewById(R.id.tvOpenHd)).setOnClickListener(new f(r3));
        ((YYImageView) findViewById(R.id.ivClose)).setOnClickListener(new g(r3));
    }

    public static /* synthetic */ void gc(e r0, View r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(e r0, View r1) {
        lc(r0, r1);
    }

    private static final void jc(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$listener");
        r0.a();
    }

    private static final void lc(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$listener");
        r0.c();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
