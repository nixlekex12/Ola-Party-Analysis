package com.duowan.hiyo.soloshow.page.button;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class SoloSwitchBt extends YYFrameLayout {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @Nullable
    private c c;

    public SoloSwitchBt(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public SoloSwitchBt(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = k.b(new SoloSwitchBt$fashionBt$2(this));
        this.b = k.b(new SoloSwitchBt$assetsBt$2(this));
        View.inflate(r2, R.layout.view_solo_switch_bt, this);
        getFashionBt().setImageResource(R.drawable.solo_show_fashion_level);
        getAssetsBt().setImageResource(R.drawable.solo_show_assets_level);
        setBtnType(SoloSwitchBtnType.SOLO_SHOW_FASHION_TYPE);
        getFashionBt().setOnClickListener(new a(this));
        getAssetsBt().setOnClickListener(new b(this));
    }

    public static /* synthetic */ void gc(SoloSwitchBt r0, View r1) {
        jc(r0, r1);
    }

    private final RecycleImageView getAssetsBt() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-assetsBt>(...)");
        return (RecycleImageView) r0;
    }

    private final RecycleImageView getFashionBt() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-fashionBt>(...)");
        return (RecycleImageView) r0;
    }

    public static /* synthetic */ void hc(SoloSwitchBt r0, View r1) {
        lc(r0, r1);
    }

    private static final void jc(SoloSwitchBt r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.c;
        if (r2 == null) goto L6;
        r2.a(SoloSwitchBtnType.SOLO_SHOW_FASHION_TYPE);
        return;
    }

    private static final void lc(SoloSwitchBt r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        c r2 = r0.c;
        if (r2 == null) goto L6;
        r2.a(SoloSwitchBtnType.SOLO_SHOW_ASSETS_TYPE);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setBtnType(@NotNull SoloSwitchBtnType r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        getFashionBt().getDrawable().setLevel(r3.getValue());
        getAssetsBt().getDrawable().setLevel(r3.getValue());
    }

    public final void setOnClickCallback(@Nullable c r1) {
        this.c = r1;
    }
}
