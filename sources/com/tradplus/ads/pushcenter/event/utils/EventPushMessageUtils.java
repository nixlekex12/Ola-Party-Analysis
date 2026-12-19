package com.tradplus.ads.pushcenter.event.utils;

/* JADX INFO: loaded from: classes4.dex */
public class EventPushMessageUtils {
    private static EventPushMessageUtils instance;

    public static final enum EventPushStats extends Enum<EventPushStats> {
        private static final /* synthetic */ EventPushStats[] $VALUES = null;
        public static final EventPushStats EV_APK_DOWNLOAD_CONFIRM = null;
        public static final EventPushStats EV_APK_DOWNLOAD_END = null;
        public static final EventPushStats EV_APK_DOWNLOAD_START = null;
        public static final EventPushStats EV_CLICK = null;
        public static final EventPushStats EV_CLICK_CHECK_START = null;
        public static final EventPushStats EV_CLICK_END = null;
        public static final EventPushStats EV_CLICK_PUSH_FAILED = null;
        public static final EventPushStats EV_DEEPLINK_END = null;
        public static final EventPushStats EV_DOWNLOAD_ENDCARD_END = null;
        public static final EventPushStats EV_DOWNLOAD_ENDCARD_START = null;
        public static final EventPushStats EV_DOWNLOAD_VIDEO_END = null;
        public static final EventPushStats EV_DOWNLOAD_VIDEO_START = null;
        public static final EventPushStats EV_INIT_CROSSPRO = null;
        public static final EventPushStats EV_ISREADY = null;
        public static final EventPushStats EV_LOAD_AD_END = null;
        public static final EventPushStats EV_LOAD_AD_START = null;
        public static final EventPushStats EV_NETWORK_AD_END = null;
        public static final EventPushStats EV_RETRY = null;
        public static final EventPushStats EV_SHOW_CHECK_START = null;
        public static final EventPushStats EV_SHOW_END = null;
        public static final EventPushStats EV_SHOW_PUSH_FAILED = null;
        public static final EventPushStats EV_SHOW_START = null;
        public static final EventPushStats EV_VIDEO_CLOSE = null;
        public static final EventPushStats EV_VIDEO_PROGRESS25 = null;
        public static final EventPushStats EV_VIDEO_PROGRESS50 = null;
        public static final EventPushStats EV_VIDEO_PROGRESS75 = null;
        public static final EventPushStats EV_VIDEO_REWARD = null;
        public static final EventPushStats EV_VIDEO_START = null;
        private final String value;

        private static /* synthetic */ EventPushStats[] $values() {
            return new EventPushStats[]{EV_INIT_CROSSPRO, EV_LOAD_AD_START, EV_LOAD_AD_END, EV_NETWORK_AD_END, EV_DOWNLOAD_VIDEO_START, EV_DOWNLOAD_VIDEO_END, EV_DOWNLOAD_ENDCARD_START, EV_DOWNLOAD_ENDCARD_END, EV_ISREADY, EV_SHOW_START, EV_SHOW_END, EV_SHOW_CHECK_START, EV_RETRY, EV_CLICK_CHECK_START, EV_SHOW_PUSH_FAILED, EV_CLICK, EV_CLICK_END, EV_DEEPLINK_END, EV_CLICK_PUSH_FAILED, EV_VIDEO_START, EV_VIDEO_PROGRESS25, EV_VIDEO_PROGRESS50, EV_VIDEO_PROGRESS75, EV_VIDEO_REWARD, EV_VIDEO_CLOSE, EV_APK_DOWNLOAD_CONFIRM, EV_APK_DOWNLOAD_START, EV_APK_DOWNLOAD_END};
        }

        static {
            EV_INIT_CROSSPRO = new EventPushStats("EV_INIT_CROSSPRO", 0, "5100");
            EV_LOAD_AD_START = new EventPushStats("EV_LOAD_AD_START", 1, "5700");
            EV_LOAD_AD_END = new EventPushStats("EV_LOAD_AD_END", 2, "5800");
            EV_NETWORK_AD_END = new EventPushStats("EV_NETWORK_AD_END", 3, "5801");
            EV_DOWNLOAD_VIDEO_START = new EventPushStats("EV_DOWNLOAD_VIDEO_START", 4, "5830");
            EV_DOWNLOAD_VIDEO_END = new EventPushStats("EV_DOWNLOAD_VIDEO_END", 5, "5840");
            EV_DOWNLOAD_ENDCARD_START = new EventPushStats("EV_DOWNLOAD_ENDCARD_START", 6, "5850");
            EV_DOWNLOAD_ENDCARD_END = new EventPushStats("EV_DOWNLOAD_ENDCARD_END", 7, "5860");
            EV_ISREADY = new EventPushStats("EV_ISREADY", 8, "5900");
            EV_SHOW_START = new EventPushStats("EV_SHOW_START", 9, "6000");
            EV_SHOW_END = new EventPushStats("EV_SHOW_END", 10, "6100");
            EV_SHOW_CHECK_START = new EventPushStats("EV_SHOW_CHECK_START", 11, "6145");
            EV_RETRY = new EventPushStats("EV_RETRY", 12, "6146");
            EV_CLICK_CHECK_START = new EventPushStats("EV_CLICK_CHECK_START", 13, "6245");
            EV_SHOW_PUSH_FAILED = new EventPushStats("EV_SHOW_PUSH_FAILED", 14, "6150");
            EV_CLICK = new EventPushStats("EV_CLICK", 15, "6200");
            EV_CLICK_END = new EventPushStats("EV_CLICK_END", 16, "6230");
            EV_DEEPLINK_END = new EventPushStats("EV_DEEPLINK_END", 17, "6240");
            EV_CLICK_PUSH_FAILED = new EventPushStats("EV_CLICK_PUSH_FAILED", 18, "6250");
            EV_VIDEO_START = new EventPushStats("EV_VIDEO_START", 19, "6300");
            EV_VIDEO_PROGRESS25 = new EventPushStats("EV_VIDEO_PROGRESS25", 20, "6400");
            EV_VIDEO_PROGRESS50 = new EventPushStats("EV_VIDEO_PROGRESS50", 21, "6500");
            EV_VIDEO_PROGRESS75 = new EventPushStats("EV_VIDEO_PROGRESS75", 22, "6600");
            EV_VIDEO_REWARD = new EventPushStats("EV_VIDEO_REWARD", 23, "6650");
            EV_VIDEO_CLOSE = new EventPushStats("EV_VIDEO_CLOSE", 24, "6700");
            EV_APK_DOWNLOAD_CONFIRM = new EventPushStats("EV_APK_DOWNLOAD_CONFIRM", 25, "6900");
            EV_APK_DOWNLOAD_START = new EventPushStats("EV_APK_DOWNLOAD_START", 26, "7000");
            EV_APK_DOWNLOAD_END = new EventPushStats("EV_APK_DOWNLOAD_END", 27, "7100");
            $VALUES = $values();
        }

        private EventPushStats(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static EventPushStats valueOf(String r1) {
            return (EventPushStats) Enum.valueOf(EventPushStats.class, r1);
        }

        public static EventPushStats[] values() {
            return (EventPushStats[]) $VALUES.clone();
        }

        public String getValue() {
            return this.value;
        }
    }

    public EventPushMessageUtils() {
    }

    public static EventPushMessageUtils getInstance() {
        if (instance != null) goto L6;
        instance = new EventPushMessageUtils();
    L6:
        return instance;
    }
}
