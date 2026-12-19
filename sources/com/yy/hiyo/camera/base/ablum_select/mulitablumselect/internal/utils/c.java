package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils;

import android.content.ContentResolver;
import android.content.Context;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.q;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.IncapableCause;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    private static final String a = "c";

    static {
    }

    public static float a(long r2) {
        DecimalFormat r0 = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
        r0.applyPattern("0.0");
        String r3 = r0.format((r2 / 1024.0f) / 1024.0f);
        m.w(a, "getSizeInMB: " + r3, new Object[0]);
        return Float.valueOf(r3.replaceAll(",", ".")).floatValue();
    }

    public static IncapableCause b(Context r2, Item r3) {
        if (c(r2, r3) == true) goto L7;
        return new IncapableCause(r2.getString(R.string.error_file_type));
    L7:
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().i == null) goto L14;
        Iterator<com.yy.hiyo.camera.base.ablum_select.mulitablumselect.filter.a> r0 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().i.iterator();
    L10:
        if (r0.hasNext() == false) goto L19;
        IncapableCause r1 = r0.next().a(r2, r3);
        if (r1 == null) goto L10;
        return r1;
    L19:
        return null;
    L14:
        return null;
    }

    private static boolean c(Context r4, Item r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        ContentResolver r6 = r4.getContentResolver();
        Iterator<MimeType> r1 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().a.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        if (r1.next().checkType(r6, r5.getContentUri()) == false) goto L7;
        return true;
    L12:
        return false;
    }

    public static boolean d(String r4) {
        int r5 = q.a(r4).c("Orientation", -1);
        if (r5 != 6) goto L7;
    L8:
        return true;
    L7:
        if (r5 == 8) goto L8;
        return false;
    L10:
        m.w(a, "could not read exif info of the image: " + r4, new Object[0]);
        return false;
    }
}
