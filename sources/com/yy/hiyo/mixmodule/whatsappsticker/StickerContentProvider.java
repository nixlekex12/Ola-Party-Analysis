package com.yy.hiyo.mixmodule.whatsappsticker;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.wake.AppWakeStat;
import com.yy.base.utils.d1;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class StickerContentProvider extends ContentProvider {
    private UriMatcher a;
    private List<StickerPack> b;

    public StickerContentProvider() {
    }

    private ParcelFileDescriptor a(String r3, String r4) {
        String r5 = com.yy.hiyo.mixmodule.whatsappsticker.utils.b.a(r3);
        if (new File(r5).exists() == true) goto L5;
        return null;
    L5:
        File r6 = new File(r5 + File.separator + r4);
        if (r6.exists() == true) goto L14;
        return null;
    L14:
        return ParcelFileDescriptor.open(r6, 268435456);
    L11:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private Cursor b(@NonNull Uri r5) {
        String r0 = r5.getLastPathSegment();
        Iterator<StickerPack> r1 = this.b.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        StickerPack r2 = r1.next();
        if (r0.equals(r2.identifier) == false) goto L4;
        List<StickerPack> r3 = Collections.singletonList(r2);
    L9:
        return e(r5, r3);
    L10:
        r3 = new ArrayList();
        goto L9
    }

    private ParcelFileDescriptor c(Uri r7) {
        List<String> r0 = r7.getPathSegments();
        if (r0.size() == 3) goto L6;
        g("StickerContentProvider", "path segments should be 3, uri is: " + r7, new Object[0]);
        return null;
    L6:
        String r1 = r0.get(r0.size() - 1);
        String r2 = r0.get(r0.size() - 2);
        if (TextUtils.isEmpty(r2) == false) goto L11;
        g("StickerContentProvider", "identifier is empty, uri: " + r7, new Object[0]);
        return null;
    L11:
        if (TextUtils.isEmpty(r1) == false) goto L14;
        g("StickerContentProvider", "file name is empty, uri: " + r7, new Object[0]);
        return null;
    L14:
        Iterator<StickerPack> r8 = this.b.iterator();
    L16:
        if (r8.hasNext() == false) goto L30;
        StickerPack r3 = r8.next();
        if (r2.equals(r3.identifier) == false) goto L16;
        if (r1.equals(r3.trayImageFile) == true) goto L22;
        Iterator<Sticker> r4 = r3.stickers.iterator();
    L25:
        if (r4.hasNext() == false) goto L16;
        if (r1.equals(r4.next().imageFile) == false) goto L25;
        return a(r2, r1);
    L22:
        return a(r2, r1);
    L30:
        return null;
    }

    private Cursor d(@NonNull Uri r2) {
        return e(r2, this.b);
    }

    @NonNull
    private Cursor e(@NonNull Uri r12, @NonNull List<StickerPack> r13) {
        MatrixCursor r0 = new MatrixCursor(new String[]{"sticker_pack_identifier", "sticker_pack_name", "sticker_pack_publisher", "sticker_pack_icon", "android_play_store_link", "ios_app_download_link", "sticker_pack_publisher_email", "sticker_pack_publisher_website", "sticker_pack_privacy_policy_website", "sticker_pack_license_agreement_website"});
        Iterator<StickerPack> r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L6;
        StickerPack r1 = r14.next();
        MatrixCursor.RowBuilder r2 = r0.newRow();
        r2.add(r1.identifier);
        r2.add(r1.name);
        r2.add(r1.publisher);
        r2.add(r1.trayImageFile);
        r2.add(r1.androidPlayStoreLink);
        r2.add("");
        r2.add(r1.publisherEmail);
        r2.add(r1.publisherWebsite);
        r2.add(r1.privacyPolicyWebsite);
        r2.add(r1.licenseAgreementWebsite);
        goto L4
    L6:
        Context r15 = getContext();
        Objects.requireNonNull(r15);
        r0.setNotificationUri(r15.getContentResolver(), r12);
        return r0;
    }

    @NonNull
    private Cursor f(@NonNull Uri r8) {
        String r0 = r8.getLastPathSegment();
        MatrixCursor r1 = new MatrixCursor(new String[]{"sticker_file_name", "sticker_emoji"});
        Iterator<StickerPack> r2 = this.b.iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        StickerPack r3 = r2.next();
        if (r0.equals(r3.identifier) == false) goto L4;
        Iterator<Sticker> r4 = r3.stickers.iterator();
    L9:
        if (r4.hasNext() == false) goto L4;
        r1.addRow(new Object[]{r4.next().imageFile, ""});
        goto L9
    L11:
        Context r5 = getContext();
        Objects.requireNonNull(r5);
        r1.setNotificationUri(r5.getContentResolver(), r8);
        return r1;
    }

    public static void g(Object r1, String r2, Object... r3) {
        if (d1.q() == false) goto L6;
        com.yy.base.logger.m.l(r1, r2, r3);
        return;
    }

    private void h(List<StickerPack> r12) {
        g("StickerContentProvider", "setStickerAndMatcher stickerPackList size: %s data: %s", new Object[]{Integer.valueOf(com.yy.base.utils.r.t(r12)), r12});
        this.b = r12;
        UriMatcher r1 = new UriMatcher(-1);
        this.a = r1;
        r1.addURI("com.yy.hiyo.stickercontentprovider", "metadata", 1);
        this.a.addURI("com.yy.hiyo.stickercontentprovider", "metadata/*", 2);
        this.a.addURI("com.yy.hiyo.stickercontentprovider", "stickers/*", 3);
        if (com.yy.base.utils.r.f(r12) == false) goto L5;
        return;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r12.size()) goto L22;
        StickerPack r2 = r12.get(r0);
        if (r2 == null) goto L21;
        this.a.addURI("com.yy.hiyo.stickercontentprovider", "stickers_asset/" + r2.identifier + "/" + r2.trayImageFile, 5);
        if (com.yy.base.utils.r.f(r2.stickers) == true) goto L21;
        int r3 = 0;
    L15:
        if (r3 >= r2.stickers.size()) goto L21;
        Sticker r5 = r2.stickers.get(r3);
        if (r5 == null) goto L20;
        this.a.addURI("com.yy.hiyo.stickercontentprovider", "stickers_asset/" + r2.identifier + "/" + r5.imageFile, 4);
    L20:
        r3 = r3 + 1;
    L21:
        r0 = r0 + 1;
        goto L7
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Bundle call(@NonNull String r2, @Nullable String r3, @Nullable Bundle r4) {
        g("StickerContentProvider", "call method: %s", new Object[]{r2});
        if ("notifyUpdateAddStickPackEnd".equals(r2) == false) goto L7;
        List<StickerPack> r5 = d.b().e();
    L5:
        h(r5);
        return null;
    L7:
        if ("notifyUpdateAddStickPackIng".equals(r2) == false) goto L11;
        r5 = a.c().b();
        goto L5
    L11:
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r1, @Nullable String r2, @Nullable String[] r3) {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r4) {
        UriMatcher r0 = this.a;
        if (r0 != null) goto L6;
        g("StickerContentProvider", "getType MATCHER is null", new Object[0]);
        return null;
    L6:
        int r5 = r0.match(r4);
        if (r5 != 1) goto L9;
        return "vnd.android.cursor.dir/vnd.com.yy.hiyo.stickercontentprovider.metadata";
    L9:
        if (r5 != 2) goto L11;
        return "vnd.android.cursor.item/vnd.com.yy.hiyo.stickercontentprovider.metadata";
    L11:
        if (r5 != 3) goto L13;
        return "vnd.android.cursor.dir/vnd.com.yy.hiyo.stickercontentprovider.stickers";
    L13:
        if (r5 != 4) goto L15;
        return "image/webp";
    L15:
        if (r5 == 5) goto L17;
        return null;
    L17:
        return "image/png";
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri r1, @Nullable ContentValues r2) {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        g("StickerContentProvider", "onCreate!!", new Object[0]);
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public ParcelFileDescriptor openFile(@NonNull Uri r3, @NonNull String r4) {
        UriMatcher r5 = this.a;
        if (r5 != null) goto L6;
        g("StickerContentProvider", "openFile MATCHER is null", new Object[0]);
        return null;
    L6:
        int r6 = r5.match(r3);
        if (r6 == 4) goto L13;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return c(r3);
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri r1, @Nullable String[] r2, @Nullable String r3, @Nullable String[] r4, @Nullable String r5) {
        g("StickerContentProvider", "onCreate!!", new Object[0]);
        if (this.a != null) goto L6;
        g("StickerContentProvider", "query MATCHER is null need init", new Object[0]);
        AppWakeStat.a.H("whatsapp");
        h(d.b().e());
    L6:
        if (com.yy.base.utils.r.f(this.b) == false) goto L9;
        g("StickerContentProvider", "query stickerPackList is null", new Object[0]);
        return null;
    L9:
        int r6 = this.a.match(r1);
        if (r6 != 1) goto L14;
        return d(r1);
    L14:
        if (r6 != 2) goto L18;
        return b(r1);
    L18:
        if (r6 == 3) goto L20;
        return null;
    L20:
        return f(r1);
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        throw new UnsupportedOperationException("Not supported");
    }
}
