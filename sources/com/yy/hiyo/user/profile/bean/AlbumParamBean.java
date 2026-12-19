package com.yy.hiyo.user.profile.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class AlbumParamBean {

    @SerializedName("add_photos")
    public List<Url> addPhotos;

    @SerializedName("deleted_photos")
    public List<Url> deletedPhotos;

    @SerializedName("photos")
    public List<Url> photos;

    @DontProguardClass
    public static class Url {

        @SerializedName(RemoteMessageConst.Notification.URL)
        public String url;

        public Url() {
        }
    }

    public AlbumParamBean() {
        this.photos = new ArrayList();
        this.deletedPhotos = new ArrayList();
        this.addPhotos = new ArrayList();
    }
}
