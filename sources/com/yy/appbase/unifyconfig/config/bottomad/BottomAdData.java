package com.yy.appbase.unifyconfig.config.bottomad;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class BottomAdData {
    public int clickCount;
    public List<BottomItem> items;

    @DontProguardClass
    public static class BottomItem {
        public boolean showAd;
        public int tabId;
        public String tabName;

        public BottomItem() {
        }
    }

    public BottomAdData() {
    }
}
