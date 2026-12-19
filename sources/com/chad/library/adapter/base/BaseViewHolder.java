package com.chad.library.adapter.base;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.util.Linkify;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class BaseViewHolder extends RecyclerView.a0 {
    private BaseQuickAdapter adapter;
    private Object associatedObject;
    private final LinkedHashSet<Integer> childClickViewIds;

    @Deprecated
    public View convertView;
    private final LinkedHashSet<Integer> itemChildLongClickViewIds;
    private final HashSet<Integer> nestViews;
    private final SparseArray<View> views;

    public BaseViewHolder(View r2) {
        super(r2);
        this.views = new SparseArray();
        this.childClickViewIds = new LinkedHashSet();
        this.itemChildLongClickViewIds = new LinkedHashSet();
        this.nestViews = new HashSet();
        this.convertView = r2;
    }

    static /* synthetic */ BaseQuickAdapter access$000(BaseViewHolder r0) {
        return r0.adapter;
    }

    public BaseViewHolder addOnClickListener(@IdRes int... r6) {
        int r0 = r6.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        int r2 = r6[r1];
        this.childClickViewIds.add(Integer.valueOf(r2));
        View r3 = getView(r2);
        if (r3 == null) goto L10;
        if (r3.isClickable() == true) goto L9;
        r3.setClickable(true);
    L9:
        r3.setOnClickListener(new AnonymousClass1(this));
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        return this;
    }

    public BaseViewHolder addOnLongClickListener(@IdRes int... r6) {
        int r0 = r6.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        int r2 = r6[r1];
        this.itemChildLongClickViewIds.add(Integer.valueOf(r2));
        View r3 = getView(r2);
        if (r3 == null) goto L10;
        if (r3.isLongClickable() == true) goto L9;
        r3.setLongClickable(true);
    L9:
        r3.setOnLongClickListener(new AnonymousClass2(this));
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        return this;
    }

    public Object getAssociatedObject() {
        return this.associatedObject;
    }

    public HashSet<Integer> getChildClickViewIds() {
        return this.childClickViewIds;
    }

    @Deprecated
    public View getConvertView() {
        return this.convertView;
    }

    public HashSet<Integer> getItemChildLongClickViewIds() {
        return this.itemChildLongClickViewIds;
    }

    public Set<Integer> getNestViews() {
        return this.nestViews;
    }

    public <T extends View> T getView(@IdRes int r3) {
        T r0 = (T) this.views.get(r3);
        if (r0 != null) goto L6;
        T r1 = (T) this.itemView.findViewById(r3);
        this.views.put(r3, r1);
        return r1;
    L6:
        return r0;
    }

    public BaseViewHolder linkify(@IdRes int r2) {
        Linkify.addLinks((TextView) getView(r2), 15);
        return this;
    }

    public BaseViewHolder setAdapter(@IdRes int r1, Adapter r2) {
        ((AdapterView) getView(r1)).setAdapter(r2);
        return this;
    }

    protected BaseViewHolder setAdapter(BaseQuickAdapter r1) {
        this.adapter = r1;
        return this;
    }

    public BaseViewHolder setAlpha(@IdRes int r1, float r2) {
        getView(r1).setAlpha(r2);
        return this;
    }

    public void setAssociatedObject(Object r1) {
        this.associatedObject = r1;
    }

    public BaseViewHolder setBackgroundColor(@IdRes int r1, @ColorInt int r2) {
        getView(r1).setBackgroundColor(r2);
        return this;
    }

    public BaseViewHolder setBackgroundRes(@IdRes int r1, @DrawableRes int r2) {
        getView(r1).setBackgroundResource(r2);
        return this;
    }

    public BaseViewHolder setChecked(@IdRes int r2, boolean r3) {
        KeyEvent.Callback r4 = getView(r2);
        if ((r4 instanceof Checkable) == false) goto L5;
        ((Checkable) r4).setChecked(r3);
    L5:
        return this;
    }

    public BaseViewHolder setEnabled(@IdRes int r1, boolean r2) {
        getView(r1).setEnabled(r2);
        return this;
    }

    public BaseViewHolder setGone(@IdRes int r1, boolean r2) {
        View r3 = getView(r1);
        if (r2 == false) goto L5;
        int r4 = 0;
    L6:
        r3.setVisibility(r4);
        return this;
    L5:
        r4 = 8;
        goto L6
    }

    public BaseViewHolder setImageBitmap(@IdRes int r1, Bitmap r2) {
        ((ImageView) getView(r1)).setImageBitmap(r2);
        return this;
    }

    public BaseViewHolder setImageDrawable(@IdRes int r1, Drawable r2) {
        ((ImageView) getView(r1)).setImageDrawable(r2);
        return this;
    }

    public BaseViewHolder setImageResource(@IdRes int r1, @DrawableRes int r2) {
        ((ImageView) getView(r1)).setImageResource(r2);
        return this;
    }

    public BaseViewHolder setMax(@IdRes int r1, int r2) {
        ((ProgressBar) getView(r1)).setMax(r2);
        return this;
    }

    public BaseViewHolder setNestView(@IdRes int... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        int r2 = r5[r1];
        this.nestViews.add(Integer.valueOf(r2));
        r1 = r1 + 1;
        goto L3
    L5:
        addOnClickListener(r5);
        addOnLongClickListener(r5);
        return this;
    }

    public BaseViewHolder setOnCheckedChangeListener(@IdRes int r1, CompoundButton.OnCheckedChangeListener r2) {
        ((CompoundButton) getView(r1)).setOnCheckedChangeListener(r2);
        return this;
    }

    @Deprecated
    public BaseViewHolder setOnClickListener(@IdRes int r1, View.OnClickListener r2) {
        getView(r1).setOnClickListener(r2);
        return this;
    }

    @Deprecated
    public BaseViewHolder setOnItemClickListener(@IdRes int r1, AdapterView.OnItemClickListener r2) {
        ((AdapterView) getView(r1)).setOnItemClickListener(r2);
        return this;
    }

    public BaseViewHolder setOnItemLongClickListener(@IdRes int r1, AdapterView.OnItemLongClickListener r2) {
        ((AdapterView) getView(r1)).setOnItemLongClickListener(r2);
        return this;
    }

    public BaseViewHolder setOnItemSelectedClickListener(@IdRes int r1, AdapterView.OnItemSelectedListener r2) {
        ((AdapterView) getView(r1)).setOnItemSelectedListener(r2);
        return this;
    }

    @Deprecated
    public BaseViewHolder setOnLongClickListener(@IdRes int r1, View.OnLongClickListener r2) {
        getView(r1).setOnLongClickListener(r2);
        return this;
    }

    @Deprecated
    public BaseViewHolder setOnTouchListener(@IdRes int r1, View.OnTouchListener r2) {
        getView(r1).setOnTouchListener(r2);
        return this;
    }

    public BaseViewHolder setProgress(@IdRes int r1, int r2) {
        ((ProgressBar) getView(r1)).setProgress(r2);
        return this;
    }

    public BaseViewHolder setProgress(@IdRes int r1, int r2, int r3) {
        ProgressBar r4 = (ProgressBar) getView(r1);
        r4.setMax(r3);
        r4.setProgress(r2);
        return this;
    }

    public BaseViewHolder setRating(@IdRes int r1, float r2) {
        ((RatingBar) getView(r1)).setRating(r2);
        return this;
    }

    public BaseViewHolder setRating(@IdRes int r1, float r2, int r3) {
        RatingBar r4 = (RatingBar) getView(r1);
        r4.setMax(r3);
        r4.setRating(r2);
        return this;
    }

    public BaseViewHolder setTag(@IdRes int r1, int r2, Object r3) {
        getView(r1).setTag(r2, r3);
        return this;
    }

    public BaseViewHolder setTag(@IdRes int r1, Object r2) {
        getView(r1).setTag(r2);
        return this;
    }

    public BaseViewHolder setText(@IdRes int r1, @StringRes int r2) {
        ((TextView) getView(r1)).setText(r2);
        return this;
    }

    public BaseViewHolder setText(@IdRes int r1, CharSequence r2) {
        ((TextView) getView(r1)).setText(r2);
        return this;
    }

    public BaseViewHolder setTextColor(@IdRes int r1, @ColorInt int r2) {
        ((TextView) getView(r1)).setTextColor(r2);
        return this;
    }

    public BaseViewHolder setTypeface(@IdRes int r1, Typeface r2) {
        TextView r3 = (TextView) getView(r1);
        r3.setTypeface(r2);
        r3.setPaintFlags(r3.getPaintFlags() | TJ.FLAG_FORCESSE3);
        return this;
    }

    public BaseViewHolder setTypeface(Typeface r5, int... r6) {
        int r0 = r6.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        TextView r2 = (TextView) getView(r6[r1]);
        r2.setTypeface(r5);
        r2.setPaintFlags(r2.getPaintFlags() | TJ.FLAG_FORCESSE3);
        r1 = r1 + 1;
        goto L3
    L5:
        return this;
    }

    public BaseViewHolder setVisible(@IdRes int r1, boolean r2) {
        View r3 = getView(r1);
        if (r2 == false) goto L5;
        int r4 = 0;
    L6:
        r3.setVisibility(r4);
        return this;
    L5:
        r4 = 4;
        goto L6
    }
}
