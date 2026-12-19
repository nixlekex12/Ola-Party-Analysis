package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class GiftItemInfo {
    private int appId;
    private int count;
    private ArrayList<Effect> defaultEffectLists;
    private ArrayList<Number> defaultNumberLists;
    private Map<String, Object> desc;
    private ArrayList<Effect> effectList;
    public JSONObject expand;
    private int expireCount;
    private long expireDate;
    private final long faceChangingTimes;
    private int giftLevel;
    private com.yy.hiyo.wallet.base.revenue.gift.bean.b mAmbienceInfo;
    private EffectResourceConfig mCPEffectResourceConfig;
    private EffectResourceConfig mEffectResourceConfig;
    private GiftBoxInfo mGiftBoxInfo;
    private String mStaticIcon;
    private SvgaFlyConfig mSvgaFlyConfig;
    private String name;
    private ArrayList<Number> numberList;
    private ArrayList<Pricing> pricingList;
    private int propsId;
    private ShootFlyEndConfig shootEnd;
    private ShootFlyFlyConfig shootFly;
    private ShootFlyStartConfig shootStart;
    private int type;
    String urlPrefix;
    private boolean usable;
    private int usedChannel;
    private boolean visible;

    @DontProguardClass
    public static class Effect extends UrlPrefix {
        public long displayTime;
        private EffectUrl effectUrl;
        private String effectUrls;
        public String image;
        public boolean large;
        private String level;
        public int value;

        class a extends com.google.gson.reflect.a<EffectUrl> {
            final /* synthetic */ Effect a;

            a(Effect r1) {
                this.a = r1;
            }
        }

        public Effect() {
            this.effectUrls = "";
            this.level = "";
            this.image = "";
        }

        public EffectUrl getEffectUrl() {
            return this.effectUrl;
        }

        public String getImage() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.image, this.urlPrefix);
        }

        public String getLevel() {
            return this.level;
        }

        public int getValue() {
            return this.value;
        }

        public boolean isLarge() {
            return this.large;
        }

        public void parseJson() {
            EffectUrl r0 = (EffectUrl) com.yy.base.utils.json.a.k(this.effectUrls, new a(this).getType());
            this.effectUrl = r0;
            if (r0 == null) goto L6;
            this.effectUrls = null;
            return;
        }

        public void setEffectUrl(EffectUrl r1) {
            this.effectUrl = r1;
        }

        public void setEffectUrls(String r1) {
            this.effectUrls = r1;
        }

        public void setImage(String r1) {
            this.image = r1;
        }

        public void setLarge(boolean r1) {
            this.large = r1;
        }

        public void setLevel(String r1) {
            this.level = r1;
        }

        public void setValue(int r1) {
            this.value = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r2) {
            this.urlPrefix = r2;
            EffectUrl r0 = this.effectUrl;
            if (r0 == null) goto L6;
            r0.urlPrefix(r2);
            return;
        }
    }

    @DontProguardClass
    public static class EffectResourceConfig extends UrlPrefix {
        private String fullScreenSvga;
        private ReplaceConfig mReplaceConfig;
        private String replaceSvga;
        private String svga;
        private String video;
        private ReplaceConfig videoReplaceConfig;
        private String videoReplaceSvga;
        private String videoSize;

        public EffectResourceConfig() {
            this.video = "";
            this.svga = "";
            this.fullScreenSvga = "";
            this.videoSize = "";
        }

        public String getFullScreenSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.fullScreenSvga, this.urlPrefix);
        }

        public ReplaceConfig getReplaceConfig() {
            return this.mReplaceConfig;
        }

        public String getReplaceSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.replaceSvga, this.urlPrefix);
        }

        public String getSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.svga, this.urlPrefix);
        }

        public String getVideo() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.video, this.urlPrefix);
        }

        public ReplaceConfig getVideoReplaceConfig() {
            return this.videoReplaceConfig;
        }

        public String getVideoReplaceSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.videoReplaceSvga, this.urlPrefix);
        }

        public String getVideoSize() {
            return this.videoSize;
        }

        public void setFullScreenSvga(String r1) {
            this.fullScreenSvga = r1;
        }

        public void setReplaceConfig(ReplaceConfig r1) {
            this.mReplaceConfig = r1;
        }

        public void setReplaceSvga(String r1) {
            this.replaceSvga = r1;
        }

        public void setSvga(String r1) {
            this.svga = r1;
        }

        public void setVideo(String r1) {
            this.video = r1;
        }

        public void setVideoReplaceConfig(ReplaceConfig r1) {
            this.videoReplaceConfig = r1;
        }

        public void setVideoReplaceSvga(String r1) {
            this.videoReplaceSvga = r1;
        }

        public void setVideoSize(String r1) {
            this.videoSize = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static class EffectUrl extends UrlPrefix {
        private String bannerBgUrl;
        private String comboEffectBgUrl;
        private String sendUserBgUrl;
        private String sweepLight;
        private String wipeUrl;

        public EffectUrl() {
            this.sweepLight = "";
            this.bannerBgUrl = "";
            this.wipeUrl = "";
            this.sendUserBgUrl = "";
            this.comboEffectBgUrl = "";
        }

        public String getBannerBgUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.bannerBgUrl, this.urlPrefix);
        }

        public String getComboEffectBgUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.comboEffectBgUrl, this.urlPrefix);
        }

        public String getSendUserBgUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.sendUserBgUrl, this.urlPrefix);
        }

        public String getSweepLight() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.sweepLight, this.urlPrefix);
        }

        public String getWipeUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.wipeUrl, this.urlPrefix);
        }

        public void setBannerBgUrl(String r1) {
            this.bannerBgUrl = r1;
        }

        public void setComboEffectBgUrl(String r1) {
            this.comboEffectBgUrl = r1;
        }

        public void setSendUserBgUrl(String r1) {
            this.sendUserBgUrl = r1;
        }

        public void setSweepLight(String r1) {
            this.sweepLight = r1;
        }

        public void setWipeUrl(String r1) {
            this.wipeUrl = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static class GiftBoxInfo {
        private String normalMp4;
        private String specialMp4;

        public GiftBoxInfo() {
        }

        public String getNormalMp4() {
            return this.normalMp4;
        }

        public String getSpecialMp4() {
            return this.specialMp4;
        }

        public void setNormalMp4(String r1) {
            this.normalMp4 = r1;
        }

        public void setSpecialMp4(String r1) {
            this.specialMp4 = r1;
        }
    }

    @DontProguardClass
    public static class LevelMultipleSvgas extends UrlPrefix {
        private EffectResourceConfig mEffectResourceConfig;
        private String previewSvga;

        public LevelMultipleSvgas() {
            this.previewSvga = "";
        }

        static /* synthetic */ String access$002(LevelMultipleSvgas r0, String r1) {
            r0.previewSvga = r1;
            return r1;
        }

        public EffectResourceConfig getEffectResourceConfig() {
            return this.mEffectResourceConfig;
        }

        public String getFullScreenSvga() {
            return getEffectResourceConfig().getFullScreenSvga();
        }

        public String getPreviewSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.previewSvga, this.urlPrefix);
        }

        public ReplaceConfig getReplaceConfig() {
            return getEffectResourceConfig().getReplaceConfig();
        }

        public String getReplaceSvga() {
            return getEffectResourceConfig().getReplaceSvga();
        }

        public String getSvga() {
            return getEffectResourceConfig().getSvga();
        }

        public String getVideo() {
            return getEffectResourceConfig().getVideo();
        }

        public String getVideoSize() {
            return getEffectResourceConfig().getVideoSize();
        }

        public void setEffectResourceConfig(EffectResourceConfig r1) {
            this.mEffectResourceConfig = r1;
        }

        public void setPreviewSvga(String r1) {
            this.previewSvga = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static class Number {
        private String desc;
        private int number;
        private String priority;

        public Number() {
            this.priority = "";
            this.desc = "";
        }

        public String getDesc() {
            return this.desc;
        }

        public int getNumber() {
            return this.number;
        }

        public String getPriority() {
            return this.priority;
        }

        public void setDesc(String r1) {
            this.desc = r1;
        }

        public void setNumber(int r1) {
            this.number = r1;
        }

        public void setPriority(String r1) {
            this.priority = r1;
        }
    }

    @DontProguardClass
    public static class Pricing {
        private int currencyAmount;
        private int currencyType;
        private int userTypeLimit;

        public Pricing() {
        }

        public int getCurrencyAmount() {
            return this.currencyAmount;
        }

        public int getCurrencyType() {
            return this.currencyType;
        }

        public int getUserTypeLimit() {
            return this.userTypeLimit;
        }

        public void setCurrencyAmount(int r1) {
            this.currencyAmount = r1;
        }

        public void setCurrencyType(int r1) {
            this.currencyType = r1;
        }

        public void setUserTypeLimit(int r1) {
            this.userTypeLimit = r1;
        }
    }

    @DontProguardClass
    public static class ReplaceConfig {
        public static int DEFAULT_REPLACE_TYPE = 1;
        public static int SAME_MP4_REPLACE_TYPE = 2;
        private int replaceType;
        private String svgaSize;
        private String textColor;
        private int textSize;

        static {
        }

        public ReplaceConfig() {
            this.svgaSize = "";
            this.textColor = "";
        }

        static /* synthetic */ String access$102(ReplaceConfig r0, String r1) {
            r0.svgaSize = r1;
            return r1;
        }

        static /* synthetic */ int access$202(ReplaceConfig r0, int r1) {
            r0.replaceType = r1;
            return r1;
        }

        static /* synthetic */ String access$302(ReplaceConfig r0, String r1) {
            r0.textColor = r1;
            return r1;
        }

        static /* synthetic */ int access$402(ReplaceConfig r0, int r1) {
            r0.textSize = r1;
            return r1;
        }

        public int getReplaceType() {
            return this.replaceType;
        }

        public String getSvgaSize() {
            return this.svgaSize;
        }

        public String getTextColor() {
            return this.textColor;
        }

        public int getTextSize() {
            return this.textSize;
        }

        public void setReplaceType(int r1) {
            this.replaceType = r1;
        }

        public void setSvgaSize(String r1) {
            this.svgaSize = r1;
        }

        public void setTextColor(String r1) {
            this.textColor = r1;
        }

        public void setTextSize(int r1) {
            this.textSize = r1;
        }
    }

    @DontProguardClass
    public static class ShootFlyEndConfig extends UrlPrefix {
        private boolean rotatable;
        private String svga;
        private long triggerTime;

        public ShootFlyEndConfig() {
            this.svga = "";
        }

        public String getSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.svga, this.urlPrefix);
        }

        public long getTriggerTime() {
            return this.triggerTime;
        }

        public boolean isRotatable() {
            return this.rotatable;
        }

        public void setRotatable(boolean r1) {
            this.rotatable = r1;
        }

        public void setSvga(String r1) {
            this.svga = r1;
        }

        public void setTriggerTime(long r1) {
            this.triggerTime = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static class ShootFlyFlyConfig extends UrlPrefix {
        private int count;
        private long interval;
        private boolean rotatable;
        private String svga;
        private long triggerTime;

        public ShootFlyFlyConfig() {
            this.svga = "";
        }

        public int getCount() {
            return this.count;
        }

        public long getInterval() {
            return this.interval;
        }

        public String getSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.svga, this.urlPrefix);
        }

        public long getTriggerTime() {
            return this.triggerTime;
        }

        public boolean isRotatable() {
            return this.rotatable;
        }

        public void setCount(int r1) {
            this.count = r1;
        }

        public void setInterval(long r1) {
            this.interval = r1;
        }

        public void setRotatable(boolean r1) {
            this.rotatable = r1;
        }

        public void setSvga(String r1) {
            this.svga = r1;
        }

        public void setTriggerTime(long r1) {
            this.triggerTime = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static class ShootFlyStartConfig extends UrlPrefix {
        private long duration;
        private boolean rotatable;
        private String svga;

        public ShootFlyStartConfig() {
            this.svga = "";
        }

        public long getDuration() {
            return this.duration;
        }

        public String getSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.svga, this.urlPrefix);
        }

        public boolean isRotatable() {
            return this.rotatable;
        }

        public void setDuration(long r1) {
            this.duration = r1;
        }

        public void setRotatable(boolean r1) {
            this.rotatable = r1;
        }

        public void setSvga(String r1) {
            this.svga = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static class SvgaFlyConfig extends UrlPrefix {
        private int flyType;
        private boolean jitter;
        private String splitSvga;

        public SvgaFlyConfig() {
            this.splitSvga = "";
        }

        public int getFlyType() {
            return this.flyType;
        }

        public String getSplitSvga() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.splitSvga, this.urlPrefix);
        }

        public boolean isJitter() {
            return this.jitter;
        }

        public void setFlyType(int r1) {
            this.flyType = r1;
        }

        public void setJitter(boolean r1) {
            this.jitter = r1;
        }

        public void setSplitSvga(String r1) {
            this.splitSvga = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static abstract class UrlPrefix {
        String urlPrefix;

        public UrlPrefix() {
            this.urlPrefix = "";
        }

        public abstract void urlPrefix(String r1);
    }

    class a extends com.google.gson.reflect.a<ArrayList<Number>> {
        final /* synthetic */ GiftItemInfo a;

        a(GiftItemInfo r1) {
            this.a = r1;
        }
    }

    class b extends com.google.gson.reflect.a<ArrayList<Effect>> {
        final /* synthetic */ GiftItemInfo a;

        b(GiftItemInfo r1) {
            this.a = r1;
        }
    }

    class c extends com.google.gson.reflect.a<com.yy.hiyo.wallet.base.revenue.gift.bean.b> {
        final /* synthetic */ GiftItemInfo a;

        c(GiftItemInfo r1) {
            this.a = r1;
        }
    }

    public GiftItemInfo() {
        this.name = "";
        this.urlPrefix = "";
    }

    private EffectResourceConfig getEffectResource(Map<String, Object> r4) {
        EffectResourceConfig r0 = new EffectResourceConfig();
        r0.urlPrefix(this.urlPrefix);
        r0.setFullScreenSvga(optString("fullScreenSvga", "", r4));
        r0.setSvga(optString("svga", "", r4));
        r0.setReplaceSvga(optString("replaceSvga", "", r4));
        r0.setVideo(optString("video", "", r4));
        r0.setVideoSize(optString("videoSize", "", r4));
        r0.setVideoReplaceSvga(optString("videoReplaceSvga", "", r4));
        r0.setReplaceConfig(getSvgaReplaceConfig(r4));
        r0.setVideoReplaceConfig(getVideoReplaceConfig(r4));
        return r0;
    }

    @NotNull
    private ReplaceConfig getReplaceConfig(Map<String, Object> r4) {
        ReplaceConfig r0 = new ReplaceConfig();
        if (r4 == null) goto L5;
        ReplaceConfig.access$102(r0, com.yy.hiyo.wallet.base.revenue.gift.c.B(r4.get("svgaSize")));
        ReplaceConfig.access$202(r0, com.yy.hiyo.wallet.base.revenue.gift.c.x(r4.get("replaceType"), -1));
        ReplaceConfig.access$302(r0, com.yy.hiyo.wallet.base.revenue.gift.c.B(r4.get("textColor")));
        ReplaceConfig.access$402(r0, com.yy.hiyo.wallet.base.revenue.gift.c.x(r4.get("textSize"), 0));
    L5:
        return r0;
    }

    private ShootFlyEndConfig getShootEnd(Map<String, Object> r4) {
        ShootFlyEndConfig r0 = new ShootFlyEndConfig();
        if (r4 == null) goto L5;
        r0.setSvga(optString("svga", "", r4));
        r0.setRotatable(optBoolean("rotatable", false, r4));
        r0.setTriggerTime(com.yy.hiyo.wallet.base.revenue.gift.c.A(r4.get("triggerTime"), 0L).longValue());
    L5:
        return r0;
    }

    private ShootFlyFlyConfig getShootFly(Map<String, Object> r8) {
        ShootFlyFlyConfig r0 = new ShootFlyFlyConfig();
        if (r8 == null) goto L5;
        r0.setSvga(optString("svga", "", r8));
        r0.setRotatable(optBoolean("rotatable", false, r8));
        r0.setTriggerTime(com.yy.hiyo.wallet.base.revenue.gift.c.A(r8.get("triggerTime"), 0L).longValue());
        r0.setCount(com.yy.hiyo.wallet.base.revenue.gift.c.x(r8.get("count"), 0));
        r0.setInterval(com.yy.hiyo.wallet.base.revenue.gift.c.A(r8.get("interval"), 0L).longValue());
    L5:
        return r0;
    }

    private ShootFlyStartConfig getShootStart(Map<String, Object> r4) {
        ShootFlyStartConfig r0 = new ShootFlyStartConfig();
        if (r4 == null) goto L5;
        r0.setSvga(optString("svga", "", r4));
        r0.setRotatable(optBoolean("rotatable", false, r4));
        r0.setDuration(com.yy.hiyo.wallet.base.revenue.gift.c.A(r4.get("duration"), 0L).longValue());
    L5:
        return r0;
    }

    private SvgaFlyConfig getSvgaFlyConfig(Map<String, Object> r4) {
        SvgaFlyConfig r0 = new SvgaFlyConfig();
        if (r4 == null) goto L5;
        r0.setFlyType(com.yy.hiyo.wallet.base.revenue.gift.c.x(r4.get("flyType"), -1));
        r0.setJitter(optBoolean("jitter", false, r4));
        r0.setSplitSvga(optString("splitSvga", "", r4));
    L5:
        return r0;
    }

    private ReplaceConfig getSvgaReplaceConfig(Map<String, Object> r2) {
        return getReplaceConfig(optMap("replaceConfig", r2));
    }

    private ReplaceConfig getVideoReplaceConfig(Map<String, Object> r2) {
        return getReplaceConfig(optMap("videoReplaceConfig", r2));
    }

    private Object opt(String r3) {
        if (p1.E(r3) == true) goto L10;
        Map<String, Object> r0 = this.desc;
        if (r0 != null) goto L8;
        return null;
    L8:
        return r0.get(r3);
    L10:
        return null;
    }

    private Object opt(String r3, Map<String, Object> r4) {
        if (p1.E(r3) == true) goto L9;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.get(r3);
    L9:
        return null;
    }

    private boolean optBoolean(String r2, boolean r3) {
        if (this.desc == null) goto L5;
        Boolean r4 = com.yy.hiyo.wallet.base.revenue.gift.c.v(opt(r2));
    L6:
        if (r4 != null) goto L8;
        return r3;
    L8:
        return r4.booleanValue();
    L5:
        r4 = null;
        goto L6
    }

    private boolean optBoolean(String r1, boolean r2, Map<String, Object> r3) {
        if (r3 == null) goto L4;
        Boolean r4 = com.yy.hiyo.wallet.base.revenue.gift.c.v(opt(r1, r3));
    L5:
        if (r4 != null) goto L7;
        return r2;
    L7:
        return r4.booleanValue();
    L4:
        r4 = null;
        goto L5
    }

    private Double optDouble(String r2, double r3) {
        if (this.desc == null) goto L5;
        Double r4 = com.yy.hiyo.wallet.base.revenue.gift.c.w(opt(r2));
    L6:
        if (r4 == null) goto L9;
        r3 = r4.doubleValue();
    L9:
        return Double.valueOf(r3);
    L5:
        r4 = null;
        goto L6
    }

    private int optInt(String r2, int r3) {
        if (this.desc == null) goto L5;
        Integer r4 = com.yy.hiyo.wallet.base.revenue.gift.c.y(opt(r2));
    L6:
        if (r4 != null) goto L8;
        return r3;
    L8:
        return r4.intValue();
    L5:
        r4 = null;
        goto L6
    }

    private Long optLong(String r2, Long r3) {
        if (this.desc == null) goto L5;
        Long r4 = com.yy.hiyo.wallet.base.revenue.gift.c.z(opt(r2));
    L6:
        if (r4 != null) goto L8;
        return r3;
    L8:
        return r4;
    L5:
        r4 = null;
        goto L6
    }

    private Map<String, Object> optMap(String r1, Map<String, Object> r2) {
        if (r2 == null) goto L7;
        Object r3 = r2.get(r1);
        if ((r3 instanceof Map) == true) goto L6;
        return null;
    L6:
        return (Map) r3;
    L7:
        return null;
    }

    private String optString(String r2, String r3) {
        if (this.desc == null) goto L5;
        String r4 = com.yy.hiyo.wallet.base.revenue.gift.c.B(opt(r2));
    L6:
        if (r4 != null) goto L8;
        return r3;
    L8:
        return r4;
    L5:
        r4 = null;
        goto L6
    }

    private String optString(String r1, String r2, Map<String, Object> r3) {
        if (r3 == null) goto L4;
        String r4 = com.yy.hiyo.wallet.base.revenue.gift.c.B(opt(r1, r3));
    L5:
        if (r4 != null) goto L7;
        return r2;
    L7:
        return r4;
    L4:
        r4 = null;
        goto L5
    }

    private void parseNumberAndEffectLists() {
        String r0 = optString("numberList", "");
        if (p1.E(r0) == false) goto L5;
    L4:
        this.numberList = this.defaultNumberLists;
    L8:
        String r1 = optString("effectList", "");
        if (p1.E(r1) == false) goto L11;
    L10:
        this.effectList = this.defaultEffectLists;
        return;
    L11:
        ArrayList<Effect> r2 = (ArrayList) com.yy.base.utils.json.a.k(r1, new b(this).getType());
        this.effectList = r2;
        if (r2 == null) goto L20;
        Iterator<Effect> r3 = r2.iterator();
    L15:
        if (r3.hasNext() == false) goto L20;
        Effect r4 = r3.next();
        if (r4 == null) goto L15;
        r4.parseJson();
    L20:
        if (this.effectList == null) goto L10;
        return;
    L5:
        ArrayList<Number> r5 = (ArrayList) com.yy.base.utils.json.a.k(r0, new a(this).getType());
        this.numberList = r5;
        if (r5 != null) goto L8;
        goto L8
    }

    public boolean enableNewStyle() {
        return optBoolean("useActBase", false);
    }

    public Long faceChangingTimes() {
        return optLong("faceChangingTimes", 0L);
    }

    public com.yy.hiyo.wallet.base.revenue.gift.bean.b getAmbienceInfo() {
        if (this.mAmbienceInfo != null) goto L11;
        Map<String, Object> r0 = optMap("ambienceInfo", this.desc);
        if (r0 == null) goto L8;
        this.mAmbienceInfo = (com.yy.hiyo.wallet.base.revenue.gift.bean.b) com.yy.base.utils.json.a.k(com.yy.base.utils.json.a.o(r0), new c(this).getType());
    L8:
        if (this.mAmbienceInfo != null) goto L11;
        this.mAmbienceInfo = new com.yy.hiyo.wallet.base.revenue.gift.bean.b();
    L11:
        return this.mAmbienceInfo;
    }

    public int getAppId() {
        return this.appId;
    }

    public String getArOfRescource() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("ofRescource", ""), this.urlPrefix);
    }

    public boolean getAutoSpread() {
        return optBoolean("spreadBatchUse", false);
    }

    public String getBoxSvga() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("boxSvga", ""), this.urlPrefix);
    }

    public String getBtnEndColor() {
        return optString("btnFadeColor", "");
    }

    public String getBtnStartColor() {
        return optString("btnColor", "");
    }

    public String getBtnTextColor() {
        return optString("btnTextColor", "");
    }

    public String getCacheKey() {
        return optString("cacheKey", "");
    }

    public int getCharmValue() {
        return optInt("charmValue", 0);
    }

    public String getClickJumpLink() {
        return optString("clickJumpLink", "");
    }

    public String getClickJumpText() {
        return optString("clickJumpText", "");
    }

    public Double getCornerValidDays() {
        return optDouble("cornerValidDays", 0.0d);
    }

    public int getCount() {
        return this.count;
    }

    public EffectResourceConfig getCpEffectResource() {
        if (this.mCPEffectResourceConfig != null) goto L6;
        this.mCPEffectResourceConfig = getEffectResource(optMap("cp", this.desc));
    L6:
        return this.mCPEffectResourceConfig;
    }

    public EffectResourceConfig getDefaultEffectResource() {
        if (this.mEffectResourceConfig != null) goto L6;
        this.mEffectResourceConfig = getEffectResource(this.desc);
    L6:
        return this.mEffectResourceConfig;
    }

    public Map<String, Object> getDesc() {
        return this.desc;
    }

    public String getDescBackground() {
        return optString("actBasemap", "");
    }

    public String getDescColor() {
        return optString("actTextColor", "");
    }

    public String getDescription() {
        return optString("description", "");
    }

    public ArrayList<Effect> getEffectLists() {
        return this.effectList;
    }

    public JSONObject getExpand() {
        return this.expand;
    }

    public int getExpireCount() {
        return this.expireCount;
    }

    public long getExpireDate() {
        return this.expireDate;
    }

    public String getFaceChangeSvga() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("faceChangingSvga", ""), this.urlPrefix);
    }

    public String getFullBroadcastBgType() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("fullBroadcastBgType", ""), this.urlPrefix);
    }

    public String getFullBroadcastBgUrl() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("fullBroadcastBgUrl", ""), this.urlPrefix);
    }

    public String getFullScreenSvga() {
        return getDefaultEffectResource().getFullScreenSvga();
    }

    public GiftBoxInfo getGiftBoxInfo() {
        GiftBoxInfo r0 = this.mGiftBoxInfo;
        if (r0 == null) goto L5;
        return r0;
    L5:
        GiftBoxInfo r1 = new GiftBoxInfo();
        this.mGiftBoxInfo = r1;
        r1.setNormalMp4(optString("lotPreAnime", ""));
        this.mGiftBoxInfo.setSpecialMp4(optString("hiddenLotPreAnime", ""));
        return this.mGiftBoxInfo;
    }

    public int getGiftLevel() {
        return this.giftLevel;
    }

    public String getGradeIcon(String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r4);
        String r5 = "";
        r0.append("");
        String r1 = r0.toString();
        Map<String, Object> r2 = optMap("gradeIcon", this.desc);
        if (r2 == null) goto L6;
        r5 = com.yy.hiyo.wallet.base.revenue.gift.c.B(r2.get(r1));
    L6:
        if (p1.G(r5) == true) goto L8;
        return r5;
    L8:
        if (com.yy.hiyo.wallet.base.revenue.gift.c.q(r5) == false) goto L11;
        return r5;
    L11:
        return this.urlPrefix + r5;
    }

    public String getGreetText() {
        return optString("greetText", "");
    }

    public String getGreetTitle() {
        return optString("greetTitle", "");
    }

    public String getKtvSvga() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("ktvSvgaNew", ""), this.urlPrefix);
    }

    public String getLeftCornerMark() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("leftCornerMark", ""), this.urlPrefix);
    }

    public HashMap<String, LevelMultipleSvgas> getLevelMultipleSvgas() {
        Map<String, Object> r0 = optMap("levelMultipleSvgas", this.desc);
        HashMap<String, LevelMultipleSvgas> r1 = new HashMap();
        if (r0 == null) goto L10;
        Iterator<Map.Entry<String, Object>> r2 = r0.entrySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        Map.Entry<String, Object> r3 = r2.next();
        String r4 = r3.getKey();
        Object r5 = r3.getValue();
        if ((r5 instanceof Map) == false) goto L6;
        Map<String, Object> r6 = (Map) r5;
        LevelMultipleSvgas r7 = new LevelMultipleSvgas();
        r7.urlPrefix(this.urlPrefix);
        LevelMultipleSvgas.access$002(r7, com.yy.hiyo.wallet.base.revenue.gift.c.B(r6.get("previewSvga")));
        r7.setEffectResourceConfig(getEffectResource(r6));
        r1.put(r4, r7);
    L10:
        return r1;
    }

    public String getMoodBgSvga() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("bgSvga", ""), this.urlPrefix);
    }

    public String getMoodSvga() {
        return optString("voiceLinkSvga", "");
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<Number> getNumberLists() {
        return this.numberList;
    }

    public String getPackagePriority() {
        return optString("packagePriority", "");
    }

    public int getPayLevel() {
        return optInt("payLevel", 0);
    }

    public String getPreviewSvga() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("previewSvga", ""), this.urlPrefix);
    }

    public ArrayList<Pricing> getPricingList() {
        return this.pricingList;
    }

    public String getPriority() {
        return optString(RemoteMessageConst.Notification.PRIORITY, "");
    }

    public int getPropsId() {
        return this.propsId;
    }

    public String getReplaceSvga() {
        return getDefaultEffectResource().getReplaceSvga();
    }

    public String getRightCornerMark() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("rightCornerMark", ""), this.urlPrefix);
    }

    public String getSelectHint() {
        return optString("selectHint", "");
    }

    public ShootFlyEndConfig getShootEnd() {
        if (this.shootEnd != null) goto L6;
        this.shootEnd = getShootEnd(optMap("svgaType3", optMap("shootings", this.desc)));
    L6:
        return this.shootEnd;
    }

    public ShootFlyFlyConfig getShootFly() {
        if (this.shootFly != null) goto L6;
        this.shootFly = getShootFly(optMap("svgaType2", optMap("shootings", this.desc)));
    L6:
        return this.shootFly;
    }

    public ShootFlyStartConfig getShootStart() {
        if (this.shootStart != null) goto L6;
        this.shootStart = getShootStart(optMap("svgaType1", optMap("shootings", this.desc)));
    L6:
        return this.shootStart;
    }

    public ArrayList<String> getShowPluginList() {
        Map<String, Object> r0 = this.desc;
        if (r0 == null) goto L5;
        Object r1 = r0.get("showPluginList");
    L7:
        if ((r1 instanceof ArrayList) == false) goto L13;
        return (ArrayList) r1;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("GiftItemInfo", e);
    L13:
        return new ArrayList(0);
    L5:
        r1 = null;
        goto L7
    }

    public String getSkipUrl() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("skipUrl", ""), this.urlPrefix);
    }

    public String getStaticIcon() {
        if (p1.E(this.mStaticIcon) == false) goto L5;
        String r0 = optString("staticIcon", "");
    L7:
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(r0, this.urlPrefix);
    L5:
        r0 = this.mStaticIcon;
        goto L7
    }

    public String getSvga() {
        return getDefaultEffectResource().getSvga();
    }

    public String getSvgaBannerUrl() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("svgaBannerUrl", ""), this.urlPrefix);
    }

    public SvgaFlyConfig getSvgaFlyConfig() {
        if (this.mSvgaFlyConfig != null) goto L6;
        this.mSvgaFlyConfig = getSvgaFlyConfig(optMap("voiceConfig", this.desc));
    L6:
        return this.mSvgaFlyConfig;
    }

    public ReplaceConfig getSvgaReplaceConfig() {
        return getDefaultEffectResource().getReplaceConfig();
    }

    public String getTabId() {
        return optString("tabId", "");
    }

    public String getTinySvga() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("tinySvga", ""), this.urlPrefix);
    }

    public String getTips() {
        return optString("tips", "");
    }

    public int getType() {
        return this.type;
    }

    public int getUnitAward() {
        return optInt("unitAward", 0);
    }

    public String getUrl3d() {
        return optString("url3d", "");
    }

    public String getUrlUnity3d() {
        return optString("unity", "");
    }

    public String getUsetype() {
        return optString("usetype", "");
    }

    public String getVideo() {
        return getDefaultEffectResource().getVideo();
    }

    public ReplaceConfig getVideoReplaceConfig() {
        return getDefaultEffectResource().getVideoReplaceConfig();
    }

    public String getVideoReplaceSvga() {
        return getDefaultEffectResource().getVideoReplaceSvga();
    }

    public String getVideoSize() {
        return getDefaultEffectResource().getVideoSize();
    }

    public String getVoice() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("voice", ""), this.urlPrefix);
    }

    public String getVoiceSvga() {
        return com.yy.hiyo.wallet.base.revenue.gift.c.C(optString("voiceSvga", ""), this.urlPrefix);
    }

    public boolean isCheckResMd5() {
        return optBoolean("animationVerify", true);
    }

    public boolean isEffectOnSvga() {
        return optBoolean("effectOnSvga", false);
    }

    public boolean isForceHidden() {
        return optBoolean("forceHidden", false);
    }

    public boolean isHasActJumpText() {
        return optBoolean("hasActJumpText", false);
    }

    public boolean isMultiplePropsHidden() {
        return optBoolean("multiplePropsHidden", false);
    }

    public boolean isNotNullForDesc() {
        if (this.desc == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isScreenHidden() {
        return optBoolean("screenHidden", false);
    }

    public boolean isUsable() {
        return this.usable;
    }

    public boolean isVibration() {
        return optBoolean("vibration", false);
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setAppId(int r1) {
        this.appId = r1;
    }

    public void setCount(int r1) {
        this.count = r1;
    }

    public void setDefaultList(ArrayList<Number> r2, ArrayList<Effect> r3) {
        this.defaultNumberLists = r2;
        this.defaultEffectLists = r3;
        parseNumberAndEffectLists();
        if (this.numberList != null) goto L5;
        this.numberList = this.defaultNumberLists;
    L5:
        ArrayList<Effect> r4 = this.effectList;
        if (r4 != null) goto L8;
        this.effectList = this.defaultEffectLists;
        return;
    L8:
        Iterator<Effect> r5 = r4.iterator();
    L10:
        if (r5.hasNext() == false) goto L14;
        r5.next().urlPrefix(this.urlPrefix);
        goto L10
    }

    public void setDesc(Map<String, Object> r1) {
        this.desc = r1;
    }

    public void setExpand(JSONObject r1) {
        this.expand = r1;
    }

    public void setExpireCount(int r1) {
        this.expireCount = r1;
    }

    public void setExpireDate(long r1) {
        this.expireDate = r1;
    }

    public void setGiftLevel(int r1) {
        this.giftLevel = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setPricingList(ArrayList<Pricing> r1) {
        this.pricingList = r1;
    }

    public void setPropsId(int r1) {
        this.propsId = r1;
    }

    public void setStaticIcon(String r1) {
        this.mStaticIcon = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setUsable(boolean r1) {
        this.usable = r1;
    }

    public void setVisible(boolean r1) {
        this.visible = r1;
    }

    public boolean showGiftIcon() {
        return optBoolean("pullPropIcon", false);
    }

    public int showTimes() {
        return optInt("showTimes", 1);
    }
}
