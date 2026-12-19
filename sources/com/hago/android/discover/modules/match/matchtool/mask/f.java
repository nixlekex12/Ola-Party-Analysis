package com.hago.android.discover.modules.match.matchtool.mask;

import android.text.Spannable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class f extends com.hago.android.discover.modules.match.matchtool.b {

    @NotNull
    public static final a h = null;

    @NotNull
    private String f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    private final com.yy.hiyo.matchlistbase.b getMatchService() {
        return (com.yy.hiyo.matchlistbase.b) this.g.getValue();
    }

    private final void y3() {
        getMatchService().getData().getMaskSoulSwitchVisible();
        throw null;
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    @Nullable
    public YYTextView getSubTitle() {
        throw null;
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b, com.hago.android.discover.modules.match.b, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    public void r3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bg");
        super.r3(r2);
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return;
    L6:
        throw null;
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    public void s3(@NotNull Spannable r2) {
        Intrinsics.checkNotNullParameter(r2, "subTitle");
        super.s3(r2);
        throw null;
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    public void setSubTitleVisible(boolean r1) {
        throw null;
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    public void t3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        super.t3(r2);
        if (TextUtils.isEmpty(r2) == true) goto L5;
        this.f = r2;
    L5:
        y3();
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    public void u3() {
        super.u3();
        y3();
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    public void v3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.COLOR);
        super.v3(r3);
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return;
    L10:
        throw null;     // Catch: Exception -> L7
    L7:
        e = move-exception;
        m.d("MaskMatchView", "updateTextBgColor e:" + e, new Object[0]);
    }

    @Override // com.hago.android.discover.modules.match.matchtool.b
    public void w3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        super.w3(r2);
        throw null;
    }
}
