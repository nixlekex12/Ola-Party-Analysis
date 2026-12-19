package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import okio.Okio;

/* JADX INFO: loaded from: classes4.dex */
class FileRequestHandler extends ContentStreamRequestHandler {
    FileRequestHandler(Context r1) {
        super(r1);
    }

    static int getFileExifRotation(Uri r2) throws IOException {
        return new ExifInterface(r2.getPath()).c("Orientation", 1);
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request r2) {
        return "file".equals(r2.uri.getScheme());
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request r4, int r5) throws IOException {
        return new RequestHandler.Result(null, Okio.source(getInputStream(r4)), Picasso.LoadedFrom.DISK, getFileExifRotation(r4.uri));
    }
}
