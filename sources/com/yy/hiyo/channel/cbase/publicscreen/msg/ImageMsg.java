package com.yy.hiyo.channel.cbase.publicscreen.msg;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes6.dex */
public class ImageMsg extends BaseImMsg {

    @KvoFieldAnnotation(name = "dataChange")
    private Object dataChange;
    private int emojiType;
    private int high;
    private String imageUrl;

    @KvoFieldAnnotation(name = "localPath")
    private String localPath;
    private String nanoUrl;
    private float scale;
    private boolean shareImage;
    private int urlFrom;
    private int width;

    public static class a {
        public static int f = 1;
        public int a;
        public int b;
        public String c;
        public int d;
        public int e;

        static {
        }

        public a() {
        }
    }

    public ImageMsg() {
        this.scale = 1.0f;
    }

    public ImageMsg(BaseImMsg r1) {
        super(r1);
        this.scale = 1.0f;
    }

    public Object getDataChange() {
        return this.dataChange;
    }

    public int getEmojiType() {
        return this.emojiType;
    }

    public int getHigh() {
        return this.high;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getNanoUrl() {
        return this.nanoUrl;
    }

    public float getScale() {
        return this.scale;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        if (isRevokeMsg() == false) goto L7;
        return super.getSessionTips();
    L7:
        return p1.o("%s: %s", new Object[]{getNick(), x0.k(R.string.img_tag)});
    }

    public int getUrlFrom() {
        return this.urlFrom;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isEmojiImage() {
        if (this.emojiType != a.f) goto L5;
    L8:
        return true;
    L5:
        if (isGifWithFileName() == true) goto L8;
        return false;
    }

    public boolean isGifWithFileName() {
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    L4:
        if (TextUtils.isEmpty(this.imageUrl) == false) goto L6;
        return false;
    L6:
        int r1 = this.imageUrl.lastIndexOf(".");     // Catch: Exception -> L8
        return this.imageUrl.substring(r1).contains("gif");
    }

    public boolean isShareImage() {
        return this.shareImage;
    }

    public void setDataChange(Object r2) {
        setValue("dataChange", r2);
    }

    public void setEmojiType(int r1) {
        this.emojiType = r1;
    }

    public void setHigh(int r1) {
        this.high = r1;
    }

    public void setImageUrl(String r1) {
        this.imageUrl = r1;
    }

    public void setLocalPath(String r2) {
        setValue("localPath", r2);
    }

    public void setNanoUrl(String r1) {
        this.nanoUrl = r1;
    }

    public void setScale(float r1) {
        this.scale = r1;
    }

    public void setShareImage(boolean r1) {
        this.shareImage = r1;
    }

    public void setUrlFrom(int r1) {
        this.urlFrom = r1;
    }

    public void setWidth(int r1) {
        this.width = r1;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return super.toString();
    L7:
        return "ImageMsg{imageUrl='" + this.imageUrl + "'width='" + this.width + "'high='" + this.high + "'scale='" + this.scale + "'localPath='" + this.localPath + "'dataChange='" + this.dataChange + "'super='" + super.toString() + "'}";
    }
}
