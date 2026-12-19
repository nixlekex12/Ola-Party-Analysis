package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.applovin.impl.el;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.live.party.R;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class MaxRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.a0> implements MaxAdPlacer.Listener {
    private final MaxAdPlacer a;
    private final RecyclerView.Adapter b;
    private final b c;
    private RecyclerView d;
    private el e;
    private MaxAdPlacer.Listener f;
    private int g;
    private AdPositionBehavior h;

    public static final enum AdPositionBehavior extends Enum<AdPositionBehavior> {
        public static final AdPositionBehavior DYNAMIC = null;
        public static final AdPositionBehavior DYNAMIC_EXCEPT_ON_APPEND = null;
        public static final AdPositionBehavior FIXED = null;
        private static final /* synthetic */ AdPositionBehavior[] a = null;

        static {
            DYNAMIC_EXCEPT_ON_APPEND = new AdPositionBehavior("DYNAMIC_EXCEPT_ON_APPEND", 0);
            DYNAMIC = new AdPositionBehavior("DYNAMIC", 1);
            FIXED = new AdPositionBehavior("FIXED", 2);
            a = a();
        }

        private AdPositionBehavior(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ AdPositionBehavior[] a() {
            return new AdPositionBehavior[]{DYNAMIC_EXCEPT_ON_APPEND, DYNAMIC, FIXED};
        }

        public static AdPositionBehavior valueOf(String r1) {
            return (AdPositionBehavior) Enum.valueOf(AdPositionBehavior.class, r1);
        }

        public static AdPositionBehavior[] values() {
            return (AdPositionBehavior[]) a.clone();
        }
    }

    public static class MaxAdRecyclerViewHolder extends RecyclerView.a0 {
        private final ViewGroup a;

        public MaxAdRecyclerViewHolder(View r2) {
            super(r2);
            this.a = (ViewGroup) r2.findViewById(R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.a;
        }
    }

    class a implements el.a {
        final /* synthetic */ MaxRecyclerAdapter a;

        a(MaxRecyclerAdapter r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.el.a
        public void a(int r3, int r4) {
            MaxRecyclerAdapter.b(this.a).updateFillablePositions(r3, Math.min(r4 + MaxRecyclerAdapter.a(this.a), this.a.getItemCount() - 1));
        }
    }

    private class b extends RecyclerView.i {
        final /* synthetic */ MaxRecyclerAdapter a;

        private b(MaxRecyclerAdapter r1) {
            this.a = r1;
        }

        /* synthetic */ b(MaxRecyclerAdapter r1, a r2) {
            this(r1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            this.a.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeChanged(int r3, int r4) {
            int r0 = MaxRecyclerAdapter.b(this.a).getAdjustedPosition(r3);
            this.a.notifyItemRangeChanged(r0, (MaxRecyclerAdapter.b(this.a).getAdjustedPosition((r3 + r4) - 1) - r0) + 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeInserted(int r5, int r6) {
            int r2 = 0;
            if ((r5 + r6) < MaxRecyclerAdapter.c(this.a).getItemCount()) goto L5;
            boolean r0 = true;
        L7:
            if (MaxRecyclerAdapter.d(this.a) != AdPositionBehavior.FIXED) goto L9;
        L17:
            this.a.notifyDataSetChanged();
            return;
        L9:
            if (MaxRecyclerAdapter.d(this.a) != AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND) goto L12;
            if (r0 == true) goto L17;
        L12:
            int r7 = MaxRecyclerAdapter.b(this.a).getAdjustedPosition(r5);
        L13:
            MaxRecyclerAdapter r1 = this.a;
            if (r2 >= r6) goto L16;
            MaxRecyclerAdapter.b(r1).insertItem(r7);
            r2 = r2 + 1;
            goto L13
        L16:
            r1.notifyItemRangeInserted(r7, r6);
            return;
        L5:
            r0 = false;
            goto L7
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeMoved(int r1, int r2, int r3) {
            this.a.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeRemoved(int r7, int r8) {
            int r0 = MaxRecyclerAdapter.c(this.a).getItemCount();
            int r2 = 0;
            if ((r7 + r8) < r0) goto L5;
            boolean r1 = true;
        L7:
            if (MaxRecyclerAdapter.d(this.a) != AdPositionBehavior.FIXED) goto L9;
        L19:
            this.a.notifyDataSetChanged();
            return;
        L9:
            if (MaxRecyclerAdapter.d(this.a) != AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND) goto L12;
            if (r1 == true) goto L19;
        L12:
            int r9 = MaxRecyclerAdapter.b(this.a).getAdjustedPosition(r7);
            int r3 = MaxRecyclerAdapter.b(this.a).getAdjustedCount(r0 + r8);
        L13:
            if (r2 >= r8) goto L15;
            MaxRecyclerAdapter.b(this.a).removeItem(r9);
            r2 = r2 + 1;
            goto L13
        L15:
            int r4 = MaxRecyclerAdapter.b(this.a).getAdjustedCount(r0);
            int r5 = r3 - r4;
            Collection<Integer> r6 = MaxRecyclerAdapter.b(this.a).clearTrailingAds(r4 - 1);
            if (r6.isEmpty() == true) goto L18;
            r5 = r5 + r6.size();
        L18:
            int r10 = r9 - (r5 - r8);
            this.a.notifyItemRangeRemoved(r10, r5);
            return;
        L5:
            r1 = false;
            goto L7
        }
    }

    public MaxRecyclerAdapter(MaxAdPlacerSettings r3, RecyclerView.Adapter r4, Activity r5) {
        b r0 = new b(this, null);
        this.c = r0;
        this.g = 8;
        this.h = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;
        MaxAdPlacer r1 = new MaxAdPlacer(r3, r5);
        this.a = r1;
        r1.setListener(this);
        super.setHasStableIds(r4.hasStableIds());
        this.b = r4;
        r4.registerAdapterDataObserver(r0);
    }

    private int a(int r4) {
        int r0 = AppLovinSdkUtils.pxToDp(this.d.getContext(), this.d.getWidth());
        RecyclerView.m r1 = this.d.getLayoutManager();
        if ((r1 instanceof GridLayoutManager) == false) goto L7;
        GridLayoutManager r2 = (GridLayoutManager) r1;
        int r3 = r2.k();
        int r5 = r0 / r3;
        return r5 * r2.o().getSpanSize(r4);
    L7:
        if ((r1 instanceof StaggeredGridLayoutManager) == true) goto L9;
        return r0;
    L9:
        return r0 / ((StaggeredGridLayoutManager) r1).E();
    }

    static /* synthetic */ int a(MaxRecyclerAdapter r0) {
        return r0.g;
    }

    static /* synthetic */ MaxAdPlacer b(MaxRecyclerAdapter r0) {
        return r0.a;
    }

    static /* synthetic */ RecyclerView.Adapter c(MaxRecyclerAdapter r0) {
        return r0.b;
    }

    static /* synthetic */ AdPositionBehavior d(MaxRecyclerAdapter r0) {
        return r0.h;
    }

    public void destroy() {
        this.b.unregisterAdapterDataObserver(this.c);     // Catch: Exception -> L4
    L5:
        this.a.destroy();
        el r0 = this.e;
        if (r0 == null) goto L11;
        r0.a();
        return;
    }

    public MaxAdPlacer getAdPlacer() {
        return this.a;
    }

    public int getAdjustedPosition(int r2) {
        return this.a.getAdjustedPosition(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.getAdjustedCount(this.b.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        if (this.b.hasStableIds() == true) goto L7;
        return -1;
    L7:
        if (this.a.isFilledPosition(r3) == false) goto L11;
        return this.a.getAdItemId(r3);
    L11:
        return this.b.getItemId(this.a.getOriginalPosition(r3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r3) {
        if (this.a.isAdPosition(r3) == false) goto L7;
        return -42;
    L7:
        return this.b.getItemViewType(this.a.getOriginalPosition(r3));
    }

    public int getOriginalPosition(int r2) {
        return this.a.getOriginalPosition(r2);
    }

    public void loadAds() {
        this.a.loadAds();
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdClicked(MaxAd r2) {
        MaxAdPlacer.Listener r0 = this.f;
        if (r0 == null) goto L6;
        r0.onAdClicked(r2);
        return;
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdLoaded(int r2) {
        notifyItemChanged(r2);
        MaxAdPlacer.Listener r0 = this.f;
        if (r0 == null) goto L6;
        r0.onAdLoaded(r2);
        return;
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRemoved(int r2) {
        MaxAdPlacer.Listener r0 = this.f;
        if (r0 == null) goto L6;
        r0.onAdRemoved(r2);
        return;
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRevenuePaid(MaxAd r2) {
        MaxAdPlacer.Listener r0 = this.f;
        if (r0 == null) goto L6;
        r0.onAdRevenuePaid(r2);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView r2) {
        super.onAttachedToRecyclerView(r2);
        this.d = r2;
        el r0 = new el(r2);
        this.e = r0;
        r0.a(new a(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.a0 r5, int r6) {
        this.e.a(r5.itemView, r6);
        if (this.a.isAdPosition(r6) == false) goto L16;
        AppLovinSdkUtils.Size r0 = this.a.getAdSize(r6, a(r6));
        ViewGroup r7 = ((MaxAdRecyclerViewHolder) r5).getContainerView();
        ViewGroup.LayoutParams r1 = r7.getLayoutParams();
        if (r0 != AppLovinSdkUtils.Size.ZERO) goto L7;
        r1.width = -2;
        r1.height = -2;
        r7.setLayoutParams(r1);
        return;
    L7:
        if (r0.getWidth() >= 0) goto L9;
        int r2 = r0.getWidth();
    L10:
        r1.width = r2;
        if (r0.getHeight() >= 0) goto L13;
        int r3 = r0.getHeight();
    L14:
        r1.height = r3;
        r7.setLayoutParams(r1);
        this.a.renderAd(r6, r7);
        return;
    L13:
        r3 = AppLovinSdkUtils.dpToPx(r7.getContext(), r0.getHeight());
        goto L14
    L9:
        r2 = AppLovinSdkUtils.dpToPx(r7.getContext(), r0.getWidth());
        goto L10
    L16:
        this.b.onBindViewHolder(r5, this.a.getOriginalPosition(r6));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r4, int r5) {
        if (r5 != (-42)) goto L13;
        View r6 = LayoutInflater.from(r4.getContext()).inflate(R.layout.max_native_ad_recycler_view_item, r4, false);
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        RecyclerView.m r0 = this.d.getLayoutManager();
        if (r0 != null) goto L7;
    L9:
        r7.width = -1;
        r7.height = -2;
    L10:
        r6.setLayoutParams(r7);
        return new MaxAdRecyclerViewHolder(r6);
    L7:
        if (r0.canScrollHorizontally() == false) goto L9;
        r7.width = -2;
        r7.height = -1;
        goto L10
    L13:
        return this.b.onCreateViewHolder(r4, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView r2) {
        super.onDetachedFromRecyclerView(r2);
        this.d = null;
        el r0 = this.e;
        if (r0 == null) goto L6;
        r0.a();
        this.e = null;
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NonNull RecyclerView.a0 r2) {
        if ((r2 instanceof MaxAdRecyclerViewHolder) == false) goto L7;
        return super.onFailedToRecycleView(r2);
    L7:
        return this.b.onFailedToRecycleView(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.a0 r2) {
        if ((r2 instanceof MaxAdRecyclerViewHolder) == false) goto L6;
        super.onViewAttachedToWindow(r2);
        return;
    L6:
        this.b.onViewAttachedToWindow(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.a0 r2) {
        if ((r2 instanceof MaxAdRecyclerViewHolder) == false) goto L6;
        super.onViewDetachedFromWindow(r2);
        return;
    L6:
        this.b.onViewDetachedFromWindow(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.a0 r3) {
        el r0 = this.e;
        if (r0 == null) goto L6;
        r0.b(r3.itemView);
    L6:
        if ((r3 instanceof MaxAdRecyclerViewHolder) == true) goto L8;
        this.b.onViewRecycled(r3);
        return;
    L8:
        if (this.a.isFilledPosition(r3.getBindingAdapterPosition()) == false) goto L10;
        ((MaxAdRecyclerViewHolder) r3).getContainerView().removeAllViews();
    L10:
        super.onViewRecycled(r3);
    }

    public void setAdPositionBehavior(AdPositionBehavior r1) {
        this.h = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean r3) {
        super.setHasStableIds(r3);
        this.b.unregisterAdapterDataObserver(this.c);
        this.b.setHasStableIds(r3);
        this.b.registerAdapterDataObserver(this.c);
    }

    public void setListener(MaxAdPlacer.Listener r1) {
        this.f = r1;
    }

    public void setLookAhead(int r1) {
        this.g = r1;
    }
}
