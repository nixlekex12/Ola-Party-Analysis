package com.yy.hiyo.wallet.base.revenue.gift.bean;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class GiftInfo {
    private int appId;
    private int cmd;
    private int compress;
    private String compressData;
    private String countryCode;
    private String expand;
    private Expend expendData;
    private String language;
    private int liveCategoryId;
    private String md5Version;
    private ArrayList<GiftItemInfo> propsList;
    private int result;
    private String seq;
    private int specialList;
    private long uid;
    private String urlPrefix;
    private int usedChannel;

    @DontProguardClass
    public static class ComboEffect extends GiftItemInfo.UrlPrefix {
        private ArrayList<EffectItem> appraiseEffect;
        private ArrayList<EffectItem> finishEffect;
        private ArrayList<NumEffect> numEffect;

        public ComboEffect() {
            this.appraiseEffect = new ArrayList(0);
            this.finishEffect = new ArrayList(0);
            this.numEffect = new ArrayList(0);
        }

        public ArrayList<EffectItem> getAppraiseEffect() {
            return this.appraiseEffect;
        }

        public ArrayList<EffectItem> getFinishEffect() {
            return this.finishEffect;
        }

        public ArrayList<NumEffect> getNumEffect() {
            return this.numEffect;
        }

        public void setAppraiseEffect(ArrayList<EffectItem> r1) {
            this.appraiseEffect = r1;
        }

        public void setFinishEffect(ArrayList<EffectItem> r1) {
            this.finishEffect = r1;
        }

        public void setNumEffect(ArrayList<NumEffect> r1) {
            this.numEffect = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r3) {
            this.urlPrefix = r3;
            ArrayList<EffectItem> r0 = this.appraiseEffect;
            if (r0 == null) goto L8;
            Iterator<EffectItem> r1 = r0.iterator();
        L6:
            if (r1.hasNext() == false) goto L8;
            r1.next().urlPrefix(r3);
        L8:
            ArrayList<EffectItem> r2 = this.finishEffect;
            if (r2 == null) goto L14;
            Iterator<EffectItem> r4 = r2.iterator();
        L12:
            if (r4.hasNext() == false) goto L14;
            r4.next().urlPrefix(r3);
        L14:
            ArrayList<NumEffect> r5 = this.numEffect;
            if (r5 == null) goto L20;
            Iterator<NumEffect> r6 = r5.iterator();
        L18:
            if (r6.hasNext() == false) goto L24;
            r6.next().urlPrefix(r3);
            goto L18
        L24:
            return;
        }
    }

    @DontProguardClass
    public static class EffectItem extends GiftItemInfo.UrlPrefix {
        private String effectUrl;
        private String effectValue;
        private int level;
        private int type;

        public EffectItem() {
            this.effectUrl = "";
            this.effectValue = "";
        }

        public String getEffectUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.effectUrl, this.urlPrefix);
        }

        public String getEffectValue() {
            return this.effectValue;
        }

        public int getLevel() {
            return this.level;
        }

        public int getType() {
            return this.type;
        }

        public void setEffectUrl(String r1) {
            this.effectUrl = r1;
        }

        public void setEffectValue(String r1) {
            this.effectValue = r1;
        }

        public void setLevel(int r1) {
            this.level = r1;
        }

        public void setType(int r1) {
            this.type = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    @DontProguardClass
    public static class Expend extends GiftItemInfo.UrlPrefix {
        private ComboEffect comboEffect;
        private ArrayList<GiftItemInfo.Effect> defaultEffectList;
        private ArrayList<GiftItemInfo.Number> defaultNumberList;
        private ArrayList<GiftExpandInfo.GiftPanelTabInfo> tabInfo;

        public Expend() {
            this.tabInfo = new ArrayList(0);
            this.defaultNumberList = new ArrayList(0);
            this.defaultEffectList = new ArrayList(0);
        }

        static /* synthetic */ ArrayList access$000(Expend r0) {
            return r0.tabInfo;
        }

        public ComboEffect getComboEffect() {
            return this.comboEffect;
        }

        public ArrayList<GiftItemInfo.Effect> getDefaultEffectList() {
            return this.defaultEffectList;
        }

        public ArrayList<GiftItemInfo.Number> getDefaultNumberList() {
            return this.defaultNumberList;
        }

        public ArrayList<GiftExpandInfo.GiftPanelTabInfo> getTabInfo() {
            return this.tabInfo;
        }

        public void parse() {
            Iterator<GiftItemInfo.Effect> r0 = this.defaultEffectList.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            r0.next().parseJson();
            goto L4
        }

        public void setComboEffect(ComboEffect r1) {
            this.comboEffect = r1;
        }

        public void setDefaultEffectList(ArrayList<GiftItemInfo.Effect> r1) {
            this.defaultEffectList = r1;
        }

        public void setDefaultNumberList(ArrayList<GiftItemInfo.Number> r1) {
            this.defaultNumberList = r1;
        }

        public void setTabInfo(ArrayList<GiftExpandInfo.GiftPanelTabInfo> r1) {
            this.tabInfo = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r3) {
            this.urlPrefix = r3;
            ComboEffect r0 = this.comboEffect;
            if (r0 == null) goto L5;
            r0.urlPrefix(r3);
        L5:
            ArrayList<GiftItemInfo.Effect> r1 = this.defaultEffectList;
            if (r1 == null) goto L11;
            Iterator<GiftItemInfo.Effect> r2 = r1.iterator();
        L9:
            if (r2.hasNext() == false) goto L13;
            r2.next().urlPrefix(r3);
            goto L9
        L13:
            return;
        }
    }

    @DontProguardClass
    public static class NumEffect extends GiftItemInfo.UrlPrefix {
        private ArrayList<NumEffectConfig> config;
        private int level;
        private int priceValue;

        public NumEffect() {
            this.config = new ArrayList(0);
        }

        public ArrayList<NumEffectConfig> getConfig() {
            return this.config;
        }

        public int getLevel() {
            return this.level;
        }

        public int getPriceValue() {
            return this.priceValue;
        }

        public void setConfig(ArrayList<NumEffectConfig> r1) {
            this.config = r1;
        }

        public void setLevel(int r1) {
            this.level = r1;
        }

        public void setPriceValue(int r1) {
            this.priceValue = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r3) {
            this.urlPrefix = r3;
            ArrayList<NumEffectConfig> r0 = this.config;
            if (r0 == null) goto L8;
            Iterator<NumEffectConfig> r1 = r0.iterator();
        L6:
            if (r1.hasNext() == false) goto L10;
            r1.next().urlPrefix(r3);
            goto L6
        L10:
            return;
        }
    }

    @DontProguardClass
    public static class NumEffectConfig extends GiftItemInfo.UrlPrefix {
        private String bgUrl;
        private String frontUrl;
        private int level;
        private String numUrl;
        private int numValue;
        private int type;

        public NumEffectConfig() {
            this.frontUrl = "";
            this.bgUrl = "";
            this.numUrl = "";
        }

        public String getBgUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.bgUrl, this.urlPrefix);
        }

        public String getFrontUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.frontUrl, this.urlPrefix);
        }

        public int getLevel() {
            return this.level;
        }

        public String getNumUrl() {
            return com.yy.hiyo.wallet.base.revenue.gift.c.C(this.numUrl, this.urlPrefix);
        }

        public int getNumValue() {
            return this.numValue;
        }

        public int getType() {
            return this.type;
        }

        public void setBgUrl(String r1) {
            this.bgUrl = r1;
        }

        public void setFrontUrl(String r1) {
            this.frontUrl = r1;
        }

        public void setLevel(int r1) {
            this.level = r1;
        }

        public void setNumUrl(String r1) {
            this.numUrl = r1;
        }

        public void setNumValue(int r1) {
            this.numValue = r1;
        }

        public void setType(int r1) {
            this.type = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
        public void urlPrefix(String r1) {
            this.urlPrefix = r1;
        }
    }

    class a extends com.google.gson.reflect.a<ArrayList<GiftItemInfo>> {
        final /* synthetic */ GiftInfo a;

        a(GiftInfo r1) {
            this.a = r1;
        }
    }

    public GiftInfo() {
        this.seq = "";
        this.expand = "";
        this.countryCode = "";
        this.language = "";
        this.urlPrefix = "";
        this.md5Version = "";
        this.compressData = "";
        this.propsList = new ArrayList();
    }

    private void parsePropsListJson() {
        ArrayList<GiftItemInfo> r0 = this.propsList;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L19;
        Iterator<GiftItemInfo> r1 = this.propsList.iterator();
    L9:
        if (r1.hasNext() == false) goto L20;
        GiftItemInfo r2 = r1.next();
        if (r2 == null) goto L9;
        r2.urlPrefix = this.urlPrefix;
        r2.setDefaultList(this.expendData.getDefaultNumberList(), this.expendData.getDefaultEffectList());
        goto L9
    L20:
        return;
    }

    public int getAppId() {
        return this.appId;
    }

    public int getCmd() {
        return this.cmd;
    }

    public int getCompress() {
        return this.compress;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public Expend getExpendData() {
        return this.expendData;
    }

    public String getLanguage() {
        return this.language;
    }

    public int getLiveCategoryId() {
        return this.liveCategoryId;
    }

    public String getMd5Version() {
        return this.md5Version;
    }

    public ArrayList<GiftItemInfo> getPropsList() {
        return this.propsList;
    }

    public int getResult() {
        return this.result;
    }

    public String getSeq() {
        return this.seq;
    }

    public int getSpecialList() {
        return this.specialList;
    }

    public long getUid() {
        return this.uid;
    }

    public int getUsedChannel() {
        return this.usedChannel;
    }

    public void parse(@Nullable List<GiftItemInfo> r6) {
        Expend r0 = (Expend) com.yy.base.utils.json.a.j(this.expand, Expend.class);
        this.expendData = r0;
        if (r0 == null) goto L5;
        this.expand = null;
        r0.parse();
    L11:
        if (p1.G(this.urlPrefix) == false) goto L14;
        this.expendData.urlPrefix(this.urlPrefix);
    L14:
        if (r.f(r6) == true) goto L17;
        this.propsList.clear();
        this.propsList.addAll(r6);
    L25:
        parsePropsListJson();
        return;
    L17:
        if (p1.G(this.compressData) == false) goto L25;
        byte[] r7 = Base64.decode(this.compressData, 0);
        this.compressData = null;
        String r8 = com.yy.hiyo.wallet.base.revenue.gift.c.D(r7);
        if (p1.G(r8) == false) goto L21;
        ArrayList<GiftItemInfo> r9 = (ArrayList) com.yy.base.utils.json.a.k(r8, new a(this).getType());
    L22:
        this.propsList = r9;
        if (r9 != null) goto L25;
        this.propsList = new ArrayList(0);
        goto L25
    L21:
        r9 = new ArrayList(0);
        goto L22
    L5:
        StringBuilder r1 = new StringBuilder();
        r1.append("parse expandData fail： expand has a length of ");
        if (TextUtils.isEmpty(this.expand) == false) goto L8;
        int r3 = 0;
    L9:
        r1.append(r3);
        com.yy.base.logger.m.w("GiftInfo", r1.toString(), new Object[0]);
        this.expendData = new Expend();
        goto L11
    L8:
        r3 = this.expand.length();
        goto L9
    }

    public void setAppId(int r1) {
        this.appId = r1;
    }

    public void setCmd(int r1) {
        this.cmd = r1;
    }

    public void setCompress(int r1) {
        this.compress = r1;
    }

    public void setCompressData(String r1) {
        this.compressData = r1;
    }

    public void setCountryCode(String r1) {
        this.countryCode = r1;
    }

    public void setExpand(String r1) {
        this.expand = r1;
    }

    public void setLanguage(String r1) {
        this.language = r1;
    }

    public void setLiveCategoryId(int r1) {
        this.liveCategoryId = r1;
    }

    public void setMd5Version(String r1) {
        this.md5Version = r1;
    }

    public void setResult(int r1) {
        this.result = r1;
    }

    public void setSeq(String r1) {
        this.seq = r1;
    }

    public void setSpecialList(int r1) {
        this.specialList = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    public void setUrlPrefix(String r1) {
        this.urlPrefix = r1;
    }

    public void setUsedChannel(int r1) {
        this.usedChannel = r1;
    }
}
