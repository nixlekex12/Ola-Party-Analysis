package com.yy.hiyo.tools.revenue.actweb.ui;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.tools.revenue.actweb.f;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout implements com.yy.hiyo.tools.revenue.actweb.d {
    private int d;

    @Nullable
    private o f;
    private boolean g;

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        View.inflate(r2, R.layout.layout_web_act_tab_item, this);
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.d
    public void g() {
        setAlpha(1.0f);
        if (this.g == true) goto L10;
        RoomTrack r0 = RoomTrack.INSTANCE;
        o r1 = this.f;
        if (r1 == null) goto L8;
        Object r2 = r1.a();
        if (r2 == null) goto L8;
    L9:
        r0.halfWebShow(String.valueOf(r2), String.valueOf(this.d));
    L8:
        r2 = 0;
    L10:
        this.g = true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.d
    public void j0() {
        setAlpha(0.2f);
        this.g = false;
    }

    public final void r3(@NotNull o r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.d = r5;
        this.f = r4;
        RoundConerImageView r6 = (RoundConerImageView) findViewById(R.id.tabIcon);
        if ((r4 instanceof f) == false) goto L6;
        float r0 = 30;
        g.D(r6, ((f) r4).d(), w0.d(r0), w0.d(r0), R.drawable.icon_default_hago);
        return;
    }
}
