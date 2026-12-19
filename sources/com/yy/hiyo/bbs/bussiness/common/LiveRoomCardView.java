package com.yy.hiyo.bbs.bussiness.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class LiveRoomCardView extends YYConstraintLayout {
    static final /* synthetic */ kotlin.reflect.l<Object>[] h = null;

    @NotNull
    private final RoundConerImageView d;

    @NotNull
    private final TextView f;

    @NotNull
    private final com.yy.appbase.util.w g;

    static {
        h = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(LiveRoomCardView.class, "userInfoService", "getUserInfoService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    @JvmOverloads
    public LiveRoomCardView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LiveRoomCardView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.item_channel_share_live, this);
        View r5 = findViewById(R.id.channel_share_live_bg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.channel_share_live_bg)");
        this.d = (RoundConerImageView) r5;
        View r6 = findViewById(R.id.channel_share_live_anchor);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.channel_share_live_anchor)");
        this.f = (TextView) r6;
        this.g = new com.yy.appbase.util.w(com.yy.appbase.service.g0.class);
    }

    public /* synthetic */ LiveRoomCardView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final com.yy.appbase.service.g0 getUserInfoService() {
        return (com.yy.appbase.service.g0) this.g.a(this, h[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void set(@NotNull com.yy.hiyo.bbs.base.bean.f0 r5) {
        Intrinsics.checkNotNullParameter(r5, "liveRoomPostBean");
        com.yy.base.imageloader.g.R(this.d, r5.e(), R.drawable.ic_default_live_cover);
        TextView r0 = this.f;
        com.yy.appbase.service.g0 r1 = getUserInfoService();
        if (r1 == null) goto L9;
        UserInfoKS r6 = r1.u3(r5.f());
        if (r6 == null) goto L9;
        String r7 = r6.nick;
        if (r7 == null) goto L9;
    L10:
        r0.setText(r7);
        return;
    L9:
        r7 = "";
        goto L10
    }
}
