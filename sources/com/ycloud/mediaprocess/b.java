package com.ycloud.mediaprocess;

import android.text.TextUtils;
import com.ycloud.mediarecord.MediaBase;

/* JADX INFO: loaded from: classes4.dex */
public class b extends MediaBase {
    static {
    }

    public b() {
    }

    @Override // com.ycloud.mediarecord.MediaBase
    public boolean executeCmd(String r1) {
        return super.executeCmd(r1);
    }

    public boolean g(String r3, String r4, double r5, double r7) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return false;
    L8:
        return executeCmd("ffmpeg -y -i \"" + r3 + "\" -ar 44100 -ss " + r5 + " -t " + r7 + " \"" + r4 + "\"");
    }

    public boolean h(String r3, String r4) {
        return executeCmd("ffmpeg -y -i \"" + r3 + "\" -vn -ar 44100 \"" + r4 + "\"");
    }
}
