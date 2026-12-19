package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import android.content.Context;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class u extends j {

    @NotNull
    private static final a A = null;

    @Nullable
    private com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a v;
    private boolean w;
    private long x;
    private boolean y;
    private boolean z;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        A = new a(null);
    }

    public u(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    private final void Yc() {
        if (this.w == false) goto L6;
        return;
    L6:
        if (this.y == false) goto L14;
        if (this.z == false) goto L14;
        this.w = true;
        com.yy.weight.extensions.k.Y(getGiftVideoEffectContainer());
        AlphaVideoPlayer r0 = getMVideoPlayer();
        if (r0 == null) goto L12;
        r0.c();
    L12:
        super.Nc(this.x);
        return;
    L14:
        if (this.z == false) goto L21;
        AlphaVideoPlayer r1 = getMVideoPlayer();
        if (r1 == null) goto L18;
        r1.b();
    L18:
        com.yy.weight.extensions.k.E(getGiftVideoEffectContainer());
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.j
    public void Mc(@NotNull com.yy.hiyo.video.base.player.b r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "player");
        if (r3 != 4) goto L6;
        this.z = true;
    L6:
        if (Bc(this.v) == false) goto L9;
        Yc();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.j
    public void Nc(long r2) {
        this.x = r2;
        if (Bc(this.v) == true) goto L6;
        super.Nc(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.j
    public void Vc() {
        this.y = true;
        if (Bc(this.v) == false) goto L5;
        Yc();
        return;
    L5:
        super.Vc();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.j, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.n
    public void Z8(@NotNull com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r2) {
        Intrinsics.checkNotNullParameter(r2, "playInfo");
        this.v = r2;
        this.w = false;
        this.z = false;
        this.y = false;
        super.Z8(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.j, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
