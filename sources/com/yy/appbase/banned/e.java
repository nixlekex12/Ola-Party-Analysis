package com.yy.appbase.banned;

import android.content.Context;
import com.live.party.R;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends BannedDialog {

    @NotNull
    private final GlobalBanInterface.b q;

    public e(@NotNull Context r15, @NotNull String r16, @NotNull String r17, @NotNull String r18, long r19, long r21, @Nullable String r23, @NotNull GlobalBanInterface.b r24) {
        Intrinsics.checkNotNullParameter(r15, "context");
        Intrinsics.checkNotNullParameter(r16, "bannedTittle");
        Intrinsics.checkNotNullParameter(r17, "bannedContent");
        Intrinsics.checkNotNullParameter(r18, "bannedReason");
        Intrinsics.checkNotNullParameter(r24, "fastUnseal");
        super(r15, r16, r17, r18, r19, r21, 4, true, r23);
        this.q = r24;
    }

    @Override // com.yy.appbase.banned.BannedDialog
    public int P() {
        return R.layout.layout_banned_dialog_new;
    }

    @Override // com.yy.appbase.banned.BannedDialog
    public void V() {
        dismiss();
        BannedDialog.b r0 = R();
        if (r0 == null) goto L6;
        r0.b(this.q);
        return;
    }

    @Override // com.yy.appbase.banned.BannedDialog, com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ban_show"));
    }
}
