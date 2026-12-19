package com.yy.hiyo.game.framework.module.share.share;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class CommonShareData {
    private String content;
    private String goToUrl;
    private String imageUrl;
    private String title;

    public CommonShareData() {
    }

    public String getContent() {
        return this.content;
    }

    public String getGoToUrl() {
        return this.goToUrl;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setGoToUrl(String r1) {
        this.goToUrl = r1;
    }

    public void setImageUrl(String r1) {
        this.imageUrl = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }
}
