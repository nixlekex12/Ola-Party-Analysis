package com.yy.hiyo.linkmic.business.options;

import android.graphics.drawable.ColorDrawable;
import android.widget.PopupWindow;
import androidx.lifecycle.LiveData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.linkmic.LinkMicMvpContext;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.mediaservice.d0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LinkMicOptionsViewModel extends BasePresenter<LinkMicMvpContext> implements b {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;
    private boolean d;

    public LinkMicOptionsViewModel() {
        this.a = kotlin.k.b(new LinkMicOptionsViewModel$isAnchor$2(this));
        this.b = kotlin.k.b(new LinkMicOptionsViewModel$isLinkClosed$2(this));
        this.c = kotlin.k.b(new LinkMicOptionsViewModel$isModeChanged$2(this));
        this.d = true;
    }

    public static /* synthetic */ void Xe(boolean r0, LinkMicOptionsViewModel r1, YYFrameLayout r2) {
        Ze(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, com.yy.hiyo.linkmic.business.options.a, com.yy.hiyo.mvp.base.g] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    private static final void Ze(boolean r13, LinkMicOptionsViewModel r14, YYFrameLayout r15) {
        Intrinsics.checkNotNullParameter(r14, "this$0");
        Intrinsics.checkNotNullParameter(r15, "$overlapView");
        if (r13 == false) goto L5;
        ?? r16 = new LinkMicOptionsVideoView(r14.getMvpContext().getContext(), null, 0, 6, null);
    L6:
        r16.setPresenter(r14);
        PopupWindow r17 = new PopupWindow(r16, r15.getMeasuredWidth(), r15.getMeasuredHeight());
        r16.setPopupWindow(r17);
        r17.setBackgroundDrawable(new ColorDrawable(0));
        r17.setOutsideTouchable(true);
        int[] r1 = new int[2];
        r15.getLocationInWindow(r1);
        r17.showAtLocation(r15, 0, r1[0], r1[1]);
        return;
    L5:
        r16 = new LinkMicOptionsAudioView(r14.getMvpContext().getContext(), null, 0, 6, null);
        goto L6
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    @NotNull
    public LiveData<Boolean> F9() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-isModeChanged>(...)");
        return (LiveData) r0;
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    public void U6() {
        com.yy.base.logger.m.l("FTLinkMic.LinkMicOptions", "closeLink", new Object[0]);
        LinkMicMvpContext r0 = getMvpContext();
        r0.h().A(r0.g(), LinkMicOptionsViewModel$closeLink$1$1.INSTANCE);
    }

    public void Ye(final boolean r3, @NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "viewHolder");
        final YYFrameLayout r0 = new YYFrameLayout(r4.getContext());
        r4.c(r0);
        r0.post(new o(r3, this, r0));
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    public void Z6() {
        com.yy.base.logger.m.l("FTLinkMic.LinkMicOptions", "changeToAudio", new Object[0]);
        LinkMicMvpContext r0 = getMvpContext();
        r0.h().E(r0.g(), JoinMicType.JAT_RADIO.getValue(), LinkMicOptionsViewModel$changeToAudio$1$1.INSTANCE);
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    @NotNull
    public LiveData<Boolean> fc() {
        return (LiveData) this.a.getValue();
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    public long i0() {
        com.yy.hiyo.linkmic.data.entity.e r0 = getMvpContext().h().c().f();
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L11;
        Long r1 = r0.f();
        if (r1 != null) goto L9;
        return 0;
    L9:
        return r1.longValue();
    L11:
        return 0;
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    @NotNull
    public LiveData<Boolean> s5() {
        return (LiveData) this.b.getValue();
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    public void vb() {
        com.yy.base.logger.m.l("FTLinkMic.LinkMicOptions", "changeToVideo", new Object[0]);
        LinkMicMvpContext r0 = getMvpContext();
        r0.h().E(r0.g(), JoinMicType.JAT_VIDEO.getValue(), LinkMicOptionsViewModel$changeToVideo$1$1.INSTANCE);
    }

    @Override // com.yy.hiyo.linkmic.business.options.b
    public void z2() {
        com.yy.base.logger.m.l("FTLinkMic.LinkMicOptions", "changeCameraFlip " + this.d, new Object[0]);
        this.d = this.d ^ true;
        ((d0) ServiceManagerProxy.getService(d0.class)).Kn(this.d);
    }
}
