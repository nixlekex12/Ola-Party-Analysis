package com.yy.hiyo.videorecord.video.stat;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.videorecord.video.preload.request.b;
import com.yy.hiyo.videorecord.video.preload.request.c;
import com.yy.yylite.commonbase.hiido.i;
import com.yy.yylite.commonbase.hiido.l;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private static final String[] c = null;
    private Map<String, String> a;
    private StatisContent b;

    static {
        c = new String[]{"video_url", "bitrate", "err_code|errcode", "err_reason", "width", "height", "hw_decode|ishwdecode", "dns_time", "conn_time", "conn_timeout", "first_frm_size|fstfrm_dl_size", "first_frm_dl_cost|fstfrm_dl_cost", "first_frm_cost|fstfrm_cost", "first_demux_cost|fstfrm_demux_cost", "buffer_time|buf_time", "buffer_count|buf_count", "video_length", "play_time", "first_frm_dl_speed|dl_speed", "dl_complete", "codec|videocodec", "first_decode_cost|fstfrm_decode_cost", "frame_rate|framerate", "has_cache|videohascache", "header_dl_size", "total_size|videototalsize", "download_cost|dl_cost_time_ms", "dl_speed_kb", "preloaded|has_cache_preparing", "source", "video_type|videotype", "download_protocol|dl_protocol", "moov_place"};
    }

    private a(String r8, boolean r9) {
        this.a = new HashMap();
        StatisContent r0 = new StatisContent();
        this.b = r0;
        r0.h("act", "hagovideoplay");
        String[] r10 = r8.split(ContainerUtils.FIELD_DELIMITER);
        int r1 = r10.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        String r3 = r10[r2];
        if (p1.G(r3) == false) goto L9;
        String[] r4 = r3.split(ContainerUtils.KEY_VALUE_DELIMITER);
        if (r4.length != 2) goto L9;
        this.a.put(r4[0].toLowerCase(), r4[1]);
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        a();
        if (this.a.containsKey("video_url") == false) goto L17;
        String r11 = this.a.get("video_url");
        if (r11 == null) goto L17;
        c r12 = b.a(r11);
        if (r12 == null) goto L17;
        int r13 = r12.d();
        this.b.f("preloaded_percent", r13);
    L17:
        this.b.f("auto_play", r9 ? 1 : 0);
        this.b.h("hdid", l.a());
        i.M(this.b);
        String r14 = this.a.get("errcode");
        if (TextUtils.isEmpty(r14) == false) goto L21;
        r14 = this.a.get("err_code");
    L21:
        if (TextUtils.isEmpty(r14) == false) goto L23;
        return;
    L23:
        if ("10000".equals(r14) == false) goto L25;
        r14 = "0";
    L25:
        i.I("video/resCodeOfLoading", 0, r14);
    }

    private void a() {
        String[] r0 = c;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        String[] r4 = r0[r3].split("\\|");
        String r5 = r4[0];
        Map<String, String> r6 = this.a;
        if (r4.length != 1) goto L7;
        String r7 = r5;
    L8:
        String r8 = r6.get(r7);
        this.b.h(r5, r8 + "");
        r3 = r3 + 1;
        goto L3
    L7:
        r7 = r4[1];
        goto L8
    }

    public static void b(long r2) {
        i.I("hy_videoso", r2, "1");
    }

    public static void c(String r1, boolean r2) {
        new a(r1, r2);
    }
}
