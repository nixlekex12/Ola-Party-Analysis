package com.yy.hiyo.channel.plugins.radio.sticker;

import android.view.View;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.sticker.list.g;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class StickerPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.plugins.radio.sticker.callback.c, e {

    @NotNull
    public static final a p = null;
    private b h;
    private g i;
    private com.yy.hiyo.channel.plugins.radio.sticker.display.g j;

    @Nullable
    private View k;
    private int l;

    @Nullable
    private Boolean m;

    @Nullable
    private Boolean n;

    @NotNull
    private final j o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    public StickerPresenter() {
        this.l = 8;
        this.o = k.b(new StickerPresenter$mDataListener$2(this));
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.display.g jf(StickerPresenter r0) {
        return r0.j;
    }

    private final boolean mf() {
        if (this.m != null) goto L5;
    L7:
        return false;
    L5:
        if (this.n == null) goto L7;
        return true;
    }

    private final void pf() {
        Boolean r0 = this.m;
        Boolean r1 = Boolean.TRUE;
        if (Intrinsics.c(r0, r1) == false) goto L5;
    L8:
        int r2 = 8;
    L9:
        rf(r2);
        return;
    L5:
        if (Intrinsics.c(this.n, r1) == true) goto L8;
        r2 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.c
    public boolean E() {
        if (getChannel().t3().N() == false) goto L5;
    L8:
        return true;
    L5:
        if (getChannel().t3().S1() == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.c
    @NotNull
    public View V0() {
        return ((RadioPresenter) getPresenter(RadioPresenter.class)).Jf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r7) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        super.mo751if(r7);
        this.h = new b(r7.getChannel().e());
        m r1 = r7.getEnv();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.env");
        b r3 = this.h;
        b r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("mModel");
        r3 = null;
    L5:
        this.i = new g(r1, r3);
        m r8 = r7.getEnv();
        Intrinsics.checkNotNullExpressionValue(r8, "mvpContext.env");
        b r2 = this.h;
        if (r2 != null) goto L8;
        Intrinsics.x("mModel");
    L9:
        this.j = new com.yy.hiyo.channel.plugins.radio.sticker.display.g(r8, r4, this);
        getChannel().R2().Y2(lf());
        return;
    L8:
        r4 = r2;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.c
    public boolean j1() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Nd().isVideoMode();
    }

    public final void kf(boolean r2, int r3) {
        if (mf() == false) goto L5;
        return;
    L5:
        if (this.m != null) goto L10;
        if (r3 != 1) goto L10;
        this.m = Boolean.valueOf(r2);
    L10:
        if (this.n != null) goto L15;
        if (r3 != 2) goto L15;
        this.n = Boolean.valueOf(r2);
    L15:
        if (mf() == false) goto L19;
        pf();
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.plugin.a.b lf() {
        return (com.yy.hiyo.channel.base.service.plugin.a.b) this.o.getValue();
    }

    public final void nf() {
        com.yy.hiyo.channel.plugins.radio.sticker.display.g r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("mDisplayPresenter");
        r0 = null;
    L5:
        r0.vO();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        b r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("mModel");
        r0 = null;
    L5:
        r0.e();
        getChannel().R2().k1(lf());
        if (ff() == false) goto L9;
        nf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void qf() {
        g r0 = this.i;
        if (r0 != null) goto L5;
        Intrinsics.x("mListPresenter");
        r0 = null;
    L5:
        r0.wO(ef());
    }

    public final void rf(int r2) {
        this.l = r2;
        View r0 = this.k;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        boolean r0 = r4 instanceof YYPlaceHolderView;
        com.yy.hiyo.channel.plugins.radio.sticker.display.g r1 = null;
        this.k = r4;
        if (r0 == false) goto L9;
        com.yy.hiyo.channel.plugins.radio.sticker.display.g r2 = this.j;
        if (r2 != null) goto L7;
        Intrinsics.x("mDisplayPresenter");
    L8:
        r1.wO((YYPlaceHolderView) r4);
    L14:
        View r5 = this.k;
        if (r5 == null) goto L19;
        r5.setVisibility(this.l);
        return;
    L19:
        return;
    L7:
        r1 = r2;
        goto L8
    L9:
        com.yy.hiyo.channel.plugins.radio.sticker.display.g r3 = this.j;
        if (r3 != null) goto L12;
        Intrinsics.x("mDisplayPresenter");
    L13:
        r1.xO(r4);
        goto L14
    L12:
        r1 = r3;
        goto L13
    }
}
