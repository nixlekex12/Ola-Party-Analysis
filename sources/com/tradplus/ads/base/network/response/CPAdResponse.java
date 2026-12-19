package com.tradplus.ads.base.network.response;

import android.text.TextUtils;
import com.tradplus.ads.common.util.LogUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CPAdResponse implements Serializable {
    private int ad_expire_time;
    private String ad_id;
    private String ad_name;
    private String ad_pkg_name;
    private int ad_size;
    private String button;
    private String campaign_id;
    private int click_confirm;
    private int click_mode;
    private List<String> click_track_url_list;
    private int click_type;
    private String click_url;
    private int close_button;
    private long creative_cache_size;
    private long creative_cache_time;
    private String deeplink_url;
    private String description;
    private List<EndCardBean> end_card;
    private String end_card_click_area;
    private int error_code;
    private String error_message;
    private String html_content;
    private String icon;
    private List<String> imp_track_url_list;
    private String ip;
    private String iso;
    private int material_type;
    private String preview_url;
    private int show_banner_time;
    private int show_close_time;
    private String title;
    private int video_click;
    private int video_mute;
    private String video_url;

    public static class EndCardBean implements Serializable {
        private String type;
        private String url;

        public EndCardBean() {
        }

        public String getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public void setType(String r1) {
            this.type = r1;
        }

        public void setUrl(String r1) {
            this.url = r1;
        }
    }

    public CPAdResponse() {
    }

    public int getAd_expire_time() {
        return this.ad_expire_time;
    }

    public String getAd_id() {
        return this.ad_id;
    }

    public String getAd_name() {
        return this.ad_name;
    }

    public String getAd_pkg_name() {
        return this.ad_pkg_name;
    }

    public int getAd_size() {
        return this.ad_size;
    }

    public String getButton() {
        return this.button;
    }

    public String getCampaign_id() {
        return this.campaign_id;
    }

    public int getClick_confirm() {
        return this.click_confirm;
    }

    public int getClick_mode() {
        return this.click_mode;
    }

    public List<String> getClick_track_url_list() {
        return this.click_track_url_list;
    }

    public int getClick_type() {
        return this.click_type;
    }

    public String getClick_url() {
        return this.click_url;
    }

    public int getClose_button() {
        return this.close_button;
    }

    public long getCreative_cache_size() {
        return this.creative_cache_size;
    }

    public long getCreative_cache_time() {
        return this.creative_cache_time;
    }

    public String getDeeplink_url() {
        return this.deeplink_url;
    }

    public String getDescription() {
        return this.description;
    }

    public List<EndCardBean> getEnd_card() {
        return this.end_card;
    }

    public String getEnd_card_click_area() {
        return this.end_card_click_area;
    }

    public int getError_code() {
        return this.error_code;
    }

    public String getError_message() {
        return this.error_message;
    }

    public String getHtml_content() {
        return this.html_content;
    }

    public String getIcon() {
        return this.icon;
    }

    public List<String> getImp_track_url_list() {
        return this.imp_track_url_list;
    }

    public String getIp() {
        return this.ip;
    }

    public String getIso() {
        return this.iso;
    }

    public String getKey() {
        return getCampaign_id() + getAd_id();
    }

    public int getMaterial_type() {
        return this.material_type;
    }

    public String getPreview_url() {
        return this.preview_url;
    }

    public int getShow_banner_time() {
        return this.show_banner_time;
    }

    public int getShow_close_time() {
        return this.show_close_time;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> getUrlList() {
        ArrayList r0 = new ArrayList();
        LogUtil.ownShow("----end_card = " + this.end_card);
        int r2 = 0;
        if (this.end_card == null) goto L13;
        LogUtil.ownShow("----end_cardsize = " + this.end_card.size());
    L6:
        if (r2 >= this.end_card.size()) goto L11;
        EndCardBean r1 = this.end_card.get(r2);
        LogUtil.ownShow("----end_cardgetUrl = " + r1.getUrl());
        if (TextUtils.isEmpty(r1.getUrl()) == true) goto L10;
        r0.add(r1.getUrl());
    L10:
        r2 = r2 + 1;
        goto L6
    L11:
        r2 = 1;
    L13:
        if (TextUtils.isEmpty(this.icon) == true) goto L15;
        r0.add(this.icon);
    L15:
        LogUtil.ownShow("----video_url = " + this.video_url);
        if (TextUtils.isEmpty(this.video_url) == true) goto L18;
        r0.add(this.video_url);
    L18:
        if (r2 == 0) goto L20;
        return r0;
    L20:
        return null;
    }

    public int getVideo_click() {
        return this.video_click;
    }

    public int getVideo_mute() {
        return this.video_mute;
    }

    public String getVideo_url() {
        return this.video_url;
    }

    public boolean isEndCardUrl(String r4) {
        int r1 = 0;
    L4:
        if (r1 >= this.end_card.size()) goto L10;
        if (TextUtils.equals(r4, this.end_card.get(r1).getUrl()) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public boolean isIconUrl(String r2) {
        if (TextUtils.equals(r2, this.icon) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isVideoUrl(String r2) {
        if (TextUtils.equals(r2, this.video_url) == false) goto L6;
        return true;
    L6:
        return false;
    }

    public void setAd_expire_time(int r1) {
        this.ad_expire_time = r1;
    }

    public void setAd_id(String r1) {
        this.ad_id = r1;
    }

    public void setAd_name(String r1) {
        this.ad_name = r1;
    }

    public void setAd_pkg_name(String r1) {
        this.ad_pkg_name = r1;
    }

    public void setAd_size(int r1) {
        this.ad_size = r1;
    }

    public void setButton(String r1) {
        this.button = r1;
    }

    public void setCampaign_id(String r1) {
        this.campaign_id = r1;
    }

    public void setClick_confirm(int r1) {
        this.click_confirm = r1;
    }

    public void setClick_mode(int r1) {
        this.click_mode = r1;
    }

    public void setClick_track_url_list(ArrayList<String> r1) {
        this.click_track_url_list = r1;
    }

    public void setClick_type(int r1) {
        this.click_type = r1;
    }

    public void setClick_url(String r1) {
        this.click_url = r1;
    }

    public void setClose_button(int r1) {
        this.close_button = r1;
    }

    public void setCreative_cache_size(long r1) {
        this.creative_cache_size = r1;
    }

    public void setCreative_cache_time(long r1) {
        this.creative_cache_time = r1;
    }

    public void setDeeplink_url(String r1) {
        this.deeplink_url = r1;
    }

    public void setDescription(String r1) {
        this.description = r1;
    }

    public void setEnd_card(ArrayList<EndCardBean> r1) {
        this.end_card = r1;
    }

    public void setEnd_card_click_area(String r1) {
        this.end_card_click_area = r1;
    }

    public void setError_code(int r1) {
        this.error_code = r1;
    }

    public void setError_message(String r1) {
        this.error_message = r1;
    }

    public void setHtml_content(String r1) {
        this.html_content = r1;
    }

    public void setIcon(String r1) {
        this.icon = r1;
    }

    public void setImp_track_url_list(ArrayList<String> r1) {
        this.imp_track_url_list = r1;
    }

    public void setIp(String r1) {
        this.ip = r1;
    }

    public void setIso(String r1) {
        this.iso = r1;
    }

    public void setMaterial_type(int r1) {
        this.material_type = r1;
    }

    public void setPreview_url(String r1) {
        this.preview_url = r1;
    }

    public void setShow_banner_time(int r1) {
        this.show_banner_time = r1;
    }

    public void setShow_close_time(int r1) {
        this.show_close_time = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }

    public void setVideo_click(int r1) {
        this.video_click = r1;
    }

    public void setVideo_mute(int r1) {
        this.video_mute = r1;
    }

    public void setVideo_url(String r1) {
        this.video_url = r1;
    }
}
