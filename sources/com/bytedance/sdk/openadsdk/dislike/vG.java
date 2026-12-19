package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.settings.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends TTDislikeDialogAbstract {
    private View Jd;
    private String Mxy;
    private icD NB;
    private List<FilterWord> Wyp;
    private TTDislikeListView icD;
    private TTDislikeListView pvs;
    private icD sUS;
    private String so;
    private RelativeLayout vG;
    private pvs yiw;

    public static class icD extends BaseAdapter {
        private final List<FilterWord> icD;
        private boolean pvs;
        private final LayoutInflater vG;

        private static class pvs {
            ImageView icD;
            TextView pvs;

            private pvs() {
            }

            /* synthetic */ pvs(AnonymousClass1 r1) {
                this();
            }
        }

        public icD(LayoutInflater r2, List<FilterWord> r3) {
            this.pvs = true;
            this.icD = r3;
            this.vG = r2;
        }

        private View pvs(Context r7) {
            PAGFrameLayout r0 = new PAGFrameLayout(r7);
            r0.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            PAGTextView r1 = new PAGTextView(r7);
            r1.setId(kj.udE);
            FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, Pj.icD(r7, 44.0f));
            r3.gravity = 17;
            r1.setLayoutParams(r3);
            r1.setGravity(17);
            r1.setTextColor(Color.parseColor("#FF4A4A4A"));
            r1.setTextSize(16.0f);
            PAGImageView r2 = new PAGImageView(r7);
            r2.setId(kj.QnQ);
            FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(Pj.icD(r7, 44.0f), Pj.icD(r7, 44.0f));
            r4.gravity = 8388629;
            r2.setLayoutParams(r4);
            r2.setRotation(180.0f);
            r2.setScaleType(ImageView.ScaleType.CENTER);
            r2.setImageDrawable(so.pvs(r7, "tt_lefterbackicon_titlebar_press_wrapper"));
            r0.addView(r1);
            r0.addView(r2);
            return r0;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<FilterWord> r0 = this.icD;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int r2) {
            return this.icD.get(r2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.Adapter
        public View getView(int r6, View r7, ViewGroup r8) {
            if (r7 != null) goto L4;
            pvs r9 = new pvs(null);
            View r10 = pvs(this.vG.getContext());
            r9.pvs = (TextView) r10.findViewById(kj.udE);
            r9.icD = (ImageView) r10.findViewById(kj.QnQ);
            r10.setTag(r9);
        L5:
            FilterWord r0 = this.icD.get(r6);
            r9.pvs.setText(r0.getName());
            if (mnm.Lxj().CjQ() == false) goto L10;
        L7:
            TextView r1 = r9.pvs;
            Drawable r2 = so.pvs(this.vG.getContext(), "tt_dislike_middle_seletor");
        L8:
            r1.setBackground(r2);
            if (this.pvs == false) goto L18;
            if (r6 != 0) goto L18;
            r9.pvs.setBackground(so.pvs(this.vG.getContext(), "tt_dislike_top_seletor"));
        L18:
            if (r0.hasSecondOptions() == false) goto L20;
            ImageView r11 = r9.icD;
            int r12 = 0;
        L21:
            r11.setVisibility(r12);
            return r10;
        L20:
            r11 = r9.icD;
            r12 = 8;
            goto L21
        L10:
            if (r6 != (this.icD.size() - 1)) goto L7;
            r1 = r9.pvs;
            r2 = so.pvs(this.vG.getContext(), "tt_dislike_bottom_seletor");
            goto L8
        L4:
            r10 = r7;
            r9 = (pvs) r7.getTag();
            goto L5
        }

        public void pvs() {
            this.icD.clear();
            notifyDataSetChanged();
        }

        public void pvs(List<FilterWord> r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.isEmpty() == true) goto L9;
            this.icD.clear();
            this.icD.addAll(r2);
            notifyDataSetChanged();
            return;
        }

        public void pvs(boolean r1) {
            this.pvs = r1;
        }
    }

    public interface pvs {
        void icD();

        void pvs();

        void pvs(int r1, FilterWord r2);

        void vG();
    }

    public vG(Context r2, String r3, List<FilterWord> r4, String r5) {
        super(r2, uc.sUS(r2, "tt_dislikeDialog"), r5);
        this.Mxy = r3;
        this.Wyp = r4;
    }

    private void icD() {
        setOnShowListener(new AnonymousClass1(this));
        setOnDismissListener(new AnonymousClass2(this));
        icD r0 = new icD(getLayoutInflater(), this.Wyp);
        this.NB = r0;
        this.pvs.setAdapter(r0);
        icD r1 = new icD(getLayoutInflater(), new ArrayList());
        this.sUS = r1;
        r1.pvs(false);
        this.icD.setAdapter(this.sUS);
    }

    static /* synthetic */ void icD(vG r0) {
        r0.vG();
    }

    static /* synthetic */ pvs pvs(vG r0) {
        return r0.yiw;
    }

    private void pvs() {
        Window r0 = getWindow();
        if (r0 == null) goto L6;
        r0.setGravity(80);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.y = 50;
        r0.setAttributes(r1);
        return;
    }

    private void pvs(Context r5) {
        this.vG = (RelativeLayout) findViewById(kj.VR);
        this.Jd = findViewById(kj.gOj);
        TextView r6 = (TextView) findViewById(kj.bGM);
        TextView r0 = (TextView) findViewById(kj.Uv);
        PAGTextView r1 = (PAGTextView) findViewById(kj.Es);
        r6.setText(uc.pvs(getContext(), "tt_dislike_header_tv_back"));
        r0.setText(uc.pvs(getContext(), "tt_dislike_header_tv_title"));
        r6.setOnClickListener(new AnonymousClass3(this));
        if (r1 == null) goto L5;
        r1.setOnClickListener(new AnonymousClass4(this));
    L5:
        TTDislikeListView r7 = (TTDislikeListView) findViewById(kj.fl);
        this.pvs = r7;
        r7.setOnItemClickListener(new AnonymousClass5(this));
        this.pvs.setClosedListenerKey(this.so);
        TTDislikeListView r8 = (TTDislikeListView) findViewById(kj.AMP);
        this.icD = r8;
        r8.setOnItemClickListener(new AnonymousClass6(this));
        this.icD.setClosedListenerKey(this.so);
    }

    private void pvs(FilterWord r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        icD r0 = this.sUS;
        if (r0 == null) goto L7;
        r0.pvs(r3.getOptions());
    L7:
        RelativeLayout r4 = this.vG;
        if (r4 == null) goto L10;
        r4.setVisibility(0);
    L10:
        View r5 = this.Jd;
        if (r5 == null) goto L13;
        r5.setVisibility(0);
    L13:
        TTDislikeListView r6 = this.pvs;
        if (r6 == null) goto L16;
        r6.setVisibility(8);
    L16:
        TTDislikeListView r7 = this.icD;
        if (r7 == null) goto L20;
        r7.setVisibility(0);
        return;
    }

    static /* synthetic */ void pvs(vG r0, FilterWord r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ List vG(vG r0) {
        return r0.Wyp;
    }

    private void vG() {
        RelativeLayout r0 = this.vG;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        View r1 = this.Jd;
        if (r1 == null) goto L8;
        r1.setVisibility(8);
    L8:
        TTDislikeListView r2 = this.pvs;
        if (r2 == null) goto L11;
        r2.setVisibility(0);
    L11:
        icD r3 = this.sUS;
        if (r3 == null) goto L14;
        r3.pvs();
    L14:
        TTDislikeListView r4 = this.icD;
        if (r4 == null) goto L18;
        r4.setVisibility(8);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(Pj.vG(getContext()) - 120, -2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public View getLayoutView() {
        return new Jd().pvs(getContext());
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public int[] getTTDislikeListViewIds() {
        return new int[]{kj.fl, kj.AMP};
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);     // Catch: Throwable -> L5
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        pvs();
        pvs(getContext());
        icD();
        setMaterialMeta(this.Mxy, this.Wyp);
        return;
    L5:
        dismiss();
    }

    public void pvs(pvs r1) {
        this.yiw = r1;
    }

    public void pvs(String r1) {
        this.so = r1;
    }

    public void pvs(String r3, List<FilterWord> r4) {
        icD r0 = this.NB;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.Wyp == null) goto L11;
        if (r3 == null) goto L12;
        this.Mxy = r3;
        this.Wyp = r4;
        r0.pvs(r4);
        setMaterialMeta(r3, r4);
        return;
    L12:
        return;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();     // Catch: WindowManager.BadTokenException -> L4
        vG();     // Catch: WindowManager.BadTokenException -> L4
        return;
    }
}
