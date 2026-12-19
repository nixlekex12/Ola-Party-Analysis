package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.databinding.z;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RoomItemViewNew extends YYRelativeLayout implements j {

    @Nullable
    private RoomItemData a;

    @Nullable
    private RoomItemTagView b;

    @NotNull
    private final z c;

    @JvmOverloads
    public RoomItemViewNew(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public RoomItemViewNew(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RoomItemViewNew(@NotNull final Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        z r8 = z.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…mItemNewBinding::inflate)");
        this.c = r8;
        r8.f.setViewCreator(new AnonymousClass1(r3, this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = z.b(r9, this);
        goto L7
    }

    public /* synthetic */ RoomItemViewNew(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void S(RoomItemViewNew r0, RoomItemTagView r1) {
        r0.b = r1;
    }

    private final void T(int r4) {
        Drawable r0 = this.c.j.getBackground();
        GradientDrawable r2 = null;
        if ((r0 instanceof GradientDrawable) == false) goto L5;
        GradientDrawable r1 = (GradientDrawable) r0;
    L6:
        if (r1 == null) goto L8;
        r1.setColor(r4);
    L8:
        Drawable r3 = this.c.h.getBackground();
        if ((r3 instanceof GradientDrawable) == false) goto L11;
        GradientDrawable r5 = (GradientDrawable) r3;
    L12:
        if (r5 == null) goto L14;
        r5.setColor(r4);
    L14:
        this.c.j.setFillColor(r4);
        Drawable r6 = this.c.h.getBackground();
        if ((r6 instanceof GradientDrawable) == false) goto L17;
        r2 = (GradientDrawable) r6;
    L17:
        if (r2 == null) goto L20;
        r2.setColor(r4);
        return;
    L20:
        return;
    L11:
        r5 = null;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    private final void U(boolean r2, String r3, String r4) {
        if (r2 == false) goto L6;
        this.c.f.d(false);
        RoomItemTagView r5 = this.b;
        if (r5 == null) goto L10;
        r5.gc(r3, r4);
        return;
    L10:
        return;
    L6:
        RoomItemTagView r6 = this.b;
        if (r6 == null) goto L12;
        com.yy.weight.extensions.k.E(r6);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.j
    public void N2(int r5, @NotNull RoomItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        this.a = r6;
        this.c.g.setText(r6.name);
        this.c.h.setText(String.valueOf(r6.playNum));
        CircleImageView r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivAvatar");
        boolean r2 = false;
        com.yy.weight.extensions.k.t(r0, r6.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(0));
        T(com.yy.appbase.recommend.data.a.a.d(r5).a());
        if (r6.isFollow == false) goto L5;
        this.c.d.setVisibility(0);
        this.c.d.uc();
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
        String r10 = r6.entranceIconUrl;
        Intrinsics.checkNotNullExpressionValue(r10, "data.entranceIconUrl");
        U(r2, r9, r10);
        return;
    L5:
        this.c.d.setVisibility(8);
        this.c.d.qc();
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
