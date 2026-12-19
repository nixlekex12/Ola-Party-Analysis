package com.bytedance.adsdk.ugeno.component;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.component.flexbox.FlexboxLayout;
import com.bytedance.adsdk.ugeno.icD.so;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pvs<E extends ViewGroup> extends icD {
    protected List<icD<View>> pvs;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.component.pvs$pvs, reason: collision with other inner class name */
    public static class C0197pvs {
        protected float Jd;
        protected float NB;
        protected float icD;
        protected float pvs;
        protected float sUS;
        protected ViewGroup.LayoutParams so;
        protected float vG;
        protected float yiw;

        public C0197pvs() {
        }

        public ViewGroup.LayoutParams pvs() {
            FlexboxLayout.pvs r0 = new FlexboxLayout.pvs((int) this.pvs, (int) this.icD);
            ((ViewGroup.MarginLayoutParams) r0).leftMargin = (int) this.Jd;
            ((ViewGroup.MarginLayoutParams) r0).rightMargin = (int) this.NB;
            ((ViewGroup.MarginLayoutParams) r0).topMargin = (int) this.sUS;
            ((ViewGroup.MarginLayoutParams) r0).bottomMargin = (int) this.yiw;
            return r0;
        }

        public void pvs(Context r5, String r6, String r7) {
            if (TextUtils.isEmpty(r6) == false) goto L5;
            return;
        L5:
            r6.hashCode();
            byte r0 = -1;
            switch(r6.hashCode()) {
                case -1221029593: goto L33;
                case -1081309778: goto L29;
                case -1044792121: goto L25;
                case -289173127: goto L21;
                case 113126854: goto L17;
                case 975087886: goto L13;
                case 1970934485: goto L9;
                default: goto L37;
            };
        L9:
            if (r6.equals("marginLeft") == false) goto L37;
            r0 = 6;
            goto L37
        L13:
            if (r6.equals("marginRight") == false) goto L37;
            r0 = 5;
            goto L37
        L17:
            if (r6.equals("width") == false) goto L37;
            r0 = 4;
            goto L37
        L21:
            if (r6.equals("marginBottom") == false) goto L37;
            r0 = 3;
            goto L37
        L25:
            if (r6.equals("marginTop") == false) goto L37;
            r0 = 2;
            goto L37
        L29:
            if (r6.equals("margin") == false) goto L37;
            r0 = 1;
            goto L37
        L33:
            if (r6.equals("height") == false) goto L37;
            r0 = 0;
        L37:
            switch(r0) {
                case 0: goto L60;
                case 1: goto L57;
                case 2: goto L55;
                case 3: goto L53;
                case 4: goto L44;
                case 5: goto L41;
                case 6: goto L39;
                default: goto L69;
            };
        L39:
            this.Jd = so.pvs(r5, r7);
            return;
        L41:
            this.NB = so.pvs(r5, r7);
            return;
        L53:
            this.yiw = so.pvs(r5, r7);
            return;
        L55:
            this.sUS = so.pvs(r5, r7);
            return;
        L57:
            this.vG = so.pvs(r5, r7);
            return;
        L69:
            return;
        L44:
            if (TextUtils.equals(r7, "match_parent") == false) goto L48;
            this.pvs = -1.0f;
            return;
        L48:
            if (TextUtils.equals(r7, "wrap_content") == false) goto L51;
            this.pvs = -2.0f;
            return;
        L51:
            this.pvs = so.pvs(r5, r7);
            return;
        L60:
            if (TextUtils.equals(r7, "match_parent") == false) goto L64;
            this.icD = -1.0f;
            return;
        L64:
            if (TextUtils.equals(r7, "wrap_content") == false) goto L67;
            this.icD = -2.0f;
            return;
        L67:
            this.icD = so.pvs(r5, r7);
        }
    }

    public pvs(Context r2) {
        this(r2, null);
    }

    public pvs(Context r1, pvs r2) {
        super(r1, r2);
        this.pvs = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public icD pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L7:
        Iterator<icD<View>> r0 = this.pvs.iterator();
    L9:
        if (r0.hasNext() == false) goto L15;
        icD<View> r1 = r0.next();
        if (r1 == null) goto L9;
        icD<T> r2 = r1.icD(r3);
        if (r2 == 0) goto L9;
        return r2;
    L15:
        return null;
    L5:
        if (TextUtils.equals(r3, this.Wyp) == false) goto L7;
        return this;
    }

    public List<icD<View>> pvs() {
        return this.pvs;
    }

    public void pvs(icD r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.pvs.add(r2);
        View r3 = r2.Mxy();
        if (r3 == null) goto L8;
        ((ViewGroup) this.NB).addView(r3);
        return;
    }

    public C0197pvs so() {
        return new C0197pvs();
    }
}
