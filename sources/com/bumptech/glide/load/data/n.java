package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class n extends l<InputStream> {
    private static final UriMatcher d = null;

    static {
        UriMatcher r0 = new UriMatcher(-1);
        d = r0;
        r0.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        r0.addURI("com.android.contacts", "contacts/lookup/*", 1);
        r0.addURI("com.android.contacts", "contacts/#/photo", 2);
        r0.addURI("com.android.contacts", "contacts/#", 3);
        r0.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        r0.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public n(ContentResolver r1, Uri r2) {
        super(r1, r2);
    }

    private InputStream h(Uri r3, ContentResolver r4) throws FileNotFoundException {
        int r0 = d.match(r3);
        if (r0 != 1) goto L5;
    L12:
        Uri r5 = ContactsContract.Contacts.lookupContact(r4, r3);
        if (r5 == null) goto L17;
        return i(r4, r5);
    L17:
        throw new FileNotFoundException("Contact cannot be found");
    L5:
        if (r0 == 3) goto L11;
        if (r0 == 5) goto L12;
        return r4.openInputStream(r3);
    L11:
        return i(r4, r3);
    }

    private InputStream i(ContentResolver r2, Uri r3) {
        return ContactsContract.Contacts.openContactPhotoInputStream(r2, r3, true);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.l
    protected /* bridge */ /* synthetic */ void d(InputStream r1) throws IOException {
        f(r1);
    }

    @Override // com.bumptech.glide.load.data.l
    protected /* bridge */ /* synthetic */ InputStream e(Uri r1, ContentResolver r2) throws FileNotFoundException {
        return g(r1, r2);
    }

    protected void f(InputStream r1) throws IOException {
        r1.close();
    }

    protected InputStream g(Uri r3, ContentResolver r4) throws FileNotFoundException {
        InputStream r5 = h(r3, r4);
        if (r5 == null) goto L6;
        return r5;
    L6:
        throw new FileNotFoundException("InputStream is null for " + r3);
    }
}
