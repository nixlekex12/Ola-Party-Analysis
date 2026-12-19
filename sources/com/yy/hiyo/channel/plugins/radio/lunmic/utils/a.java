package com.yy.hiyo.channel.plugins.radio.lunmic.utils;

import android.content.Context;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import net.ihago.channel.srv.carousel.ECode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(int r2) {
        if (r2 != ECode.ERR_SHOWING.getValue()) goto L7;
        Context r3 = g.b;
        int r0 = R.string.tips_other_anchor_living;
    L5:
        ToastUtils.l(r3, r0);
        return;
    L7:
        if (r2 != ECode.ERR_QUEUE_VERSION.getValue()) goto L10;
        r3 = g.b;
        r0 = R.string.radio_room_loop_mic_interface_error_1002;
        goto L5
    L10:
        if (r2 != ECode.ERR_NOT_VIDEO_PERMISSION.getValue()) goto L13;
        r3 = g.b;
        r0 = R.string.radio_room_loop_mic_interface_error_1003;
        goto L5
    L13:
        if (r2 != ECode.ERR_ANCHOR_COUNT_LIMIT.getValue()) goto L15;
        r3 = g.b;
        r0 = R.string.radio_room_loop_mic_interface_error_1004;
        goto L5
    L15:
        r3 = g.b;
        r0 = R.string.tips_gift_service_error;
        goto L5
    }
}
