package com.yy.hiyo.game.base;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.utils.json.a;

/* JADX INFO: loaded from: classes8.dex */
public class BarrageInfo {

    @SerializedName("barrage")
    public final Barrage mDanmu;

    @SerializedName("user")
    public final User user;

    public static class Barrage {

        @SerializedName(RemoteMessageConst.Notification.COLOR)
        public final String color;

        @SerializedName("style")
        public final int style;

        @SerializedName("ts")
        public final long ts;

        @SerializedName("txt")
        public final String txt;

        public Barrage(String r1, long r2, String r4) {
            this.ts = r2;
            this.txt = r1;
            this.style = 1;
            this.color = r4;
        }
    }

    public static class User {

        @SerializedName("avatar")
        public String avatar;

        @SerializedName("nick")
        public String nick;

        @SerializedName("sex")
        public int sex;

        @SerializedName("uid")
        public long uid;

        public User(long r1, String r3, String r4, int r5) {
            this.uid = r1;
            this.avatar = r3;
            this.nick = r4;
            this.sex = r5;
        }
    }

    public BarrageInfo(User r5, Barrage r6) {
        this.user = r5;
        this.mDanmu = r6;
        if (g.f == false) goto L10;
        if (r5 == null) goto L9;
        if (r5.uid == 0) goto L9;
        return;
    L9:
        throw new RuntimeException("game danmu invalid,user is null or not valid:" + r5);
    }

    public String toJson() {
        return a.o(this);
    }
}
