package com.bytedance.sdk.component.adexpress.dynamic.vG;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    public static final Map<String, Integer> pvs = null;
    private sUS Jd;
    private sUS NB;
    private String icD;
    private String sUS;
    private String vG;

    static {
        HashMap r0 = new HashMap();
        pvs = r0;
        r0.put("root", 8);
        r0.put("footer", 6);
        r0.put("empty", 6);
        r0.put("title", 0);
        r0.put("subtitle", 0);
        r0.put("source", 0);
        r0.put("score-count", 0);
        r0.put("text_star", 0);
        r0.put("text", 0);
        r0.put("tag-group", 17);
        r0.put("app-version", 0);
        r0.put("development-name", 0);
        r0.put("privacy-detail", 23);
        r0.put("image", 1);
        r0.put("image-wide", 1);
        r0.put("image-square", 1);
        r0.put("image-long", 1);
        r0.put("image-splash", 1);
        r0.put("image-cover", 1);
        r0.put("app-icon", 1);
        r0.put("icon-download", 1);
        r0.put("logoad", 4);
        r0.put("logounion", 5);
        r0.put("logo-union", 9);
        r0.put("dislike", 3);
        r0.put("close", 3);
        r0.put("close-fill", 3);
        r0.put("webview-close", 22);
        r0.put("feedback-dislike", 12);
        r0.put("button", 2);
        r0.put("downloadWithIcon", 2);
        r0.put("downloadButton", 2);
        r0.put("fillButton", 2);
        r0.put("laceButton", 2);
        r0.put("cardButton", 2);
        r0.put("colourMixtureButton", 2);
        r0.put("arrowButton", 1);
        r0.put("download-progress-button", 2);
        r0.put("vessel", 6);
        r0.put("image-group", 6);
        r0.put("custom-component-vessel", 6);
        r0.put("carousel", 24);
        r0.put("carousel-vessel", 26);
        r0.put("leisure-interact", 25);
        r0.put("video-hd", 7);
        r0.put("video", 7);
        r0.put("video-vd", 7);
        r0.put("video-sq", 7);
        r0.put("muted", 10);
        r0.put("star", 11);
        r0.put("skip-countdowns", 19);
        r0.put("skip-with-countdowns-skip-btn", 21);
        r0.put("skip-with-countdowns-video-countdown", 13);
        r0.put("skip-with-countdowns-skip-countdown", 20);
        r0.put("skip-with-time", 14);
        r0.put("skip-with-time-countdown", 13);
        r0.put("skip-with-time-skip-btn", 15);
        r0.put("skip", 27);
        r0.put("timedown", 13);
        r0.put(RemoteMessageConst.Notification.ICON, 16);
        r0.put("scoreCountWithIcon", 6);
        r0.put("split-line", 18);
        r0.put("creative-playable-bait", 0);
        r0.put("score-count-type-2", 0);
        r0.put("lottie", 28);
    }

    public NB() {
    }

    public String Jd() {
        return this.sUS;
    }

    public sUS NB() {
        return this.Jd;
    }

    public String icD() {
        return this.icD;
    }

    public void icD(sUS r1) {
        this.NB = r1;
    }

    public void icD(String r1) {
        this.vG = r1;
    }

    public int pvs() {
        if (TextUtils.isEmpty(this.icD) == false) goto L7;
        return 0;
    L7:
        if (this.icD.equals("logo") == false) goto L16;
        String r0 = this.icD + this.vG;
        this.icD = r0;
        if (r0.contains("logoad") == false) goto L13;
        return 4;
    L13:
        if (this.icD.contains("logounion") == false) goto L16;
        return 5;
    L16:
        Map<String, Integer> r1 = pvs;
        if (r1.get(this.icD) != null) goto L19;
        return -1;
    L19:
        return r1.get(this.icD).intValue();
    }

    public void pvs(sUS r1) {
        this.Jd = r1;
    }

    public void pvs(String r1) {
        this.icD = r1;
    }

    public int sUS() {
        return this.Jd.MY();
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.icD + "', data='" + this.vG + "', value=" + this.Jd + ", themeValue=" + this.NB + ", dataExtraInfo='" + this.sUS + "'}";
    }

    public String vG() {
        return this.vG;
    }

    public void vG(String r1) {
        this.sUS = r1;
    }

    public sUS yiw() {
        return this.NB;
    }
}
