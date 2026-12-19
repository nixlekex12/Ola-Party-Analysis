package com.bytedance.sdk.open.tiktok.base;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class VideoObject implements IMediaObject {
    public ArrayList<String> mVideoPaths;

    public VideoObject() {
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public boolean checkArgs() {
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public void serialize(Bundle r3) {
        r3.putStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH", this.mVideoPaths);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public int type() {
        return 3;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public void unserialize(Bundle r2) {
        this.mVideoPaths = r2.getStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH");
    }
}
