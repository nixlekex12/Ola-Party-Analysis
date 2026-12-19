package com.yy.hiyo.share.hagoshare.selectpage.channellist;

import android.content.Context;
import android.os.Message;
import android.view.KeyEvent;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.share.base.g;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.dialog.c;
import com.yy.hiyo.share.hagoshare.selectpage.b;
import com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a;
import com.yy.hiyo.share.hagoshare.selectpage.channellist.ui.SelectChannelsWindow;
import com.yy.hiyo.share.t;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SelectChannelsController extends l {

    @Nullable
    private SelectChannelsWindow a;

    @Nullable
    private g b;

    @Nullable
    private CardData c;

    public SelectChannelsController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    public static final /* synthetic */ g tO(SelectChannelsController r0) {
        return r0.b;
    }

    public static final /* synthetic */ void uO(SelectChannelsController r0, a r1) {
        r0.xO(r1);
    }

    public static final /* synthetic */ void vO(SelectChannelsController r0) {
        r0.yO();
    }

    private final void wO() {
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        SelectChannelsWindow r0 = new SelectChannelsWindow(r1, this);
        r0.setOnBackClick(new SelectChannelsController$createWindowIfAbsent$1$1(this));
        r0.setOnItemClick(new SelectChannelsController$createWindowIfAbsent$1$2(this));
        this.a = r0;
    }

    private final void xO(final a r10) {
        CardData r6 = this.c;
        if (r6 != null) goto L5;
        return;
    L5:
        b r7 = b.a;
        r7.a(r6.getSource());
        r6.setToChannelId(r10.b());
        String r2 = r10.a();
        String r3 = r10.c();
        Context r5 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r5, "mContext");
        c r8 = new c(1, r2, r3, r6, r5);
        r8.H(new SelectChannelsController$handleItemClick$dialog$1$1(this, r10));
        r8.F(new SelectChannelsController$handleItemClick$dialog$1$2(this));
        r8.show();
        r7.g(r6.getSource());
        y r0 = y.a(com.yy.appbase.notify.a.E0);
        r0.b = j0.k(new Pair[]{o.a("channel_id", 13), o.a("target_type", "channel"), o.a("hago_channel_id", r10.b())});
        z.i().l(r0);
    }

    private final void yO() {
        SelectChannelsWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        g r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.what);
    L6:
        int r2 = t.a;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if (this.a != null) goto L14;
        wO();
    L14:
        Object r3 = r4.getData().get("card_data");
        if ((r3 instanceof CardData) == false) goto L17;
        CardData r5 = (CardData) r3;
    L18:
        this.c = r5;
        Object r6 = r4.obj;
        if ((r6 instanceof g) == false) goto L21;
        r0 = (g) r6;
    L21:
        this.b = r0;
        this.mWindowMgr.r(this.a, true);
        return;
    L17:
        r5 = null;
        goto L18
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.c = null;
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r5, @Nullable KeyEvent r6) {
        g r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(new g.a(2, "click back key word"));
    L6:
        return super.onWindowKeyEvent(r5, r6);
    }
}
