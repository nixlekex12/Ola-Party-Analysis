package com.yy.appbase.dowload;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadBussinessGroup {
    public static final int a = 0;
    public static final int b = 0;
    public static final int c = 0;
    public static final int d = 0;
    public static final int e = 0;
    public static final int f = 0;
    public static final int g = 0;
    public static final int h = 0;
    public static final int i = 0;
    public static final int j = 0;
    public static final int k = 0;
    public static final int l = 0;
    public static final int m = 0;
    public static final int n = 0;
    public static final int o = 0;
    public static final int p = 0;
    public static final int q = 0;
    public static final int r = 0;

    public static final enum DownloadGroup extends Enum<DownloadGroup> {
        private static final /* synthetic */ DownloadGroup[] $VALUES = null;
        public static final DownloadGroup BBS_NINE_PNG_FILE = null;
        public static final DownloadGroup BBS_SHARE_VIDEO = null;
        public static final DownloadGroup BIGFACE_RES = null;
        public static final DownloadGroup COMBINED_GAMES_FILE_DOWNLOAD = null;
        public static final DownloadGroup DRESS_RESOURCE = null;
        public static final DownloadGroup DRESS_UP_RES = null;
        public static final DownloadGroup DRESS_UP_RES_SUIT = null;
        public static final DownloadGroup FURNITURE_RESOURCE = null;
        public static final DownloadGroup GAME_FILE = null;
        public static final DownloadGroup GAME_PACKAGE = null;
        public static final DownloadGroup GAME_PACKAGE_PATCH = null;
        public static final DownloadGroup GAME_VOICE = null;
        public static final DownloadGroup KTV_FILE = null;
        public static final DownloadGroup MICUP_FILE = null;
        public static final DownloadGroup RESOURCE_PRELOAD = null;
        public static final DownloadGroup ROOM_BG_RES = null;
        public static final DownloadGroup TEAM_MATCH_THEME_NINE_PNG_FILE = null;
        public static final DownloadGroup UPGRADE_APK = null;
        public static final DownloadGroup WEB_PRELOAD_FILE = null;
        public static final DownloadGroup WEB_PRELOAD_PATCH_FILE = null;
        String desc;
        int group;

        static {
            DownloadGroup r0 = new DownloadGroup("GAME_PACKAGE", 0, 1, "game_pkg");
            GAME_PACKAGE = r0;
            DownloadGroup r1 = new DownloadGroup("GAME_VOICE", 1, 2, "game_voice");
            GAME_VOICE = r1;
            DownloadGroup r4 = new DownloadGroup("GAME_FILE", 2, 3, "game_file");
            GAME_FILE = r4;
            DownloadGroup r6 = new DownloadGroup("WEB_PRELOAD_FILE", 3, 4, "web_preload");
            WEB_PRELOAD_FILE = r6;
            DownloadGroup r8 = new DownloadGroup("BIGFACE_RES", 4, 5, "big_face");
            BIGFACE_RES = r8;
            DownloadGroup r10 = new DownloadGroup("ROOM_BG_RES", 5, 6, "room_bg");
            ROOM_BG_RES = r10;
            DownloadGroup r12 = new DownloadGroup("GAME_PACKAGE_PATCH", 6, 7, "patch");
            GAME_PACKAGE_PATCH = r12;
            DownloadGroup r11 = new DownloadGroup("KTV_FILE", 7, 8, "ktv");
            KTV_FILE = r11;
            DownloadGroup r9 = new DownloadGroup("COMBINED_GAMES_FILE_DOWNLOAD", 8, 9, "combined_game");
            COMBINED_GAMES_FILE_DOWNLOAD = r9;
            DownloadGroup r7 = new DownloadGroup("MICUP_FILE", 9, 10, "micup");
            MICUP_FILE = r7;
            DownloadGroup r5 = new DownloadGroup("DRESS_UP_RES", 10, 11, "dress_up");
            DRESS_UP_RES = r5;
            DownloadGroup r3 = new DownloadGroup("DRESS_UP_RES_SUIT", 11, 12, "dress_up_suit");
            DRESS_UP_RES_SUIT = r3;
            DownloadGroup r2 = new DownloadGroup("BBS_NINE_PNG_FILE", 12, 13, "bbs_nine_png_file");
            BBS_NINE_PNG_FILE = r2;
            DownloadGroup r13 = new DownloadGroup("WEB_PRELOAD_PATCH_FILE", 13, 14, "web_preload_patch");
            WEB_PRELOAD_PATCH_FILE = r13;
            DownloadGroup r14 = new DownloadGroup("UPGRADE_APK", 14, 15, "upgrade_apk");
            UPGRADE_APK = r14;
            DownloadGroup r15 = new DownloadGroup("BBS_SHARE_VIDEO", 15, 16, "bbs_share_video");
            BBS_SHARE_VIDEO = r15;
            DownloadGroup r16 = new DownloadGroup("RESOURCE_PRELOAD", 16, 17, "resource_preload");
            RESOURCE_PRELOAD = r16;
            DownloadGroup r17 = new DownloadGroup("TEAM_MATCH_THEME_NINE_PNG_FILE", 17, 18, "team_match_theme_nine_png_file");
            TEAM_MATCH_THEME_NINE_PNG_FILE = r17;
            DownloadGroup r18 = new DownloadGroup("DRESS_RESOURCE", 18, 19, "dress_resource");
            DRESS_RESOURCE = r18;
            DownloadGroup r19 = new DownloadGroup("FURNITURE_RESOURCE", 19, 20, "furniture_resource");
            FURNITURE_RESOURCE = r19;
            $VALUES = new DownloadGroup[]{r0, r1, r4, r6, r8, r10, r12, r11, r9, r7, r5, r3, r2, r13, r14, r15, r16, r17, r18, r19};
        }

        private DownloadGroup(String r1, int r2, int r3, String r4) {
            super(r1, r2);
            this.group = r3;
            this.desc = r4;
        }

        public static DownloadGroup valueOf(String r1) {
            return (DownloadGroup) Enum.valueOf(DownloadGroup.class, r1);
        }

        public static DownloadGroup[] values() {
            return (DownloadGroup[]) $VALUES.clone();
        }

        public String getDesc() {
            return this.desc;
        }

        public int getGroup() {
            return this.group;
        }
    }

    static {
        a = DownloadGroup.GAME_PACKAGE.group;
        b = DownloadGroup.GAME_VOICE.group;
        c = DownloadGroup.GAME_FILE.group;
        d = DownloadGroup.WEB_PRELOAD_FILE.group;
        e = DownloadGroup.WEB_PRELOAD_PATCH_FILE.group;
        f = DownloadGroup.BIGFACE_RES.group;
        g = DownloadGroup.ROOM_BG_RES.group;
        h = DownloadGroup.GAME_PACKAGE_PATCH.group;
        i = DownloadGroup.KTV_FILE.group;
        j = DownloadGroup.COMBINED_GAMES_FILE_DOWNLOAD.group;
        k = DownloadGroup.MICUP_FILE.group;
        l = DownloadGroup.UPGRADE_APK.group;
        m = DownloadGroup.BBS_NINE_PNG_FILE.group;
        n = DownloadGroup.BBS_SHARE_VIDEO.group;
        o = DownloadGroup.RESOURCE_PRELOAD.group;
        p = DownloadGroup.TEAM_MATCH_THEME_NINE_PNG_FILE.group;
        q = DownloadGroup.DRESS_RESOURCE.group;
        r = DownloadGroup.FURNITURE_RESOURCE.group;
    }

    public static String a(int r5) {
        DownloadGroup[] r0 = DownloadGroup.values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        DownloadGroup r3 = r0[r2];
        if (r5 == r3.group) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        return r3.desc;
    L9:
        return "none";
    }

    public static int b(int r1) {
        if (j != r1) goto L5;
        return 5;
    L5:
        if (k == r1) goto L11;
        return 1;
    L11:
        return 5;
    }
}
