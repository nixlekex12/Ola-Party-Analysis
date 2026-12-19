package com.yy.hiyo.login.biz;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class PreGameInfo {
    private PKG pkg;
    private int pkgver;

    @DontProguardClass
    public static final class PKG {
        private String defLang;
        private int devType;
        private boolean grayEnable;
        private List<String> langList;
        private String md5;
        private String pkURL;
        private String ver;

        public PKG() {
        }

        public String getDefLang() {
            return this.defLang;
        }

        public int getDevType() {
            return this.devType;
        }

        public List<String> getLangList() {
            return this.langList;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getPkURL() {
            return this.pkURL;
        }

        public String getVer() {
            return this.ver;
        }

        public boolean isGrayEnable() {
            return this.grayEnable;
        }

        public void setDefLang(String r1) {
            this.defLang = r1;
        }

        public void setDevType(int r1) {
            this.devType = r1;
        }

        public void setGrayEnable(boolean r1) {
            this.grayEnable = r1;
        }

        public void setLangList(List<String> r1) {
            this.langList = r1;
        }

        public void setMd5(String r1) {
            this.md5 = r1;
        }

        public void setPkURL(String r1) {
            this.pkURL = r1;
        }

        public void setVer(String r1) {
            this.ver = r1;
        }
    }

    public PreGameInfo() {
    }

    public PKG getPkg() {
        return this.pkg;
    }

    public int getPkgver() {
        return this.pkgver;
    }

    public void setPkg(PKG r1) {
        this.pkg = r1;
    }

    public void setPkgver(int r1) {
        this.pkgver = r1;
    }
}
