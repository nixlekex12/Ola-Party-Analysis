package com.yy.im;

import com.live.party.R;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class l {

    @NotNull
    public static final l a = null;

    static {
        a = new l();
    }

    private l() {
    }

    public final int a() {
        if (com.yy.im.module.room.utils.e.a() == false) goto L5;
        return R.drawable.im_chat_received_bg_new;
    L5:
        return R.drawable.im_chat_received_bg_2_new;
    }

    public final int b() {
        if (com.yy.im.module.room.utils.e.a() == false) goto L5;
        return R.drawable.im_chat_sent_bg_new;
    L5:
        return R.drawable.im_chat_sent_bg_2_new;
    }

    public final int c() {
        if (com.yy.im.module.room.utils.e.a() == false) goto L5;
        return R.drawable.im_new_bg_c_basic_msg;
    L5:
        return R.drawable.im_chat_received_bg_2_new;
    }

    public final int d() {
        if (com.yy.im.module.room.utils.e.a() == false) goto L5;
        return R.drawable.im_new_bg_c_basic_self_msg;
    L5:
        return R.drawable.im_chat_sent_bg_2_new;
    }

    public final int e() {
        if (com.yy.im.module.room.utils.e.a() == false) goto L5;
        return R.drawable.bg_im_chat_out_of_line_new;
    L5:
        return R.drawable.bg_im_chat_out_of_line;
    }
}
