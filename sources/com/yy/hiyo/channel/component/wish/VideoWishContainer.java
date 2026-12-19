package com.yy.hiyo.channel.component.wish;

import android.content.Context;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.component.wish.data.b;
import com.yy.hiyo.channel.component.wish.data.c;
import com.yy.hiyo.channel.component.wish.ui.WishItemView;
import com.yy.hiyo.channel.component.wish.ui.f;
import com.yy.hiyo.channel.component.wish.ui.g;
import com.yy.hiyo.channel.component.wish.ui.h;
import com.yy.weight.extensions.l;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VideoWishContainer extends YYFrameLayout {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public VideoWishContainer(@NotNull final Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = k.b(new VideoWishContainer$wishGuideView$2(r2));
        this.b = k.b(new VideoWishContainer$wishProgressView$2(r2));
        this.c = k.b(new VideoWishContainer$wishThanksView$2(r2));
        this.d = k.b(new VideoWishContainer$wishUserView$2(r2));
    }

    private final com.yy.hiyo.channel.component.wish.ui.a getWishGuideView() {
        return (com.yy.hiyo.channel.component.wish.ui.a) this.a.getValue();
    }

    private final f getWishProgressView() {
        return (f) this.b.getValue();
    }

    private final g getWishThanksView() {
        return (g) this.c.getValue();
    }

    private final h getWishUserView() {
        return (h) this.d.getValue();
    }

    private final View hc(b r3) {
        if (r3.c().getFinished() == false) goto L14;
        int r4 = r3.d();
        c r0 = c.a;
        if (r4 != r0.b()) goto L9;
        return getWishThanksView();
    L9:
        if (r4 == r0.c()) goto L11;
        getWishProgressView();
        goto L14
    L11:
        return getWishUserView();
    L14:
        return getWishProgressView();
    }

    public final void gc(@NotNull VideoWishPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "videoWishPresenter");
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        com.yy.weight.extensions.k.E(this);
        if (r0 == false) goto L9;
        r3.zd();
    L9:
        Iterator<View> r4 = l.b(this).iterator();
    L11:
        if (r4.hasNext() == false) goto L15;
        View r1 = r4.next();
        if ((r1 instanceof WishItemView) == false) goto L11;
        ((WishItemView) r1).onDestroy();
        goto L11
    L15:
        removeAllViews();
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void jc(@NotNull com.yy.hiyo.channel.component.wish.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (getWishGuideView().getParent() != null) goto L6;
        removeAllViews();
        getWishGuideView().setListener(r2);
        addView(getWishGuideView());
    L6:
        if (getVisibility() != 0) goto L8;
        boolean r0 = true;
    L9:
        com.yy.weight.extensions.k.Y(this);
        if (r0 == true) goto L13;
        r2.zd();
        return;
    L13:
        return;
    L8:
        r0 = false;
        goto L9
    }

    public final void lc(@NotNull b r3, @NotNull com.yy.hiyo.channel.component.wish.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "wish");
        Intrinsics.checkNotNullParameter(r4, "listener");
        View r0 = hc(r3);
        if (r0.getParent() != null) goto L6;
        removeAllViews();
        addView(r0);
    L6:
        if ((r0 instanceof WishItemView) == false) goto L9;
        WishItemView r1 = (WishItemView) r0;
        r1.setListener(r4);
        r1.setData(r3);
    L9:
        if (getVisibility() != 0) goto L11;
        boolean r5 = true;
    L12:
        com.yy.weight.extensions.k.Y(this);
        if (r5 == true) goto L16;
        r4.zd();
        return;
    L16:
        return;
    L11:
        r5 = false;
        goto L12
    }
}
