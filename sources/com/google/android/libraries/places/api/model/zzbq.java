package com.google.android.libraries.places.api.model;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.libraries.places.internal.zzjs;
import com.google.android.libraries.places.internal.zzjt;
import com.google.android.libraries.places.internal.zzkc;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbq {
    public static final /* synthetic */ int zza = 0;
    private static final zzjt zzb = null;
    private static final LocalTime zzc = null;

    static {
        zzjs r0 = new zzjs();
        r0.zza(1, DayOfWeek.SUNDAY);
        r0.zza(2, DayOfWeek.MONDAY);
        r0.zza(3, DayOfWeek.TUESDAY);
        r0.zza(4, DayOfWeek.WEDNESDAY);
        r0.zza(5, DayOfWeek.THURSDAY);
        r0.zza(6, DayOfWeek.FRIDAY);
        r0.zza(7, DayOfWeek.SATURDAY);
        zzb = r0.zzb();
        zzc = LocalTime.newInstance(23, 59);
    }

    @Nullable
    public static Boolean zza(Place r14, long r15) {
        Place.BusinessStatus r0 = r14.getBusinessStatus();
        Integer r1 = r14.getUtcOffsetMinutes();
        if (r0 == null) goto L10;
        if (r0 == Place.BusinessStatus.OPERATIONAL) goto L10;
        return Boolean.FALSE;
    L10:
        if (r1 != null) goto L12;
        return null;
    L12:
        OpeningHours r2 = r14.getCurrentOpeningHours();
        int r3 = r1.intValue();
        if (r2 == null) goto L33;
        TimeZone r4 = zze(r3);
        if (r4 == null) goto L33;
        ArrayList r5 = new ArrayList(r2.getPeriods());
        if (r5.isEmpty() == true) goto L33;
        Collections.sort(r5, zzbp.zza);     // Catch: NullPointerException -> L68
        TimeOfWeek r6 = ((Period) r5.get(0)).getOpen();     // Catch: NullPointerException -> L68
        r6.getClass();
        LocalDate r7 = r6.getDate();     // Catch: NullPointerException -> L68
        if (r5.isEmpty() == true) goto L32;
        TimeOfWeek r8 = ((Period) r5.get(r5.size() - 1)).getClose();     // Catch: NullPointerException -> L68
        r8.getClass();
        LocalDate r9 = r8.getDate();     // Catch: NullPointerException -> L68
        if (r7 == null) goto L33;
        if (r9 == null) goto L33;
        Calendar r10 = Calendar.getInstance(r4);     // Catch: NullPointerException -> L68
        r10.set(r7.getYear(), r7.getMonth() - 1, r7.getDay(), 0, 0);     // Catch: NullPointerException -> L68
        long r12 = r10.getTimeInMillis();     // Catch: NullPointerException -> L68
        r10.set(r9.getYear(), r9.getMonth() - 1, r9.getDay(), 23, 59);     // Catch: NullPointerException -> L68
        if (zzkc.zzb(Long.valueOf(r12), Long.valueOf(r10.getTimeInMillis())).zzd(Long.valueOf(r15)) == false) goto L33;
    L34:
        if (r2 != null) goto L36;
        return null;
    L36:
        List<Period> r11 = r2.getPeriods();
        if (r11.isEmpty() == false) goto L41;
        return Boolean.FALSE;
    L41:
        if (zzf(r11) == true) goto L43;
        Iterator<Period> r13 = r11.iterator();
    L46:
        if (r13.hasNext() == false) goto L52;
        Period r16 = r13.next();
        if (r16.getOpen() == null) goto L51;
        if (r16.getClose() != null) goto L46;
    L51:
        return null;
    L52:
        TimeZone r17 = zze(r1.intValue());
        if (r17 != null) goto L55;
        return null;
    L55:
        Calendar r18 = Calendar.getInstance(r17);
        r18.setTimeInMillis(r15);
        DayOfWeek r19 = (DayOfWeek) zzb.get(Integer.valueOf(r18.get(7)));
        LocalTime r20 = LocalTime.newInstance(r18.get(11), r18.get(12));
        List r21 = (List) zzd(r11).get(r19);
        if (r21 == null) goto L58;
        Iterator r22 = r21.iterator();
    L61:
        if (r22.hasNext() == false) goto L67;
        if (((zzkc) r22.next()).zzd(r20) == false) goto L61;
        return Boolean.TRUE;
    L67:
        return Boolean.FALSE;
    L58:
        return Boolean.FALSE;
    L43:
        return Boolean.TRUE;
    L32:
        throw new NoSuchElementException();     // Catch: NullPointerException -> L68
    L33:
        r2 = r14.getOpeningHours();
        goto L34
    }

    @Nullable
    @Deprecated
    static Boolean zzb(Place r5, long r6) {
        Place.BusinessStatus r0 = r5.getBusinessStatus();
        OpeningHours r1 = r5.getOpeningHours();
        Integer r7 = r5.getUtcOffsetMinutes();
        if (r0 == null) goto L10;
        if (r0 == Place.BusinessStatus.OPERATIONAL) goto L10;
        return Boolean.FALSE;
    L10:
        if (r1 == null) goto L45;
        if (r7 == null) goto L45;
        List<Period> r2 = r1.getPeriods();
        if (r2.isEmpty() == false) goto L18;
        return Boolean.FALSE;
    L18:
        if (zzf(r2) == true) goto L20;
        Iterator<Period> r3 = r2.iterator();
    L23:
        if (r3.hasNext() == false) goto L29;
        Period r4 = r3.next();
        if (r4.getOpen() == null) goto L28;
        if (r4.getClose() != null) goto L23;
    L28:
        return null;
    L29:
        TimeZone r8 = zze(r7.intValue());
        if (r8 != null) goto L32;
        return null;
    L32:
        Calendar r9 = Calendar.getInstance(r8);
        r9.setTimeInMillis(r6);
        DayOfWeek r10 = (DayOfWeek) zzb.get(Integer.valueOf(r9.get(7)));
        LocalTime r11 = LocalTime.newInstance(r9.get(11), r9.get(12));
        List r12 = (List) zzd(r2).get(r10);
        if (r12 == null) goto L35;
        Iterator r13 = r12.iterator();
    L38:
        if (r13.hasNext() == false) goto L44;
        if (((zzkc) r13.next()).zzd(r11) == false) goto L38;
        return Boolean.TRUE;
    L44:
        return Boolean.FALSE;
    L35:
        return Boolean.FALSE;
    L20:
        return Boolean.TRUE;
    L45:
        return null;
    }

    private static Object zzc(Map r1, Object r2, Object r3) {
        if (r1.containsKey(r2) == true) goto L5;
        return r3;
    L5:
        return r1.get(r2);
    }

    private static Map zzd(List r10) {
        EnumMap r0 = new EnumMap(DayOfWeek.class);
        if (r10.isEmpty() == false) goto L5;
        return r0;
    L5:
        Period r2 = (Period) r10.get(0);
        int r4 = 0;
    L6:
        if (r2 == null) goto L21;
        TimeOfWeek r5 = r2.getOpen();
        TimeOfWeek r6 = r2.getClose();
        if (r5 == null) goto L17;
        if (r6 == null) goto L17;
        DayOfWeek r7 = r5.getDay();
        LocalTime r8 = r5.getTime();
        if (r5.getDay() != r6.getDay()) goto L13;
        LocalTime r3 = r6.getTime();
        List r9 = (List) zzc(r0, r7, new ArrayList());
        r9.add(zzkc.zzc(r8, r3));
        r0.put(r7, r9);
        r4 = r4 + 1;
        if (r4 < r10.size()) goto L20;
    L19:
        r2 = null;
    L20:
        r2 = (Period) r10.get(r4);
        goto L6
    L13:
        LocalTime r11 = zzc;
        List r12 = (List) zzc(r0, r7, new ArrayList());
        r12.add(zzkc.zzb(r8, r11));
        r0.put(r7, r12);
        TimeOfWeek r13 = TimeOfWeek.newInstance(DayOfWeek.values()[(r7.ordinal() + 1) % 7], LocalTime.newInstance(0, 0));
        TimeOfWeek r14 = r2.getClose();
        Period.Builder r15 = Period.builder();
        r15.setOpen(r13);
        r15.setClose(r14);
        r2 = r15.build();
    L17:
        r4 = r4 + 1;
        if (r4 < r10.size()) goto L20;
    L21:
        return r0;
    }

    @Nullable
    private static TimeZone zze(int r3) {
        String[] r0 = TimeZone.getAvailableIDs((int) TimeUnit.MINUTES.toMillis(r3));
        if (r0 != null) goto L5;
    L9:
        Log.w("Places", String.format("Cannot find timezone that associates with utcOffsetMinutes %d from Place object.", new Object[]{Integer.valueOf(r3)}));
        return null;
    L5:
        if (r0.length <= 0) goto L9;
        return TimeZone.getTimeZone(r0[0]);
    }

    private static boolean zzf(List r4) {
        if (r4.size() == 1) goto L5;
        return false;
    L5:
        Period r5 = (Period) r4.get(0);
        TimeOfWeek r0 = r5.getOpen();
        if (r5.getClose() != null) goto L15;
        if (r0 == null) goto L15;
        if (r0.getDay() != DayOfWeek.SUNDAY) goto L15;
        if (r0.getTime().getHours() != 0) goto L15;
        if (r0.getTime().getMinutes() != 0) goto L15;
        return true;
    L15:
        return false;
    }
}
