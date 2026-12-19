package com.yy.appbase.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.WsConnectUtils;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class NetworkUnavailableLayout extends YYRelativeLayout implements t {

    @NotNull
    private static final a a = null;

    /* JADX INFO: renamed from: com.yy.appbase.widget.NetworkUnavailableLayout$1, reason: invalid class name */
    static final class AnonymousClass1 extends Lambda implements Function1<NetworkUnavailableLayout, Unit> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NetworkUnavailableLayout r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull NetworkUnavailableLayout r2) {
            Intrinsics.checkNotNullParameter(r2, "it");
            v.r().a(com.yy.framework.core.d.MSG_ENTER_NETWORK_DIAGNOSE);
        }
    }

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public NetworkUnavailableLayout(@Nullable Context r8) {
        super(r8);
        View.inflate(getContext(), R.layout.layout_network_unavailable, this);
        if (isInEditMode() == true) goto L5;
        z.i().p(com.yy.appbase.notify.a.w, this);
        z.i().p(com.yy.appbase.notify.a.v, this);
        z.i().p(com.yy.appbase.notify.a.x, this);
    L5:
        k.k(this, 0, AnonymousClass1.INSTANCE, 1, null);
        setBackgroundColor(-5139);
        T(WsConnectUtils.a());
    }

    public NetworkUnavailableLayout(@Nullable Context r7, @Nullable AttributeSet r8) {
        super(r7, r8);
        View.inflate(getContext(), R.layout.layout_network_unavailable, this);
        if (isInEditMode() == true) goto L5;
        z.i().p(com.yy.appbase.notify.a.w, this);
        z.i().p(com.yy.appbase.notify.a.v, this);
        z.i().p(com.yy.appbase.notify.a.x, this);
    L5:
        k.k(this, 0, AnonymousClass1.INSTANCE, 1, null);
        setBackgroundColor(-5139);
        T(WsConnectUtils.a());
    }

    public NetworkUnavailableLayout(@Nullable Context r7, @Nullable AttributeSet r8, int r9) {
        super(r7, r8, r9);
        View.inflate(getContext(), R.layout.layout_network_unavailable, this);
        if (isInEditMode() == true) goto L5;
        z.i().p(com.yy.appbase.notify.a.w, this);
        z.i().p(com.yy.appbase.notify.a.v, this);
        z.i().p(com.yy.appbase.notify.a.x, this);
    L5:
        k.k(this, 0, AnonymousClass1.INSTANCE, 1, null);
        setBackgroundColor(-5139);
        T(WsConnectUtils.a());
    }

    public static /* synthetic */ void S(NetworkUnavailableLayout r0) {
        U(r0);
    }

    private final void T(boolean r3) {
        if (r3 == false) goto L4;
        k.E(this);
        return;
    L4:
        postDelayed(new e(this), 1500);
    }

    private static final void U(NetworkUnavailableLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((!WsConnectUtils.a()) == false) goto L8;
        if (r2.getVisibility() == 0) goto L11;
        r2.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r2.getVisibility() == 8) goto L13;
        r2.setVisibility(8);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 == null) goto L4;
        Integer r5 = Integer.valueOf(r4.a);
    L5:
        int r0 = com.yy.appbase.notify.a.v;
        if (r5 != null) goto L9;
    L11:
        int r1 = com.yy.appbase.notify.a.w;
        if (r5 != null) goto L15;
    L17:
        int r2 = com.yy.appbase.notify.a.x;
        if (r5 != null) goto L21;
        return;
    L21:
        if (r5.intValue() != r2) goto L25;
    L16:
        T(false);
        return;
    L25:
        return;
    L15:
        if (r5.intValue() != r1) goto L17;
    L9:
        if (r5.intValue() != r0) goto L11;
        T(true);
        return;
    L4:
        r5 = null;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (isInEditMode() == true) goto L6;
        z.i().t(com.yy.appbase.notify.a.w, this);
        z.i().t(com.yy.appbase.notify.a.v, this);
        z.i().t(com.yy.appbase.notify.a.x, this);
        return;
    }
}
