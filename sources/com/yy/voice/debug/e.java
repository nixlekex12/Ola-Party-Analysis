package com.yy.voice.debug;

import android.content.Context;
import android.os.Message;
import com.yy.base.utils.d1;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends l {

    @Nullable
    private MediaRoomDebugInfoPanel a;

    public e(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "evn");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        boolean r0 = true;
        if (r5 != null) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == true) goto L13;
    L15:
        if (r5 != null) goto L17;
    L19:
        r0 = false;
    L20:
        if (r0 == false) goto L26;
        MediaRoomDebugInfoPanel r6 = this.a;
        if (r6 == null) goto L27;
        this.mWindowMgr.t(r6);
        this.a = null;
        d1.u("enable_media_debug_info_panel", false);
        return;
    L27:
        return;
    L26:
        return;
    L17:
        if (com.yy.framework.core.d.HIDE_LIVE_DEBUG_INFO_PANEL != r5.what) goto L19;
    L13:
        if (this.a != null) goto L15;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        MediaRoomDebugInfoPanel r7 = new MediaRoomDebugInfoPanel(r1);
        this.a = r7;
        this.mWindowMgr.a(r7);
        return;
    L8:
        if (com.yy.framework.core.d.SHOW_LIVE_DEBUG_INFO_PANEL != r5.what) goto L10;
        r2 = true;
        goto L11
    }
}
