package com.yy.hiyo.channel.plugins.radio.sticker.display;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.t;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends k implements a {

    @NotNull
    private com.yy.hiyo.channel.plugins.radio.sticker.b a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.sticker.callback.c b;

    @Nullable
    private b c;
    private boolean d;

    public g(@NotNull m r2, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.b r3, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.callback.c r4) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        Intrinsics.checkNotNullParameter(r3, "model");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.d = true;
    }

    public static /* synthetic */ void tO(g r0, Map r1) {
        zO(r0, r1);
    }

    private final void yO() {
        this.a.f();
        t<Map<Long, com.yy.hiyo.channel.plugins.radio.sticker.base.a>> r0 = this.a.h();
        PageMvpContext.b r1 = PageMvpContext.k;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        r0.j(PageMvpContext.b.d(r1, r2, null, 2, null), new f(this));
    }

    private static final void zO(g r4, Map r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L8;
        Collection r6 = r5.values();
        if (r6 == null) goto L8;
        List<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r7 = r.X0(r6);
        if (r7 == null) goto L8;
    L10:
        if (r4.d == true) goto L12;
    L22:
        b r8 = r4.c;
        if (r8 == null) goto L27;
        r8.Ga(r7);
        return;
    L27:
        return;
    L12:
        if (r4.j1() == true) goto L22;
        if (r4.E() == false) goto L22;
        if (com.yy.base.utils.r.f(r7) == true) goto L21;
        Iterator<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r0 = r7.iterator();
    L19:
        if (r0.hasNext() == false) goto L21;
        com.yy.hiyo.channel.plugins.radio.sticker.base.a r1 = r0.next();
        r1.h("25_150");
        a.C1645a.a(r4, r1, null, 2, null);
    L21:
        r4.d = false;
    L8:
        r7 = new ArrayList();
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.a
    public boolean E() {
        return this.b.E();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.a
    @NotNull
    public View V0() {
        return this.b.V0();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.a
    public boolean j1() {
        return this.b.j1();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.a
    public void jd(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r2, @Nullable com.yy.hiyo.channel.plugins.radio.sticker.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "stickerInfo");
        if (E() == false) goto L6;
        this.a.d(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.display.a
    public void ju(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r2) {
        Intrinsics.checkNotNullParameter(r2, "stickerInfo");
        this.a.j(r2);
    }

    public final void uO(boolean r2) {
        b r0 = this.c;
        if (r0 == null) goto L6;
        r0.i6(r2);
        return;
    }

    public final void vO() {
        b r0 = this.c;
        if (r0 == null) goto L5;
        r0.ec();
    L5:
        this.c = null;
    }

    public final void wO(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        e r0 = new e(r1, this);
        this.c = r0;
        Intrinsics.e(r0);
        r4.c(r0.getView());
        yO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xO(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "inflatedView");
        if ((r2 instanceof e) == false) goto L6;
        com.yy.hiyo.channel.cbase.utils.a.a(r2.getClass());
        b r3 = (b) r2;
        this.c = r3;
        Intrinsics.e(r3);
        r3.setPresenter(this);
        yO();
        return;
    }
}
