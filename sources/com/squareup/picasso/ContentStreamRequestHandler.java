package com.squareup.picasso;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import okio.Okio;

/* JADX INFO: loaded from: classes4.dex */
class ContentStreamRequestHandler extends RequestHandler {
    final Context context;

    ContentStreamRequestHandler(Context r1) {
        this.context = r1;
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request r2) {
        return RemoteMessageConst.Notification.CONTENT.equals(r2.uri.getScheme());
    }

    InputStream getInputStream(Request r2) throws FileNotFoundException {
        return this.context.getContentResolver().openInputStream(r2.uri);
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request r2, int r3) throws IOException {
        return new RequestHandler.Result(Okio.source(getInputStream(r2)), Picasso.LoadedFrom.DISK);
    }
}
