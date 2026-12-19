package com.tp.adx.sdk.bean;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TPNativeInfo {
    private ArrayList<Asset> assets;
    private ArrayList<EventTracker> eventTrackers;
    private ArrayList<String> imptrackers;
    private Link link;
    private String privacy;
    private String ver;

    public static class Asset {
        private Data data;
        private int id;
        private Img img;
        private Link link;
        private int required;
        private Title title;
        private VideoAd video;

        public static class Data {
            private int len;
            private int type;
            private String value;

            public Data() {
            }

            public int getLen() {
                return this.len;
            }

            public int getType() {
                return this.type;
            }

            public String getValue() {
                return this.value;
            }

            public void setLen(int r1) {
                this.len = r1;
            }

            public void setType(int r1) {
                this.type = r1;
            }

            public void setValue(String r1) {
                this.value = r1;
            }
        }

        public static class Img {
            private int h;
            private int type;
            private String url;
            private int w;

            public Img() {
            }

            public int getH() {
                return this.h;
            }

            public int getType() {
                return this.type;
            }

            public String getUrl() {
                return this.url;
            }

            public int getW() {
                return this.w;
            }

            public void setH(int r1) {
                this.h = r1;
            }

            public void setType(int r1) {
                this.type = r1;
            }

            public void setUrl(String r1) {
                this.url = r1;
            }

            public void setW(int r1) {
                this.w = r1;
            }
        }

        public static class Link {
            private ArrayList<String> clicktrackers;
            private String fallback;
            private String url;

            public Link() {
            }

            public ArrayList<String> getClicktrackers() {
                return this.clicktrackers;
            }

            public String getFallback() {
                return this.fallback;
            }

            public String getUrl() {
                return this.url;
            }

            public void setClicktrackers(ArrayList<String> r1) {
                this.clicktrackers = r1;
            }

            public void setFallback(String r1) {
                this.fallback = r1;
            }

            public void setUrl(String r1) {
                this.url = r1;
            }
        }

        public static class Title {
            private int len;
            private String text;

            public Title() {
            }

            public int getLen() {
                return this.len;
            }

            public String getText() {
                return this.text;
            }

            public void setLen(int r1) {
                this.len = r1;
            }

            public void setText(String r1) {
                this.text = r1;
            }
        }

        public static class VideoAd {
            private String vasttag;

            public VideoAd() {
            }

            public String getVasttag() {
                return this.vasttag;
            }

            public void setVasttag(String r1) {
                this.vasttag = r1;
            }
        }

        public Asset() {
        }

        public Data getData() {
            return this.data;
        }

        public int getId() {
            return this.id;
        }

        public Img getImg() {
            return this.img;
        }

        public Link getLink() {
            return this.link;
        }

        public int getRequired() {
            return this.required;
        }

        public Title getTitle() {
            return this.title;
        }

        public VideoAd getVideo() {
            return this.video;
        }

        public void setData(Data r1) {
            this.data = r1;
        }

        public void setId(int r1) {
            this.id = r1;
        }

        public void setImg(Img r1) {
            this.img = r1;
        }

        public void setLink(Link r1) {
            this.link = r1;
        }

        public void setRequired(int r1) {
            this.required = r1;
        }

        public void setTitle(Title r1) {
            this.title = r1;
        }

        public void setVideo(VideoAd r1) {
            this.video = r1;
        }
    }

    public static class EventTracker {
        private String customdata;
        private int event;
        private Ext ext;
        private int method;
        private String url;

        public static class Ext {
            private String vendorkey;
            private String verification_parameters;

            public Ext() {
            }

            public String getVendorkey() {
                return this.vendorkey;
            }

            public String getVerification_parameters() {
                return this.verification_parameters;
            }

            public void setVendorkey(String r1) {
                this.vendorkey = r1;
            }

            public void setVerification_parameters(String r1) {
                this.verification_parameters = r1;
            }
        }

        public EventTracker() {
        }

        public String getCustomdata() {
            return this.customdata;
        }

        public int getEvent() {
            return this.event;
        }

        public Ext getExt() {
            return this.ext;
        }

        public int getMethod() {
            return this.method;
        }

        public String getUrl() {
            return this.url;
        }

        public void setCustomdata(String r1) {
            this.customdata = r1;
        }

        public void setEvent(int r1) {
            this.event = r1;
        }

        public void setExt(Ext r1) {
            this.ext = r1;
        }

        public void setMethod(int r1) {
            this.method = r1;
        }

        public void setUrl(String r1) {
            this.url = r1;
        }
    }

    public static class Link {
        private ArrayList<String> clicktrackers;
        private String fallback;
        private String url;

        public Link() {
        }

        public ArrayList<String> getClicktrackers() {
            return this.clicktrackers;
        }

        public String getFallback() {
            return this.fallback;
        }

        public String getUrl() {
            return this.url;
        }

        public void setClicktrackers(ArrayList<String> r1) {
            this.clicktrackers = r1;
        }

        public void setFallback(String r1) {
            this.fallback = r1;
        }

        public void setUrl(String r1) {
            this.url = r1;
        }
    }

    public TPNativeInfo() {
    }

    public ArrayList<Asset> getAssets() {
        return this.assets;
    }

    public ArrayList<EventTracker> getEventTrackers() {
        return this.eventTrackers;
    }

    public ArrayList<String> getImptrackers() {
        return this.imptrackers;
    }

    public Link getLink() {
        return this.link;
    }

    public String getPrivacy() {
        return this.privacy;
    }

    public String getVer() {
        return this.ver;
    }

    public void setAssets(ArrayList<Asset> r1) {
        this.assets = r1;
    }

    public void setEventTrackers(ArrayList<EventTracker> r1) {
        this.eventTrackers = r1;
    }

    public void setImptrackers(ArrayList<String> r1) {
        this.imptrackers = r1;
    }

    public void setLink(Link r1) {
        this.link = r1;
    }

    public void setPrivacy(String r1) {
        this.privacy = r1;
    }

    public void setVer(String r1) {
        this.ver = r1;
    }
}
