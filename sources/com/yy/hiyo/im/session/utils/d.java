package com.yy.hiyo.im.session.utils;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    public static void a(ViewPager r2, PagerAdapter r3, int r4) {
        Field r0 = r2.getClass().getField("mCurItem");     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        r0.setInt(r2, r4);     // Catch: Exception -> L4
        r3.notifyDataSetChanged();     // Catch: Exception -> L4
        r2.setCurrentItem(r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }
}
