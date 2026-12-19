package org.apache.commons.io;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class DirectoryWalker$CancelException extends IOException {
    private static final long serialVersionUID = 1347339620135041008L;
    private int depth;
    private File file;

    public DirectoryWalker$CancelException(File r2, int r3) {
        this("Operation Cancelled", r2, r3);
    }

    public DirectoryWalker$CancelException(String r1, File r2, int r3) {
        super(r1);
        this.file = r2;
        this.depth = r3;
    }

    public int getDepth() {
        return this.depth;
    }

    public File getFile() {
        return this.file;
    }
}
