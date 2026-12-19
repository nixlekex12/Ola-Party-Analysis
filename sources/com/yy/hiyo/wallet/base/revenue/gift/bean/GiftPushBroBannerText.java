package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class GiftPushBroBannerText {
    private String text;
    private String textColor;
    private List<TextHighLight> textHighlight;
    private int textSize;

    @DontProguardClass
    public class TextHighLight {
        private String color;
        private String key;
        final /* synthetic */ GiftPushBroBannerText this$0;
        private String value;

        public TextHighLight(GiftPushBroBannerText r1) {
            this.this$0 = r1;
        }

        public String getColor() {
            return this.color;
        }

        public String getKey() {
            return this.key;
        }

        public String getValue() {
            return this.value;
        }
    }

    public GiftPushBroBannerText() {
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public List<TextHighLight> getTextHighLights() {
        return this.textHighlight;
    }

    public int getTextSize() {
        return this.textSize;
    }
}
