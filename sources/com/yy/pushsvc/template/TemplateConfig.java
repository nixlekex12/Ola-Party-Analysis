package com.yy.pushsvc.template;

import com.live.party.R;
import com.yy.pushsvc.IImgFailCallback;
import com.yy.pushsvc.IShowTemplate;

/* JADX INFO: loaded from: classes10.dex */
public class TemplateConfig {
    private String efoxAppid;
    private boolean enble;
    private com.yy.pushglide.a glideListener;
    private IImgFailCallback imgFailCallback;
    private int largeIconResourceId;
    private boolean largeImgPriority;
    private IShowTemplate showTemplateListener;
    private int smallIconResourceId;

    public TemplateConfig() {
        this.largeIconResourceId = R.drawable.yy_bear_logo;
        this.smallIconResourceId = R.drawable.yy_bear_logo;
        this.efoxAppid = "";
        this.enble = true;
    }

    public TemplateConfig(int r1, int r2, IImgFailCallback r3, String r4, boolean r5, boolean r6, IShowTemplate r7) {
        this.largeIconResourceId = r1;
        this.smallIconResourceId = r2;
        this.imgFailCallback = r3;
        this.efoxAppid = r4;
        this.enble = r5;
        this.largeImgPriority = r6;
        this.showTemplateListener = r7;
    }

    public String getEfoxAppid() {
        return this.efoxAppid;
    }

    public com.yy.pushglide.a getGlideListener() {
        return this.glideListener;
    }

    public IImgFailCallback getImgFailCallback() {
        return this.imgFailCallback;
    }

    public int getLargeIconResourceId() {
        return this.largeIconResourceId;
    }

    public IShowTemplate getShowTemplateListener() {
        return this.showTemplateListener;
    }

    public int getSmallIconResourceId() {
        return this.smallIconResourceId;
    }

    public boolean isEnble() {
        return this.enble;
    }

    public boolean isLargeImgPriority() {
        return this.largeImgPriority;
    }

    public void setEfoxAppid(String r1) {
        this.efoxAppid = r1;
    }

    public void setEnble(boolean r1) {
        this.enble = r1;
    }

    public void setGlideListener(com.yy.pushglide.a r1) {
        this.glideListener = r1;
    }

    public void setImgFailCallback(IImgFailCallback r1) {
        this.imgFailCallback = r1;
    }

    public void setLargeIconResourceId(int r1) {
        this.largeIconResourceId = r1;
    }

    public void setLargeImgPriority(boolean r1) {
        this.largeImgPriority = r1;
    }

    public void setShowTemplateListener(IShowTemplate r1) {
        this.showTemplateListener = r1;
    }

    public void setSmallIconResourceId(int r1) {
        this.smallIconResourceId = r1;
    }
}
