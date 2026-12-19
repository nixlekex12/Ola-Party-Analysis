package com.yy.hiyo.camera.base.ablum_select.mulitablumselect;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.yy.base.utils.x1;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final enum MimeType extends Enum<MimeType> {
    private static final /* synthetic */ MimeType[] $VALUES = null;
    public static final MimeType BMP = null;
    public static final MimeType GIF = null;
    public static final MimeType HEIF = null;
    public static final MimeType JPEG = null;
    public static final MimeType MP4 = null;
    public static final MimeType PNG = null;
    public static final MimeType WEBP = null;
    private final Set<String> mExtensions;
    private final String mMimeTypeName;

    static {
        MimeType r0 = new MimeType("JPEG", 0, "image/jpeg", arraySetOf(new String[]{"jpg", "jpeg"}));
        JPEG = r0;
        MimeType r1 = new MimeType("PNG", 1, "image/png", arraySetOf(new String[]{"png"}));
        PNG = r1;
        MimeType r2 = new MimeType("GIF", 2, "image/gif", arraySetOf(new String[]{"gif"}));
        GIF = r2;
        MimeType r4 = new MimeType("BMP", 3, "image/x-ms-bmp", arraySetOf(new String[]{"bmp"}));
        BMP = r4;
        MimeType r6 = new MimeType("WEBP", 4, "image/webp", arraySetOf(new String[]{"webp"}));
        WEBP = r6;
        MimeType r8 = new MimeType("HEIF", 5, "image/heif", arraySetOf(new String[]{"heif", "heic"}));
        HEIF = r8;
        MimeType r10 = new MimeType("MP4", 6, "video/mp4", arraySetOf(new String[]{"mp4", "m4v"}));
        MP4 = r10;
        $VALUES = new MimeType[]{r0, r1, r2, r4, r6, r8, r10};
    }

    private MimeType(String r1, int r2, String r3, Set r4) {
        super(r1, r2);
        this.mMimeTypeName = r3;
        this.mExtensions = r4;
    }

    private static Set<String> arraySetOf(String... r1) {
        return new androidx.collection.b(Arrays.asList(r1));
    }

    public static boolean isGif(String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.equals(GIF.toString());
    }

    public static boolean isImage(String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.startsWith("image");
    }

    public static boolean isVideo(String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.startsWith("video");
    }

    public static Set<MimeType> of(MimeType r0, MimeType... r1) {
        return EnumSet.of(r0, r1);
    }

    public static Set<MimeType> ofAll() {
        return EnumSet.allOf(MimeType.class);
    }

    public static Set<MimeType> ofExclusiveGif() {
        EnumSet r0 = EnumSet.allOf(MimeType.class);
        r0.remove(GIF);
        return r0;
    }

    public static Set<MimeType> ofImage() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return EnumSet.of(JPEG, new MimeType[]{PNG, GIF, BMP, WEBP, HEIF});
    L7:
        return EnumSet.of(JPEG, PNG, GIF, BMP, WEBP);
    }

    public static Set<MimeType> ofImageExclusiveGif() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return EnumSet.of(JPEG, PNG, BMP, WEBP, HEIF);
    L7:
        return EnumSet.of(JPEG, PNG, BMP, WEBP);
    }

    public static Set<MimeType> ofPngAndJpeg() {
        return EnumSet.of(PNG, JPEG);
    }

    public static Set<MimeType> ofVideo() {
        return EnumSet.of(MP4);
    }

    public static MimeType valueOf(String r1) {
        return (MimeType) Enum.valueOf(MimeType.class, r1);
    }

    public static MimeType[] values() {
        return (MimeType[]) $VALUES.clone();
    }

    public boolean checkType(ContentResolver r9, Uri r10) {
        MimeTypeMap r0 = MimeTypeMap.getSingleton();
        if (r10 != null) goto L5;
        return false;
    L5:
        String r1 = r0.getExtensionFromMimeType(r9.getType(r10));
        String r2 = null;
        Iterator<String> r3 = this.mExtensions.iterator();
        boolean r4 = false;
    L7:
        if (r3.hasNext() == false) goto L20;
        String r5 = r3.next();
        if (r5.equals(r1) == true) goto L10;
        if (r4 == true) goto L16;
        r2 = x1.o(r9, r10);
        if (TextUtils.isEmpty(r2) == true) goto L15;
        r2 = r2.toLowerCase(Locale.US);
    L15:
        r4 = true;
    L16:
        if (r2 == null) goto L7;
        if (r2.endsWith(r5) == false) goto L7;
        return true;
    L10:
        return true;
    L20:
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mMimeTypeName;
    }
}
