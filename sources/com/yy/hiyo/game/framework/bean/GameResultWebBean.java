package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameResultWebBean {
    private GameResultExtBean ext;
    private String nonstr;
    private ResultBean result;
    private String resultrawdata;
    private String sign;
    private int timestamp;

    @DontProguardClass
    public static class ResultBean {
        private String channelid;
        private String gameid;
        private List<String> jifen;
        private String resulttype;
        private String roomid;
        private List<String> users;
        private List<String> winners;

        public ResultBean() {
        }

        public String getChannelid() {
            return this.channelid;
        }

        public String getGameid() {
            return this.gameid;
        }

        public String getResulttype() {
            return this.resulttype;
        }

        public String getRoomid() {
            return this.roomid;
        }

        public List<String> getScore() {
            return this.jifen;
        }

        public List<String> getUsers() {
            return this.users;
        }

        public List<String> getWinners() {
            return this.winners;
        }

        public void setChannelid(String r1) {
            this.channelid = r1;
        }

        public void setGameid(String r1) {
            this.gameid = r1;
        }

        public void setResulttype(String r1) {
            this.resulttype = r1;
        }

        public void setRoomid(String r1) {
            this.roomid = r1;
        }

        public void setScore(List<String> r1) {
            this.jifen = r1;
        }

        public void setUsers(List<String> r1) {
            this.users = r1;
        }

        public void setWinners(List<String> r1) {
            this.winners = r1;
        }

        public String toString() {
            return "ResultBean{gameid='" + this.gameid + "', roomid='" + this.roomid + "', channelid='" + this.channelid + "', resulttype='" + this.resulttype + "', users=" + this.users + ", winners=" + this.winners + '}';
        }
    }

    public GameResultWebBean() {
    }

    public GameResultExtBean getExt() {
        return this.ext;
    }

    public String getNonstr() {
        return this.nonstr;
    }

    public ResultBean getResult() {
        return this.result;
    }

    public String getResultrawdata() {
        return this.resultrawdata;
    }

    public String getSign() {
        return this.sign;
    }

    public int getTimestamp() {
        return this.timestamp;
    }

    public void setExt(GameResultExtBean r1) {
        this.ext = r1;
    }

    public void setNonstr(String r1) {
        this.nonstr = r1;
    }

    public void setResult(ResultBean r1) {
        this.result = r1;
    }

    public void setResultrawdata(String r1) {
        this.resultrawdata = r1;
    }

    public void setSign(String r1) {
        this.sign = r1;
    }

    public void setTimestamp(int r1) {
        this.timestamp = r1;
    }
}
