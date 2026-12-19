package com.tradplus.ads.base.config.response;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class BiddingResponse {
    private ArrayList<PayLoadInfo> adsourceplacements;
    private ArrayList<BiddingWaterfall> biddingWaterfall;
    private String bidid;
    private ArrayList<PayLoadInfo> c2sadsourceplacements;
    private String id;

    public static class BiddingWaterfall {
        private int id;
        private int is_cache;
        private String value;

        public BiddingWaterfall() {
        }

        public int getId() {
            return this.id;
        }

        public int getIs_cache() {
            return this.is_cache;
        }

        public String getValue() {
            return this.value;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setIs_cache(int r1) {
            this.is_cache = r1;
        }

        public void setValue(String r1) {
            this.value = r1;
        }
    }

    public static class PayLoadInfo {
        private String adm;
        private String bidId;
        private Ext ext;
        private String highPrice;
        private String highaspid;
        private int id;
        private String impurl;
        private boolean isWined;
        private int is_exclusive;
        private int isbid;
        private String lurl;
        private int nbr;
        private String nurl;
        private String payload;
        private double price;
        private float price_cny;
        private String secondAspid;
        private String secondPrice;
        private long startTime;
        private long validTime;

        public static class Ext {
            private float bid_price;
            private String error_code;
            private String error_msg;
            private String value;

            public Ext() {
            }

            public float getBid_price() {
                return this.bid_price;
            }

            public String getError_code() {
                return this.error_code;
            }

            public String getError_msg() {
                return this.error_msg;
            }

            public String getValue() {
                return this.value;
            }

            public void setBid_price(float r1) {
                this.bid_price = r1;
            }

            public void setError_code(String r1) {
                this.error_code = r1;
            }

            public void setError_msg(String r1) {
                this.error_msg = r1;
            }

            public void setValue(String r1) {
                this.value = r1;
            }
        }

        public PayLoadInfo() {
            this.isWined = false;
            this.validTime = 300000;
            this.highPrice = "0";
            this.highaspid = "";
            this.secondPrice = "0";
            this.secondAspid = "0";
        }

        public String getAdm() {
            return this.adm;
        }

        public String getBidId() {
            return this.bidId;
        }

        public Ext getExt() {
            return this.ext;
        }

        public String getHighPrice() {
            return this.highPrice;
        }

        public String getHighaspid() {
            return this.highaspid;
        }

        public int getId() {
            return this.id;
        }

        public String getImpurl() {
            return this.impurl;
        }

        public int getIs_exclusive() {
            return this.is_exclusive;
        }

        public int getIsbid() {
            return this.isbid;
        }

        public String getLurl() {
            return this.lurl;
        }

        public int getNbr() {
            return this.nbr;
        }

        public String getNurl() {
            return this.nurl;
        }

        public String getPayload() {
            return this.payload;
        }

        public double getPrice() {
            return this.price;
        }

        public float getPrice_cny() {
            return this.price_cny;
        }

        public String getSecondAspid() {
            return this.secondAspid;
        }

        public String getSecondPrice() {
            return this.secondPrice;
        }

        public long getStartTime() {
            return this.startTime;
        }

        public long getValidTime() {
            return this.validTime;
        }

        public boolean isWined() {
            return this.isWined;
        }

        public void setAdm(String r1) {
            this.adm = r1;
        }

        public void setBidId(String r1) {
            this.bidId = r1;
        }

        public void setExt(Ext r1) {
            this.ext = r1;
        }

        public void setHighPrice(String r1) {
            this.highPrice = r1;
        }

        public void setHighaspid(String r1) {
            this.highaspid = r1;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setImpurl(String r1) {
            this.impurl = r1;
        }

        public void setIs_exclusive(int r1) {
            this.is_exclusive = r1;
        }

        public void setIsbid(int r1) {
            this.isbid = r1;
        }

        public void setLurl(String r1) {
            this.lurl = r1;
        }

        public void setNbr(int r1) {
            this.nbr = r1;
        }

        public void setNurl(String r1) {
            this.nurl = r1;
        }

        public void setPayload(String r1) {
            this.payload = r1;
        }

        public void setPrice(double r1) {
            this.price = r1;
        }

        public void setPrice_cny(float r1) {
            this.price_cny = r1;
        }

        public void setSecondAspid(String r1) {
            this.secondAspid = r1;
        }

        public void setSecondPrice(String r1) {
            this.secondPrice = r1;
        }

        public void setStartTime(long r1) {
            this.startTime = r1;
        }

        public void setValidTime(long r1) {
            this.validTime = r1;
        }

        public void setWined(boolean r1) {
            this.isWined = r1;
        }
    }

    public BiddingResponse() {
    }

    public ArrayList<PayLoadInfo> getAdsourceplacements() {
        return this.adsourceplacements;
    }

    public ArrayList<BiddingWaterfall> getBiddingWaterfall() {
        return this.biddingWaterfall;
    }

    public String getBidid() {
        return this.bidid;
    }

    public ArrayList<PayLoadInfo> getC2sadsourceplacements() {
        return this.c2sadsourceplacements;
    }

    public String getId() {
        return this.id;
    }

    public void setAdsourceplacements(ArrayList<PayLoadInfo> r1) {
        this.adsourceplacements = r1;
    }

    public void setBiddingWaterfall(ArrayList<BiddingWaterfall> r1) {
        this.biddingWaterfall = r1;
    }

    public void setBidid(String r1) {
        this.bidid = r1;
    }

    public void setC2sadsourceplacements(ArrayList<PayLoadInfo> r1) {
        this.c2sadsourceplacements = r1;
    }

    public void setId(String r1) {
        this.id = r1;
    }
}
