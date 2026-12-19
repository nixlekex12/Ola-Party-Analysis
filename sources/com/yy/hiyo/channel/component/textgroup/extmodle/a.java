package com.yy.hiyo.channel.component.textgroup.extmodle;

import android.text.TextUtils;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.t;
import com.yy.base.g;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends k {
    public a(@Nullable m r1) {
        super(r1);
    }

    private final void uO(BaseImMsg r3, String r4, boolean r5, boolean r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getGroupPushContent() == null) goto L19;
        if (r5 == false) goto L7;
    L8:
        t r7 = new t();
        r7.e("256");
        r7.m(r3.getFrom());
        r7.j(r4);
        r7.h(r3.getGroupPushContent().getPayloadString());
        if (TextUtils.isEmpty(r3.getGroupPushContent().getContent()) == true) goto L11;
    L14:
        r7.l(r3.getGroupPushContent().getTitle());
        r7.c(r3.getGroupPushContent().getContent());
    L15:
        r7.b(r3.getGroupPushContent().getAvatar());
    L16:
        NotificationManager.Instance.showNotification(this.mContext, r7);
        return;
    L11:
        if (TextUtils.isEmpty(r3.getGroupPushContent().getTitle()) == false) goto L14;
        if (r6 == false) goto L16;
    L7:
        if (g.t == false) goto L8;
        return;
    }

    static /* synthetic */ void vO(a r0, BaseImMsg r1, String r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = "-1";
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = false;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = true;
    L11:
        r0.uO(r1, r2, r3, r4);
    }

    public final void tO(@NotNull BaseImMsg r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "imMsg");
        Intrinsics.checkNotNullParameter(r10, "type");
        vO(this, r9, r10, false, false, 12, null);
    }
}
