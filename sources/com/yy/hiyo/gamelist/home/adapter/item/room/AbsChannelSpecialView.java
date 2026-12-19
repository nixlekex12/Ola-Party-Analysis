package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridHorizonModuleData;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbsChannelSpecialView extends YYConstraintLayout {

    @Nullable
    private ChannelSpecialItemData d;

    public AbsChannelSpecialView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    public /* synthetic */ AbsChannelSpecialView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Nullable
    public final ChannelSpecialItemData getData() {
        return this.d;
    }

    @Nullable
    protected final ChannelSpecialItemData getMData() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void r3(@NotNull ChannelSpecialItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.d = r2;
    }

    @NotNull
    protected final Pair<Integer, Integer> s3(boolean r4, @NotNull ChannelSpecialItemData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (t3(r5) == true) goto L5;
        int r0 = w0.d(104.0f);
        AModuleData r6 = r5.moduleData;
        if ((r6 instanceof GridHorizonModuleData) == true) goto L13;
    L15:
        if (r4 == false) goto L19;
        return new Pair(Integer.valueOf(r0), Integer.valueOf(r0));
    L19:
        return new Pair(Integer.valueOf(r0), Integer.valueOf(w0.d(101.0f)));
    L13:
        if (((GridHorizonModuleData) r6).getColumn() > 3) goto L15;
        r0 = (com.yy.hiyo.gamelist.home.ui.k.d() - w0.d(50.0f)) / 3;
        goto L15
    L5:
        if (r4 == false) goto L9;
        int r7 = w0.d(130.0f);
        return new Pair(Integer.valueOf(r7), Integer.valueOf(r7));
    L9:
        return new Pair(Integer.valueOf(w0.d(130.0f)), Integer.valueOf(w0.d(101.0f)));
    }

    protected final void setMData(@Nullable ChannelSpecialItemData r1) {
        this.d = r1;
    }

    protected final boolean t3(@NotNull ChannelSpecialItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        AModuleData r4 = r3.moduleData;
        if ((r4 instanceof GridHorizonModuleData) == true) goto L5;
        return true;
    L5:
        if (((GridHorizonModuleData) r4).getRow() > 1) goto L8;
        return true;
    L8:
        return false;
    }
}
