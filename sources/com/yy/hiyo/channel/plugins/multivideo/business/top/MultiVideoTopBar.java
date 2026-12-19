package com.yy.hiyo.channel.plugins.multivideo.business.top;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextSwitcher;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.familygroup.FamilyMoreView;
import com.yy.hiyo.channel.component.topbar.TopView;
import com.yy.hiyo.mvp.base.f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoTopBar extends TopView {
    private final Drawable M;

    @JvmOverloads
    public MultiVideoTopBar(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MultiVideoTopBar(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.M = x0.e(R.drawable.icon_multi_video_top_online);
    }

    public /* synthetic */ MultiVideoTopBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void V3() {
        if (getShowOnlineText() == true) goto L11;
        TextSwitcher r0 = getOnlineTvSwitch();
        if (r0 == null) goto L7;
        View r1 = r0.getNextView();
    L8:
        YYTextView r2 = (YYTextView) r1;
        if (r2 == null) goto L19;
        r2.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, this.M, null);
        String r3 = x0.l(R.string.title_top_online, new Object[]{Long.valueOf(getOnLineCount())});
        String r4 = "getString(R.string.title_top_online, onLineCount)";
    L18:
        Intrinsics.checkNotNullExpressionValue(r3, r4);
        setOnLineTvSwitchText(r3);
    L19:
        setShowOnlineText(!getShowOnlineText());
        return;
    L7:
        r1 = null;
        goto L8
    L11:
        TextSwitcher r5 = getOnlineTvSwitch();
        if (r5 == null) goto L14;
        View r6 = r5.getNextView();
    L15:
        YYTextView r7 = (YYTextView) r6;
        if (r7 == null) goto L19;
        r7.setCompoundDrawablesRelativeWithIntrinsicBounds(getLeftDrawable(), null, this.M, null);
        r3 = x0.k(R.string.invite);
        r4 = "getString(R.string.invite)";
        goto L18
    L14:
        r6 = null;
        goto L15
    }

    public final void W3() {
        RecycleImageView r0 = getShareIv();
        if (r0 == null) goto L5;
        r0.setImageResource(R.drawable.icon_multi_video_top_share);
    L5:
        RecycleImageView r1 = getSettingIv();
        if (r1 == null) goto L8;
        r1.setImageResource(R.drawable.icon_multi_video_top_setting);
    L8:
        FamilyMoreView r2 = getMoreIv();
        if (r2 == null) goto L12;
        r2.N1(R.drawable.icon_multi_video_top_more);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopView, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
