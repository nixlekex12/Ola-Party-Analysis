package com.google.android.play.core.splitinstall.testing;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaa {
    private static final com.google.android.play.core.splitinstall.internal.zzu zza = null;
    private final XmlPullParser zzb;
    private final zzu zzc;

    static {
        zza = new com.google.android.play.core.splitinstall.internal.zzu("LocalTestingConfigParser");
    }

    zzaa(XmlPullParser r1) {
        this.zzb = r1;
        this.zzc = zzv.zzc();
    }

    public static zzv zza(File r8) {
        File r0 = new File(r8, "local_testing_config.xml");
        if (r0.exists() == true) goto L31;
        return zzv.zza;
    L31:
        FileReader r3 = new FileReader(r0);     // Catch: RuntimeException -> L17 XmlPullParserException -> L19 Throwable -> L21
        XmlPullParser r1 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: Throwable -> L11
        r1.setInput(r3);     // Catch: Throwable -> L11
        final zzaa r4 = new zzaa(r1);     // Catch: Throwable -> L11
        r4.zze("local-testing-config", new zzy(r4));     // Catch: Throwable -> L11
        zzv r2 = r4.zzc.zze();     // Catch: Throwable -> L11
        r3.close();     // Catch: RuntimeException -> L17 XmlPullParserException -> L19 Throwable -> L21
        return r2;
    L11:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L14
    L16:
        throw th;     // Catch: RuntimeException -> L17 XmlPullParserException -> L19 Throwable -> L21
    L14:
        th = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(th, new Object[]{th});     // Catch: Exception -> L24
    L21:
        e = move-exception;
        zza.zze("%s can not be parsed, using default. Error: %s", new Object[]{"local_testing_config.xml", e.getMessage()});
        return zzv.zza;
    }

    public static /* synthetic */ void zzb(final zzaa r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.zzb.getAttributeCount()) goto L9;
        if ("defaultErrorCode".equals(r3.zzb.getAttributeName(r0)) == false) goto L8;
        r3.zzc.zza(com.google.android.play.core.splitinstall.model.zza.zza(r3.zzb.getAttributeValue(r0)));
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        r3.zze("split-install-error", new zzw(r3));
    }

    public static /* synthetic */ void zzc(zzaa r7) {
        String r3 = null;
        String r4 = null;
        int r2 = 0;
    L4:
        if (r2 >= r7.zzb.getAttributeCount()) goto L12;
        if ("module".equals(r7.zzb.getAttributeName(r2)) == false) goto L9;
        r3 = r7.zzb.getAttributeValue(r2);
    L9:
        if ("errorCode".equals(r7.zzb.getAttributeName(r2)) == false) goto L11;
        r4 = r7.zzb.getAttributeValue(r2);
    L11:
        r2 = r2 + 1;
        goto L4
    L12:
        if (r3 == null) goto L19;
        if (r4 == null) goto L19;
        r7.zzc.zzd().put(r3, Integer.valueOf(com.google.android.play.core.splitinstall.model.zza.zza(r4)));
    L16:
        if (r7.zzb.next() != 3) goto L16;
        return;
    L19:
        throw new XmlPullParserException(String.format("'%s' element does not contain 'module'/'errorCode' attributes.", new Object[]{"split-install-error"}), r7.zzb, null);
    }

    private final void zze(String r4, zzz r5) throws IOException, XmlPullParserException {
    L2:
        int r0 = this.zzb.next();
        if (r0 == 3) goto L14;
        if (r0 == 1) goto L22;
        if (this.zzb.getEventType() != 2) goto L2;
        if (this.zzb.getName().equals(r4) == false) goto L13;
        r5.zza();
        goto L2
    L13:
        throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", new Object[]{r4, this.zzb.getName()}), this.zzb, null);
    L22:
        return;
    }

    final /* synthetic */ void zzd() throws IOException, XmlPullParserException {
        zze("split-install-errors", new zzx(this));
    }
}
