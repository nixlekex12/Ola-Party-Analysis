package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class TeamMultiGameConfigData extends a {
    private static ArrayList<String> sGameKeys;
    private ConcurrentHashMap<String, GameConfigItem> mGameConfigs;

    @DontProguardClass
    public static class GameConfigItem {
        private int gamebackbtnshow;
        private String gameid;
        private String gamename;
        private int guideswitch;
        private String modeCenterGuide;
        private List<TemplateListBean> templateList;

        @DontProguardClass
        public static class TemplateListBean {
            private String bgurl;
            private String bgurlLandscape;
            private int bgurlninepatch;
            private int facebooklogintype;
            private String guideurl;
            private int id;
            private String sharecontent;
            private String shareimage;
            private String sharesubtitle;
            private String sharetitle;
            private String shareurl;

            public TemplateListBean() {
            }

            public String getBgurl() {
                return this.bgurl;
            }

            public String getBgurlLandscape() {
                return this.bgurlLandscape;
            }

            public int getBgurlninepatch() {
                return this.bgurlninepatch;
            }

            public int getFacebooklogintype() {
                return this.facebooklogintype;
            }

            public String getGuideurl() {
                return this.guideurl;
            }

            public int getId() {
                return this.id;
            }

            public String getSharecontent() {
                return this.sharecontent;
            }

            public String getShareimage() {
                return this.shareimage;
            }

            public String getSharesubtitle() {
                return this.sharesubtitle;
            }

            public String getSharetitle() {
                return this.sharetitle;
            }

            public String getShareurl() {
                return this.shareurl;
            }

            public void setBgurl(String r1) {
                this.bgurl = r1;
            }

            public void setBgurlLandscape(String r1) {
                this.bgurlLandscape = r1;
            }

            public void setBgurlninepatch(int r1) {
                this.bgurlninepatch = r1;
            }

            public void setFacebooklogintype(int r1) {
                this.facebooklogintype = r1;
            }

            public void setGuideurl(String r1) {
                this.guideurl = r1;
            }

            public void setId(int r1) {
                this.id = r1;
            }

            public void setSharecontent(String r1) {
                this.sharecontent = r1;
            }

            public void setShareimage(String r1) {
                this.shareimage = r1;
            }

            public void setSharesubtitle(String r1) {
                this.sharesubtitle = r1;
            }

            public void setSharetitle(String r1) {
                this.sharetitle = r1;
            }

            public void setShareurl(String r1) {
                this.shareurl = r1;
            }
        }

        public GameConfigItem() {
        }

        public int getGamebackbtnshow() {
            return this.gamebackbtnshow;
        }

        public String getGameid() {
            return this.gameid;
        }

        public String getGamename() {
            return this.gamename;
        }

        public int getGuideswitch() {
            return this.guideswitch;
        }

        public String getModeCenterGuide() {
            return this.modeCenterGuide;
        }

        public List<TemplateListBean> getTemplateList() {
            return this.templateList;
        }

        public void setGamebackbtnshow(int r1) {
            this.gamebackbtnshow = r1;
        }

        public void setGameid(String r1) {
            this.gameid = r1;
        }

        public void setGamename(String r1) {
            this.gamename = r1;
        }

        public void setGuideswitch(int r1) {
            this.guideswitch = r1;
        }

        public void setModeCenterGuide(String r1) {
            this.modeCenterGuide = r1;
        }

        public void setTemplateList(List<TemplateListBean> r1) {
            this.templateList = r1;
        }
    }

    static {
        ArrayList<String> r0 = new ArrayList();
        sGameKeys = r0;
        r0.add("wolfgame");
    }

    public TeamMultiGameConfigData() {
        this.mGameConfigs = new ConcurrentHashMap();
    }

    private void parseItem(JSONObject r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        GameConfigItem r0 = (GameConfigItem) com.yy.base.utils.json.a.j(r4.toString(), GameConfigItem.class);     // Catch: Throwable -> L6
        this.mGameConfigs.put(r0.getGameid(), r0);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.yy.base.logger.m.e("TeamMultiGameConfigData", th);
        com.yy.base.logger.m.l("TeamMultiGameConfigData", "parseItem value %s", new Object[]{r4});
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.TEAM_GAME_MULTI_CONFIG;
    }

    public GameConfigItem getGame(String r2) {
        return this.mGameConfigs.get(r2);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("TeamMultiGameConfigData", "configs %s", new Object[]{r7});
    L5:
        this.mConfigContent = r7;
        JSONObject r1 = com.yy.base.utils.json.a.f(r7);     // Catch: Throwable -> L17
        this.mGameConfigs.clear();     // Catch: Throwable -> L17
        if (r1.has("gamelist") == true) goto L9;
        return;
    L9:
        JSONArray r0 = r1.getJSONArray("gamelist");     // Catch: Throwable -> L17
        int r2 = 0;
    L11:
        if (r2 >= r0.length()) goto L24;
        JSONObject r5 = r0.optJSONObject(r2);     // Catch: Throwable -> L17
        if (r5 == null) goto L16;
        parseItem(r5);     // Catch: Throwable -> L17
    L16:
        r2 = r2 + 1;
        goto L11
    L24:
        return;
    L17:
        com.yy.base.logger.m.l("TeamMultiGameConfigData", "parseConfig %s", new Object[]{r7});
    }
}
