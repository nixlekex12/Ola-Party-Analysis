package com.hago.android.discover.modules.match.matchtool;

import android.text.Spannable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends com.hago.android.discover.modules.match.b {
    @Nullable
    public YYTextView getSubTitle() {
        return null;
    }

    @Override // com.hago.android.discover.modules.match.b, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void r3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bg");
    }

    public void s3(@NotNull Spannable r2) {
        Intrinsics.checkNotNullParameter(r2, "subTitle");
    }

    public void setAdapter(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "adapter");
    }

    public void setSubTitleVisible(boolean r1) {
    }

    public void t3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
    }

    public void u3() {
    }

    public void v3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.COLOR);
    }

    public void w3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
    }
}
