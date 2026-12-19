package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes6.dex */
public class VideoMsg extends BaseImMsg {
    private String coverUrl;

    @KvoFieldAnnotation(name = "dataChange")
    private Object dataChange;
    private long duration;
    private int height;

    @KvoFieldAnnotation(name = "localCoverPath")
    private String localCoverPath;
    private String localPath;
    private String videoUrl;
    private int width;

    public VideoMsg() {
    }

    public VideoMsg(BaseImMsg r1) {
        super(r1);
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public Object getDataChange() {
        return this.dataChange;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public String getLocalCoverPath() {
        return this.localCoverPath;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        if (isRevokeMsg() == false) goto L7;
        return super.getSessionTips();
    L7:
        return p1.o("%s: %s", new Object[]{getNick(), x0.k(R.string.title_video_session_msg)});
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public int getWidth() {
        return this.width;
    }

    public void setCoverUrl(String r1) {
        this.coverUrl = r1;
    }

    public void setDataChange(Object r2) {
        setValue("dataChange", r2);
    }

    public void setDuration(long r1) {
        this.duration = r1;
    }

    public void setHeight(int r1) {
        this.height = r1;
    }

    public void setLocalCoverPath(String r2) {
        setValue("localCoverPath", r2);
    }

    public void setLocalPath(String r1) {
        this.localPath = r1;
    }

    public void setVideoUrl(String r1) {
        this.videoUrl = r1;
    }

    public void setWidth(int r1) {
        this.width = r1;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return super.toString();
    L7:
        return "VideoMsg{videoUrl='" + this.videoUrl + "'coverUrl='" + this.coverUrl + "'width='" + this.width + "'height='" + this.height + "'duration='" + this.duration + "'localPath='" + this.localPath + "'localCoverPath='" + this.localCoverPath + "'super='" + super.toString() + "'}";
    }
}
