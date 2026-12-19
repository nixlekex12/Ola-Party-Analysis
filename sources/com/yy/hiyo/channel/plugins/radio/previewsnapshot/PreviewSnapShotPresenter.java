package com.yy.hiyo.channel.plugins.radio.previewsnapshot;

import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.mediaservice.d0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PreviewSnapShotPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @NotNull
    public static final a i = null;

    @Nullable
    private YYImageView h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public PreviewSnapShotPresenter() {
    }

    public final void jf() {
        m.l("PreviewSnapShotPresenter", "cleanSnapShot", new Object[0]);
        YYImageView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        ((d0) ServiceManagerProxy.getService(d0.class)).mm();
        YYImageView r1 = this.h;
        if (r1 == null) goto L10;
        r1.setImageBitmap(null);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
        ((d0) ServiceManagerProxy.getService(d0.class)).mm();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        m.l("PreviewSnapShotPresenter", "setContainer", new Object[0]);
        if ((r4 instanceof YYPlaceHolderView) == false) goto L5;
        RecycleImageView r0 = new RecycleImageView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        YYImageView r5 = this.h;
        if (r5 == null) goto L18;
        r5.setVisibility(8);
        return;
    L18:
        return;
    L5:
        if ((r4 instanceof RecycleImageView) == false) goto L16;
        YYImageView r6 = (YYImageView) r4;
        this.h = r6;
        if (r6 == null) goto L17;
        r6.setVisibility(8);
        return;
    L17:
        return;
    }
}
