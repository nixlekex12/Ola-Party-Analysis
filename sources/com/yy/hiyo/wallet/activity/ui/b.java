package com.yy.hiyo.wallet.activity.ui;

import android.content.Context;
import android.view.View;
import androidx.collection.i;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends com.yy.appbase.ui.widget.banner.b<GiftActivityItemView> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final GiftPanelData b;

    @NotNull
    private final List<ActivityAction> c;
    private boolean d;

    @NotNull
    private final i<GiftActivityItemView> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull GiftPanelData r2) {
        Intrinsics.checkNotNullParameter(r2, "giftPanelData");
        this.b = r2;
        this.c = new ArrayList();
        this.e = new i();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ View b(Context r1, int r2) {
        return j(r1, r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        return this.c.size();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ void e(int r1, View r2) {
        k(r1, (GiftActivityItemView) r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public void g(int r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemContainer");
        ActivityAction r5 = this.c.get(r3);
        com.yy.hiyo.wallet.base.action.a.a().b(r5);
        com.yy.hiyo.wallet.prop.gift.statis.a.C(this.b.getRoomId(), r5.id, r5.linkUrl);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ void i(int r1, View r2) {
        n(r1, (GiftActivityItemView) r2);
    }

    @NotNull
    public GiftActivityItemView j(@NotNull Context r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        GiftActivityItemView r1 = new GiftActivityItemView(r3, this.c.get(r4));
        this.e.l(r4, r1);
        return r1;
    }

    public void k(int r2, @NotNull GiftActivityItemView r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super.e(r2, r3);
        GiftActivityItemView r4 = this.e.g(r2);
        if (r4 == null) goto L6;
        r4.onHide();
        return;
    }

    public final void l(@NotNull List<? extends ActivityAction> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.c.clear();
        this.c.addAll(r2);
        f();
    }

    public final void m(boolean r1, int r2) {
        this.d = r1;
        if (r1 == false) goto L7;
        GiftActivityItemView r3 = this.e.g(r2);
        if (r3 == null) goto L11;
        r3.onShow();
        return;
    L11:
        return;
    L7:
        GiftActivityItemView r4 = this.e.g(r2);
        if (r4 == null) goto L13;
        r4.onHide();
        return;
    }

    public void n(int r3, @NotNull GiftActivityItemView r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super.i(r3, r4);
        if (this.d == false) goto L11;
        GiftActivityItemView r5 = this.e.g(r3);
        if (r5 == null) goto L7;
        r5.onShow();
    L7:
        ActivityAction r6 = (ActivityAction) r.k0(this.c, r3);
        if (r6 == null) goto L12;
        com.yy.hiyo.wallet.prop.gift.statis.a.D(this.b.getRoomId(), r6.id, r6.linkUrl);
        return;
    L12:
        return;
    }
}
