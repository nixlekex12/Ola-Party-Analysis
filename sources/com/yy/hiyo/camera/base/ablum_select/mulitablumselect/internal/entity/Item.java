package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;

/* JADX INFO: loaded from: classes6.dex */
public class Item implements Parcelable {
    public static final Parcelable.Creator<Item> CREATOR = null;
    public final long duration;
    public final int height;
    public final long id;
    public final String mimeType;
    public final long size;
    public final Uri uri;
    public final int width;

    class a implements Parcelable.Creator<Item> {
        a() {
        }

        @Nullable
        public Item a(Parcel r3) {
            return new Item(r3, null);
        }

        public Item[] b(int r1) {
            return new Item[r1];
        }

        @Override // android.os.Parcelable.Creator
        @Nullable
        public /* bridge */ /* synthetic */ Item createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Item[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    private Item(long r1, String r3, long r4, long r6, int r8, int r9) {
        this.id = r1;
        this.mimeType = r3;
        if (isImage() == false) goto L6;
        Uri r5 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L9:
        this.uri = ContentUris.withAppendedId(r5, r1);
        this.size = r4;
        this.duration = r6;
        this.width = r8;
        this.height = r9;
        return;
    L6:
        if (isVideo() == false) goto L8;
        r5 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L9
    L8:
        r5 = MediaStore.Files.getContentUri("external");
        goto L9
    }

    private Item(Parcel r3) {
        this.id = r3.readLong();
        this.mimeType = r3.readString();
        this.uri = (Uri) r3.readParcelable(Uri.class.getClassLoader());
        this.size = r3.readLong();
        this.duration = r3.readLong();
        this.width = r3.readInt();
        this.height = r3.readInt();
    }

    /* synthetic */ Item(Parcel r1, a r2) {
        this(r1);
    }

    public static Item valueOf(Cursor r11) {
        return new Item(r11.getLong(r11.getColumnIndex("_id")), r11.getString(r11.getColumnIndex("mime_type")), r11.getLong(r11.getColumnIndex("_size")), r11.getLong(r11.getColumnIndex("duration")), r11.getInt(r11.getColumnIndex("width")), r11.getInt(r11.getColumnIndex("height")));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r7) {
        if ((r7 instanceof Item) == true) goto L5;
        return false;
    L5:
        Item r8 = (Item) r7;
        if (this.id != r8.id) goto L29;
        String r0 = this.mimeType;
        if (r0 == null) goto L12;
        if (r0.equals(r8.mimeType) == false) goto L12;
    L15:
        Uri r1 = this.uri;
        if (r1 == null) goto L20;
        if (r1.equals(r8.uri) == false) goto L20;
    L24:
        if (this.size == r8.size) goto L26;
        return false;
    L26:
        if (this.duration != r8.duration) goto L35;
        return true;
    L35:
        return false;
    L20:
        if (this.uri == null) goto L22;
        return false;
    L22:
        if (r8.uri == null) goto L24;
        return false;
    L12:
        if (this.mimeType == null) goto L14;
        return false;
    L14:
        if (r8.mimeType == null) goto L15;
        return false;
    L29:
        return false;
    }

    public Uri getContentUri() {
        return this.uri;
    }

    public int hashCode() {
        int r0 = Long.valueOf(this.id).hashCode() + 31;
        String r2 = this.mimeType;
        if (r2 == null) goto L6;
        r0 = (r0 * 31) + r2.hashCode();
    L6:
        return (((((r0 * 31) + this.uri.hashCode()) * 31) + Long.valueOf(this.size).hashCode()) * 31) + Long.valueOf(this.duration).hashCode();
    }

    public boolean isCapture() {
        if (this.id != (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isGif() {
        return MimeType.isGif(this.mimeType);
    }

    public boolean isImage() {
        return MimeType.isImage(this.mimeType);
    }

    public boolean isVideo() {
        return MimeType.isVideo(this.mimeType);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.id);
        r3.writeString(this.mimeType);
        r3.writeParcelable(this.uri, 0);
        r3.writeLong(this.size);
        r3.writeLong(this.duration);
        r3.writeInt(this.width);
        r3.writeInt(this.height);
    }
}
