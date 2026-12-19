package com.yy.hiyo.channel.component.youtubeshare.palyer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class ShareLinkPlayerWindow extends DefaultWindow implements c.a, com.yy.appbase.room.b {

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final c b;

    public ShareLinkPlayerWindow(@NotNull FragmentActivity r2, @NotNull String r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r2, r4, "ShareLinkPlayerWindow");
        this.a = r2;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        c r6 = new c(r5, r3);
        this.b = r6;
        getBaseLayer().addView(r6);
        setBackgroundColor(Color.rgb(0, 0, 0));
        r6.setPlayerAction(this);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarBackgroundColor() {
        return Color.rgb(0, 0, 0);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return Color.rgb(0, 0, 0);
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.palyer.c.a
    public void onBackPress() {
        this.a.onBackPressed();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
