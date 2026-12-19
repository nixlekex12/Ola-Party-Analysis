package com.yy.hiyo.im.session.recommend;

import com.yy.base.utils.d1;
import com.yy.base.utils.m;
import java.util.Calendar;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface d {

    public static final class a {
        public static void a(@NotNull d r2) {
            d1.x("key_time_to_click_im_room_" + r2.getType(), System.currentTimeMillis());
        }

        public static boolean b(@NotNull d r2) {
            return m.s(Calendar.getInstance(), d1.n("key_time_to_click_im_room_" + r2.getType(), 0));
        }
    }

    boolean a();

    void b();

    int getType();
}
