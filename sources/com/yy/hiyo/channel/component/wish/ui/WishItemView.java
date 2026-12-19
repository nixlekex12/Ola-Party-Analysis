package com.yy.hiyo.channel.component.wish.ui;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class WishItemView extends YYConstraintLayout {

    @NotNull
    public static final a h = null;

    @Nullable
    private com.yy.hiyo.channel.component.wish.data.b d;

    @Nullable
    private com.yy.hiyo.channel.component.wish.callback.a f;

    @NotNull
    private final Function0<Unit> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public WishItemView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.g = new WishItemView$runnable$1(this);
        setOnClickListener(new b(this));
    }

    private static final void C3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void D3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static /* synthetic */ void r3(WishItemView r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(Function0 r0) {
        D3(r0);
    }

    public static /* synthetic */ void t3(Function0 r0) {
        C3(r0);
    }

    public static /* synthetic */ void u3(Function0 r0) {
        y3(r0);
    }

    private static final void v3(WishItemView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.wish.callback.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.onClick();
        return;
    }

    public static final /* synthetic */ void w3(WishItemView r0, com.yy.hiyo.channel.component.wish.data.b r1) {
        r0.z3(r1);
    }

    private static final void y3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void z3(com.yy.hiyo.channel.component.wish.data.b r2) {
        com.yy.hiyo.channel.component.wish.callback.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.U4(r2);
        return;
    }

    public final void B3() {
        final Function0<Unit> r0 = this.g;
        u.Z(new c(r0));
        if (getTime() <= 0) goto L6;
        final Function0<Unit> r1 = this.g;
        u.X(new d(r1), getTime());
        return;
    }

    @Nullable
    public final com.yy.hiyo.channel.component.wish.callback.a getListener() {
        return this.f;
    }

    public abstract long getTime();

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Nullable
    protected final com.yy.hiyo.channel.component.wish.data.b getWishItemInfo() {
        return this.d;
    }

    public final void onDestroy() {
        this.f = null;
        final Function0<Unit> r0 = this.g;
        u.Z(new e(r0));
    }

    public void setData(@NotNull com.yy.hiyo.channel.component.wish.data.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.d = r2;
        B3();
    }

    public final void setListener(@Nullable com.yy.hiyo.channel.component.wish.callback.a r1) {
        this.f = r1;
    }

    protected final void setWishItemInfo(@Nullable com.yy.hiyo.channel.component.wish.data.b r1) {
        this.d = r1;
    }
}
