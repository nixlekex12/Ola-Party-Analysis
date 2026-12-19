package com.yy.hiyo.wallet.prop.gift.ui.upgrade.ui;

import android.content.Context;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.resource.file.e;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UpgradeSvgaView extends YYSvgaImageView {

    @NotNull
    public static final a L = null;

    @NotNull
    private final String H;

    @NotNull
    private final com.yy.hiyo.wallet.prop.gift.ui.upgrade.a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f1008J;

    @Nullable
    private com.yy.hiyo.wallet.prop.gift.ui.upgrade.b K;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        L = new a(null);
    }

    public UpgradeSvgaView(@NotNull Context r2, @NotNull String r3, @NotNull com.yy.hiyo.wallet.prop.gift.ui.upgrade.a r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "svgaUrl");
        Intrinsics.checkNotNullParameter(r4, "iUpgradeGiftContainer");
        super(r2);
        this.H = r3;
        this.I = r4;
        setLoops(-1);
        final Ref$BooleanRef r5 = new Ref$BooleanRef();
        setCallback(new AnonymousClass1(r5, this));
    }

    public final void W() {
        this.f1008J++;
        if (m() == true) goto L6;
        A();
        setVisibility(0);
        return;
    }

    public final void X(@NotNull final com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r13) {
        Intrinsics.checkNotNullParameter(r13, "info");
        this.K = r13;
        this.f1008J = 1;
        ResPersistUtils.m(this, ResPersistUtils.Dir.GIFT_SVGA, new e(this.H, "", null, -1, null, 16, null), new UpgradeSvgaView$load$1(this, r13), true);
    }

    @NotNull
    public final com.yy.hiyo.wallet.prop.gift.ui.upgrade.a getIUpgradeGiftContainer() {
        return this.I;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.gift.ui.upgrade.b getInfo() {
        return this.K;
    }

    public final int getRemainLoop() {
        return this.f1008J;
    }

    @NotNull
    public final String getSvgaUrl() {
        return this.H;
    }

    public final void setInfo(@Nullable com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r1) {
        this.K = r1;
    }

    public final void setRemainLoop(int r1) {
        this.f1008J = r1;
    }
}
