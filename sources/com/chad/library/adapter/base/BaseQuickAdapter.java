package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.h;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.animation.AlphaInAnimation;
import com.chad.library.adapter.base.animation.BaseAnimation;
import com.chad.library.adapter.base.animation.ScaleInAnimation;
import com.chad.library.adapter.base.animation.SlideInBottomAnimation;
import com.chad.library.adapter.base.animation.SlideInLeftAnimation;
import com.chad.library.adapter.base.animation.SlideInRightAnimation;
import com.chad.library.adapter.base.diff.BaseQuickAdapterListUpdateCallback;
import com.chad.library.adapter.base.diff.BaseQuickDiffCallback;
import com.chad.library.adapter.base.entity.IExpandable;
import com.chad.library.adapter.base.loadmore.LoadMoreView;
import com.chad.library.adapter.base.loadmore.SimpleLoadMoreView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseQuickAdapter<T, K extends BaseViewHolder> extends RecyclerView.Adapter<K> {
    protected static final String TAG = "BaseQuickAdapter";
    private boolean footerViewAsFlow;
    private boolean headerViewAsFlow;
    protected Context mContext;
    private BaseAnimation mCustomAnimation;
    protected List<T> mData;
    private int mDuration;
    private FrameLayout mEmptyLayout;
    private boolean mEnableLoadMoreEndClick;
    private boolean mFirstOnlyEnable;
    private boolean mFootAndEmptyEnable;
    private LinearLayout mFooterLayout;
    private boolean mHeadAndEmptyEnable;
    private LinearLayout mHeaderLayout;
    private Interpolator mInterpolator;
    private boolean mIsUseEmpty;
    private int mLastPosition;
    protected LayoutInflater mLayoutInflater;
    protected int mLayoutResId;
    private boolean mLoadMoreEnable;
    private LoadMoreView mLoadMoreView;
    private boolean mLoading;
    private boolean mNextLoadEnable;
    private OnItemChildClickListener mOnItemChildClickListener;
    private OnItemChildLongClickListener mOnItemChildLongClickListener;
    private OnItemClickListener mOnItemClickListener;
    private OnItemLongClickListener mOnItemLongClickListener;
    private boolean mOpenAnimationEnable;
    private int mPreLoadNumber;
    private RecyclerView mRecyclerView;
    private RequestLoadMoreListener mRequestLoadMoreListener;
    private BaseAnimation mSelectAnimation;
    private SpanSizeLookup mSpanSizeLookup;
    private int mStartUpFetchPosition;
    private boolean mUpFetchEnable;
    private UpFetchListener mUpFetchListener;
    private boolean mUpFetching;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AnimationType {
    }

    public interface OnItemChildClickListener {
        void onItemChildClick(BaseQuickAdapter r1, View r2, int r3);
    }

    public interface OnItemChildLongClickListener {
        boolean onItemChildLongClick(BaseQuickAdapter r1, View r2, int r3);
    }

    public interface OnItemClickListener {
        void onItemClick(BaseQuickAdapter r1, View r2, int r3);
    }

    public interface OnItemLongClickListener {
        boolean onItemLongClick(BaseQuickAdapter r1, View r2, int r3);
    }

    public interface RequestLoadMoreListener {
        void onLoadMoreRequested();
    }

    public interface SpanSizeLookup {
        int getSpanSize(GridLayoutManager r1, int r2);
    }

    public interface UpFetchListener {
        void onUpFetch();
    }

    static {
    }

    public BaseQuickAdapter(@LayoutRes int r2) {
        this(r2, null);
    }

    public BaseQuickAdapter(@LayoutRes int r3, @Nullable List<T> r4) {
        this.mLoadMoreView = new SimpleLoadMoreView();
        this.mEnableLoadMoreEndClick = false;
        this.mFirstOnlyEnable = true;
        this.mOpenAnimationEnable = false;
        this.mInterpolator = new LinearInterpolator();
        this.mDuration = 300;
        this.mLastPosition = -1;
        this.mSelectAnimation = new AlphaInAnimation();
        this.mIsUseEmpty = true;
        this.mPreLoadNumber = 1;
        this.mStartUpFetchPosition = 1;
        if (r4 != null) goto L5;
        r4 = new ArrayList();
    L5:
        this.mData = r4;
        if (r3 == 0) goto L9;
        this.mLayoutResId = r3;
        return;
    }

    public BaseQuickAdapter(@Nullable List<T> r2) {
        this(0, r2);
    }

    static /* synthetic */ boolean access$000(BaseQuickAdapter r0, LinearLayoutManager r1) {
        return r0.isFullScreen(r1);
    }

    static /* synthetic */ int access$100(BaseQuickAdapter r0, int[] r1) {
        return r0.getTheBiggestNumber(r1);
    }

    static /* synthetic */ LoadMoreView access$200(BaseQuickAdapter r0) {
        return r0.mLoadMoreView;
    }

    static /* synthetic */ boolean access$300(BaseQuickAdapter r0) {
        return r0.mEnableLoadMoreEndClick;
    }

    static /* synthetic */ SpanSizeLookup access$400(BaseQuickAdapter r0) {
        return r0.mSpanSizeLookup;
    }

    static /* synthetic */ RequestLoadMoreListener access$500(BaseQuickAdapter r0) {
        return r0.mRequestLoadMoreListener;
    }

    private void addAnimation(RecyclerView.a0 r6) {
        if (this.mOpenAnimationEnable == true) goto L5;
        return;
    L5:
        if (this.mFirstOnlyEnable == true) goto L7;
    L8:
        BaseAnimation r0 = this.mCustomAnimation;
        if (r0 != null) goto L12;
        r0 = this.mSelectAnimation;
    L12:
        Animator[] r1 = r0.getAnimators(r6.itemView);
        int r2 = r1.length;
        int r3 = 0;
    L13:
        if (r3 >= r2) goto L15;
        startAnim(r1[r3], r6.getLayoutPosition());
        r3 = r3 + 1;
        goto L13
    L15:
        this.mLastPosition = r6.getLayoutPosition();
        return;
    L7:
        if (r6.getLayoutPosition() > this.mLastPosition) goto L8;
    }

    private void autoLoadMore(int r3) {
        if (getLoadMoreViewCount() != 0) goto L6;
        return;
    L6:
        if (r3 >= (getItemCount() - this.mPreLoadNumber)) goto L9;
        return;
    L9:
        if (this.mLoadMoreView.getLoadMoreStatus() == 1) goto L11;
        return;
    L11:
        this.mLoadMoreView.setLoadMoreStatus(2);
        if (this.mLoading == true) goto L18;
        this.mLoading = true;
        if (getRecyclerView() == null) goto L16;
        getRecyclerView().post(new AnonymousClass7(this));
        return;
    L16:
        this.mRequestLoadMoreListener.onLoadMoreRequested();
        return;
    }

    private void autoUpFetch(int r2) {
        if (isUpFetchEnable() == true) goto L5;
        return;
    L5:
        if (isUpFetching() == false) goto L8;
        return;
    L8:
        if (r2 > this.mStartUpFetchPosition) goto L14;
        UpFetchListener r3 = this.mUpFetchListener;
        if (r3 == null) goto L15;
        r3.onUpFetch();
        return;
    L15:
        return;
    }

    private void checkNotNull() {
        if (getRecyclerView() == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("please bind recyclerView first!");
    }

    private void compatibilityDataSizeChanged(int r2) {
        List<T> r0 = this.mData;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        if (r1 != r2) goto L9;
        notifyDataSetChanged();
        return;
    L9:
        return;
    L5:
        r1 = r0.size();
        goto L6
    }

    private K createGenericKInstance(Class r6, View r7) {
    L12:
        e = move-exception;
        e.printStackTrace();
        return null;
    L3:
        if (r6.isMemberClass() == true) goto L5;
    L8:
        Constructor<T> r8 = r6.getDeclaredConstructor(new Class[]{View.class});     // Catch: InvocationTargetException -> L10 Throwable -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        r8.setAccessible(true);     // Catch: InvocationTargetException -> L10 Throwable -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return (K) r8.newInstance(new Object[]{r7});
    L5:
        if (Modifier.isStatic(r6.getModifiers()) == true) goto L8;
        Constructor<T> r9 = r6.getDeclaredConstructor(new Class[]{getClass(), View.class});     // Catch: InvocationTargetException -> L10 Throwable -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        r9.setAccessible(true);     // Catch: InvocationTargetException -> L10 Throwable -> L12 IllegalAccessException -> L14 NoSuchMethodException -> L16
        return (K) r9.newInstance(new Object[]{this, r7});
    }

    private IExpandable getExpandableItem(int r2) {
        T r3 = getItem(r2);
        if (isExpandable(r3) == true) goto L5;
        return null;
    L5:
        return (IExpandable) r3;
    }

    private int getFooterViewPosition() {
        int r1 = 1;
        if (getEmptyViewCount() != 1) goto L15;
        if (this.mHeadAndEmptyEnable == false) goto L10;
        if (getHeaderLayoutCount() == 0) goto L10;
        r1 = 2;
    L10:
        if (this.mFootAndEmptyEnable == false) goto L12;
        return r1;
    L12:
        return -1;
    L15:
        return getHeaderLayoutCount() + this.mData.size();
    }

    private int getHeaderViewPosition() {
        if (getEmptyViewCount() == 1) goto L5;
        return 0;
    L5:
        if (this.mHeadAndEmptyEnable == false) goto L7;
        return 0;
    L7:
        return -1;
    }

    private Class getInstancedGenericKClass(Class r6) {
        Type r7 = r6.getGenericSuperclass();
        if ((r7 instanceof ParameterizedType) == false) goto L19;
        Type[] r8 = ((ParameterizedType) r7).getActualTypeArguments();
        int r1 = r8.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L28;
        Type r3 = r8[r2];
        if ((r3 instanceof Class) == false) goto L12;
        Class r4 = (Class) r3;
        if (BaseViewHolder.class.isAssignableFrom(r4) == false) goto L18;
        return r4;
    L18:
        r2 = r2 + 1;
        goto L5
    L12:
        if ((r3 instanceof ParameterizedType) == false) goto L18;
        Type r5 = ((ParameterizedType) r3).getRawType();
        if ((r5 instanceof Class) == false) goto L18;
        Class r9 = (Class) r5;
        if (BaseViewHolder.class.isAssignableFrom(r9) == false) goto L18;
        return r9;
    L28:
        return null;
    L19:
        return null;
    }

    private int getItemPosition(T r2) {
        if (r2 == null) goto L8;
        List<T> r0 = this.mData;
        if (r0 == null) goto L8;
        if (r0.isEmpty() == true) goto L8;
        return this.mData.indexOf(r2);
    L8:
        return -1;
    }

    private K getLoadingView(ViewGroup r3) {
        K r4 = (K) createBaseViewHolder(getItemView(this.mLoadMoreView.getLayoutId(), r3));
        r4.itemView.setOnClickListener(new AnonymousClass3(this));
        return r4;
    }

    private int getTheBiggestNumber(int[] r5) {
        int r0 = -1;
        if (r5 != null) goto L5;
    L13:
        return r0;
    L5:
        if (r5.length == 0) goto L13;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L13;
        int r3 = r5[r2];
        if (r3 <= r0) goto L12;
        r0 = r3;
    L12:
        r2 = r2 + 1;
        goto L8
    }

    private boolean isFullScreen(LinearLayoutManager r4) {
        if ((r4.findLastCompletelyVisibleItemPosition() + 1) == getItemCount()) goto L5;
        return true;
    L5:
        if (r4.findFirstCompletelyVisibleItemPosition() != 0) goto L10;
        return false;
    L10:
        return true;
    }

    private void openLoadMore(RequestLoadMoreListener r1) {
        this.mRequestLoadMoreListener = r1;
        this.mNextLoadEnable = true;
        this.mLoadMoreEnable = true;
        this.mLoading = false;
    }

    private int recursiveCollapse(@IntRange int r6) {
        T r0 = getItem(r6);
        if (r0 != null) goto L5;
    L20:
        return 0;
    L5:
        if (isExpandable(r0) == false) goto L20;
        IExpandable r1 = (IExpandable) r0;
        if (r1.isExpanded() == true) goto L10;
        return 0;
    L10:
        ArrayList r2 = new ArrayList();
        int r3 = r1.getLevel();
        int r7 = r6 + 1;
        int r4 = this.mData.size();
    L11:
        if (r7 >= r4) goto L18;
        T r5 = this.mData.get(r7);
        if ((r5 instanceof IExpandable) == false) goto L17;
        if (((IExpandable) r5).getLevel() <= r3) goto L18;
    L17:
        r2.add(r5);
        r7 = r7 + 1;
    L18:
        this.mData.removeAll(r2);
        return r2.size();
    }

    private int recursiveExpand(int r6, @NonNull List r7) {
        int r0 = r7.size();
        int r8 = (r6 + r7.size()) - 1;
        int r1 = r7.size() - 1;
    L3:
        if (r1 < 0) goto L12;
        if ((r7.get(r1) instanceof IExpandable) == false) goto L11;
        IExpandable r2 = (IExpandable) r7.get(r1);
        if (r2.isExpanded() == false) goto L11;
        if (hasSubItems(r2) == false) goto L11;
        List<T> r3 = r2.getSubItems();
        int r4 = r8 + 1;
        this.mData.addAll(r4, r3);
        r0 = r0 + recursiveExpand(r4, r3);
    L11:
        r1 = r1 - 1;
        r8 = r8 - 1;
        goto L3
    L12:
        return r0;
    }

    private void setRecyclerView(RecyclerView r1) {
        this.mRecyclerView = r1;
    }

    @Deprecated
    public void add(@IntRange int r1, @NonNull T r2) {
        addData(r1, r2);
    }

    public void addData(@IntRange int r2, @NonNull T r3) {
        this.mData.add(r2, r3);
        notifyItemInserted(r2 + getHeaderLayoutCount());
        compatibilityDataSizeChanged(1);
    }

    public void addData(@IntRange int r2, @NonNull Collection<? extends T> r3) {
        this.mData.addAll(r2, r3);
        notifyItemRangeInserted(r2 + getHeaderLayoutCount(), r3.size());
        compatibilityDataSizeChanged(r3.size());
    }

    public void addData(@NonNull T r2) {
        this.mData.add(r2);
        notifyItemInserted(this.mData.size() + getHeaderLayoutCount());
        compatibilityDataSizeChanged(1);
    }

    public void addData(@NonNull Collection<? extends T> r3) {
        this.mData.addAll(r3);
        notifyItemRangeInserted((this.mData.size() - r3.size()) + getHeaderLayoutCount(), r3.size());
        compatibilityDataSizeChanged(r3.size());
    }

    public int addFooterView(View r3) {
        return addFooterView(r3, -1, 1);
    }

    public int addFooterView(View r2, int r3) {
        return addFooterView(r2, r3, 1);
    }

    public int addFooterView(View r5, int r6, int r7) {
        if (this.mFooterLayout != null) goto L9;
        LinearLayout r0 = new LinearLayout(r5.getContext());
        this.mFooterLayout = r0;
        if (r7 != 1) goto L7;
        r0.setOrientation(1);
        LinearLayout r8 = this.mFooterLayout;
        RecyclerView.LayoutParams r1 = new RecyclerView.LayoutParams(-1, -2);
    L8:
        r8.setLayoutParams(r1);
        goto L9
    L7:
        r0.setOrientation(0);
        r8 = this.mFooterLayout;
        r1 = new RecyclerView.LayoutParams(-2, -1);
    L9:
        int r9 = this.mFooterLayout.getChildCount();
        if (r6 < 0) goto L12;
        if (r6 > r9) goto L12;
    L13:
        this.mFooterLayout.addView(r5, r6);
        if (this.mFooterLayout.getChildCount() != 1) goto L18;
        int r10 = getFooterViewPosition();
        if (r10 == (-1)) goto L18;
        notifyItemInserted(r10);
    L18:
        return r6;
    L12:
        r6 = r9;
        goto L13
    }

    public int addHeaderView(View r2) {
        return addHeaderView(r2, -1);
    }

    public int addHeaderView(View r2, int r3) {
        return addHeaderView(r2, r3, 1);
    }

    public int addHeaderView(View r5, int r6, int r7) {
        if (this.mHeaderLayout != null) goto L9;
        LinearLayout r0 = new LinearLayout(r5.getContext());
        this.mHeaderLayout = r0;
        if (r7 != 1) goto L7;
        r0.setOrientation(1);
        LinearLayout r8 = this.mHeaderLayout;
        RecyclerView.LayoutParams r1 = new RecyclerView.LayoutParams(-1, -2);
    L8:
        r8.setLayoutParams(r1);
        goto L9
    L7:
        r0.setOrientation(0);
        r8 = this.mHeaderLayout;
        r1 = new RecyclerView.LayoutParams(-2, -1);
    L9:
        int r9 = this.mHeaderLayout.getChildCount();
        if (r6 < 0) goto L12;
        if (r6 > r9) goto L12;
    L13:
        this.mHeaderLayout.addView(r5, r6);
        if (this.mHeaderLayout.getChildCount() != 1) goto L18;
        int r10 = getHeaderViewPosition();
        if (r10 == (-1)) goto L18;
        notifyItemInserted(r10);
    L18:
        return r6;
    L12:
        r6 = r9;
        goto L13
    }

    public void bindToRecyclerView(RecyclerView r2) {
        if (getRecyclerView() == r2) goto L7;
        setRecyclerView(r2);
        getRecyclerView().setAdapter(this);
        return;
    L7:
        throw new IllegalStateException("Don't bind twice");
    }

    protected void bindViewClickListener(final K r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        View r0 = r3.itemView;
        if (getOnItemClickListener() == null) goto L8;
        r0.setOnClickListener(new AnonymousClass5(this, r3));
    L8:
        if (getOnItemLongClickListener() == null) goto L11;
        r0.setOnLongClickListener(new AnonymousClass6(this, r3));
        return;
    }

    public void closeLoadAnimation() {
        this.mOpenAnimationEnable = false;
    }

    public int collapse(@IntRange int r2) {
        return collapse(r2, true, true);
    }

    public int collapse(@IntRange int r2, boolean r3) {
        return collapse(r2, r3, true);
    }

    public int collapse(@IntRange int r4, boolean r5, boolean r6) {
        int r7 = r4 - getHeaderLayoutCount();
        IExpandable r0 = getExpandableItem(r7);
        if (r0 != null) goto L5;
        return 0;
    L5:
        int r2 = recursiveCollapse(r7);
        r0.setExpanded(false);
        int r8 = r7 + getHeaderLayoutCount();
        if (r6 == false) goto L10;
        if (r5 == false) goto L9;
        notifyItemChanged(r8);
        notifyItemRangeRemoved(r8 + 1, r2);
        goto L10
    L9:
        notifyDataSetChanged();
    L10:
        return r2;
    }

    protected abstract void convert(@NonNull K r1, T r2);

    protected void convertPayloads(@NonNull K r1, T r2, @NonNull List<Object> r3) {
    }

    protected K createBaseViewHolder(View r3) {
        Class<?> r0 = getClass();
        Class r1 = null;
    L3:
        if (r1 != null) goto L6;
        if (r0 == null) goto L6;
        r1 = getInstancedGenericKClass(r0);
        r0 = r0.getSuperclass();
    L6:
        if (r1 != null) goto L8;
        K r2 = (K) new BaseViewHolder(r3);
    L9:
        if (r2 == null) goto L12;
        return r2;
    L12:
        return (K) new BaseViewHolder(r3);
    L8:
        r2 = (K) createGenericKInstance(r1, r3);
        goto L9
    }

    protected K createBaseViewHolder(ViewGroup r1, int r2) {
        return (K) createBaseViewHolder(getItemView(r2, r1));
    }

    public void disableLoadMoreIfNotFullPage() {
        checkNotNull();
        disableLoadMoreIfNotFullPage(getRecyclerView());
    }

    public void disableLoadMoreIfNotFullPage(RecyclerView r5) {
        setEnableLoadMore(false);
        if (r5 != null) goto L5;
        return;
    L5:
        RecyclerView.m r0 = r5.getLayoutManager();
        if (r0 != null) goto L9;
        return;
    L9:
        if ((r0 instanceof LinearLayoutManager) == false) goto L13;
        final LinearLayoutManager r1 = (LinearLayoutManager) r0;
        Runnable r2 = new AnonymousClass1(this, r1);
    L11:
        r5.postDelayed(r2, 50);
        return;
    L13:
        if ((r0 instanceof StaggeredGridLayoutManager) == false) goto L16;
        final StaggeredGridLayoutManager r3 = (StaggeredGridLayoutManager) r0;
        r2 = new AnonymousClass2(this, r3);
        goto L11
    }

    public void enableLoadMoreEndClick(boolean r1) {
        this.mEnableLoadMoreEndClick = r1;
    }

    public int expand(@IntRange int r2) {
        return expand(r2, true, true);
    }

    public int expand(@IntRange int r2, boolean r3) {
        return expand(r2, r3, true);
    }

    public int expand(@IntRange int r7, boolean r8, boolean r9) {
        int r10 = r7 - getHeaderLayoutCount();
        IExpandable r0 = getExpandableItem(r10);
        int r1 = 0;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (hasSubItems(r0) == true) goto L10;
        r0.setExpanded(true);
        notifyItemChanged(r10);
        return 0;
    L10:
        if (r0.isExpanded() == true) goto L12;
        List<T> r2 = r0.getSubItems();
        int r5 = r10 + 1;
        this.mData.addAll(r5, r2);
        r1 = 0 + recursiveExpand(r5, r2);
        r0.setExpanded(true);
    L12:
        int r11 = r10 + getHeaderLayoutCount();
        if (r9 == false) goto L17;
        if (r8 == false) goto L16;
        notifyItemChanged(r11);
        notifyItemRangeInserted(r11 + 1, r1);
        goto L17
    L16:
        notifyDataSetChanged();
    L17:
        return r1;
    }

    public int expandAll(int r2, boolean r3) {
        return expandAll(r2, true, !r3);
    }

    public int expandAll(int r8, boolean r9, boolean r10) {
        int r11 = r8 - getHeaderLayoutCount();
        int r0 = r11 + 1;
        if (r0 >= this.mData.size()) goto L5;
        T r1 = getItem(r0);
    L6:
        IExpandable r2 = getExpandableItem(r11);
        if (r2 != null) goto L10;
        return 0;
    L10:
        if (hasSubItems(r2) == true) goto L13;
        r2.setExpanded(true);
        notifyItemChanged(r11);
        return 0;
    L13:
        int r3 = expand(getHeaderLayoutCount() + r11, false, false);
    L15:
        if (r0 >= this.mData.size()) goto L25;
        T r4 = getItem(r0);
        if (r4 == null) goto L22;
        if (r4.equals(r1) == true) goto L25;
    L22:
        if (isExpandable(r4) == false) goto L24;
        r3 = r3 + expand(getHeaderLayoutCount() + r0, false, false);
    L24:
        r0 = r0 + 1;
    L25:
        if (r10 == false) goto L29;
        if (r9 == false) goto L28;
        notifyItemRangeInserted((r11 + getHeaderLayoutCount()) + 1, r3);
        goto L29
    L28:
        notifyDataSetChanged();
    L29:
        return r3;
    L5:
        r1 = null;
        goto L6
    }

    public void expandAll() {
        int r0 = (this.mData.size() - 1) + getHeaderLayoutCount();
    L4:
        if (r0 < getHeaderLayoutCount()) goto L6;
        expandAll(r0, false, false);
        r0 = r0 - 1;
        goto L4
    }

    @NonNull
    public List<T> getData() {
        return this.mData;
    }

    protected int getDefItemViewType(int r1) {
        return super.getItemViewType(r1);
    }

    public View getEmptyView() {
        return this.mEmptyLayout;
    }

    public int getEmptyViewCount() {
        FrameLayout r0 = this.mEmptyLayout;
        if (r0 != null) goto L5;
    L15:
        return 0;
    L5:
        if (r0.getChildCount() == 0) goto L15;
        if (this.mIsUseEmpty == true) goto L11;
        return 0;
    L11:
        if (this.mData.size() == 0) goto L13;
        return 0;
    L13:
        return 1;
    }

    public LinearLayout getFooterLayout() {
        return this.mFooterLayout;
    }

    public int getFooterLayoutCount() {
        LinearLayout r0 = this.mFooterLayout;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.getChildCount() == 0) goto L11;
        return 1;
    L11:
        return 0;
    }

    @Deprecated
    public int getFooterViewsCount() {
        return getFooterLayoutCount();
    }

    public LinearLayout getHeaderLayout() {
        return this.mHeaderLayout;
    }

    public int getHeaderLayoutCount() {
        LinearLayout r0 = this.mHeaderLayout;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.getChildCount() == 0) goto L11;
        return 1;
    L11:
        return 0;
    }

    @Deprecated
    public int getHeaderViewsCount() {
        return getHeaderLayoutCount();
    }

    @Nullable
    public T getItem(@IntRange int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.mData.size()) goto L6;
        return null;
    L6:
        return this.mData.get(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int r1 = 1;
        if (1 == getEmptyViewCount()) goto L5;
        int r0 = (getHeaderLayoutCount() + this.mData.size()) + getFooterLayoutCount();
        return getLoadMoreViewCount() + r0;
    L5:
        if (this.mHeadAndEmptyEnable == false) goto L10;
        if (getHeaderLayoutCount() == 0) goto L10;
        r1 = 2;
    L10:
        if (this.mFootAndEmptyEnable == true) goto L12;
        return r1;
    L12:
        if (getFooterLayoutCount() != 0) goto L18;
        return r1;
    L18:
        return r1 + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    protected View getItemView(@LayoutRes int r3, ViewGroup r4) {
        return this.mLayoutInflater.inflate(r3, r4, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r6) {
        if (getEmptyViewCount() == 1) goto L5;
        int r0 = getHeaderLayoutCount();
        if (r6 >= r0) goto L26;
        return 273;
    L26:
        int r7 = r6 - r0;
        int r1 = this.mData.size();
        if (r7 >= r1) goto L31;
        return getDefItemViewType(r7);
    L31:
        if ((r7 - r1) >= getFooterLayoutCount()) goto L33;
        return 819;
    L33:
        return 546;
    L5:
        if (this.mHeadAndEmptyEnable == true) goto L7;
    L9:
        boolean r2 = false;
    L11:
        if (r6 == 0) goto L20;
        if (r6 != 1) goto L14;
        if (r2 == false) goto L19;
        return 1365;
    L19:
        return 819;
    L14:
        if (r6 == 2) goto L16;
        return 1365;
    L16:
        return 819;
    L20:
        if (r2 == false) goto L22;
        return 273;
    L22:
        return 1365;
    L7:
        if (getHeaderLayoutCount() == 0) goto L9;
        r2 = true;
        goto L11
    }

    public int getLoadMoreViewCount() {
        if (this.mRequestLoadMoreListener != null) goto L5;
    L17:
        return 0;
    L5:
        if (this.mLoadMoreEnable == false) goto L17;
        if (this.mNextLoadEnable == true) goto L13;
        if (this.mLoadMoreView.isLoadEndMoreGone() == false) goto L13;
        return 0;
    L13:
        if (this.mData.size() != 0) goto L15;
        return 0;
    L15:
        return 1;
    }

    public int getLoadMoreViewPosition() {
        return (getHeaderLayoutCount() + this.mData.size()) + getFooterLayoutCount();
    }

    @Nullable
    public final OnItemChildClickListener getOnItemChildClickListener() {
        return this.mOnItemChildClickListener;
    }

    @Nullable
    public final OnItemChildLongClickListener getOnItemChildLongClickListener() {
        return this.mOnItemChildLongClickListener;
    }

    public final OnItemClickListener getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    public final OnItemLongClickListener getOnItemLongClickListener() {
        return this.mOnItemLongClickListener;
    }

    public int getParentPosition(@NonNull T r5) {
        int r0 = getItemPosition(r5);
        if (r0 != (-1)) goto L6;
        return -1;
    L6:
        if ((r5 instanceof IExpandable) == false) goto L8;
        int r6 = ((IExpandable) r5).getLevel();
    L9:
        if (r6 != 0) goto L11;
        return r0;
    L11:
        if (r6 != (-1)) goto L13;
        return -1;
    L13:
        if (r0 < 0) goto L22;
        T r2 = this.mData.get(r0);
        if ((r2 instanceof IExpandable) == false) goto L21;
        IExpandable r3 = (IExpandable) r2;
        if (r3.getLevel() < 0) goto L21;
        if (r3.getLevel() >= r6) goto L21;
        return r0;
    L21:
        r0 = r0 - 1;
        goto L13
    L22:
        return -1;
    L8:
        r6 = Integer.MAX_VALUE;
        goto L9
    }

    protected RecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    @Nullable
    public View getViewByPosition(int r2, @IdRes int r3) {
        checkNotNull();
        return getViewByPosition(getRecyclerView(), r2, r3);
    }

    @Nullable
    public View getViewByPosition(RecyclerView r2, int r3, @IdRes int r4) {
        if (r2 != null) goto L5;
        return null;
    L5:
        BaseViewHolder r5 = (BaseViewHolder) r2.findViewHolderForLayoutPosition(r3);
        if (r5 != null) goto L9;
        return null;
    L9:
        return r5.getView(r4);
    }

    public boolean hasSubItems(IExpandable r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        List<T> r3 = r2.getSubItems();
        if (r3 != null) goto L8;
        return false;
    L8:
        if (r3.size() <= 0) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean isExpandable(T r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if ((r1 instanceof IExpandable) == false) goto L6;
        return true;
    }

    public void isFirstOnly(boolean r1) {
        this.mFirstOnlyEnable = r1;
    }

    protected boolean isFixedViewType(int r2) {
        if (r2 != 1365) goto L5;
    L12:
        return true;
    L5:
        if (r2 == 273) goto L12;
        if (r2 == 819) goto L12;
        if (r2 == 546) goto L12;
        return false;
    }

    public boolean isFooterViewAsFlow() {
        return this.footerViewAsFlow;
    }

    public boolean isHeaderViewAsFlow() {
        return this.headerViewAsFlow;
    }

    public boolean isLoadMoreEnable() {
        return this.mLoadMoreEnable;
    }

    public boolean isLoading() {
        return this.mLoading;
    }

    public boolean isUpFetchEnable() {
        return this.mUpFetchEnable;
    }

    public boolean isUpFetching() {
        return this.mUpFetching;
    }

    public void isUseEmpty(boolean r1) {
        this.mIsUseEmpty = r1;
    }

    public void loadMoreComplete() {
        if (getLoadMoreViewCount() != 0) goto L5;
        return;
    L5:
        this.mLoading = false;
        this.mNextLoadEnable = true;
        this.mLoadMoreView.setLoadMoreStatus(1);
        notifyItemChanged(getLoadMoreViewPosition());
    }

    public void loadMoreEnd() {
        loadMoreEnd(false);
    }

    public void loadMoreEnd(boolean r2) {
        if (getLoadMoreViewCount() != 0) goto L5;
        return;
    L5:
        this.mLoading = false;
        this.mNextLoadEnable = false;
        this.mLoadMoreView.setLoadMoreEndGone(r2);
        if (r2 == false) goto L8;
        notifyItemRemoved(getLoadMoreViewPosition());
        return;
    L8:
        this.mLoadMoreView.setLoadMoreStatus(4);
        notifyItemChanged(getLoadMoreViewPosition());
    }

    public void loadMoreFail() {
        if (getLoadMoreViewCount() != 0) goto L5;
        return;
    L5:
        this.mLoading = false;
        this.mLoadMoreView.setLoadMoreStatus(3);
        notifyItemChanged(getLoadMoreViewPosition());
    }

    public void notifyLoadMoreToLoading() {
        if (this.mLoadMoreView.getLoadMoreStatus() != 2) goto L5;
        return;
    L5:
        this.mLoadMoreView.setLoadMoreStatus(1);
        notifyItemChanged(getLoadMoreViewPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView r3) {
        super.onAttachedToRecyclerView(r3);
        RecyclerView.m r4 = r3.getLayoutManager();
        if ((r4 instanceof GridLayoutManager) == false) goto L6;
        final GridLayoutManager r5 = (GridLayoutManager) r4;
        final GridLayoutManager.b r0 = r5.o();
        r5.t(new AnonymousClass4(this, r5, r0));
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        onBindViewHolder((BaseViewHolder) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2, @NonNull List r3) {
        onBindViewHolder((BaseViewHolder) r1, r2, r3);
    }

    public void onBindViewHolder(@NonNull K r3, int r4) {
        autoUpFetch(r4);
        autoLoadMore(r4);
        int r0 = r3.getItemViewType();
        if (r0 != 0) goto L5;
    L14:
        convert(r3, getItem(r4 - getHeaderLayoutCount()));
        return;
    L5:
        if (r0 != 273) goto L7;
        return;
    L7:
        if (r0 != 546) goto L9;
        this.mLoadMoreView.convert(r3);
        return;
    L9:
        if (r0 != 819) goto L11;
        return;
    L11:
        if (r0 != 1365) goto L14;
    }

    public void onBindViewHolder(@NonNull K r3, int r4, @NonNull List<Object> r5) {
        if (r5.isEmpty() == false) goto L6;
        onBindViewHolder(r3, r4);
        return;
    L6:
        autoUpFetch(r4);
        autoLoadMore(r4);
        int r0 = r3.getItemViewType();
        if (r0 != 0) goto L9;
    L18:
        convertPayloads(r3, getItem(r4 - getHeaderLayoutCount()), r5);
        return;
    L9:
        if (r0 != 273) goto L11;
        return;
    L11:
        if (r0 != 546) goto L13;
        this.mLoadMoreView.convert(r3);
        return;
    L13:
        if (r0 != 819) goto L15;
        return;
    L15:
        if (r0 != 1365) goto L18;
    }

    protected K onCreateDefViewHolder(ViewGroup r1, int r2) {
        return (K) createBaseViewHolder(r1, this.mLayoutResId);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return onCreateViewHolder(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public K onCreateViewHolder(@NonNull ViewGroup r2, int r3) {
        Context r0 = r2.getContext();
        this.mContext = r0;
        this.mLayoutInflater = LayoutInflater.from(r0);
        if (r3 != 273) goto L5;
        ViewParent r4 = this.mHeaderLayout.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L23;
        ((ViewGroup) r4).removeView(this.mHeaderLayout);
    L23:
        View r5 = this.mHeaderLayout;
    L24:
        K r6 = (K) createBaseViewHolder(r5);
    L25:
        r6.setAdapter(this);
        return r6;
    L5:
        if (r3 != 546) goto L7;
        r6 = (K) getLoadingView(r2);
        goto L25
    L7:
        if (r3 != 819) goto L9;
        ViewParent r7 = this.mFooterLayout.getParent();
        if ((r7 instanceof ViewGroup) == false) goto L18;
        ((ViewGroup) r7).removeView(this.mFooterLayout);
    L18:
        r5 = this.mFooterLayout;
        goto L24
    L9:
        if (r3 == 1365) goto L11;
        r6 = (K) onCreateDefViewHolder(r2, r3);
        bindViewClickListener(r6);
        goto L25
    L11:
        ViewParent r8 = this.mEmptyLayout.getParent();
        if ((r8 instanceof ViewGroup) == false) goto L14;
        ((ViewGroup) r8).removeView(this.mEmptyLayout);
    L14:
        r5 = this.mEmptyLayout;
        goto L24
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(@NonNull RecyclerView.a0 r1) {
        onViewAttachedToWindow((BaseViewHolder) r1);
    }

    public void onViewAttachedToWindow(@NonNull K r3) {
        super.onViewAttachedToWindow(r3);
        int r0 = r3.getItemViewType();
        if (r0 != 1365) goto L5;
    L12:
        setFullSpan(r3);
        return;
    L5:
        if (r0 == 273) goto L12;
        if (r0 == 819) goto L12;
        if (r0 == 546) goto L12;
        addAnimation(r3);
    }

    public void openLoadAnimation() {
        this.mOpenAnimationEnable = true;
    }

    public void openLoadAnimation(int r3) {
        this.mOpenAnimationEnable = true;
        this.mCustomAnimation = null;
        if (r3 != 1) goto L5;
        BaseAnimation r4 = new AlphaInAnimation();
    L18:
        this.mSelectAnimation = r4;
        return;
    L5:
        if (r3 != 2) goto L7;
        r4 = new ScaleInAnimation();
        goto L18
    L7:
        if (r3 != 3) goto L9;
        r4 = new SlideInBottomAnimation();
        goto L18
    L9:
        if (r3 != 4) goto L11;
        r4 = new SlideInLeftAnimation();
        goto L18
    L11:
        if (r3 != 5) goto L20;
        r4 = new SlideInRightAnimation();
        goto L18
    }

    public void openLoadAnimation(BaseAnimation r2) {
        this.mOpenAnimationEnable = true;
        this.mCustomAnimation = r2;
    }

    public final void refreshNotifyItemChanged(int r2) {
        notifyItemChanged(r2 + getHeaderLayoutCount());
    }

    public final void refreshNotifyItemChanged(int r2, @Nullable Object r3) {
        notifyItemChanged(r2 + getHeaderLayoutCount(), r3);
    }

    public void remove(@IntRange int r2) {
        this.mData.remove(r2);
        int r3 = r2 + getHeaderLayoutCount();
        notifyItemRemoved(r3);
        compatibilityDataSizeChanged(0);
        notifyItemRangeChanged(r3, this.mData.size() - r3);
    }

    public void removeAllFooterView() {
        if (getFooterLayoutCount() != 0) goto L5;
        return;
    L5:
        this.mFooterLayout.removeAllViews();
        int r0 = getFooterViewPosition();
        if (r0 == (-1)) goto L9;
        notifyItemRemoved(r0);
        return;
    }

    public void removeAllHeaderView() {
        if (getHeaderLayoutCount() != 0) goto L5;
        return;
    L5:
        this.mHeaderLayout.removeAllViews();
        int r0 = getHeaderViewPosition();
        if (r0 == (-1)) goto L9;
        notifyItemRemoved(r0);
        return;
    }

    public void removeFooterView(View r2) {
        if (getFooterLayoutCount() != 0) goto L5;
        return;
    L5:
        this.mFooterLayout.removeView(r2);
        if (this.mFooterLayout.getChildCount() != 0) goto L11;
        int r3 = getFooterViewPosition();
        if (r3 == (-1)) goto L12;
        notifyItemRemoved(r3);
        return;
    L12:
        return;
    }

    public void removeHeaderView(View r2) {
        if (getHeaderLayoutCount() != 0) goto L5;
        return;
    L5:
        this.mHeaderLayout.removeView(r2);
        if (this.mHeaderLayout.getChildCount() != 0) goto L11;
        int r3 = getHeaderViewPosition();
        if (r3 == (-1)) goto L12;
        notifyItemRemoved(r3);
        return;
    L12:
        return;
    }

    public void replaceData(@NonNull Collection<? extends T> r2) {
        List<T> r0 = this.mData;
        if (r2 == r0) goto L5;
        r0.clear();
        this.mData.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    @Deprecated
    public void setAutoLoadMoreSize(int r1) {
        setPreLoadNumber(r1);
    }

    public void setData(@IntRange int r2, @NonNull T r3) {
        this.mData.set(r2, r3);
        notifyItemChanged(r2 + getHeaderLayoutCount());
    }

    public void setDuration(int r1) {
        this.mDuration = r1;
    }

    @Deprecated
    public void setEmptyView(int r2) {
        checkNotNull();
        setEmptyView(r2, getRecyclerView());
    }

    public void setEmptyView(int r3, ViewGroup r4) {
        setEmptyView(LayoutInflater.from(r4.getContext()).inflate(r3, r4, false));
    }

    public void setEmptyView(View r7) {
        int r0 = getItemCount();
        int r2 = 0;
        if (this.mEmptyLayout != null) goto L8;
        this.mEmptyLayout = new FrameLayout(r7.getContext());
        RecyclerView.LayoutParams r1 = new RecyclerView.LayoutParams(-1, -1);
        ViewGroup.LayoutParams r4 = r7.getLayoutParams();
        if (r4 == null) goto L7;
        ((ViewGroup.MarginLayoutParams) r1).width = r4.width;
        ((ViewGroup.MarginLayoutParams) r1).height = r4.height;
    L7:
        this.mEmptyLayout.setLayoutParams(r1);
        boolean r3 = true;
    L9:
        this.mEmptyLayout.removeAllViews();
        this.mEmptyLayout.addView(r7);
        this.mIsUseEmpty = true;
        if (r3 == true) goto L12;
        return;
    L12:
        if (getEmptyViewCount() == 1) goto L14;
        return;
    L14:
        if (this.mHeadAndEmptyEnable == false) goto L19;
        if (getHeaderLayoutCount() == 0) goto L19;
        r2 = 1;
    L19:
        if (getItemCount() <= r0) goto L21;
        notifyItemInserted(r2);
        return;
    L21:
        notifyDataSetChanged();
        return;
    L8:
        r3 = false;
        goto L9
    }

    public void setEnableLoadMore(boolean r3) {
        int r0 = getLoadMoreViewCount();
        this.mLoadMoreEnable = r3;
        int r4 = getLoadMoreViewCount();
        if (r0 != 1) goto L6;
        if (r4 != 0) goto L9;
        notifyItemRemoved(getLoadMoreViewPosition());
        return;
    L9:
        return;
    L6:
        if (r4 != 1) goto L11;
        this.mLoadMoreView.setLoadMoreStatus(1);
        notifyItemInserted(getLoadMoreViewPosition());
        return;
    }

    public int setFooterView(View r3) {
        return setFooterView(r3, 0, 1);
    }

    public int setFooterView(View r2, int r3) {
        return setFooterView(r2, r3, 1);
    }

    public int setFooterView(View r2, int r3, int r4) {
        LinearLayout r0 = this.mFooterLayout;
        if (r0 == null) goto L10;
        if (r0.getChildCount() <= r3) goto L10;
        this.mFooterLayout.removeViewAt(r3);
        this.mFooterLayout.addView(r2, r3);
        return r3;
    L10:
        return addFooterView(r2, r3, r4);
    }

    public void setFooterViewAsFlow(boolean r1) {
        this.footerViewAsFlow = r1;
    }

    protected void setFullSpan(RecyclerView.a0 r2) {
        if ((r2.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) == false) goto L6;
        ((StaggeredGridLayoutManager.LayoutParams) r2.itemView.getLayoutParams()).e(true);
        return;
    }

    public void setHeaderAndEmpty(boolean r2) {
        setHeaderFooterEmpty(r2, false);
    }

    public void setHeaderFooterEmpty(boolean r1, boolean r2) {
        this.mHeadAndEmptyEnable = r1;
        this.mFootAndEmptyEnable = r2;
    }

    public int setHeaderView(View r3) {
        return setHeaderView(r3, 0, 1);
    }

    public int setHeaderView(View r2, int r3) {
        return setHeaderView(r2, r3, 1);
    }

    public int setHeaderView(View r2, int r3, int r4) {
        LinearLayout r0 = this.mHeaderLayout;
        if (r0 == null) goto L10;
        if (r0.getChildCount() <= r3) goto L10;
        this.mHeaderLayout.removeViewAt(r3);
        this.mHeaderLayout.addView(r2, r3);
        return r3;
    L10:
        return addHeaderView(r2, r3, r4);
    }

    public void setHeaderViewAsFlow(boolean r1) {
        this.headerViewAsFlow = r1;
    }

    public void setLoadMoreView(LoadMoreView r1) {
        this.mLoadMoreView = r1;
    }

    public void setNewData(@Nullable List<T> r2) {
        if (r2 != null) goto L4;
        r2 = new ArrayList();
    L4:
        this.mData = r2;
        if (this.mRequestLoadMoreListener == null) goto L7;
        this.mNextLoadEnable = true;
        this.mLoadMoreEnable = true;
        this.mLoading = false;
        this.mLoadMoreView.setLoadMoreStatus(1);
    L7:
        this.mLastPosition = -1;
        notifyDataSetChanged();
    }

    public void setNewDiffData(@NonNull h.e r3, @NonNull List<T> r4) {
        if (getEmptyViewCount() != 1) goto L6;
        setNewData(r4);
        return;
    L6:
        r3.b(new BaseQuickAdapterListUpdateCallback(this));
        this.mData = r4;
    }

    public void setNewDiffData(@NonNull BaseQuickDiffCallback<T> r2) {
        setNewDiffData(r2, false);
    }

    public void setNewDiffData(@NonNull BaseQuickDiffCallback<T> r3, boolean r4) {
        if (getEmptyViewCount() != 1) goto L6;
        setNewData(r3.getNewList());
        return;
    L6:
        r3.setOldList(getData());
        h.c(r3, r4).b(new BaseQuickAdapterListUpdateCallback(this));
        this.mData = r3.getNewList();
    }

    public void setNotDoAnimationCount(int r1) {
        this.mLastPosition = r1;
    }

    public void setOnItemChildClickListener(OnItemChildClickListener r1) {
        this.mOnItemChildClickListener = r1;
    }

    public void setOnItemChildLongClickListener(OnItemChildLongClickListener r1) {
        this.mOnItemChildLongClickListener = r1;
    }

    public void setOnItemClick(View r2, int r3) {
        getOnItemClickListener().onItemClick(this, r2, r3);
    }

    public void setOnItemClickListener(@Nullable OnItemClickListener r1) {
        this.mOnItemClickListener = r1;
    }

    public boolean setOnItemLongClick(View r2, int r3) {
        return getOnItemLongClickListener().onItemLongClick(this, r2, r3);
    }

    public void setOnItemLongClickListener(OnItemLongClickListener r1) {
        this.mOnItemLongClickListener = r1;
    }

    @Deprecated
    public void setOnLoadMoreListener(RequestLoadMoreListener r1) {
        openLoadMore(r1);
    }

    public void setOnLoadMoreListener(RequestLoadMoreListener r1, RecyclerView r2) {
        openLoadMore(r1);
        if (getRecyclerView() != null) goto L6;
        setRecyclerView(r2);
        return;
    }

    public void setPreLoadNumber(int r2) {
        if (r2 <= 1) goto L6;
        this.mPreLoadNumber = r2;
        return;
    }

    public void setSpanSizeLookup(SpanSizeLookup r1) {
        this.mSpanSizeLookup = r1;
    }

    public void setStartUpFetchPosition(int r1) {
        this.mStartUpFetchPosition = r1;
    }

    public void setUpFetchEnable(boolean r1) {
        this.mUpFetchEnable = r1;
    }

    public void setUpFetchListener(UpFetchListener r1) {
        this.mUpFetchListener = r1;
    }

    public void setUpFetching(boolean r1) {
        this.mUpFetching = r1;
    }

    protected void startAnim(Animator r3, int r4) {
        r3.setDuration(this.mDuration).start();
        r3.setInterpolator(this.mInterpolator);
    }
}
