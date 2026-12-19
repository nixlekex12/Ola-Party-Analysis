package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.io.InputStream;
import okio.Okio;

/* JADX INFO: loaded from: classes4.dex */
class ContactsPhotoRequestHandler extends RequestHandler {
    private static final UriMatcher matcher = null;
    private final Context context;

    static {
        UriMatcher r0 = new UriMatcher(-1);
        matcher = r0;
        r0.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        r0.addURI("com.android.contacts", "contacts/lookup/*", 1);
        r0.addURI("com.android.contacts", "contacts/#/photo", 2);
        r0.addURI("com.android.contacts", "contacts/#", 3);
        r0.addURI("com.android.contacts", "display_photo/#", 4);
    }

    ContactsPhotoRequestHandler(Context r1) {
        this.context = r1;
    }

    private InputStream getInputStream(Request r5) throws IOException {
        ContentResolver r0 = this.context.getContentResolver();
        Uri r6 = r5.uri;
        int r1 = matcher.match(r6);
        if (r1 != 1) goto L5;
        r6 = ContactsContract.Contacts.lookupContact(r0, r6);
        if (r6 != null) goto L20;
        return null;
    L20:
        return ContactsContract.Contacts.openContactPhotoInputStream(r0, r6, true);
    L5:
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L14;
        throw new IllegalStateException("Invalid uri: " + r6);
    L14:
        return r0.openInputStream(r6);
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request r4) {
        Uri r0 = r4.uri;
        if (RemoteMessageConst.Notification.CONTENT.equals(r0.getScheme()) == true) goto L5;
    L9:
        return false;
    L5:
        if (ContactsContract.Contacts.CONTENT_URI.getHost().equals(r0.getHost()) == false) goto L9;
        if (matcher.match(r4.uri) == (-1)) goto L9;
        return true;
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request r2, int r3) throws IOException {
        InputStream r4 = getInputStream(r2);
        if (r4 != null) goto L7;
        return null;
    L7:
        return new RequestHandler.Result(Okio.source(r4), Picasso.LoadedFrom.DISK);
    }
}
