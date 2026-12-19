package com.bytedance.adsdk.ugeno.component.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface pvs {
    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<vG> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    int icD(int r1, int r2, int r3);

    View icD(int r1);

    int pvs(int r1, int r2, int r3);

    int pvs(View r1);

    int pvs(View r1, int r2, int r3);

    View pvs(int r1);

    void pvs(View r1, int r2, int r3, vG r4);

    void pvs(vG r1);

    boolean pvs();

    void setFlexLines(List<vG> r1);
}
