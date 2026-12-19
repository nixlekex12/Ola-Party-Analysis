package com.yy.hiyo.channel.base.bean;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.base.utils.DontProguardClass;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.SourceType;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ThemeItemBean {

    @Nullable
    public Background background;
    private int dynamicType;
    private long expire;
    private boolean isPluginDefault;
    private boolean isSelected;
    private String newVideoMd5;
    private String newVideoUrl;
    private String preUrl;
    private String svgaUrl;
    private String tag;
    private int themeId;
    private String titleColor;
    private String url;
    private String videoMd5;
    private String videoUrl;
    private String webpAnimMd5;
    private String webpAnimUrl;

    public ThemeItemBean() {
    }

    public static ThemeItemBean getCpDefaultBg() {
        ThemeItemBean r0 = new ThemeItemBean();
        r0.setTitleColor("#321F77");
        r0.setDynamicType(2);
        r0.setPluginDefault(true);
        r0.setWebpAnimMd5("589895ea19d1f04553d06f9561cfda91");
        r0.setWebpAnimUrl("https://o-static.ihago.net/ikxd/589895ea19d1f04553d06f9561cfda91/20221019192614.webp?anim=1");
        r0.setVideoUrl("https://o-static.ihago.net/ikxd/777344d4fab9eddfa010546a459d3090/1-v-1-fang-mo-ren-bei-jing.mp4");
        r0.setUrl("https://o-static.ihago.net/ikxd/589895ea19d1f04553d06f9561cfda91/20221019192614.webp");
        r0.setPreUrl("https://o-static.ihago.net/ikxd/d2c8018f762f8f35cda1168707fcb21e/wei-biao-ti-1.png");
        return r0;
    }

    public static String getWebpAnimUrl(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L12:
        return r1;
    L5:
        if (r1.contains("anim=") == true) goto L12;
        if (r1.contains("?") == false) goto L11;
        StringBuilder r0 = new StringBuilder();
        r0.append(r1);
        String r2 = "&anim=1";
    L9:
        r0.append(r2);
        return r0.toString();
    L11:
        r0 = new StringBuilder();
        r0.append(r1);
        r2 = "?anim=1";
        goto L9
    }

    public static ThemeItemBean toThemeItemBean(Background r4) {
        if (r4 != null) goto L6;
        com.yy.base.logger.m.d("ThemeItemBean", "toThemeItemBean theme is null", new Object[0]);
        return null;
    L6:
        com.yy.base.logger.m.l("ThemeItemBean", "id:%s bg:", new Object[]{r4.id, r4.bg_url});
        ThemeItemBean r0 = new ThemeItemBean();
        r0.setTitleColor(r4.title_color);
        r0.setThemeId(r4.id.intValue());
        r0.setUrl(r4.bg_url);
        r0.setPreUrl(r4.preview_url);
        r0.setExpire(r4.expire.longValue());
        r0.setDynamicType(r4.dynamic_type.intValue());
        r0.setSvgaUrl(r4.svga_url);
        r0.setVideoUrl(r4.mp4_url);
        r0.setNewVideoUrl(r4.new_mp4_url);
        r0.setNewVideoMd5(r4.new_mp4_md5);
        r0.setVideoMd5(r4.mp4_md5);
        r0.setWebpAnimUrl(getWebpAnimUrl(r4.webp_url));
        r0.setWebpAnimMd5(r4.webp_md5);
        r0.background = r4;
        return r0;
    }

    public int getDynamicType() {
        return this.dynamicType;
    }

    public long getExpire() {
        return this.expire;
    }

    public String getNewVideoMd5() {
        return this.newVideoMd5;
    }

    public String getNewVideoUrl() {
        return this.newVideoUrl;
    }

    public String getPreUrl() {
        return this.preUrl;
    }

    public String getSvgaUrl() {
        return this.svgaUrl;
    }

    public String getTag() {
        return this.tag;
    }

    public int getThemeId() {
        return this.themeId;
    }

    public String getTitleColor() {
        if (TextUtils.isEmpty(this.titleColor) == false) goto L10;
        return "";
    L10:
        Color.parseColor(this.titleColor);     // Catch: Exception -> L8
        return this.titleColor;
    L8:
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "color parse fail%s", new Object[]{this.titleColor});
        return "";
    }

    public String getUrl() {
        return this.url;
    }

    public String getVideoMd5() {
        return this.videoMd5;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public String getWebpAnimMd5() {
        return this.webpAnimMd5;
    }

    public String getWebpAnimUrl() {
        return this.webpAnimUrl;
    }

    public boolean isDynamic() {
        if (this.dynamicType != SourceType.DynamicTypeMp4.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (this.dynamicType == SourceType.DynamicTypeSvga.getValue()) goto L8;
        return false;
    }

    public boolean isPluginDefault() {
        return this.isPluginDefault;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setDynamicType(int r1) {
        this.dynamicType = r1;
    }

    public void setExpire(long r1) {
        this.expire = r1;
    }

    public void setNewVideoMd5(String r1) {
        this.newVideoMd5 = r1;
    }

    public void setNewVideoUrl(String r1) {
        this.newVideoUrl = r1;
    }

    public void setPluginDefault(boolean r1) {
        this.isPluginDefault = r1;
    }

    public void setPreUrl(String r1) {
        this.preUrl = r1;
    }

    public void setSelected(boolean r1) {
        this.isSelected = r1;
    }

    public void setSvgaUrl(String r1) {
        this.svgaUrl = r1;
    }

    public void setTag(String r1) {
        this.tag = r1;
    }

    public void setThemeId(int r1) {
        this.themeId = r1;
    }

    public void setTitleColor(String r1) {
        this.titleColor = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }

    public void setVideoMd5(String r1) {
        this.videoMd5 = r1;
    }

    public void setVideoUrl(String r1) {
        this.videoUrl = r1;
    }

    public void setWebpAnimMd5(String r1) {
        this.webpAnimMd5 = r1;
    }

    public void setWebpAnimUrl(String r1) {
        this.webpAnimUrl = r1;
    }

    public String toString() {
        if (com.yy.base.g.f == true) goto L7;
        return String.valueOf(this.themeId);
    L7:
        return "ThemeItemBean{themeId=" + this.themeId + ", url='" + this.url + "', isSelected=" + this.isSelected + ", titleColor='" + this.titleColor + "', preUrl='" + this.preUrl + "', expire=" + this.expire + ", tag='" + this.tag + "', dynamicType=" + this.dynamicType + '}';
    }
}
