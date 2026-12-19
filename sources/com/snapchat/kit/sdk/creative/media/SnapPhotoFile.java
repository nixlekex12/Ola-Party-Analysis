package com.snapchat.kit.sdk.creative.media;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class SnapPhotoFile {
    private File a;

    SnapPhotoFile(@NonNull File r1) {
        this.a = r1;
    }

    @NonNull
    public File getPhotoFile() {
        return this.a;
    }
}
