package com.yy.hiyo.module.splash;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class SplashShowData {
    public String lastShowSplashId;
    public long lastUpdateTime;
    public List<SplashShow> mSplashShows;

    @DontProguardClass
    public static final class SplashShow {
        public boolean hasClick;
        public int showTimes;
        public String splashId;
        public int todayShowTimes;

        public SplashShow() {
        }

        public boolean isValid(long r5, long r7) {
            com.yy.base.logger.m.l("SplashShow", this + ", showCount = " + r5 + ", maxTodayCount = " + r7, new Object[0]);
            if (this.showTimes < r5) goto L5;
            return false;
        L5:
            if (this.hasClick == false) goto L7;
            return false;
        L7:
            if (r7 > 0) goto L9;
        L10:
            return true;
        L9:
            if (this.todayShowTimes < r7) goto L10;
            return false;
        }

        public String toString() {
            return "SplashShow{splashId='" + this.splashId + "', showTimes=" + this.showTimes + ", hasClick=" + this.hasClick + ", todayShowTimes=" + this.todayShowTimes + '}';
        }
    }

    public SplashShowData() {
        this.mSplashShows = new CopyOnWriteArrayList();
    }
}
