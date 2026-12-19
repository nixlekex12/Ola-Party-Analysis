package com.yy.hiyo.channel.component.channelspace;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.zone.ChannelZoneLayout;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelZonePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @NotNull
    public static final a i = null;

    @Nullable
    private ChannelZoneLayout h;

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

    public ChannelZonePresenter() {
    }

    private final void jf() {
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        com.yy.hiyo.channel.base.service.channelzone.a r4 = getChannel().X2();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.zoneService");
        com.yy.hiyo.channel.base.service.channelzone.a.C1213a.a(r4, null, null, 3, null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        jf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        jf();
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        e0 r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.channel");
        ChannelZoneLayout r0 = new ChannelZoneLayout(r1, r2);
        ((YYPlaceHolderView) r5).c(r0);
        this.h = r0;
    }
}
