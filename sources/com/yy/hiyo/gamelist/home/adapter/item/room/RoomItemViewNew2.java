package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.widget.SweepAnimLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomItemViewNew2 extends YYConstraintLayout implements j {

    @Nullable
    private RoomItemData d;

    @NotNull
    private final TextView f;

    @NotNull
    private final RecycleImageView g;

    @NotNull
    private final TextView h;

    @NotNull
    private final YYView i;

    @NotNull
    private final YYPlaceHolderView j;

    @NotNull
    private final SweepAnimLayout k;

    @Nullable
    private RoomItemTagView l;

    @JvmOverloads
    public RoomItemViewNew2(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public RoomItemViewNew2(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RoomItemViewNew2(@NotNull final Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View r5 = X2CUtils.mergeInflate(r2, R.layout.layout_home_room_item_new_2, this);
        View r6 = r5.findViewById(R.id.tvOnlineCount);
        Intrinsics.checkNotNullExpressionValue(r6, "rootView.findViewById(R.id.tvOnlineCount)");
        TextView r7 = (TextView) r6;
        this.f = r7;
        r7.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
        View r8 = r5.findViewById(R.id.ivAvatar);
        Intrinsics.checkNotNullExpressionValue(r8, "rootView.findViewById(R.id.ivAvatar)");
        this.g = (RecycleImageView) r8;
        View r9 = r5.findViewById(R.id.tvName);
        Intrinsics.checkNotNullExpressionValue(r9, "rootView.findViewById(R.id.tvName)");
        this.h = (TextView) r9;
        View r10 = r5.findViewById(R.id.topBg);
        Intrinsics.checkNotNullExpressionValue(r10, "rootView.findViewById(R.id.topBg)");
        YYView r11 = (YYView) r10;
        this.i = r11;
        r11.setAutoRecycleDrawables(true);
        View r12 = r5.findViewById(R.id.tagHolder);
        Intrinsics.checkNotNullExpressionValue(r12, "rootView.findViewById(R.id.tagHolder)");
        YYPlaceHolderView r13 = (YYPlaceHolderView) r12;
        this.j = r13;
        View r14 = r5.findViewById(R.id.sweepAnimView);
        Intrinsics.checkNotNullExpressionValue(r14, "rootView.findViewById(R.id.sweepAnimView)");
        this.k = (SweepAnimLayout) r14;
        r13.setViewCreator(new AnonymousClass1(r2, this));
    }

    public /* synthetic */ RoomItemViewNew2(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void r3(RoomItemViewNew2 r0, RoomItemTagView r1) {
        r0.l = r1;
    }

    private final void s3(int r3) {
        this.i.getBackground().mutate().setColorFilter(r3, PorterDuff.Mode.SRC_IN);
        Drawable r0 = this.f.getBackground();
        if ((r0 instanceof GradientDrawable) == false) goto L5;
        GradientDrawable r1 = (GradientDrawable) r0;
    L6:
        if (r1 == null) goto L9;
        r1.setColor(r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void t3(boolean r2, String r3, String r4) {
        if (r2 == false) goto L6;
        this.j.d(false);
        RoomItemTagView r5 = this.l;
        if (r5 == null) goto L10;
        r5.gc(r3, r4);
        return;
    L10:
        return;
    L6:
        RoomItemTagView r6 = this.l;
        if (r6 == null) goto L12;
        com.yy.weight.extensions.k.E(r6);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.j
    public void N2(int r5, @NotNull RoomItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        this.d = r6;
        this.f.setText(String.valueOf(r6.playNum));
        boolean r2 = false;
        com.yy.weight.extensions.k.t(this.g, r6.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(0));
        this.i.setVisibility(0);
        s3(com.yy.appbase.recommend.data.a.a.d(r5).a());
        if (r6.isFollow == false) goto L5;
        this.k.setVisibility(0);
        this.k.uc();
    L7:
        if (r6.isFollow == true) goto L14;
        String r7 = r6.entranceIconText;
        Intrinsics.checkNotNullExpressionValue(r7, "data.entranceIconText");
        if (r7.length() <= 0) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L14;
        r2 = true;
        goto L14
    L11:
        r8 = false;
    L14:
        String r9 = r6.entranceIconText;
        Intrinsics.checkNotNullExpressionValue(r9, "data.entranceIconText");
        String r0 = r6.entranceIconUrl;
        Intrinsics.checkNotNullExpressionValue(r0, "data.entranceIconUrl");
        t3(r2, r9, r0);
        String r10 = kotlin.text.h.F(" ", String.valueOf(r6.playNum).length() + 11);
        this.h.setText(r10 + r6.name);
        return;
    L5:
        this.k.setVisibility(8);
        this.k.qc();
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
