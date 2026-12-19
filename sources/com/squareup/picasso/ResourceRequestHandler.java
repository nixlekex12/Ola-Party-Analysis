package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class ResourceRequestHandler extends RequestHandler {
    private final Context context;

    ResourceRequestHandler(Context r1) {
        this.context = r1;
    }

    private static Bitmap decodeResource(Resources r3, int r4, Request r5) {
        BitmapFactory.Options r0 = RequestHandler.createBitmapOptions(r5);
        if (RequestHandler.requiresInSampleSize(r0) == false) goto L6;
        BitmapFactory.decodeResource(r3, r4, r0);
        RequestHandler.calculateInSampleSize(r5.targetWidth, r5.targetHeight, r0, r5);
    L6:
        return BitmapFactory.decodeResource(r3, r4, r0);
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request r2) {
        if (r2.resourceId == 0) goto L7;
        return true;
    L7:
        return "android.resource".equals(r2.uri.getScheme());
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request r3, int r4) throws IOException {
        Resources r5 = Utils.getResources(this.context, r3);
        return new RequestHandler.Result(decodeResource(r5, Utils.getResourceId(r5, r3), r3), Picasso.LoadedFrom.DISK);
    }
}
