package com.yy.appbase.thirdreport;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ThirdTrackEvent {
    public static String c = "app_kil";
    public static String d = "invite_game_num";
    public static String e = "finish_show_total";
    public static String f = "friend_num";
    public static String g = "add_friend_num";
    public static String h = "total_yuyinfang_times";
    public static String i = "social_record";
    public static String j = "Channel_show";
    public static String k = "Live_show";
    public static String l = "Secret_call_into";
    public static String m = "Activity_visit";
    public static String n = "Click_Frame";
    public static String o = "age_0_17";
    public static String p = "age_over18";
    public static String q = "age_18_24";
    public static String r = "age_25_34";
    public static String s = "age_unknown";
    public static String t = "gender_m";
    public static String u = "gender_f";
    public static String v = "loginsuccess";
    public static String w = "ten_games";
    public static String x = "next_day";
    public static String y = "Click_Gifts";
    public static String z = "Purchase";
    String a;
    Map<String, Object> b;

    public static final enum Platform extends Enum<Platform> {
        private static final /* synthetic */ Platform[] $VALUES = null;
        public static final Platform AF = null;
        public static final Platform All = null;
        public static final Platform FIREBASE = null;

        static {
            Platform r0 = new Platform("AF", 0);
            AF = r0;
            Platform r1 = new Platform("FIREBASE", 1);
            FIREBASE = r1;
            Platform r3 = new Platform("All", 2);
            All = r3;
            $VALUES = new Platform[]{r0, r1, r3};
        }

        private Platform(String r1, int r2) {
            super(r1, r2);
        }

        public static Platform valueOf(String r1) {
            return (Platform) Enum.valueOf(Platform.class, r1);
        }

        public static Platform[] values() {
            return (Platform[]) $VALUES.clone();
        }
    }

    static {
    }

    public ThirdTrackEvent() {
    }

    public ThirdTrackEvent(String r1) {
        this.a = r1;
    }

    public ThirdTrackEvent(String r1, Map<String, Object> r2) {
        this.a = r1;
        this.b = r2;
    }

    public ThirdTrackEvent a(String r1) {
        this.a = r1;
        return this;
    }

    public String b() {
        return this.a;
    }

    public Map<String, Object> c() {
        return this.b;
    }

    public ThirdTrackEvent d(String r2, Object r3) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r3 == null) goto L10;
        if (this.b != null) goto L9;
        this.b = new HashMap();
    L9:
        this.b.put(r2, r3);
    L10:
        return this;
    }

    public String toString() {
        return "ThirdTrackEvent{eventId='" + this.a + "'}";
    }
}
