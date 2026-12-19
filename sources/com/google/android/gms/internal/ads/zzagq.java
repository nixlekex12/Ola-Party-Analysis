package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
final class zzagq {
    private static final String[] zza = null;
    private static final String[] zzb = null;
    private static final String[] zzc = null;

    static {
        zza = new String[]{"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
        zzb = new String[]{"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
        zzc = new String[]{"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    }

    @Nullable
    public static zzagm zza(String r22) throws IOException {
        XmlPullParser r2 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: Throwable -> L50
        r2.setInput(new StringReader(r22));     // Catch: Throwable -> L50
        r2.next();     // Catch: Throwable -> L50
        if (zzge.zzc(r2, "x:xmpmeta") == false) goto L49;
        zzgbc r3 = zzgbc.zzm();     // Catch: Throwable -> L50
        long r6 = -9223372036854775807L;
    L6:
        r2.next();     // Catch: Throwable -> L50
        if (zzge.zzc(r2, "rdf:Description") == false) goto L9;
        String[] r4 = zza;     // Catch: Throwable -> L50
        int r7 = 0;
        int r8 = 0;
    L17:
        if (r8 >= 4) goto L63;
        String r9 = zzge.zza(r2, r4[r8]);     // Catch: Throwable -> L50
        if (r9 != null) goto L21;
        r8 = r8 + 1;     // Catch: Throwable -> L50
        goto L17
    L21:
        if (Integer.parseInt(r9) != 1) goto L64;
        String[] r5 = zzb;     // Catch: Throwable -> L50
        int r10 = 0;
    L23:
        if (r10 >= 4) goto L30;
        String r11 = zzge.zza(r2, r5[r10]);     // Catch: Throwable -> L50
        if (r11 != null) goto L26;
        r10 = r10 + 1;     // Catch: Throwable -> L50
        goto L23
    L26:
        long r12 = Long.parseLong(r11);     // Catch: Throwable -> L50
        if (r12 == (-1)) goto L30;
    L31:
        String[] r13 = zzc;     // Catch: Throwable -> L50
    L33:
        if (r7 >= 2) goto L38;
        String r14 = zzge.zza(r2, r13[r7]);     // Catch: Throwable -> L50
        if (r14 != null) goto L36;
        r7 = r7 + 1;     // Catch: Throwable -> L50
        goto L33
    L36:
        r3 = zzgbc.zzo(new zzagl("image/jpeg", "Primary", 0, 0), new zzagl("video/mp4", "MotionPhoto", Long.parseLong(r14), 0));     // Catch: Throwable -> L50
    L39:
        r6 = r12;
    L41:
        if (zzge.zzb(r2, "x:xmpmeta") == false) goto L6;
        if (r3.isEmpty() == false) goto L62;
        return null;
    L62:
        return new zzagm(r6, r3);
    L38:
        r3 = zzgbc.zzm();     // Catch: Throwable -> L50
    L30:
        r12 = -9223372036854775807L;
        goto L31
    L64:
        return null;
    L63:
        return null;
    L9:
        if (zzge.zzc(r2, "Container:Directory") == false) goto L13;
        String r15 = "Container";
        String r16 = "Item";
    L11:
        r3 = zzb(r2, r15, r16);     // Catch: Throwable -> L50
        goto L41
    L13:
        if (zzge.zzc(r2, "GContainer:Directory") == false) goto L41;
        r15 = "GContainer";
        r16 = "GContainerItem";
        goto L11
    L49:
        throw zzch.zza("Couldn't find xmp metadata", null);     // Catch: Throwable -> L50
    L50:
        zzfk.zzf("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
        return null;
    }

    private static zzgbc zzb(XmlPullParser r12, String r13, String r14) throws XmlPullParserException, IOException {
        zzgaz r0 = new zzgaz();
    L3:
        String r1 = r13.concat(":Item");
        r12.next();
        if (zzge.zzc(r12, r1) == false) goto L20;
        String r2 = r14.concat(":Mime");
        String r3 = r14.concat(":Semantic");
        String r4 = r14.concat(":Length");
        String r5 = r14.concat(":Padding");
        String r6 = zzge.zza(r12, r2);
        String r7 = zzge.zza(r12, r3);
        String r8 = zzge.zza(r12, r4);
        String r9 = zzge.zza(r12, r5);
        if (r6 == null) goto L18;
        if (r7 == null) goto L18;
        if (r8 == null) goto L12;
        long r10 = Long.parseLong(r8);
    L13:
        if (r9 == null) goto L15;
        long r11 = Long.parseLong(r9);
    L16:
        r0.zzf(new zzagl(r6, r7, r10, r11));
        goto L20
    L15:
        r11 = 0;
        goto L16
    L12:
        r10 = 0;
    L18:
        return zzgbc.zzm();
    L20:
        if (zzge.zzb(r12, r13.concat(":Directory")) == false) goto L3;
        return r0.zzi();
    }
}
