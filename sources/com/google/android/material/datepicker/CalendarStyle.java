package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
final class CalendarStyle {

    @NonNull
    final CalendarItemStyle day;

    @NonNull
    final CalendarItemStyle invalidDay;

    @NonNull
    final Paint rangeFill;

    @NonNull
    final CalendarItemStyle selectedDay;

    @NonNull
    final CalendarItemStyle selectedYear;

    @NonNull
    final CalendarItemStyle todayDay;

    @NonNull
    final CalendarItemStyle todayYear;

    @NonNull
    final CalendarItemStyle year;

    CalendarStyle(@NonNull Context r5) {
        TypedArray r0 = r5.obtainStyledAttributes(MaterialAttributes.resolveOrThrow(r5, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), new int[]{android.R.attr.windowFullscreen, R.attr.dayInvalidStyle, R.attr.daySelectedStyle, R.attr.dayStyle, R.attr.dayTodayStyle, R.attr.nestedScrollable, R.attr.rangeFillColor, R.attr.yearSelectedStyle, R.attr.yearStyle, R.attr.yearTodayStyle});
        this.day = CalendarItemStyle.create(r5, r0.getResourceId(3, 0));
        this.invalidDay = CalendarItemStyle.create(r5, r0.getResourceId(1, 0));
        this.selectedDay = CalendarItemStyle.create(r5, r0.getResourceId(2, 0));
        this.todayDay = CalendarItemStyle.create(r5, r0.getResourceId(4, 0));
        ColorStateList r1 = MaterialResources.getColorStateList(r5, r0, 6);
        this.year = CalendarItemStyle.create(r5, r0.getResourceId(8, 0));
        this.selectedYear = CalendarItemStyle.create(r5, r0.getResourceId(7, 0));
        this.todayYear = CalendarItemStyle.create(r5, r0.getResourceId(9, 0));
        Paint r6 = new Paint();
        this.rangeFill = r6;
        r6.setColor(r1.getDefaultColor());
        r0.recycle();
    }
}
