package com.yy.webservice.webwindow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.webservice.webwindow.titlebar.CommonTitle;
import com.yy.webservice.webwindow.titlebar.WebTitleButton;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class TitleBar extends YYFrameLayout {
    private int isShowTitleBar;
    private CommonTitle mCommonTitle;
    private Context mContext;
    private Map<String, WebPageBackEntity> mPageBackModeRecord;

    public static class WebPageBackEntity {
        public String backMode;
        public String currentPageUrl;
        public String lastLayerUrl;

        public WebPageBackEntity() {
        }
    }

    public TitleBar(Context r2) {
        super(r2);
        this.mPageBackModeRecord = new HashMap();
        this.isShowTitleBar = -1;
        this.mContext = r2;
    }

    public void addRightBtn(WebTitleButton r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.addRightBtn(r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    public void clearRightContainer() {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.clearTitle();
        return;
    }

    public void clearTitle() {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.clearTitle();
        return;
    }

    public void enableCloseBtn(boolean r2, View.OnClickListener r3) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.enableClose(r2, r3);
        return;
    }

    public WebPageBackEntity getPageBackMode(String r2) {
        return this.mPageBackModeRecord.get(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void hideBackBtn() {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setBackBtnState(8);
        return;
    }

    public void hideTitle(boolean r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L8;
        if (r2 == false) goto L6;
        r0.hideTitleText();
        return;
    L6:
        r0.showTitleText();
        return;
    }

    public void initWebTitle(boolean r4, boolean r5, String r6, int r7, int r8) {
        this.mCommonTitle = new CommonTitle(this.mContext, r4);
        View r9 = this.mCommonTitle.onCreateView(LayoutInflater.from(this.mContext), this);
        r9.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        addView(r9);
        showTitleBar(!r5);
        this.mCommonTitle.setTitleTextColor(r7);
        if (r8 <= 0) goto L5;
        this.mCommonTitle.addLeftButtonWithImageRes(r8);
    L5:
        this.mCommonTitle.setTitleText(r6);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int r0 = this.isShowTitleBar;
        if (r0 == (-1)) goto L10;
        boolean r1 = true;
        if (r0 == 1) goto L8;
        r1 = false;
    L8:
        showTitleBar(r1);
        return;
    }

    public void onSetPageBackMode(String r2, String r3, String r4) {
        WebPageBackEntity r0 = new WebPageBackEntity();
        r0.currentPageUrl = r4;
        r0.backMode = r2;
        r0.lastLayerUrl = r3;
        this.mPageBackModeRecord.put(r4, r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void removeRightBtn() {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.removeRightBtn();
        return;
    }

    public void setBackBtnEnableState(boolean r2) {
        CommonTitle r3 = this.mCommonTitle;
        if (r3 == null) goto L6;
        r3.setBackBtnEnableState(true);
        return;
    }

    public void setBackIcon(int r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.addLeftButtonWithImageRes(r2);
        return;
    }

    public void setBackListener(View.OnClickListener r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setBackListener(r2);
        return;
    }

    public void setCloseIcon() {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setCloseIcon();
        return;
    }

    public void setMyBackground(int r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setMyBackground(r2);
        return;
    }

    public void setMyBackgroundWithDivider(int r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setMyBackgroundWithDivider(r2);
        return;
    }

    public void setTitle(String r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setTitleText(r2);
        return;
    }

    public void setTitle(boolean r2, int r3, int r4) {
        if (this.mCommonTitle == null) goto L8;
        showTitleBar(!r2);
        this.mCommonTitle.setTitleTextColor(r3);
        if (r4 <= 0) goto L9;
        this.mCommonTitle.addLeftButtonWithImageRes(r4);
        return;
    L9:
        return;
    }

    public void setTitleImage(int r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setTitleImage(r2);
        return;
    }

    public void setTitleText(String r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setTitleText(r2);
        return;
    }

    public void setTitleTextColor(int r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setTitleTextColor(r2);
        return;
    }

    public void showBack(boolean r2) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.showBack(r2);
        return;
    }

    public void showBackBtn() {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.setBackBtnState(0);
        return;
    }

    public void showTitleBar(boolean r3) {
        this.isShowTitleBar = r3 ? 1 : 0;
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L10;
        r0.setDividerVisibility(r3);
        if (r3 == true) goto L7;
        CommonTitle r4 = this.mCommonTitle;
        int r1 = 0;
    L8:
        r4.setMyBackground(r1);
        return;
    L7:
        this.mCommonTitle.setDeviderColor(this.mContext.getResources().getColor(R.color.wa_simple_title_divider_color));
        r4 = this.mCommonTitle;
        r1 = this.mContext.getResources().getColor(R.color.wa_simple_title_bg_default_color);
        goto L8
    }

    public void updateMsgStatus(int r2, String r3) {
        CommonTitle r0 = this.mCommonTitle;
        if (r0 == null) goto L6;
        r0.updateMsgStatus(r2, r3);
        return;
    }
}
