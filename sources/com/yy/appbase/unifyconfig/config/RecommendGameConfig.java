package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RecommendGameConfig extends a {

    @SerializedName("banner")
    private List<RecommendBanner> a;

    @SerializedName("dynamic_cover")
    private List<RecommendCover> b;

    @DontProguardClass
    public static class RecommendBanner {
        public String id;
        public String imgUrl;
        public boolean isSatisfy;
        public String itemId;
        public String jumpUri;

        public RecommendBanner() {
            this.isSatisfy = true;
        }

        public String toString() {
            return "[id = " + this.id + "\nimgUrl = " + this.imgUrl + "\njumpUri = " + this.jumpUri + "\nisSatisfy = " + this.isSatisfy + "]";
        }
    }

    @DontProguardClass
    public static class RecommendCover {
        public String id;
        public boolean isSatisfy;
        public String videoUrl;

        public RecommendCover() {
            this.isSatisfy = true;
        }

        public String toString() {
            return "[id = " + this.id + "\nvideoUrl = " + this.videoUrl + "\nisSatisfy = " + this.isSatisfy + "]";
        }
    }

    public RecommendGameConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.RECOMMEND_GAMES;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r9) {
        if (com.yy.base.g.f == false) goto L6;
        com.yy.base.logger.m.l("RecommendGameConfig", "configs %s", new Object[]{r9});
    L6:
        if (TextUtils.isEmpty(r9) == false) goto L8;
    L17:
        com.yy.base.logger.m.l("RecommendGameConfig", "config does not have list", new Object[0]);
        return;
    L8:
        if (com.yy.appbase.account.b.n() <= 0) goto L17;
        RecommendGameConfig r10 = (RecommendGameConfig) com.yy.base.utils.json.a.j(r9, RecommendGameConfig.class);     // Catch: Exception -> L14
        if (r10 == null) goto L21;
        this.a = r10.a;     // Catch: Exception -> L14
        this.b = r10.b;     // Catch: Exception -> L14
        return;
    L21:
        return;
    L14:
        e = move-exception;
        com.yy.base.logger.m.l("RecommendGameConfig", "json parse exception : %s", new Object[]{e});
    }
}
