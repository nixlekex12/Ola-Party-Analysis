package com.tradplus.ads.base.filter;

import android.text.TextUtils;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.network.TPOpenResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.DateAndTime;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class NetWorkFrequencyUtils {
    private static NetWorkFrequencyUtils instance;

    public static class NetworkFrequencyBean implements Serializable {
        private int capping_day;
        private int capping_hour;
        private int dayCount;
        private String dayTime;
        private int hourCount;
        private String hourTime;
        private int pacing_min;
        private long showTime;

        public NetworkFrequencyBean() {
        }

        public int getCapping_day() {
            return this.capping_day;
        }

        public int getCapping_hour() {
            return this.capping_hour;
        }

        public int getDayCount() {
            return this.dayCount;
        }

        public String getDayTime() {
            return this.dayTime;
        }

        public int getHourCount() {
            return this.hourCount;
        }

        public String getHourTime() {
            return this.hourTime;
        }

        public int getPacing_min() {
            return this.pacing_min;
        }

        public long getShowTime() {
            return this.showTime;
        }

        public void setCapping_day(int r1) {
            this.capping_day = r1;
        }

        public void setCapping_hour(int r1) {
            this.capping_hour = r1;
        }

        public void setDayCount(int r1) {
            this.dayCount = r1;
        }

        public void setDayTime(String r1) {
            this.dayTime = r1;
        }

        public void setHourCount(int r1) {
            this.hourCount = r1;
        }

        public void setHourTime(String r1) {
            this.hourTime = r1;
        }

        public void setPacing_min(int r1) {
            this.pacing_min = r1;
        }

        public void setShowTime(long r1) {
            this.showTime = r1;
        }

        public String toString() {
            return "NetworkFrequencyBean{dayTime='" + this.dayTime + "', hourTime='" + this.hourTime + "', showTime=" + this.showTime + ", dayCount=" + this.dayCount + ", hourCount=" + this.hourCount + ", capping_hour=" + this.capping_hour + ", capping_day=" + this.capping_day + ", pacing_min=" + this.pacing_min + '}';
        }
    }

    public NetWorkFrequencyUtils() {
    }

    private String getFrequencyId(ConfigResponse.WaterfallBean r3) {
        if (r3.getConfig() != null) goto L7;
        return r3.getAdsource_placement_id();
    L7:
        return r3.getAdsource_placement_id() + r3.getConfigBean().getPlacementId();
    }

    public static NetWorkFrequencyUtils getInstance() {
        if (instance != null) goto L13;
        monitor-enter(NetWorkFrequencyUtils.class);
        instance = new NetWorkFrequencyUtils();     // Catch: Throwable -> L9
        monitor-exit(NetWorkFrequencyUtils.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        return instance;
    }

    public void addAdSourceIdShowCount(ConfigResponse.WaterfallBean r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        String r3 = r2.getId();
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return;
    L7:
        StoreManager.addNetworkIdFrequencyShowCount(r3);
    }

    public void addGroupFrequencyShowCount(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return;
    L5:
        NetworkFrequencyBean r0 = StoreManager.getGroupFrequency(r6);
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.getCapping_day() <= 0) goto L15;
        if (TextUtils.equals(r0.getDayTime(), DateAndTime.getDate(0)) == true) goto L13;
        r0.setDayCount(1);
        r0.setDayTime(DateAndTime.getDate(0));
        goto L15
    L13:
        r0.setDayCount(r0.getDayCount() + 1);
    L15:
        if (r0.getCapping_hour() <= 0) goto L21;
        if (TextUtils.equals(r0.getHourTime(), DateAndTime.getDate(1)) == true) goto L19;
        r0.setHourCount(1);
        r0.setHourTime(DateAndTime.getDate(1));
        goto L21
    L19:
        r0.setHourCount(r0.getHourCount() + 1);
    L21:
        if (r0.getPacing_min() <= 0) goto L23;
        r0.setShowTime(System.currentTimeMillis());
    L23:
        StoreManager.saveGroupFrequency(r6, r0);
    }

    public boolean checkAdSourceFilter(ConfigResponse.WaterfallBean r6) {
        if (r6 != null) goto L5;
        return true;
    L5:
        String r7 = r6.getId();
        if (TextUtils.isEmpty(r7) == false) goto L8;
        return true;
    L8:
        TPOpenResponse r1 = StoreManager.getLocalTPOpenResponse(true);
        if (r1 == null) goto L28;
        ArrayList<TPOpenResponse.AdsourceImpConfigBean> r2 = r1.getAdsourceImpConfig();
        if (r2 == null) goto L28;
        if (r2.size() <= 0) goto L28;
        Iterator<TPOpenResponse.AdsourceImpConfigBean> r3 = r2.iterator();
    L16:
        if (r3.hasNext() == false) goto L28;
        TPOpenResponse.AdsourceImpConfigBean r4 = r3.next();
        if (r4 == null) goto L16;
        String r5 = String.valueOf(r4.getAdsource_id());
        int r8 = r4.getLimit();
        if (TextUtils.isEmpty(r5) == true) goto L16;
        if (r8 <= 0) goto L16;
        if (r7.equals(r5) == false) goto L16;
        if (r8 > StoreManager.checkNetworkIdFrequencyShowCount(r5)) goto L16;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.NETWORK_FREQUENCYLIMIT, "限制广告平台ID是：" + r7);
        return false;
    L28:
        return true;
    }

    public boolean checkGroupFrequency(String r11) {
        if (TextUtils.isEmpty(r11) == false) goto L5;
        return true;
    L5:
        NetworkFrequencyBean r12 = StoreManager.getGroupFrequency(r11);
        if (r12 != null) goto L8;
        return true;
    L8:
        int r0 = r12.getCapping_day();
        if (r0 > 0) goto L11;
    L17:
        boolean r1 = true;
    L18:
        int r3 = r12.getCapping_hour();
        if (r3 > 0) goto L21;
    L27:
        boolean r4 = true;
    L28:
        int r5 = r12.getPacing_min();
        if (r5 <= 0) goto L36;
        long r6 = System.currentTimeMillis();
        if (r12.getShowTime() < r6) goto L33;
    L35:
        boolean r13 = false;
    L37:
        if (r1 == false) goto L41;
        if (r4 == false) goto L41;
        if (r13 == false) goto L41;
        return true;
    L41:
        return false;
    L33:
        if ((r6 - r12.getShowTime()) < (r5 * 60000)) goto L35;
    L36:
        r13 = true;
        goto L37
    L21:
        if (TextUtils.equals(r12.getHourTime(), DateAndTime.getDate(1)) == false) goto L27;
        if (r3 > r12.getHourCount()) goto L27;
        r4 = false;
        goto L28
    L11:
        if (TextUtils.equals(r12.getDayTime(), DateAndTime.getDate(0)) == false) goto L17;
        if (r0 > r12.getDayCount()) goto L17;
        r1 = false;
        goto L18
    }

    public boolean checkNetworkFrequency(ConfigResponse.WaterfallBean r11) {
        if (r11 != null) goto L5;
        return true;
    L5:
        NetworkFrequencyBean r1 = StoreManager.getNetworkFrequency(getFrequencyId(r11), false);
        if (r1 != null) goto L8;
        r1 = new NetworkFrequencyBean();
    L8:
        ConfigResponse.WaterfallBean.FrequencyBean r12 = r11.getFrequency();
        if (r12 != null) goto L12;
        return true;
    L12:
        if (r12.getCapping_day() > 0) goto L15;
    L19:
        boolean r3 = true;
    L22:
        if (r12.getCapping_hour() > 0) goto L25;
    L29:
        boolean r4 = true;
    L32:
        if (r12.getPacing_min() <= 0) goto L38;
        long r5 = System.currentTimeMillis();
        if (r1.getShowTime() < r5) goto L37;
    L39:
        boolean r13 = false;
    L40:
        if (r3 == false) goto L44;
        if (r4 == false) goto L44;
        if (r13 == false) goto L44;
        return true;
    L44:
        return false;
    L37:
        if ((r5 - r1.getShowTime()) < (r12.getPacing_min() * 60000)) goto L39;
    L38:
        r13 = true;
        goto L40
    L25:
        if (TextUtils.equals(r1.getHourTime(), DateAndTime.getDate(1)) == false) goto L29;
        if (r12.getCapping_hour() > r1.getHourCount()) goto L29;
        r4 = false;
        goto L32
    L15:
        if (TextUtils.equals(r1.getDayTime(), DateAndTime.getDate(0)) == false) goto L19;
        if (r12.getCapping_day() > r1.getDayCount()) goto L19;
        r3 = false;
        goto L22
    }

    public void saveGroupFrequency(ConfigResponse.FrequencyBean r5, String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return;
    L5:
        NetworkFrequencyBean r0 = StoreManager.getGroupFrequency(r6);
        if (r0 != null) goto L9;
        r0 = new NetworkFrequencyBean();
    L9:
        if (r5 != null) goto L12;
        r0.setCapping_day(0);
        r0.setDayCount(0);
        r0.setCapping_hour(0);
        r0.setHourCount(0);
        r0.setPacing_min(0);
        StoreManager.saveGroupFrequency(r6, r0);
        return;
    L12:
        r0.setCapping_day(r5.getCapping_day());
        r0.setCapping_hour(r5.getCapping_hour());
        r0.setPacing_min(r5.getPacing_min());
        if (r5.getCapping_day() > 0) goto L15;
        r0.setDayCount(0);
    L19:
        if (r5.getCapping_hour() > 0) goto L21;
        r0.setHourCount(0);
    L24:
        StoreManager.saveGroupFrequency(r6, r0);
        return;
    L21:
        if (TextUtils.equals(r0.getHourTime(), DateAndTime.getDate(1)) == true) goto L24;
        r0.setHourCount(0);
        r0.setHourTime(DateAndTime.getDate(1));
        goto L24
    L15:
        if (TextUtils.equals(r0.getDayTime(), DateAndTime.getDate(0)) == true) goto L19;
        r0.setDayCount(0);
        r0.setDayTime(DateAndTime.getDate(0));
        goto L19
    }

    public void saveNetworkFrequency(ConfigResponse.WaterfallBean r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        String r0 = getFrequencyId(r7);
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return;
    L7:
        int r1 = 0;
        NetworkFrequencyBean r2 = StoreManager.getNetworkFrequency(r0, false);
        if (r2 != null) goto L10;
        r2 = new NetworkFrequencyBean();
    L10:
        ConfigResponse.WaterfallBean.FrequencyBean r8 = r7.getFrequency();
        if (r8 != null) goto L13;
        return;
    L13:
        r2.setCapping_day(r8.getCapping_day());
        r2.setCapping_hour(r8.getCapping_hour());
        r2.setPacing_min(r8.getPacing_min());
        if (r8.getCapping_day() > 0) goto L16;
        r2.setDayCount(0);
    L21:
        if (r8.getCapping_hour() > 0) goto L23;
    L26:
        r2.setHourCount(r1);
    L28:
        if (r8.getPacing_min() <= 0) goto L30;
        r2.setShowTime(System.currentTimeMillis());
    L30:
        StoreManager.saveNetworkFrequency(r0, r2);
        return;
    L23:
        if (TextUtils.equals(r2.getHourTime(), DateAndTime.getDate(1)) == true) goto L25;
        r2.setHourCount(1);
        r2.setHourTime(DateAndTime.getDate(1));
        goto L28
    L25:
        r1 = r2.getHourCount() + 1;
        goto L26
    L16:
        if (TextUtils.equals(r2.getDayTime(), DateAndTime.getDate(0)) == true) goto L18;
        r2.setDayCount(1);
        r2.setDayTime(DateAndTime.getDate(0));
        goto L21
    L18:
        r2.setDayCount(r2.getDayCount() + 1);
        goto L21
    }
}
