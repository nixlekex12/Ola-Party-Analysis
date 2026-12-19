package com.yy.webservice.webwindow.titlebar;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes10.dex */
public class CommonTitle {
    private View divider;
    private boolean hideTitle;
    private boolean isShowBackBtn;
    private RecycleImageView mBack;
    private View.OnClickListener mBackListener;
    private RecycleImageView mCloseBtn;
    private View.OnClickListener mCloseListener;
    private Context mContext;
    private ImageView mImageTitle;
    private int mImageTitleResId;
    private ViewGroup mRightContainer;
    private TextView mTextTitle;
    private String mTitleText;
    private ViewGroup root;

    public CommonTitle(Context r2, boolean r3) {
        this.mImageTitleResId = -1;
        this.isShowBackBtn = r3;
        this.mContext = r2;
    }

    static /* synthetic */ View.OnClickListener access$000(CommonTitle r0) {
        return r0.mBackListener;
    }

    static /* synthetic */ View.OnClickListener access$100(CommonTitle r0) {
        return r0.mCloseListener;
    }

    private RecycleImageView addRightButton(ViewGroup r4, View.OnClickListener r5) {
        r4.removeAllViews();
        RecycleImageView r0 = new RecycleImageView(getContext());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, -2);
        r1.addRule(11);
        r4.addView(r0, r1);
        r4.setOnClickListener(r5);
        return r0;
    }

    private Context getContext() {
        return this.mContext;
    }

    public void addLeftButtonWithImageRes(int r2) {
        RecycleImageView r0 = this.mBack;
        if (r0 == null) goto L6;
        r0.setImageResource(r2);
        return;
    }

    public void addRightBtn(WebTitleButton r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.mRightContainer == null) goto L20;
        int r0 = r3.iconType;
        if (r0 != 1) goto L10;
        addRightButtonWithResId(r3.iconResId, r3.getOnClickListener());
        return;
    L10:
        if (r0 != 2) goto L13;
        addRightButtonWithDrawable(r3.iconDrawable, r3.getOnClickListener());
        return;
    L13:
        if (r0 != 3) goto L19;
        addRightButtonWithUlr(r3.iconUrl, r3.getOnClickListener());
        return;
    L19:
        return;
    }

    public void addRightButtonWithDrawable(Drawable r2, View.OnClickListener r3) {
        addRightButton(this.mRightContainer, r3).setBackgroundDrawable(r2);
    }

    public void addRightButtonWithResId(@DrawableRes int r2, View.OnClickListener r3) {
        addRightButton(this.mRightContainer, r3).setBackgroundResource(r2);
    }

    public void addRightButtonWithUlr(String r2, View.OnClickListener r3) {
        g.R(addRightButton(this.mRightContainer, r3), r2, 0);
    }

    public void clearTitle() {
        ViewGroup r0 = this.mRightContainer;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.removeAllViews();
    }

    public void enableClose(boolean r2, View.OnClickListener r3) {
        if (r2 == false) goto L8;
        RecycleImageView r4 = this.mCloseBtn;
        if (r4 != null) goto L6;
    L14:
        this.mCloseListener = r3;
        return;
    L6:
        if (r4.getVisibility() == 0) goto L14;
        RecycleImageView r5 = this.mCloseBtn;
        int r0 = 0;
    L13:
        r5.setVisibility(r0);
        goto L14
    L8:
        RecycleImageView r6 = this.mCloseBtn;
        if (r6 == null) goto L14;
        r0 = 8;
        if (r6.getVisibility() == 8) goto L14;
        r5 = this.mCloseBtn;
        goto L13
    }

    public void hideTitleText() {
        TextView r0 = this.mTextTitle;
        if (r0 != null) goto L5;
        return;
    L5:
        this.hideTitle = true;
        r0.setVisibility(4);
    }

    public View onCreateView(LayoutInflater r3, ViewGroup r4) {
        int r1 = 0;
        View r5 = r3.inflate(R.layout.webactivity_common_title, r4, false);
        this.mTextTitle = (TextView) r5.findViewById(R.id.text_title);
        this.mImageTitle = (ImageView) r5.findViewById(R.id.image_title);
        this.mBack = (RecycleImageView) r5.findViewById(R.id.back);
        this.mCloseBtn = (RecycleImageView) r5.findViewById(R.id.close);
        this.mRightContainer = (ViewGroup) r5.findViewById(R.id.right_container);
        this.mBack.setOnClickListener(new AnonymousClass1(this));
        this.mCloseBtn.setOnClickListener(new AnonymousClass2(this));
        RecycleImageView r6 = this.mBack;
        if (this.isShowBackBtn == true) goto L6;
        r1 = 8;
    L6:
        r6.setVisibility(r1);
        int r7 = this.mImageTitleResId;
        if (r7 <= 0) goto L10;
        setTitleImage(r7);
    L12:
        this.divider = r5.findViewById(R.id.divider);
        this.root = (ViewGroup) r5.findViewById(R.id.root);
        return r5;
    L10:
        if (p1.E(this.mTitleText) == true) goto L12;
        setTitleText(this.mTitleText);
        goto L12
    }

    public void removeRightBtn() {
        ViewGroup r0 = this.mRightContainer;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.removeAllViews();
    }

    public void setBackBtnEnableState(boolean r3) {
        this.mBack.clearColorFilter();
        if (r3 == false) goto L5;
        this.mBack.setEnabled(true);
        return;
    L5:
        this.mBack.setEnabled(false);
        this.mBack.setColorFilter(Color.parseColor("#cccccc"), PorterDuff.Mode.SRC_IN);
    }

    public void setBackBtnState(int r2) {
        if (this.isShowBackBtn == false) goto L6;
        this.mBack.setVisibility(r2);
        return;
    }

    public void setBackListener(View.OnClickListener r1) {
        this.mBackListener = r1;
    }

    public void setCloseIcon() {
        RecycleImageView r0 = this.mBack;
        if (r0 == null) goto L6;
        r0.setImageResource(R.drawable.web_icon_close);
        return;
    }

    public void setDeviderColor(int r2) {
        View r0 = this.divider;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(r2);
        return;
    }

    public void setDividerVisibility(boolean r2) {
        View r0 = this.divider;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public void setMyBackground(int r2) {
        this.root.setBackgroundColor(r2);
    }

    public void setMyBackgroundWithDivider(int r2) {
        this.root.setBackgroundColor(r2);
        View r0 = this.divider;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(r2);
        return;
    }

    public void setTitleImage(int r3) {
        this.mTitleText = "";
        this.mImageTitleResId = r3;
        if (this.mTextTitle == null) goto L12;
        ImageView r0 = this.mImageTitle;
        if (r0 == null) goto L14;
        r0.setVisibility(0);
        this.mTextTitle.setVisibility(4);
        if (r3 <= 0) goto L10;
        this.mImageTitle.setImageResource(this.mImageTitleResId);
        return;
    L10:
        this.mImageTitle.setVisibility(4);
        return;
    L14:
        return;
    }

    public void setTitleText(String r3) {
        this.mTitleText = r3;
        this.mImageTitleResId = -1;
        TextView r0 = this.mTextTitle;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mImageTitle != null) goto L7;
        return;
    L7:
        if (this.hideTitle == true) goto L13;
        r0.setText(r3);
        this.mImageTitle.setVisibility(4);
        this.mTextTitle.setVisibility(0);
        return;
    }

    public void setTitleTextColor(int r3) {
        TextView r0 = this.mTextTitle;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mImageTitle != null) goto L7;
        return;
    L7:
        if (this.hideTitle == true) goto L13;
        r0.setTextColor(r3);
        return;
    }

    public void showBack(boolean r2) {
        this.isShowBackBtn = r2;
        RecycleImageView r0 = this.mBack;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public void showTitleText() {
        TextView r0 = this.mTextTitle;
        if (r0 != null) goto L5;
        return;
    L5:
        this.hideTitle = false;
        r0.setVisibility(0);
    }

    public void updateMsgStatus(int r2, String r3) {
        TextView r4 = (TextView) ((Activity) getContext()).findViewById(r2);
        if (r4 != null) goto L6;
        return;
    L6:
        if (p1.E(r3) == false) goto L9;
        r4.setVisibility(4);
        return;
    L9:
        r4.setVisibility(0);
        r4.setText(r3);
    }
}
