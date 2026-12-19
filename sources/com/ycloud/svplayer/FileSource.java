package com.ycloud.svplayer;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class FileSource implements MediaSource {
    private File mAudioFile;
    private File mFile;

    public FileSource(File r1) {
        this.mFile = r1;
    }

    public FileSource(File r1, File r2) {
        this.mFile = r1;
        this.mAudioFile = r2;
    }

    @Override // com.ycloud.svplayer.MediaSource
    public MediaExtractor getAudioExtractor() throws IOException {
        if (this.mAudioFile == null) goto L6;
        MediaExtractor r0 = new MediaExtractor(1);
        r0.setDataSource(this.mAudioFile.getAbsolutePath());
        return r0;
    L6:
        return null;
    }

    public File getAudioFile() {
        return this.mAudioFile;
    }

    public File getFile() {
        return this.mFile;
    }

    @Override // com.ycloud.svplayer.MediaSource
    public MediaExtractor getVideoExtractor() throws IOException {
        MediaExtractor r0 = new MediaExtractor(0);
        r0.setDataSource(this.mFile.getAbsolutePath());
        return r0;
    }
}
