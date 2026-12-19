package com.yy.im.pushnotify.im;

import android.text.Spannable;
import android.view.View;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImMessageToastView extends com.yy.im.pushnotify.f {
    private NotifyPushToastInfo o;

    /* JADX INFO: renamed from: com.yy.im.pushnotify.im.ImMessageToastView$setData$1, reason: invalid class name */
    static final class AnonymousClass1 extends Lambda implements Function1<Spannable, Unit> {
        final /* synthetic */ ImMessageToastView this$0;

        AnonymousClass1(ImMessageToastView r1) {
            this.this$0 = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Spannable r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull Spannable r2) {
            Intrinsics.checkNotNullParameter(r2, "it");
            ImMessageToastView.Uc(this.this$0);
            throw null;
        }
    }

    public static final /* synthetic */ com.yy.im.databinding.h Uc(ImMessageToastView r0) {
        r0.getClass();
        return null;
    }

    private final String getAvatar() {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        NotifyPushToastInfo r1 = this.o;
        if (r1 != null) goto L5;
        Intrinsics.x("info");
        r1 = null;
    L5:
        String r2 = r0.u3(r1.getTargetUid()).avatar;
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…fo(info.targetUid).avatar");
        return r2;
    }

    private final String getName() {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        NotifyPushToastInfo r1 = this.o;
        if (r1 != null) goto L5;
        Intrinsics.x("info");
        r1 = null;
    L5:
        String r2 = r0.u3(r1.getTargetUid()).nick;
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…Info(info.targetUid).nick");
        return r2;
    }

    @Override // com.yy.im.pushnotify.f
    protected void Ic(int r1, int r2, int r3, int r4) {
        super.Ic(r1, r2, r3, r4);
        getContext();
        throw null;
    }

    @Override // com.yy.im.pushnotify.f
    @NotNull
    public View getContentLayout() {
        throw null;
    }

    @Override // com.yy.im.pushnotify.f, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.appbase.notify.c r0 = getMPushLayoutAnimateListener();
        if (r0 == null) goto L5;
        r0.wf(false);
    L5:
        Ac("onBlockingQueue", new Object[]{Boolean.FALSE});
        Nc();
    }

    public final void setData(@NotNull NotifyPushToastInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.o = r2;
        throw null;
    }

    @Override // com.yy.im.pushnotify.f
    public void uc() {
    }

    @Override // com.yy.im.pushnotify.f
    public void wc() {
        throw null;
    }
}
