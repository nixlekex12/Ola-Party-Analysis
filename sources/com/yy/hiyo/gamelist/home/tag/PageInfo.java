package com.yy.hiyo.gamelist.home.tag;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class PageInfo {

    @NotNull
    private final m a;

    @Nullable
    private final Integer b;

    @NotNull
    private final kotlin.j c;

    @Nullable
    private x d;

    public PageInfo(@NotNull m r2, @Nullable Integer r3, @NotNull final Function1<? super m, ? extends LiveData<List<AItemData>>> r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, "findGameList");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.a(LazyThreadSafetyMode.NONE, new PageInfo$gameLiveData$2(r4, this));
    }

    public /* synthetic */ PageInfo(m r1, Integer r2, Function1 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    private final LiveData<List<AItemData>> a() {
        return (LiveData) this.c.getValue();
    }

    @Nullable
    public final x b() {
        return this.d;
    }

    @NotNull
    public final m c() {
        return this.a;
    }

    @NotNull
    public final View d(@NotNull ViewGroup r8, @Nullable RecyclerView.r r9, @Nullable com.yy.hiyo.gamelist.base.bean.f r10) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        if (this.d != null) goto L5;
        Context r2 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "parent.context");
        x r0 = new x(r2, this.a.b(), this.b, r9, r10);
        r0.setData(a());
        this.d = r0;
    L5:
        x r11 = this.d;
        if (r11 != null) goto L8;
    L16:
        x r12 = this.d;
        Intrinsics.e(r12);
        return r12;
    L8:
        if (r8.indexOfChild(r11) == (-1)) goto L10;
        boolean r13 = true;
    L11:
        if (r13 == true) goto L16;
        ViewParent r14 = r11.getParent();
        if ((r14 instanceof ViewGroup) == false) goto L15;
        ((ViewGroup) r14).removeViewInLayout(r11);
    L15:
        r8.addView(r11, new ViewGroup.LayoutParams(-1, -2));
        goto L16
    L10:
        r13 = false;
        goto L11
    }

    @Nullable
    public final View e(@NotNull ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        x r0 = this.d;
        if (r0 != null) goto L5;
    L11:
        return r0;
    L5:
        if (r4.indexOfChild(r0) == (-1)) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == false) goto L10;
        r4.removeView(r0);
    L10:
        r0.uc();
        r0.onHide();
        this.d = null;
        goto L11
    L7:
        r1 = false;
        goto L8
    }

    public final void f() {
        x r0 = this.d;
        if (r0 == null) goto L6;
        r0.onHide();
        return;
    }

    public final void g() {
        x r0 = this.d;
        if (r0 == null) goto L6;
        r0.onShow();
        return;
    }
}
