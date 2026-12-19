package com.yy.appbase.data.Like;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class LikeListBean {
    public List<Uid> list;

    @DontProguardClass
    public static class Uid {

        @SerializedName("like_num")
        public int mLikeNum;

        @SerializedName("new_like_num")
        public int newLikeNum;
        public int stat;
        public long uid;

        public Uid() {
        }
    }

    public LikeListBean() {
        this.list = new ArrayList();
    }
}
