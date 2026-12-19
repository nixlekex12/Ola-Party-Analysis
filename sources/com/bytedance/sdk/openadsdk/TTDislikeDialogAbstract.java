package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TTDislikeDialogAbstract extends Dialog {
    private String Jd;
    private String icD;
    private View pvs;
    private List<FilterWord> vG;

    public TTDislikeDialogAbstract(@NonNull Context r1) {
        super(r1);
    }

    public TTDislikeDialogAbstract(@NonNull Context r1, int r2, String r3) {
        super(r1, r2);
        this.Jd = r3;
    }

    private void pvs() {
        if (this.vG != null) goto L6;
        return;
    L6:
        if (this.pvs != null) goto L8;
        return;
    L8:
        int[] r0 = getTTDislikeListViewIds();
        if (r0 == null) goto L25;
        if (r0.length <= 0) goto L25;
        int r1 = r0.length;
        int r2 = 0;
    L13:
        if (r2 >= r1) goto L23;
        int r3 = r0[r2];
        View r4 = this.pvs.findViewById(r3);
        if (r4 == null) goto L22;
        if ((r4 instanceof TTDislikeListView) == false) goto L20;
        TTDislikeListView r5 = (TTDislikeListView) r4;
        r5.setMaterialMeta(this.icD);
        r5.setDislikeSource(this.Jd);
        r2 = r2 + 1;
        goto L13
    L20:
        throw new IllegalArgumentException("getTTDislikeListViewIds can not find view by Id , please check");
    L22:
        throw new IllegalArgumentException("getTTDislikeListViewIds can not find view by Id,please check");
    L23:
        return;
    L25:
        throw new IllegalArgumentException("The options list of dislike is empty, please set TTDislikeListView");
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    public abstract int[] getTTDislikeListViewIds();

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        View r4 = getLayoutView();
        this.pvs = r4;
        if (r4 == null) goto L11;
        ViewGroup.LayoutParams r5 = getLayoutParams();
        View r0 = this.pvs;
        if (r5 != null) goto L8;
        r5 = new ViewGroup.LayoutParams(-1, -1);
    L8:
        setContentView(r0, r5);
        pvs();
        return;
    L11:
        throw new IllegalArgumentException("getLayoutView,layout  may be abnormal, please check");
    }

    public void setMaterialMeta(String r1, List<FilterWord> r2) {
        this.icD = r1;
        this.vG = r2;
        pvs();
    }
}
