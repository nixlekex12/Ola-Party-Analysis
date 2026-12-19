package com.tp.adx.sdk.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TPPayloadInfo implements Serializable {
    private String bidid;
    private String cur;
    private String customdata;
    private Ext ext;
    private String id;
    private int nbr;
    private ArrayList<SeatBid> seatbid;

    public static class Ext implements Serializable {
        private AutoRedirect auto_redirect;
        private CnSplashConfig cn_splash_config;
        private EffectiveDisplay effective_display;
        private AppRenderStye render_style;
        private Tp tp;

        public static class AppRenderStye implements Serializable {
            private String countdown_color;
            private int countdown_style;
            private int endcard2_close_time;
            private String endcard2_icon_url;
            private ArrayList<String> endcard2_screenshots;
            private int endcard2_show_app;
            private String endcard2_title;
            private int endcard_close_time;
            private int is_endcard2;
            private int skip_btn_ratio;
            private int template_render_type;
            private int video_click_area;
            private int video_skip_time;

            public AppRenderStye() {
            }

            public String getCountdown_color() {
                return this.countdown_color;
            }

            public int getCountdown_style() {
                return this.countdown_style;
            }

            public int getEndcard2_close_time() {
                return this.endcard2_close_time;
            }

            public String getEndcard2_icon_url() {
                return this.endcard2_icon_url;
            }

            public ArrayList<String> getEndcard2_screenshots() {
                return this.endcard2_screenshots;
            }

            public int getEndcard2_show_app() {
                return this.endcard2_show_app;
            }

            public String getEndcard2_title() {
                return this.endcard2_title;
            }

            public int getEndcard_close_time() {
                return this.endcard_close_time;
            }

            public int getIs_endcard2() {
                return this.is_endcard2;
            }

            public int getSkip_btn_ratio() {
                return this.skip_btn_ratio;
            }

            public int getTemplate_render_type() {
                return this.template_render_type;
            }

            public int getVideo_click_area() {
                return this.video_click_area;
            }

            public int getVideo_skip_time() {
                return this.video_skip_time;
            }

            public void setCountdown_color(String r1) {
                this.countdown_color = r1;
            }

            public void setCountdown_style(int r1) {
                this.countdown_style = r1;
            }

            public void setEndcard2_close_time(int r1) {
                this.endcard2_close_time = r1;
            }

            public void setEndcard2_icon_url(String r1) {
                this.endcard2_icon_url = r1;
            }

            public void setEndcard2_screenshots(ArrayList<String> r1) {
                this.endcard2_screenshots = r1;
            }

            public void setEndcard2_show_app(int r1) {
                this.endcard2_show_app = r1;
            }

            public void setEndcard2_title(String r1) {
                this.endcard2_title = r1;
            }

            public void setEndcard_close_time(int r1) {
                this.endcard_close_time = r1;
            }

            public void setIs_endcard2(int r1) {
                this.is_endcard2 = r1;
            }

            public void setSkip_btn_ratio(int r1) {
                this.skip_btn_ratio = r1;
            }

            public void setTemplate_render_type(int r1) {
                this.template_render_type = r1;
            }

            public void setVideo_click_area(int r1) {
                this.video_click_area = r1;
            }

            public void setVideo_skip_time(int r1) {
                this.video_skip_time = r1;
            }
        }

        public static class AutoRedirect implements Serializable {
            private int filter_ratio;

            public AutoRedirect() {
            }

            public int getFilter_ratio() {
                return this.filter_ratio;
            }

            public void setFilter_ratio(int r1) {
                this.filter_ratio = r1;
            }
        }

        public static class CnSplashConfig implements Serializable {
            private int click_area;
            private int click_type;
            private int skip_time;
            private int slide_up_distance;
            private int sway_type;

            public CnSplashConfig() {
            }

            public int getClick_area() {
                return this.click_area;
            }

            public int getClick_type() {
                return this.click_type;
            }

            public int getSkip_time() {
                return this.skip_time;
            }

            public int getSlide_up_distance() {
                return this.slide_up_distance;
            }

            public int getSway_type() {
                return this.sway_type;
            }

            public void setClick_area(int r1) {
                this.click_area = r1;
            }

            public void setClick_type(int r1) {
                this.click_type = r1;
            }

            public void setSkip_time(int r1) {
                this.skip_time = r1;
            }

            public void setSlide_up_distance(int r1) {
                this.slide_up_distance = r1;
            }

            public void setSway_type(int r1) {
                this.sway_type = r1;
            }
        }

        public static class EffectiveDisplay implements Serializable {
            private boolean check_visible;
            private int min_area_ratio;
            private int min_duration;

            public EffectiveDisplay() {
            }

            public int getMin_area_ratio() {
                return this.min_area_ratio;
            }

            public int getMin_duration() {
                return this.min_duration;
            }

            public boolean isCheck_visible() {
                return this.check_visible;
            }

            public void setCheck_visible(boolean r1) {
                this.check_visible = r1;
            }

            public void setMin_area_ratio(int r1) {
                this.min_area_ratio = r1;
            }

            public void setMin_duration(int r1) {
                this.min_duration = r1;
            }
        }

        public static class Tp implements Serializable {
            private int adseat_id;
            private int app_id;
            private int asp_id;
            private int bucket_id;
            private int dsp_account_id;
            private int dsp_ad_type;
            private int segment_id;

            public Tp() {
            }

            public int getAdseat_id() {
                return this.adseat_id;
            }

            public int getApp_id() {
                return this.app_id;
            }

            public int getAsp_id() {
                return this.asp_id;
            }

            public int getBucket_id() {
                return this.bucket_id;
            }

            public int getDsp_account_id() {
                return this.dsp_account_id;
            }

            public int getDsp_ad_type() {
                return this.dsp_ad_type;
            }

            public int getSegment_id() {
                return this.segment_id;
            }

            public void setAdseat_id(int r1) {
                this.adseat_id = r1;
            }

            public void setApp_id(int r1) {
                this.app_id = r1;
            }

            public void setAsp_id(int r1) {
                this.asp_id = r1;
            }

            public void setBucket_id(int r1) {
                this.bucket_id = r1;
            }

            public void setDsp_account_id(int r1) {
                this.dsp_account_id = r1;
            }

            public void setDsp_ad_type(int r1) {
                this.dsp_ad_type = r1;
            }

            public void setSegment_id(int r1) {
                this.segment_id = r1;
            }
        }

        public Ext() {
        }

        public AutoRedirect getAuto_redirect() {
            return this.auto_redirect;
        }

        public CnSplashConfig getCn_splash_config() {
            return this.cn_splash_config;
        }

        public EffectiveDisplay getEffective_display() {
            return this.effective_display;
        }

        public AppRenderStye getRender_style() {
            return this.render_style;
        }

        public Tp getTp() {
            return this.tp;
        }

        public void setAuto_redirect(AutoRedirect r1) {
            this.auto_redirect = r1;
        }

        public void setCn_splash_config(CnSplashConfig r1) {
            this.cn_splash_config = r1;
        }

        public void setEffective_display(EffectiveDisplay r1) {
            this.effective_display = r1;
        }

        public void setRender_style(AppRenderStye r1) {
            this.render_style = r1;
        }

        public void setTp(Tp r1) {
            this.tp = r1;
        }
    }

    public static class SeatBid implements Serializable {
        private ArrayList<Bid> bid;
        private BidCn bidcn;
        private int group;
        private int iscn;
        private String seat;

        public static class Bid implements Serializable {
            private String adid;
            private String adm;
            private ArrayList<String> adomain;
            private int api;
            private ArrayList<Integer> attr;
            private String bundle;
            private String burl;
            private ArrayList<String> cat;
            private String cid;
            private String crid;
            private String dealid;
            private long endTime;
            private int exp;
            private Ext ext;
            private int h;
            private int hratio;
            private String id;
            private String impid;
            private String iurl;
            private String lurl;
            private String nurl;
            private float price;
            private int protocol;
            private int qagmediarating;
            private int w;
            private int wratio;

            public static class Ext implements Serializable {
                private ArrayList<String> burl;
                private ArrayList<String> clkurl;
                private ArrayList<String> impurl;
                private ArrayList<String> lurl;
                private ArrayList<String> nurl;

                public Ext() {
                    this.nurl = new ArrayList();
                    this.lurl = new ArrayList();
                    this.impurl = new ArrayList();
                    this.burl = new ArrayList();
                    this.clkurl = new ArrayList();
                }

                public ArrayList<String> getBurl() {
                    return this.burl;
                }

                public ArrayList<String> getClkurl() {
                    return this.clkurl;
                }

                public ArrayList<String> getImpurl() {
                    return this.impurl;
                }

                public ArrayList<String> getLurl() {
                    return this.lurl;
                }

                public ArrayList<String> getNurl() {
                    return this.nurl;
                }

                public void setBurl(ArrayList<String> r1) {
                    if (r1 == null) goto L5;
                    this.burl = r1;
                    return;
                }

                public void setClkurl(ArrayList<String> r1) {
                    if (r1 == null) goto L5;
                    this.clkurl = r1;
                    return;
                }

                public void setImpurl(ArrayList<String> r1) {
                    if (r1 == null) goto L5;
                    this.impurl = r1;
                    return;
                }

                public void setLurl(ArrayList<String> r1) {
                    if (r1 == null) goto L5;
                    this.lurl = r1;
                    return;
                }

                public void setNurl(ArrayList<String> r1) {
                    if (r1 == null) goto L5;
                    this.nurl = r1;
                    return;
                }
            }

            public Bid() {
            }

            public String getAdid() {
                return this.adid;
            }

            public String getAdm() {
                return this.adm;
            }

            public ArrayList<String> getAdomain() {
                return this.adomain;
            }

            public int getApi() {
                return this.api;
            }

            public ArrayList<Integer> getAttr() {
                return this.attr;
            }

            public String getBundle() {
                return this.bundle;
            }

            public String getBurl() {
                return this.burl;
            }

            public ArrayList<String> getCat() {
                return this.cat;
            }

            public String getCid() {
                return this.cid;
            }

            public String getCrid() {
                return this.crid;
            }

            public String getDealid() {
                return this.dealid;
            }

            public long getEndTime() {
                return this.endTime;
            }

            public int getExp() {
                return this.exp;
            }

            public Ext getExt() {
                return this.ext;
            }

            public int getH() {
                return this.h;
            }

            public int getHratio() {
                return this.hratio;
            }

            public String getId() {
                return this.id;
            }

            public String getImpid() {
                return this.impid;
            }

            public String getIurl() {
                return this.iurl;
            }

            public String getLurl() {
                return this.lurl;
            }

            public String getNurl() {
                return this.nurl;
            }

            public float getPrice() {
                return this.price;
            }

            public int getProtocol() {
                return this.protocol;
            }

            public int getQagmediarating() {
                return this.qagmediarating;
            }

            public int getW() {
                return this.w;
            }

            public int getWratio() {
                return this.wratio;
            }

            public void setAdid(String r1) {
                this.adid = r1;
            }

            public void setAdm(String r1) {
                this.adm = r1;
            }

            public void setAdomain(ArrayList<String> r1) {
                this.adomain = r1;
            }

            public void setApi(int r1) {
                this.api = r1;
            }

            public void setAttr(ArrayList<Integer> r1) {
                this.attr = r1;
            }

            public void setBundle(String r1) {
                this.bundle = r1;
            }

            public void setBurl(String r1) {
                this.burl = r1;
            }

            public void setCat(ArrayList<String> r1) {
                this.cat = r1;
            }

            public void setCid(String r1) {
                this.cid = r1;
            }

            public void setCrid(String r1) {
                this.crid = r1;
            }

            public void setDealid(String r1) {
                this.dealid = r1;
            }

            public void setEndTime(long r1) {
                this.endTime = r1;
            }

            public void setExp(int r1) {
                this.exp = r1;
            }

            public void setExt(Ext r1) {
                this.ext = r1;
            }

            public void setH(int r1) {
                this.h = r1;
            }

            public void setHratio(int r1) {
                this.hratio = r1;
            }

            public void setId(String r1) {
                this.id = r1;
            }

            public void setImpid(String r1) {
                this.impid = r1;
            }

            public void setIurl(String r1) {
                this.iurl = r1;
            }

            public void setLurl(String r1) {
                this.lurl = r1;
            }

            public void setNurl(String r1) {
                this.nurl = r1;
            }

            public void setPrice(float r1) {
                this.price = r1;
            }

            public void setProtocol(int r1) {
                this.protocol = r1;
            }

            public void setQagmediarating(int r1) {
                this.qagmediarating = r1;
            }

            public void setW(int r1) {
                this.w = r1;
            }

            public void setWratio(int r1) {
                this.wratio = r1;
            }
        }

        public static class BidCn implements Serializable {
            private Action action;
            private Ad ad;
            private String adid;
            private String cid;
            private Downloadapp downloadapp;
            private String dsp_name;
            private int interact_type;
            private double price;
            private double price_cny;
            private float price_cny_cent;
            private Tracking tracking;

            public static class Action implements Serializable {
                private String app_download_url;
                private String deeplink_url;
                private String landingpage_url;
                private String market_url;
                private int op_mode;
                private String op_slogan;
                private String quick_app_url;
                private String store_id;
                private String universal_link;
                private String wxoid;
                private String wxp;

                public Action() {
                }

                public String getApp_download_url() {
                    return this.app_download_url;
                }

                public String getDeeplink_url() {
                    return this.deeplink_url;
                }

                public String getLandingpage_url() {
                    return this.landingpage_url;
                }

                public String getMarket_url() {
                    return this.market_url;
                }

                public int getOp_mode() {
                    return this.op_mode;
                }

                public String getOp_slogan() {
                    return this.op_slogan;
                }

                public String getQuick_app_url() {
                    return this.quick_app_url;
                }

                public String getStore_id() {
                    return this.store_id;
                }

                public String getUniversal_link() {
                    return this.universal_link;
                }

                public String getWxoid() {
                    return this.wxoid;
                }

                public String getWxp() {
                    return this.wxp;
                }

                public void setApp_download_url(String r1) {
                    this.app_download_url = r1;
                }

                public void setDeeplink_url(String r1) {
                    this.deeplink_url = r1;
                }

                public void setLandingpage_url(String r1) {
                    this.landingpage_url = r1;
                }

                public void setMarket_url(String r1) {
                    this.market_url = r1;
                }

                public void setOp_mode(int r1) {
                    this.op_mode = r1;
                }

                public void setOp_slogan(String r1) {
                    this.op_slogan = r1;
                }

                public void setQuick_app_url(String r1) {
                    this.quick_app_url = r1;
                }

                public void setStore_id(String r1) {
                    this.store_id = r1;
                }

                public void setUniversal_link(String r1) {
                    this.universal_link = r1;
                }

                public void setWxoid(String r1) {
                    this.wxoid = r1;
                }

                public void setWxp(String r1) {
                    this.wxp = r1;
                }
            }

            public static class Ad implements Serializable {
                private int add_logo;
                private int adtype;
                private String cta;
                private String desc;
                private String from;
                private Html html;
                private Images icon;
                private List<Images> images;
                private Images logo;
                private String title;
                private Video video;

                public static class Html implements Serializable {
                    private String content;
                    private String url;

                    public Html() {
                    }

                    public String getContent() {
                        return this.content;
                    }

                    public String getUrl() {
                        return this.url;
                    }

                    public void setContent(String r1) {
                        this.content = r1;
                    }

                    public void setUrl(String r1) {
                        this.url = r1;
                    }
                }

                public static class Images implements Serializable {
                    private int h;
                    private String url;
                    private int w;

                    public Images() {
                    }

                    public int getH() {
                        return this.h;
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

                    public void setUrl(String r1) {
                        this.url = r1;
                    }

                    public void setW(int r1) {
                        this.w = r1;
                    }
                }

                public static class Video implements Serializable {
                    private String cover;
                    private int cover_h;
                    private int cover_w;
                    private int duration;
                    private String endcover;
                    private String endpage_html;
                    private int file_size;
                    private int h;
                    private String url;
                    private int w;

                    public Video() {
                    }

                    public String getCover() {
                        return this.cover;
                    }

                    public int getCover_h() {
                        return this.cover_h;
                    }

                    public int getCover_w() {
                        return this.cover_w;
                    }

                    public int getDuration() {
                        return this.duration;
                    }

                    public String getEndcover() {
                        return this.endcover;
                    }

                    public String getEndpage_html() {
                        return this.endpage_html;
                    }

                    public int getFile_size() {
                        return this.file_size;
                    }

                    public int getH() {
                        return this.h;
                    }

                    public String getUrl() {
                        return this.url;
                    }

                    public int getW() {
                        return this.w;
                    }

                    public void setCover(String r1) {
                        this.cover = r1;
                    }

                    public void setCover_h(int r1) {
                        this.cover_h = r1;
                    }

                    public void setCover_w(int r1) {
                        this.cover_w = r1;
                    }

                    public void setDuration(int r1) {
                        this.duration = r1;
                    }

                    public void setEndcover(String r1) {
                        this.endcover = r1;
                    }

                    public void setEndpage_html(String r1) {
                        this.endpage_html = r1;
                    }

                    public void setFile_size(int r1) {
                        this.file_size = r1;
                    }

                    public void setH(int r1) {
                        this.h = r1;
                    }

                    public void setUrl(String r1) {
                        this.url = r1;
                    }

                    public void setW(int r1) {
                        this.w = r1;
                    }
                }

                public Ad() {
                }

                public int getAdd_logo() {
                    return this.add_logo;
                }

                public int getAdtype() {
                    return this.adtype;
                }

                public String getCta() {
                    return this.cta;
                }

                public String getDesc() {
                    return this.desc;
                }

                public String getFrom() {
                    return this.from;
                }

                public Html getHtml() {
                    return this.html;
                }

                public Images getIcon() {
                    return this.icon;
                }

                public List<Images> getImages() {
                    return this.images;
                }

                public Images getLogo() {
                    return this.logo;
                }

                public String getTitle() {
                    return this.title;
                }

                public Video getVideo() {
                    return this.video;
                }

                public void setAdd_logo(int r1) {
                    this.add_logo = r1;
                }

                public void setAdtype(int r1) {
                    this.adtype = r1;
                }

                public void setCta(String r1) {
                    this.cta = r1;
                }

                public void setDesc(String r1) {
                    this.desc = r1;
                }

                public void setFrom(String r1) {
                    this.from = r1;
                }

                public void setHtml(Html r1) {
                    this.html = r1;
                }

                public void setIcon(Images r1) {
                    this.icon = r1;
                }

                public void setImages(List<Images> r1) {
                    this.images = r1;
                }

                public void setLogo(Images r1) {
                    this.logo = r1;
                }

                public void setTitle(String r1) {
                    this.title = r1;
                }

                public void setVideo(Video r1) {
                    this.video = r1;
                }
            }

            public static class Downloadapp implements Serializable {
                private String advertiser_name;
                private String app_icon;
                private String app_intro;
                private String app_name;
                private String app_privacy;
                private String app_version;
                private String package_name;
                private int package_size_bytes;
                private String permissions_url;
                private String privacy_agreement;

                public Downloadapp() {
                }

                public String getAdvertiser_name() {
                    return this.advertiser_name;
                }

                public String getApp_icon() {
                    return this.app_icon;
                }

                public String getApp_intro() {
                    return this.app_intro;
                }

                public String getApp_name() {
                    return this.app_name;
                }

                public String getApp_privacy() {
                    return this.app_privacy;
                }

                public String getApp_version() {
                    return this.app_version;
                }

                public String getPackage_name() {
                    return this.package_name;
                }

                public int getPackage_size_bytes() {
                    return this.package_size_bytes;
                }

                public String getPermissions_url() {
                    return this.permissions_url;
                }

                public String getPrivacy_agreement() {
                    return this.privacy_agreement;
                }

                public void setAdvertiser_name(String r1) {
                    this.advertiser_name = r1;
                }

                public void setApp_icon(String r1) {
                    this.app_icon = r1;
                }

                public void setApp_intro(String r1) {
                    this.app_intro = r1;
                }

                public void setApp_name(String r1) {
                    this.app_name = r1;
                }

                public void setApp_privacy(String r1) {
                    this.app_privacy = r1;
                }

                public void setApp_version(String r1) {
                    this.app_version = r1;
                }

                public void setPackage_name(String r1) {
                    this.package_name = r1;
                }

                public void setPackage_size_bytes(int r1) {
                    this.package_size_bytes = r1;
                }

                public void setPermissions_url(String r1) {
                    this.permissions_url = r1;
                }

                public void setPrivacy_agreement(String r1) {
                    this.privacy_agreement = r1;
                }
            }

            public static class Tracking implements Serializable {
                private List<String> clkurl;
                private Em em;
                private List<String> impurl;
                private List<String> lurl;
                private List<String> nurl;

                public static class Em implements Serializable {
                    private List<String> app_invoke_success;
                    private List<String> deeplink_attempt;
                    private List<String> download_finish;
                    private List<String> download_start;
                    private List<String> install_finish;
                    private List<String> install_start;
                    private List<String> video_one_half;
                    private List<String> video_one_quarter;
                    private List<String> video_over;
                    private List<String> video_play;
                    private List<String> video_three_quarter;
                    private List<String> wx_invoke_attempt;
                    private List<String> wx_invoke_success;

                    public Em() {
                    }

                    public List<String> getApp_invoke_success() {
                        return this.app_invoke_success;
                    }

                    public List<String> getDeeplink_attempt() {
                        return this.deeplink_attempt;
                    }

                    public List<String> getDownload_finish() {
                        return this.download_finish;
                    }

                    public List<String> getDownload_start() {
                        return this.download_start;
                    }

                    public List<String> getInstall_finish() {
                        return this.install_finish;
                    }

                    public List<String> getInstall_start() {
                        return this.install_start;
                    }

                    public List<String> getVideo_one_half() {
                        return this.video_one_half;
                    }

                    public List<String> getVideo_one_quarter() {
                        return this.video_one_quarter;
                    }

                    public List<String> getVideo_over() {
                        return this.video_over;
                    }

                    public List<String> getVideo_play() {
                        return this.video_play;
                    }

                    public List<String> getVideo_three_quarter() {
                        return this.video_three_quarter;
                    }

                    public List<String> getWx_invoke_attempt() {
                        return this.wx_invoke_attempt;
                    }

                    public List<String> getWx_invoke_success() {
                        return this.wx_invoke_success;
                    }

                    public void setApp_invoke_success(List<String> r1) {
                        this.app_invoke_success = r1;
                    }

                    public void setDeeplink_attempt(List<String> r1) {
                        this.deeplink_attempt = r1;
                    }

                    public void setDownload_finish(List<String> r1) {
                        this.download_finish = r1;
                    }

                    public void setDownload_start(List<String> r1) {
                        this.download_start = r1;
                    }

                    public void setInstall_finish(List<String> r1) {
                        this.install_finish = r1;
                    }

                    public void setInstall_start(List<String> r1) {
                        this.install_start = r1;
                    }

                    public void setVideo_one_half(List<String> r1) {
                        this.video_one_half = r1;
                    }

                    public void setVideo_one_quarter(List<String> r1) {
                        this.video_one_quarter = r1;
                    }

                    public void setVideo_over(List<String> r1) {
                        this.video_over = r1;
                    }

                    public void setVideo_play(List<String> r1) {
                        this.video_play = r1;
                    }

                    public void setVideo_three_quarter(List<String> r1) {
                        this.video_three_quarter = r1;
                    }

                    public void setWx_invoke_attempt(List<String> r1) {
                        this.wx_invoke_attempt = r1;
                    }

                    public void setWx_invoke_success(List<String> r1) {
                        this.wx_invoke_success = r1;
                    }
                }

                public Tracking() {
                }

                public List<String> getClkurl() {
                    return this.clkurl;
                }

                public Em getEm() {
                    return this.em;
                }

                public List<String> getImpurl() {
                    return this.impurl;
                }

                public List<String> getLurl() {
                    return this.lurl;
                }

                public List<String> getNurl() {
                    return this.nurl;
                }

                public void setClkurl(List<String> r1) {
                    this.clkurl = r1;
                }

                public void setEm(Em r1) {
                    this.em = r1;
                }

                public void setImpurl(List<String> r1) {
                    this.impurl = r1;
                }

                public void setLurl(List<String> r1) {
                    this.lurl = r1;
                }

                public void setNurl(List<String> r1) {
                    this.nurl = r1;
                }
            }

            public BidCn() {
            }

            public Action getAction() {
                return this.action;
            }

            public Ad getAd() {
                return this.ad;
            }

            public String getAdid() {
                return this.adid;
            }

            public String getCid() {
                return this.cid;
            }

            public Downloadapp getDownloadapp() {
                return this.downloadapp;
            }

            public String getDsp_name() {
                return this.dsp_name;
            }

            public int getInteract_type() {
                return this.interact_type;
            }

            public double getPrice() {
                return this.price;
            }

            public double getPrice_cny() {
                return this.price_cny;
            }

            public float getPrice_cny_cent() {
                return this.price_cny_cent;
            }

            public Tracking getTracking() {
                return this.tracking;
            }

            public void setAction(Action r1) {
                this.action = r1;
            }

            public void setAd(Ad r1) {
                this.ad = r1;
            }

            public void setAdid(String r1) {
                this.adid = r1;
            }

            public void setCid(String r1) {
                this.cid = r1;
            }

            public void setDownloadapp(Downloadapp r1) {
                this.downloadapp = r1;
            }

            public void setDsp_name(String r1) {
                this.dsp_name = r1;
            }

            public void setInteract_type(int r1) {
                this.interact_type = r1;
            }

            public void setPrice(double r1) {
                this.price = r1;
            }

            public void setPrice_cny(double r1) {
                this.price_cny = r1;
            }

            public void setPrice_cny_cent(float r1) {
                this.price_cny_cent = r1;
            }

            public void setTracking(Tracking r1) {
                this.tracking = r1;
            }
        }

        public SeatBid() {
        }

        public ArrayList<Bid> getBid() {
            return this.bid;
        }

        public BidCn getBidcn() {
            return this.bidcn;
        }

        public int getGroup() {
            return this.group;
        }

        public int getIscn() {
            return this.iscn;
        }

        public String getSeat() {
            return this.seat;
        }

        public void setBid(ArrayList<Bid> r1) {
            this.bid = r1;
        }

        public void setBidcn(BidCn r1) {
            this.bidcn = r1;
        }

        public void setGroup(int r1) {
            this.group = r1;
        }

        public void setIscn(int r1) {
            this.iscn = r1;
        }

        public void setSeat(String r1) {
            this.seat = r1;
        }
    }

    public TPPayloadInfo() {
    }

    public String getBidid() {
        return this.bidid;
    }

    public String getCur() {
        return this.cur;
    }

    public String getCustomdata() {
        return this.customdata;
    }

    public Ext getExt() {
        return this.ext;
    }

    public String getId() {
        return this.id;
    }

    public int getNbr() {
        return this.nbr;
    }

    public ArrayList<SeatBid> getSeatBid() {
        return this.seatbid;
    }

    public void setBidid(String r1) {
        this.bidid = r1;
    }

    public void setCur(String r1) {
        this.cur = r1;
    }

    public void setCustomdata(String r1) {
        this.customdata = r1;
    }

    public void setExt(Ext r1) {
        this.ext = r1;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public void setNbr(int r1) {
        this.nbr = r1;
    }

    public void setSeatBid(ArrayList<SeatBid> r1) {
        this.seatbid = r1;
    }
}
