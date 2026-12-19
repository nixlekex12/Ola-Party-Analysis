package com.yy.hiyo.channel.module.anchorlevel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.GetAnchorLevelUpgradeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class AnchorLevelUpgradeWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final f a;

    public AnchorLevelUpgradeWindow(@Nullable Context r1, @Nullable h r2, @Nullable String r3) {
        super(r1, r2, r3);
        f r4 = new f(r1, r2);
        this.a = r4;
        getBaseLayer().addView(r4);
        r4.setOnClickListener(new g());
    }

    public /* synthetic */ AnchorLevelUpgradeWindow(Context r1, h r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "AnchorLevelUpgrade";
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void uc(View r0) {
        wc(r0);
    }

    private static final void wc(View r0) {
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setData(@NotNull GetAnchorLevelUpgradeRes r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a.setData(r2);
    }

    public final void setUserInfo(@Nullable UserInfoKS r2) {
        this.a.setUserInfo(r2);
    }
}
