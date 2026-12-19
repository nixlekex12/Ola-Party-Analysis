package org.jsoup;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class UncheckedIOException extends RuntimeException {
    public UncheckedIOException(IOException r1) {
        super(r1);
    }

    public UncheckedIOException(String r2) {
        super(new IOException(r2));
    }

    public IOException ioException() {
        return (IOException) getCause();
    }
}
