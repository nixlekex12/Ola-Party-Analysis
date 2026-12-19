package com.yy.hiyo.channel.subpage.module.channelinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyModuleView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.subpage.databinding.e d;

    @JvmOverloads
    public FamilyModuleView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.subpage.databinding.e r7 = com.yy.hiyo.channel.subpage.databinding.e.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…lyModuleBinding::inflate)");
        this.d = r7;
        setBackgroundResource(R.drawable.bg_family_card_lv1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.subpage.databinding.e.b(r8, this);
        goto L7
    }

    @NotNull
    public final com.yy.hiyo.channel.subpage.databinding.e getBinding() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3(int r3, int r4) {
        YYTextView r0 = this.d.k;
        StringBuilder r1 = new StringBuilder();
        r1.append(r3);
        r1.append('/');
        r1.append(r4);
        r0.setText(r1.toString());
    }

    public final void setBadge(@NotNull com.yy.hiyo.channel.plugins.family.base.c r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        this.d.g.setSource("5");
        FamilyBadgeView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivBadge");
        FamilyBadgeView.k(r0, r5, false, 2, null);
    }

    public final void setCategory(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "category");
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        YYTextView r5 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvCategory");
        k.E(r5);
        View r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.divider");
        k.E(r6);
        return;
    L9:
        YYTextView r1 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvCategory");
        k.Y(r1);
        View r2 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.divider");
        k.Y(r2);
        this.d.i.setText(r4);
        return;
    L5:
        r0 = false;
        goto L7
    }

    public final void setCover(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.D(this.d.f, r4, 56, 56, R.drawable.ic_default_channel_avatar);
    }

    public final void setJoinClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d.j.setOnClickListener(r2);
    }

    public final void setJoinEnable(boolean r2) {
        this.d.j.setEnabled(r2);
    }

    public final void setJoinVisible(boolean r3) {
        YYTextView r0 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvJoin");
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    public final void setLevel(long r2) {
        int r3 = (int) r2;
        if (r3 != FamilyLevel.FAMILY_LEVEL_BRONZE.getValue()) goto L6;
    L4:
        setBackgroundResource(R.drawable.bg_family_card_lv1);
        return;
    L6:
        if (r3 != FamilyLevel.FAMILY_LEVEL_SILVER.getValue()) goto L10;
        int r4 = R.drawable.bg_family_card_lv2;
    L8:
        setBackgroundResource(r4);
        return;
    L10:
        if (r3 != FamilyLevel.FAMILY_LEVEL_GOLD.getValue()) goto L13;
        r4 = R.drawable.bg_family_card_lv3;
        goto L8
    L13:
        if (r3 != FamilyLevel.FAMILY_LEVEL_PLATINUM.getValue()) goto L4;
        r4 = R.drawable.bg_family_card_lv4;
        goto L8
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.d.l.setText(r2);
    }

    public final void setOnlineAvatar(@NotNull List<String> r8) {
        Intrinsics.checkNotNullParameter(r8, "urls");
        ImageListView r1 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.avatarList");
        ImageListView.i(r1, r8, null, 0, 6, null);
    }

    public final void setOnlineCount(long r3) {
        this.d.m.setText(x0.l(R.string.drawer_family_online, new Object[]{String.valueOf(r3)}));
    }
}
