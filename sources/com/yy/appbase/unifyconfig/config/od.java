package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class od extends a {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private List<Integer> g;
    private int h;

    public od() {
        this.a = 180000;
        this.b = 3;
        this.c = 1000;
        this.d = 3;
        this.e = 10;
        this.f = 10;
        this.g = new ArrayList();
        this.h = 90;
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.d;
    }

    public List<Integer> e() {
        return this.g;
    }

    public int f() {
        return this.a;
    }

    public int g() {
        return this.c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.VOICE_ROOM_FOLLOW;
    }

    public int h() {
        return this.h;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r14) {
        com.yy.base.logger.m.o();
        JSONObject r11 = com.yy.base.utils.json.a.f(r14);     // Catch: Throwable -> L35
        if (r11.has("follow_time") == false) goto L7;
        this.a = r11.optInt("follow_time");     // Catch: Throwable -> L35
    L7:
        if (r11.has("follow_count") == false) goto L10;
        this.b = r11.optInt("follow_count");     // Catch: Throwable -> L35
    L10:
        if (r11.has("radio_follow_time") == false) goto L13;
        this.c = r11.optInt("radio_follow_time");     // Catch: Throwable -> L35
    L13:
        if (r11.has("radio_video_follow_time") == false) goto L16;
        this.h = r11.optInt("radio_video_follow_time");     // Catch: Throwable -> L35
    L16:
        if (r11.has("follow_guide_times") == false) goto L19;
        this.d = r11.optInt("follow_guide_times");     // Catch: Throwable -> L35
    L19:
        if (r11.has("follow_float_guide_second") == false) goto L22;
        this.e = r11.optInt("follow_float_guide_second");     // Catch: Throwable -> L35
    L22:
        if (r11.has("floating_time") == false) goto L25;
        this.f = r11.optInt("floating_time");     // Catch: Throwable -> L35
    L25:
        if (r11.has("plugin_modes") == false) goto L33;
        String[] r0 = r11.optString("plugin_modes", "").split(",");     // Catch: Throwable -> L35
        int r1 = r0.length;     // Catch: NumberFormatException -> L31 Throwable -> L35
        int r2 = 0;
    L28:
        if (r2 >= r1) goto L33;
        this.g.add(Integer.valueOf(Integer.parseInt(r0[r2])));     // Catch: NumberFormatException -> L31 Throwable -> L35
        r2 = r2 + 1;
        goto L28
    L31:
        e = move-exception;
        com.yy.base.logger.m.c("VoiceRoomFollowConfig", "parse plugin_modes failed ", e, new Object[0]);     // Catch: Throwable -> L35
    L33:
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "parseConfig，followTime:%s，followCount:%s", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)});     // Catch: Throwable -> L35
        return;
    L35:
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "parseConfig %s", new Object[]{r14});
    }
}
