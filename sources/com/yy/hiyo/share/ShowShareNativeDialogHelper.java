package com.yy.hiyo.share;

import android.content.Context;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ShowShareNativeDialogHelper {

    @NotNull
    public static final ShowShareNativeDialogHelper a = null;

    static {
        a = new ShowShareNativeDialogHelper();
    }

    private ShowShareNativeDialogHelper() {
    }

    public final void a(@NotNull Context r8, @NotNull com.yy.hiyo.share.base.bean.c r9, @NotNull ShareData r10, @Nullable final com.yy.hiyo.share.base.g r11) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "sharePersonBean");
        Intrinsics.checkNotNullParameter(r10, "shareData");
        HagoShareData r12 = r10.getHagoShareData();
        if (r12 == null) goto L5;
        CardData r13 = com.yy.hiyo.share.hagoshare.utils.a.a(r12);
    L6:
        if (r13 == null) goto L9;
        r13.setToUid(r9.c());
        com.yy.hiyo.share.hagoshare.dialog.c r6 = new com.yy.hiyo.share.hagoshare.dialog.c(0, r9.a(), "", r13, r8);
        r6.H(new ShowShareNativeDialogHelper$showNativeShareDialog$1$1$1(r13, r11));
        r6.F(new ShowShareNativeDialogHelper$showNativeShareDialog$1$1$2(r11));
        r6.show();
        return;
    L9:
        return;
    L5:
        r13 = null;
        goto L6
    }
}
