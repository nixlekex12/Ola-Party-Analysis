package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class VoiceFilterConfig extends a {
    public VoiceFilterConfigData a;

    @DontProguardClass
    public class VoiceFilterConfigData {
        public boolean isopen;
        final /* synthetic */ VoiceFilterConfig this$0;
        public List<VoiceFilterConfigItem> voicefilterlist;

        @DontProguardClass
        public class VoiceFilterConfigItem {
            public int id;
            public String name;
            final /* synthetic */ VoiceFilterConfigData this$1;
            public String url;

            public VoiceFilterConfigItem(VoiceFilterConfigData r1) {
                this.this$1 = r1;
            }
        }

        public VoiceFilterConfigData(VoiceFilterConfig r1) {
            this.this$0 = r1;
        }
    }

    public VoiceFilterConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.VOICE_FILTER_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return;
    L10:
        this.a = (VoiceFilterConfigData) com.yy.base.utils.json.a.j(r3, VoiceFilterConfigData.class);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d(this, "parse VoiceFilterConfigData failed : " + e.toString(), new Object[0]);
    }
}
