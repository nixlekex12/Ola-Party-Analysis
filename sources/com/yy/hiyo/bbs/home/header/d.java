package com.yy.hiyo.bbs.home.header;

import android.content.Context;
import com.yy.appbase.common.helper.f;
import com.yy.appbase.common.helper.i;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d extends YYLinearLayout implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final a k = null;

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    @NotNull
    private final List<Object> c;
    private int d;

    @NotNull
    private final f f;
    private boolean g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    private final YYView getDividerView() {
        return (YYView) this.i.getValue();
    }

    private final b getEmptyView() {
        return (b) this.h.getValue();
    }

    private final FollowHeaderView$itemDecoration$2.a getItemDecoration() {
        return (FollowHeaderView$itemDecoration$2.a) this.j.getValue();
    }

    private final YYRecyclerView getMRecyclerView() {
        return (YYRecyclerView) this.b.getValue();
    }

    public static final /* synthetic */ int r(d r0) {
        return r0.d;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (this.g == true) goto L5;
        return;
    L5:
        boolean r5 = false;
        if (r3 >= 0) goto L8;
    L10:
        if (r5 == true) goto L12;
        return;
    L12:
        Object r6 = this.c.get(r3);
        if ((r6 instanceof com.yy.hiyo.bbs.home.bean.b) == true) goto L15;
        return;
    L15:
        com.yy.hiyo.bbs.base.a.a.q(((com.yy.hiyo.bbs.home.bean.b) r6).b().c(), this.d);
        return;
    L8:
        if (r3 > r.o(this.c)) goto L10;
        r5 = true;
        goto L10
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.d(this);
        this.f.m(getMRecyclerView());
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.j();
    }

    public final void setAttachPage(int r1) {
        this.d = r1;
    }

    public final void setVisibleInScrollerView(boolean r1) {
        this.g = r1;
    }
}
