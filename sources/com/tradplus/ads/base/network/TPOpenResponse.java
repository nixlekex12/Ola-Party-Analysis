package com.tradplus.ads.base.network;

import com.tradplus.ads.base.network.response.ConfigResponse;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TPOpenResponse implements Serializable {
    private ArrayList<AdsourceImpConfigBean> adsourceImpConfig;
    private String adxev;
    private String biddingserver;
    private boolean ca;
    private int cn;
    private String code;
    public String confserver;
    private String cpev;
    private String cpserver;
    private long create_time;
    public Boolean debugmode;
    private int discardconf;
    private boolean encryption;
    private String ev;
    private String ev2;
    private EventruleBean eventrule;
    private int get_oaid;
    private String impcallback;
    private int is_test_mode;
    public String logserver;
    private int maxpushlength;
    private ArrayList<NetworkInitBean> networkinit;
    private long pushtime;
    private String rewardcallback;
    public Boolean sendlog;
    private ArrayList<String> test_device_ids;
    private String ttd_token;
    private boolean ue;
    private String version_name;

    public static class AdsourceImpConfigBean implements Serializable {
        private int adsource_id;
        private int limit;

        public AdsourceImpConfigBean() {
        }

        public int getAdsource_id() {
            return this.adsource_id;
        }

        public int getLimit() {
            return this.limit;
        }

        public void setAdsource_id(int r1) {
            this.adsource_id = r1;
        }

        public void setLimit(int r1) {
            this.limit = r1;
        }
    }

    public static class EventruleBean implements Serializable {
        private int all;
        private int eid10;
        private int eid20;
        private int eid20_time_interval;
        private int eid20_time_period;
        private ArrayList<Integer> unused_eids;

        public EventruleBean() {
            this.all = 0;
        }

        public int getAll() {
            return this.all;
        }

        public int getEid10() {
            return this.eid10;
        }

        public int getEid20() {
            return this.eid20;
        }

        public int getEid20_time_interval() {
            return this.eid20_time_interval;
        }

        public int getEid20_time_period() {
            return this.eid20_time_period;
        }

        public ArrayList<Integer> getUnused_eids() {
            return this.unused_eids;
        }

        public void setAll(int r1) {
            this.all = r1;
        }

        public void setEid10(int r1) {
            this.eid10 = r1;
        }

        public void setEid20(int r1) {
            this.eid20 = r1;
        }

        public void setEid20_time_interval(int r1) {
            this.eid20_time_interval = r1;
        }

        public void setEid20_time_period(int r1) {
            this.eid20_time_period = r1;
        }

        public void setUnused_eids(ArrayList<Integer> r1) {
            this.unused_eids = r1;
        }
    }

    public static class NetworkInitBean implements Serializable {
        private ConfigResponse.WaterfallBean.ConfigBean config;
        private int id;
        private String initManagerName;

        public NetworkInitBean() {
        }

        public ConfigResponse.WaterfallBean.ConfigBean getConfig() {
            return this.config;
        }

        public int getId() {
            return this.id;
        }

        public String getInitManagerName() {
            return this.initManagerName;
        }

        public void setConfig(ConfigResponse.WaterfallBean.ConfigBean r1) {
            this.config = r1;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setInitManagerName(String r1) {
            this.initManagerName = r1;
        }
    }

    public TPOpenResponse() {
    }

    public ArrayList<AdsourceImpConfigBean> getAdsourceImpConfig() {
        return this.adsourceImpConfig;
    }

    public String getAdxev() {
        return this.adxev;
    }

    public String getBiddingserver() {
        return this.biddingserver;
    }

    public int getCn() {
        return this.cn;
    }

    public String getCode() {
        return this.code;
    }

    public String getConfserver() {
        return this.confserver;
    }

    public String getCpev() {
        return this.cpev;
    }

    public String getCpserver() {
        return this.cpserver;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public Boolean getDebugmode() {
        return this.debugmode;
    }

    public int getDiscardconf() {
        return this.discardconf;
    }

    public String getEv() {
        return this.ev;
    }

    public String getEv2() {
        return this.ev2;
    }

    public EventruleBean getEventrule() {
        return this.eventrule;
    }

    public int getGet_oaid() {
        return this.get_oaid;
    }

    public String getImpcallback() {
        return this.impcallback;
    }

    public int getIs_test_mode() {
        return this.is_test_mode;
    }

    public String getLogserver() {
        return this.logserver;
    }

    public int getMaxpushlength() {
        return this.maxpushlength;
    }

    public ArrayList<NetworkInitBean> getNetworkinit() {
        return this.networkinit;
    }

    public long getPushtime() {
        return this.pushtime;
    }

    public String getRewardcallback() {
        return this.rewardcallback;
    }

    public Boolean getSendlog() {
        return this.sendlog;
    }

    public ArrayList<String> getTest_device_ids() {
        return this.test_device_ids;
    }

    public String getTtd_token() {
        return this.ttd_token;
    }

    public String getVersion_name() {
        return this.version_name;
    }

    public boolean isCa() {
        return this.ca;
    }

    public boolean isEncryption() {
        return this.encryption;
    }

    public boolean isUe() {
        return this.ue;
    }

    public void setAdsourceImpConfig(ArrayList<AdsourceImpConfigBean> r1) {
        this.adsourceImpConfig = r1;
    }

    public void setAdxev(String r1) {
        this.adxev = r1;
    }

    public void setBiddingserver(String r1) {
        this.biddingserver = r1;
    }

    public void setCa(boolean r1) {
        this.ca = r1;
    }

    public void setCn(int r1) {
        this.cn = r1;
    }

    public void setCode(String r1) {
        this.code = r1;
    }

    public void setConfserver(String r1) {
        this.confserver = r1;
    }

    public void setCpev(String r1) {
        this.cpev = r1;
    }

    public void setCpserver(String r1) {
        this.cpserver = r1;
    }

    public void setCreate_time(long r1) {
        this.create_time = r1;
    }

    public void setDebugmode(Boolean r1) {
        this.debugmode = r1;
    }

    public void setDiscardconf(int r1) {
        this.discardconf = r1;
    }

    public void setEncryption(boolean r1) {
        this.encryption = r1;
    }

    public void setEv(String r1) {
        this.ev = r1;
    }

    public void setEv2(String r1) {
        this.ev2 = r1;
    }

    public void setEventrule(EventruleBean r1) {
        this.eventrule = r1;
    }

    public void setGet_oaid(int r1) {
        this.get_oaid = r1;
    }

    public void setImpcallback(String r1) {
        this.impcallback = r1;
    }

    public void setIs_test_mode(int r1) {
        this.is_test_mode = r1;
    }

    public void setLogserver(String r1) {
        this.logserver = r1;
    }

    public void setMaxpushlength(int r1) {
        this.maxpushlength = r1;
    }

    public void setNetworkinit(ArrayList<NetworkInitBean> r1) {
        this.networkinit = r1;
    }

    public void setPushtime(long r1) {
        this.pushtime = r1;
    }

    public void setRewardcallback(String r1) {
        this.rewardcallback = r1;
    }

    public void setSendlog(Boolean r1) {
        this.sendlog = r1;
    }

    public void setTest_device_ids(ArrayList<String> r1) {
        this.test_device_ids = r1;
    }

    public void setTtd_token(String r1) {
        this.ttd_token = r1;
    }

    public void setUe(boolean r1) {
        this.ue = r1;
    }

    public void setVersion_name(String r1) {
        this.version_name = r1;
    }
}
