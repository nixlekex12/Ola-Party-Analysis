package com.yy.hiyo.channel.component.youtubeshare.search;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class ShareLinkSearchWindow extends DefaultWindow implements ShareLinkSearchPage.b, com.yy.appbase.room.b {

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final ShareLinkSearchPage b;

    public ShareLinkSearchWindow(@NotNull FragmentActivity r2, int r3, @NotNull String r4, @NotNull d r5) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "controller");
        super(r2, r5, "ShareLinkSearchWindow");
        this.a = r2;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        ShareLinkSearchPage r7 = new ShareLinkSearchPage(r6, r3, r4);
        this.b = r7;
        r7.setShareLinkAction(this);
        getBaseLayer().addView(r7);
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.ShareLinkSearchPage.b
    public void onBackPress() {
        this.a.onBackPressed();
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.ShareLinkSearchPage.b
    public void y4(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        z.i().l(y.b(com.yy.appbase.notify.a.J0, r3));
        this.a.onBackPressed();
    }
}
