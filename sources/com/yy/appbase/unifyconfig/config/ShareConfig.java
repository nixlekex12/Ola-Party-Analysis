package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class ShareConfig extends a {
    ConcurrentHashMap<String, ShareConfigData> a;

    @DontProguardClass
    public class ShareConfigData {
        private String content;
        private Map<String, Map<String, String>> ext;
        private String languageId;

        @SerializedName("download_url")
        private String mDownloadUrl;

        @SerializedName("image_url")
        private String mImageUrl;
        final /* synthetic */ ShareConfig this$0;

        public ShareConfigData(ShareConfig r1) {
            this.this$0 = r1;
        }

        public String getContent() {
            return this.content;
        }

        public String getDownloadUrl() {
            return this.mDownloadUrl;
        }

        public Map<String, String> getExtByKey(String r2) {
            Map<String, Map<String, String>> r0 = this.ext;
            if (r0 != null) goto L5;
            return null;
        L5:
            return r0.get(r2);
        }

        public String getImageUrl() {
            return this.mImageUrl;
        }

        public String getLanguageId() {
            return this.languageId;
        }

        public void setContent(String r1) {
            this.content = r1;
        }

        public void setDownloadUrl(String r1) {
            this.mDownloadUrl = r1;
        }

        public void setImageUrl(String r1) {
            this.mImageUrl = r1;
        }

        public void setLanguageId(String r1) {
            this.languageId = r1;
        }
    }

    public ShareConfig() {
        this.a = new ConcurrentHashMap();
    }

    public ShareConfigData a(String r2) {
        if (this.a.get(r2) == null) goto L7;
        ShareConfigData r3 = this.a.get(r2);
    L6:
        return r3;
    L7:
        r3 = this.a.get("en");
        goto L6
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.SHARE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (com.yy.base.g.f == false) goto L14;
        if (r4 == null) goto L14;
        com.yy.base.logger.m.l("ShareConfig", "configs = " + r4, new Object[0]);
    L14:
        Iterator r5 = com.yy.base.utils.json.a.i(r4, ShareConfigData.class).iterator();     // Catch: Exception -> L11
    L8:
        if (r5.hasNext() == false) goto L18;
        ShareConfigData r0 = (ShareConfigData) r5.next();     // Catch: Exception -> L11
        this.a.put(r0.getLanguageId(), r0);     // Catch: Exception -> L11
        goto L8
    L18:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }
}
