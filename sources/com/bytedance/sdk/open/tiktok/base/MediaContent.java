package com.bytedance.sdk.open.tiktok.base;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class MediaContent {
    public IMediaObject mMediaObject;

    public static class Builder {
        public Builder() {
        }

        @SuppressLint({"LongLogTag"})
        public static MediaContent fromBundle(Bundle r4) {
            MediaContent r1 = new MediaContent();
            String r2 = r4.getString("_dyobject_identifier_");
            if (r2 != null) goto L5;
        L13:
            return r1;
        L5:
            if (r2.length() <= 0) goto L13;
        L11:
            e = move-exception;
            Log.e("AWEME.SDK.MediaContent", "get media object from bundle failed: unknown ident " + r2 + ", ex = " + e.getMessage());
            goto L13
        L7:
            if (r2.contains("sdk") == false) goto L9;
            r2 = r2.replace("sdk", "sdk.account");     // Catch: Exception -> L11
        L9:
            IMediaObject r0 = (IMediaObject) Class.forName(r2).newInstance();     // Catch: Exception -> L11
            r1.mMediaObject = r0;     // Catch: Exception -> L11
            r0.unserialize(r4);     // Catch: Exception -> L11
            return r1;
        }

        public static Bundle toBundle(MediaContent r2) {
            Bundle r0 = new Bundle();
            IMediaObject r3 = r2.mMediaObject;
            if (r3 == null) goto L15;
            r3.serialize(r0);
            ArrayList<String> r4 = r0.getStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH");
            ArrayList<String> r1 = r0.getStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH");
            if (r1 != null) goto L7;
        L9:
            String r5 = "";
        L10:
            if (r4 != null) goto L12;
        L14:
            r0.putString("_dyobject_identifier_", r5);
            goto L15
        L12:
            if (r4.size() == 0) goto L14;
            r5 = "com.ss.android.ugc.aweme.opensdk.share.base.TikTokImageObject";
            goto L14
        L7:
            if (r1.size() == 0) goto L9;
            r5 = "com.ss.android.ugc.aweme.opensdk.share.base.TikTokVideoObject";
        L15:
            return r0;
        }
    }

    public MediaContent() {
    }

    public MediaContent(IMediaObject r1) {
        this.mMediaObject = r1;
    }

    public final boolean checkArgs() {
        return this.mMediaObject.checkArgs();
    }

    public final int getType() {
        IMediaObject r0 = this.mMediaObject;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.type();
    }
}
