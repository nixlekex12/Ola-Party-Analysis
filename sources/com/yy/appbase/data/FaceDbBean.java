package com.yy.appbase.data;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import io.objectbox.annotation.Uid;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class FaceDbBean implements com.yy.appbase.data.b {
    boolean available;
    long banned;
    int cases;
    boolean cold;
    long endTime;

    @Index
    String faceId;

    @Id
    public long id;
    boolean isOffline;

    @Transient
    List<a> mRandoms;

    @SerializedName("svga_url")
    @Uid
    String mSvgaurl;
    String md5;
    String name;
    String randomResult;
    private boolean settle;
    long tabId;
    int tabType;

    @Transient
    boolean tempAvailable;

    @Transient
    int themeId;
    String thumbnail;
    int type;

    public static class a {

        @SerializedName("key")
        public String a;

        @SerializedName("lowerbound")
        public int b;

        @SerializedName("upperbound")
        public int c;

        public a() {
        }
    }

    public static class b {

        @SerializedName("key")
        public String a;

        @SerializedName("rand_val")
        public int b;

        public b() {
        }
    }

    public FaceDbBean() {
        this.mRandoms = new ArrayList();
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return com.yy.appbase.data.a.a(this);
    }

    public long getBanned() {
        return this.banned;
    }

    public int getCases() {
        return this.cases;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public String getFaceId() {
        return this.faceId;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.faceId;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return com.yy.appbase.data.a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return com.yy.appbase.data.a.c(this);
    }

    public String getMd5() {
        return this.md5;
    }

    public String getName() {
        return this.name;
    }

    public String getRandomResult() {
        return this.randomResult;
    }

    public List<a> getRandoms() {
        return this.mRandoms;
    }

    public String getSvgaurl() {
        return this.mSvgaurl;
    }

    public long getTabId() {
        return this.tabId;
    }

    public int getTabType() {
        return this.tabType;
    }

    public int getThemeId() {
        return this.themeId;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public int getType() {
        return this.type;
    }

    public boolean isAvailable() {
        if (this.available == false) goto L5;
    L8:
        return true;
    L5:
        if (this.tempAvailable == true) goto L8;
        return false;
    }

    public boolean isCold() {
        return this.cold;
    }

    public boolean isOffline() {
        return this.isOffline;
    }

    public boolean isSettle() {
        return true;
    }

    public boolean isTempAvailable() {
        return this.tempAvailable;
    }

    public void setAvailable(boolean r1) {
        this.available = r1;
        this.tempAvailable = r1;
    }

    public void setBanned(long r1) {
        this.banned = r1;
    }

    public void setCases(int r1) {
        this.cases = r1;
    }

    public void setCold(boolean r1) {
        this.cold = r1;
    }

    public void setEndTime(long r1) {
        this.endTime = r1;
    }

    public void setFaceId(String r1) {
        this.faceId = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setMd5(String r1) {
        this.md5 = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setOffline(boolean r1) {
        this.isOffline = r1;
    }

    public void setRandomResult(String r1) {
        this.randomResult = r1;
    }

    public void setRandoms(List<a> r2) {
        if (r2 == null) goto L5;
        this.mRandoms.clear();
        this.mRandoms.addAll(r2);
        return;
    }

    public void setSettle(boolean r1) {
        this.settle = r1;
    }

    public void setSvgaurl(String r1) {
        this.mSvgaurl = r1;
    }

    public void setTabId(long r1) {
        this.tabId = r1;
    }

    public void setTabType(int r1) {
        this.tabType = r1;
    }

    public void setTempAvailable(boolean r1) {
        this.tempAvailable = r1;
    }

    public void setThemeId(int r1) {
        this.themeId = r1;
    }

    public void setThumbnail(String r1) {
        this.thumbnail = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }
}
