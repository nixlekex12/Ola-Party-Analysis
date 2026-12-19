package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import androidx.annotation.StringRes;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f1 {

    @NotNull
    public static final f1 a = null;

    @NotNull
    private static final Map<Integer, Integer> b = null;

    static {
        a = new f1();
        Integer r2 = Integer.valueOf(R.string.title_channel_plugin_type_game);
        b = kotlin.collections.j0.k(new Pair[]{kotlin.o.a(11, Integer.valueOf(R.string.title_channel_plugin_type_ktv)), kotlin.o.a(13, Integer.valueOf(R.string.title_channel_plugin_type_pick_me)), kotlin.o.a(10, Integer.valueOf(R.string.title_channel_plugin_type_chat)), kotlin.o.a(12, r2), kotlin.o.a(Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES), r2), kotlin.o.a(100, r2), kotlin.o.a(300, r2), kotlin.o.a(Integer.valueOf(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), r2), kotlin.o.a(15, Integer.valueOf(R.string.title_channel_plugin_type_multi_video)), kotlin.o.a(14, Integer.valueOf(R.string.title_channel_plugin_type_radio))});
    }

    private f1() {
    }

    @StringRes
    public final int a(int r2) {
        Integer r3 = b.get(Integer.valueOf(r2));
        if (r3 != null) goto L6;
        r3 = Integer.valueOf(R.string.title_channel_plugin_type_chat);
    L6:
        return r3.intValue();
    }
}
