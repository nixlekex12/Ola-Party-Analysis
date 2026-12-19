package com.yy.hiyo.channel.component.theme;

import android.text.TextUtils;
import androidx.lifecycle.t;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final enum ThemeResManager extends Enum<ThemeResManager> {
    private static final /* synthetic */ ThemeResManager[] $VALUES = null;
    public static final ThemeResManager INSTANCE = null;
    private Map<String, t<ThemeItemBean>> mPartyThemeIdMap;
    private Map<String, Integer> mTagThemeMap;

    static {
        ThemeResManager r0 = new ThemeResManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new ThemeResManager[]{r0};
    }

    private ThemeResManager(String r1, int r2) {
        super(r1, r2);
        this.mTagThemeMap = new HashMap();
        this.mPartyThemeIdMap = new HashMap();
    }

    public static ThemeResManager valueOf(String r1) {
        return (ThemeResManager) Enum.valueOf(ThemeResManager.class, r1);
    }

    public static ThemeResManager[] values() {
        return (ThemeResManager[]) $VALUES.clone();
    }

    public ThemeItemBean getCurrentPartyTheme(String r3) {
        if (r.e(r3) == false) goto L5;
        return null;
    L5:
        t<ThemeItemBean> r4 = this.mPartyThemeIdMap.get(r3);
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.f();
    }

    public int getThemeByTag(String r2) {
        return this.mTagThemeMap.get(r2).intValue();
    }

    public void setPartyTheme(String r6, ThemeItemBean r7) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setPartyTheme roomId is null", new Object[0]);
        return;
    L6:
        t<ThemeItemBean> r0 = this.mPartyThemeIdMap.get(r6);
        if (r0 != null) goto L10;
        r0 = new t();
        this.mPartyThemeIdMap.put(r6, r0);
    L10:
        if (r7 == null) goto L12;
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setPartyTheme roomId:%s, theme:%s, url:%s", new Object[]{r6, Integer.valueOf(r7.getThemeId()), r7.getUrl()});
        r0.q(r7);
        return;
    L12:
        r0.q(null);
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "setPartyTheme roomId:%s, theme is null", new Object[]{r6});
    }

    public void setTagThemeMap(String r2, int r3) {
        this.mTagThemeMap.put(r2, Integer.valueOf(r3));
    }
}
