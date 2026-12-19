package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.WsConnectUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public class CommonStatusLayout extends YYFrameLayout implements t {
    private View mCustomStatusView;
    private ErrorStatusLayout mErrorNetworkStatus;
    private ErrorStatusLayout mErrorStatus;
    private View.OnClickListener mListener;
    private boolean mLoadingCenter;
    private LoadingStatusLayout mLoadingLayout;
    private LoadingMoreStatusLayout mLoadingMore;
    private int mLoadingTopMargin;
    private boolean mNeedRegisterNotify;
    private NetErrorTryAgainLayout mNetErrorTryAgainLayout;
    private boolean mNetworkValid;
    private com.yy.appbase.ui.widget.status.a mNoDataCallback;
    private NoDataCenterStatusLayout mNoDataCenterStatus;
    protected NoDataStatusLayout mNoDataStatus;
    private com.yy.appbase.ui.widget.status.b mRequestCallback;

    class a implements View.OnClickListener {
        final /* synthetic */ CommonStatusLayout a;

        a(CommonStatusLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (CommonStatusLayout.access$000(this.a) == null) goto L6;
            CommonStatusLayout.access$000(this.a).onClick(r2);
        L6:
            if (CommonStatusLayout.access$100(this.a) == null) goto L9;
            CommonStatusLayout.access$100(this.a).a(1);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ CommonStatusLayout a;

        b(CommonStatusLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (CommonStatusLayout.access$000(this.a) == null) goto L6;
            CommonStatusLayout.access$000(this.a).onClick(r2);
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ CommonStatusLayout a;

        c(CommonStatusLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (CommonStatusLayout.access$000(this.a) == null) goto L6;
            CommonStatusLayout.access$000(this.a).onClick(r2);
        L6:
            if (CommonStatusLayout.access$100(this.a) == null) goto L9;
            CommonStatusLayout.access$100(this.a).a(1);
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ CommonStatusLayout a;

        d(CommonStatusLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (CommonStatusLayout.access$000(this.a) == null) goto L6;
            CommonStatusLayout.access$000(this.a).onClick(r2);
        L6:
            if (CommonStatusLayout.access$200(this.a) == null) goto L9;
            CommonStatusLayout.access$200(this.a).a();
            return;
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ CommonStatusLayout a;

        e(CommonStatusLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (CommonStatusLayout.access$000(this.a) == null) goto L6;
            CommonStatusLayout.access$000(this.a).onClick(r2);
        L6:
            if (CommonStatusLayout.access$200(this.a) == null) goto L9;
            CommonStatusLayout.access$200(this.a).a();
            return;
        }
    }

    public CommonStatusLayout(Context r2) {
        super(r2);
        this.mNetworkValid = true;
        this.mNeedRegisterNotify = true;
        this.mLoadingCenter = true;
        createView(r2);
    }

    public CommonStatusLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mNetworkValid = true;
        this.mNeedRegisterNotify = true;
        this.mLoadingCenter = true;
        createView(r1);
    }

    public CommonStatusLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mNetworkValid = true;
        this.mNeedRegisterNotify = true;
        this.mLoadingCenter = true;
        createView(r1);
    }

    static /* synthetic */ View.OnClickListener access$000(CommonStatusLayout r0) {
        return r0.mListener;
    }

    static /* synthetic */ com.yy.appbase.ui.widget.status.b access$100(CommonStatusLayout r0) {
        return r0.mRequestCallback;
    }

    static /* synthetic */ com.yy.appbase.ui.widget.status.a access$200(CommonStatusLayout r0) {
        return r0.mNoDataCallback;
    }

    private void addStatusLayout(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        if (r0 != null) goto L7;
        r0 = new FrameLayout.LayoutParams(-1, -1);
    L8:
        addView(r3, getChildCount(), r0);
        return;
    L7:
        r0.width = -1;
        r0.height = -1;
        goto L8
    }

    private void checkNet() {
        boolean r0 = g.N(com.yy.base.g.b);
        if (r0 == true) goto L5;
        WsConnectUtils.b(false);
        z.i().l(y.a(com.yy.appbase.notify.a.x));
    L5:
        ErrorStatusLayout r1 = this.mErrorNetworkStatus;
        if (r1 != null) goto L8;
    L15:
        this.mNetworkValid = r0;
        return;
    L8:
        if (this.mNetworkValid == true) goto L15;
        if (r0 == false) goto L15;
        if (r1.getVisibility() != 0) goto L15;
        com.yy.appbase.ui.widget.status.b r2 = this.mRequestCallback;
        if (r2 == null) goto L15;
        r2.a(2);
        goto L15
    }

    private void createView(Context r3) {
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        setClickable(false);
        this.mNetworkValid = g.N(com.yy.base.g.b);
        z.i().p(com.yy.framework.core.e.p, this);
        this.mNeedRegisterNotify = false;
    }

    private void hide(View r2) {
        if (r2 == null) goto L5;
        r2.setVisibility(8);
        removeView(r2);
        return;
    }

    private void show(View r2) {
        if (r2 == null) goto L8;
        hideAllStatus();
        if (r2.getParent() == null) goto L6;
        removeView(r2);
    L6:
        addStatusLayout(r2);
        r2.setVisibility(0);
        return;
    }

    public ErrorStatusLayout getErrorStatus() {
        return this.mErrorStatus;
    }

    public NoDataStatusLayout getNoDataStatusLayout() {
        return this.mNoDataStatus;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hideAllStatus() {
        hide(this.mLoadingLayout);
        hide(this.mNoDataStatus);
        hide(this.mLoadingMore);
        hide(this.mErrorStatus);
        hide(this.mErrorNetworkStatus);
        hide(this.mNoDataCenterStatus);
        hide(this.mNetErrorTryAgainLayout);
        hide(this.mCustomStatusView);
    }

    public void hideCustomStatusView() {
        hide(this.mCustomStatusView);
        this.mCustomStatusView = null;
    }

    public void hideError() {
        hide(this.mErrorStatus);
    }

    public void hideLoading() {
        hide(this.mLoadingLayout);
    }

    public void hideLoadingMore() {
        hide(this.mLoadingMore);
    }

    public void hideNoData() {
        hide(this.mNoDataStatus);
    }

    public boolean isShowLoading() {
        LoadingStatusLayout r0 = this.mLoadingLayout;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        return true;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        if (r2.a != com.yy.framework.core.e.p) goto L6;
        checkNet();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() == false) goto L6;
        return;
    L6:
        if (this.mNeedRegisterNotify == false) goto L9;
        z.i().p(com.yy.framework.core.e.p, this);
        checkNet();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (isInEditMode() == false) goto L6;
        return;
    L6:
        if (this.mNeedRegisterNotify == true) goto L8;
        z.i().t(com.yy.framework.core.e.p, this);
    L8:
        this.mNeedRegisterNotify = true;
    }

    public void setLoadingCenter() {
        this.mLoadingCenter = true;
        this.mLoadingTopMargin = 0;
    }

    public void setLoadingTopMargin(int r2) {
        this.mLoadingCenter = false;
        this.mLoadingTopMargin = r2;
    }

    public void setNestLayout() {
        new NestedScrollView(getContext()).addView(this);
    }

    public void setNoDataCallback(com.yy.appbase.ui.widget.status.a r1) {
        this.mNoDataCallback = r1;
    }

    public void setOnStatusClickListener(@Nullable View.OnClickListener r1) {
        this.mListener = r1;
    }

    public void setRequestCallback(com.yy.appbase.ui.widget.status.b r1) {
        this.mRequestCallback = r1;
    }

    public void showContent() {
        hideAllStatus();
    }

    public void showCustomStatusView(View r1) {
        show(r1);
        this.mCustomStatusView = r1;
    }

    public void showError() {
        if (this.mErrorStatus != null) goto L5;
        ErrorStatusLayout r0 = new ErrorStatusLayout(getContext());
        this.mErrorStatus = r0;
        r0.setOnClickListener(new c(this));
    L5:
        show(this.mErrorStatus);
    }

    public void showError(int r3, String r4) {
        if (this.mErrorStatus != null) goto L5;
        ErrorStatusLayout r0 = new ErrorStatusLayout(getContext());
        this.mErrorStatus = r0;
        r0.setOnClickListener(new a(this));
    L5:
        if (r3 <= 0) goto L7;
        this.mErrorStatus.setStatusIcon(r3);
    L7:
        if (r4 == null) goto L9;
        this.mErrorStatus.setStatusText(r4);
    L9:
        showError();
    }

    public void showLoading() {
        if (this.mLoadingLayout != null) goto L6;
        this.mLoadingLayout = new LoadingStatusLayout(getContext());
    L6:
        if (this.mLoadingCenter == false) goto L8;
        this.mLoadingLayout.setLoadingCenter();
    L9:
        show(this.mLoadingLayout);
        return;
    L8:
        this.mLoadingLayout.setLoadingTopMargin(this.mLoadingTopMargin);
        goto L9
    }

    public void showLoading(String r3) {
        if (this.mLoadingLayout != null) goto L6;
        this.mLoadingLayout = new LoadingStatusLayout(getContext());
    L6:
        if (this.mLoadingCenter == false) goto L8;
        this.mLoadingLayout.setLoadingCenter();
    L9:
        show(this.mLoadingLayout);
        this.mLoadingLayout.qc(r3, true);
        return;
    L8:
        this.mLoadingLayout.setLoadingTopMargin(this.mLoadingTopMargin);
        goto L9
    }

    public void showLoading(String r3, com.yy.hiyo.dyres.inner.d r4, int r5, int r6) {
        if (this.mLoadingLayout != null) goto L5;
        this.mLoadingLayout = new LoadingStatusLayout(getContext(), r4, r5, r6);
    L5:
        showLoading(r3);
    }

    public void showLoading(String r3, String r4, int r5, int r6) {
        if (this.mLoadingLayout != null) goto L5;
        this.mLoadingLayout = new LoadingStatusLayout(getContext(), r4, r5, r6);
    L5:
        showLoading(r3);
    }

    public void showLoading(String r3, boolean r4) {
        if (this.mLoadingLayout != null) goto L5;
        this.mLoadingLayout = new LoadingStatusLayout(getContext());
    L5:
        showLoading();
        this.mLoadingLayout.setLoadingIconShow(r4);
        this.mLoadingLayout.qc(r3, true);
    }

    public void showLoadingMore() {
        if (this.mLoadingMore != null) goto L5;
        this.mLoadingMore = new LoadingMoreStatusLayout(getContext());
    L5:
        show(this.mLoadingMore);
    }

    public void showLoadingWithBG(int r2) {
        showLoadingWithBG(r2, true);
    }

    public void showLoadingWithBG(int r3, boolean r4) {
        if (this.mLoadingLayout != null) goto L5;
        this.mLoadingLayout = new LoadingStatusLayout(getContext());
    L5:
        this.mLoadingLayout.setBackgroundColor(r3);
        this.mLoadingLayout.setLoadingProShow(r4);
        showLoading();
    }

    public void showNetErrorTryAgain(View.OnClickListener r3) {
        if (this.mNetErrorTryAgainLayout != null) goto L5;
        NetErrorTryAgainLayout r0 = new NetErrorTryAgainLayout(getContext());
        this.mNetErrorTryAgainLayout = r0;
        r0.setTryAgainListener(r3);
    L5:
        show(this.mNetErrorTryAgainLayout);
    }

    public void showNetworkError() {
        if (this.mErrorNetworkStatus != null) goto L5;
        ErrorStatusLayout r0 = new ErrorStatusLayout(getContext());
        this.mErrorNetworkStatus = r0;
        r0.setOnClickListener(new b(this));
    L5:
        this.mErrorNetworkStatus.setStatusIcon(R.drawable.default_no_network);
        this.mErrorNetworkStatus.setStatusText(x0.k(R.string.check_network_and_retry));
        show(this.mErrorNetworkStatus);
        WsConnectUtils.b(false);
        z.i().l(y.a(com.yy.appbase.notify.a.x));
    }

    public void showNoData() {
        if (this.mNoDataStatus != null) goto L5;
        NoDataStatusLayout r0 = new NoDataStatusLayout(getContext());
        this.mNoDataStatus = r0;
        r0.setOnClickListener(new d(this));
    L5:
        show(this.mNoDataStatus);
    }

    public void showNoData(int r2) {
        showNoData();
        this.mNoDataStatus.setStatusText(x0.k(r2));
    }

    public void showNoData(@DrawableRes int r2, Spanned r3) {
        showNoData();
        this.mNoDataStatus.setStatusIcon(r2);
        this.mNoDataStatus.setStyleStatusText(r3);
    }

    public void showNoData(@DrawableRes int r2, @Nullable String r3, @Nullable View r4) {
        showNoData();
        this.mNoDataStatus.setStatusIcon(r2);
        this.mNoDataStatus.setStatusText(r3);
        this.mNoDataStatus.gc(r4);
    }

    public void showNoDataCenter() {
        if (this.mNoDataCenterStatus != null) goto L5;
        NoDataCenterStatusLayout r0 = new NoDataCenterStatusLayout(getContext());
        this.mNoDataCenterStatus = r0;
        r0.setOnClickListener(new e(this));
    L5:
        show(this.mNoDataCenterStatus);
    }

    public void showNoDataCenter(@DrawableRes int r2, @Nullable String r3, @Nullable View r4) {
        showNoDataCenter();
        this.mNoDataCenterStatus.setStatusIcon(r2);
        this.mNoDataCenterStatus.setStatusText(r3);
        this.mNoDataCenterStatus.gc(r4);
    }
}
