package com.bytedance.sdk.open.tiktok.base;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ImageObject implements IMediaObject {
    public ArrayList<String> mImagePaths;

    public ImageObject() {
    }

    public ImageObject(ArrayList<String> r2) {
        ArrayList<String> r0 = new ArrayList();
        this.mImagePaths = r0;
        r0.addAll(r2);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public boolean checkArgs() {
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public void serialize(Bundle r3) {
        r3.putStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH", this.mImagePaths);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public int type() {
        return 2;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.IMediaObject
    public void unserialize(Bundle r2) {
        this.mImagePaths = r2.getStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH");
    }
}
