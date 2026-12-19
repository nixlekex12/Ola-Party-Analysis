package com.yy.hiyo.channel.component.channellist;

import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.channel.component.channellist.ui.LiveDataModule;
import com.yy.hiyo.channel.component.channellist.ui.PartyDataModule;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelDrawerDataTabView extends YYRelativeLayout implements ChannelDrawerOuterLayerLayout.b {

    @NotNull
    private final ChannelDrawerContext a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @JvmOverloads
    public ChannelDrawerDataTabView(@NotNull ChannelDrawerContext r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "drawerContext");
        super(r2.getContext(), r3, r4);
        this.a = r2;
        this.b = k.b(new ChannelDrawerDataTabView$mRoomDataPlaceHolder$2(this));
        this.c = k.b(new ChannelDrawerDataTabView$mLiveDataPlaceHolder$2(this));
        this.d = k.b(new ChannelDrawerDataTabView$liveDataModule$2(this));
        this.f = k.b(new ChannelDrawerDataTabView$partyDataModule$2(this));
        View.inflate(getContext(), R.layout.layout_channel_drawer_data, this);
    }

    public /* synthetic */ ChannelDrawerDataTabView(ChannelDrawerContext r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ YYPlaceHolderView S(ChannelDrawerDataTabView r0) {
        return r0.getMLiveDataPlaceHolder();
    }

    public static final /* synthetic */ YYPlaceHolderView T(ChannelDrawerDataTabView r0) {
        return r0.getMRoomDataPlaceHolder();
    }

    private final void V() {
        ChannelDrawerContext r0 = this.a;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L9;
        return;
    L9:
        if (getMLiveDataPlaceHolder().f() == true) goto L14;
        getLiveDataModule().g();
        return;
    L14:
        return;
    L5:
        if (r0.m() == true) goto L7;
        r1 = true;
        goto L7
    }

    private final void W() {
        if (getMRoomDataPlaceHolder().f() == false) goto L5;
        return;
    L5:
        getPartyDataModule().f();
    }

    private final LiveDataModule getLiveDataModule() {
        return (LiveDataModule) this.d.getValue();
    }

    private final YYPlaceHolderView getMLiveDataPlaceHolder() {
        return (YYPlaceHolderView) this.c.getValue();
    }

    private final YYPlaceHolderView getMRoomDataPlaceHolder() {
        return (YYPlaceHolderView) this.b.getValue();
    }

    private final PartyDataModule getPartyDataModule() {
        return (PartyDataModule) this.f.getValue();
    }

    public final void U() {
        W();
        V();
    }

    public void X() {
        ChannelDrawerOuterLayerLayout.b.a.a(this);
        d r0 = d.a;
        ChannelDrawerContext r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.h();
    L6:
        r0.k(r2);
        return;
    L5:
        r2 = null;
        goto L6
    }

    public void Y() {
        ChannelDrawerOuterLayerLayout.b.a.b(this);
    }

    public final void Z() {
        d r0 = d.a;
        ChannelDrawerContext r1 = this.a;
        if (r1 == null) goto L5;
        String r2 = r1.h();
    L6:
        r0.k(r2);
        return;
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public final ChannelDrawerContext getDrawerContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
