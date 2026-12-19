package com.yy.hiyo.game.base.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameShareConfig extends a {

    @SerializedName("type")
    public List<String> shareType;

    @DontProguardClass
    public class HomePushViewConfigData {
        private String content;
        private Map<String, Map<String, String>> ext;
        private String languageId;

        @SerializedName("download_url")
        private String mDownloadUrl;

        @SerializedName("image_url")
        private String mImageUrl;
        final /* synthetic */ GameShareConfig this$0;

        public HomePushViewConfigData(GameShareConfig r1) {
            this.this$0 = r1;
        }
    }

    public GameShareConfig() {
    }

    static /* synthetic */ void access$000(GameShareConfig r0, String r1) {
        r0.parseConfigInner(r1);
    }

    private void parseConfigInner(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        this.shareType = ((GameShareConfig) com.yy.base.utils.json.a.j(r2, GameShareConfig.class)).shareType;
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GAME_SHARE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(final String r2) {
        if (u.O() == false) goto L5;
        parseConfigInner(r2);
        return;
    L5:
        u.q(new AnonymousClass1(this, r2));
    }
}
