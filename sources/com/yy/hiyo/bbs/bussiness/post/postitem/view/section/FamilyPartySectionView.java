package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.familyparty.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyPartySectionView extends BaseSectionView {

    @NotNull
    public static final a f = null;

    @Nullable
    private FamilyPartyActivityJoinLayout b;

    @NotNull
    private final ViewGroup.LayoutParams c;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.d d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements FamilyPartyActivityJoinLayout.a {
        final /* synthetic */ FamilyPartySectionView a;

        public static final class a implements com.yy.hiyo.channel.base.service.familypartyactivity.c {
            final /* synthetic */ FamilyPartySectionView a;

            a(FamilyPartySectionView r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.familypartyactivity.c
            public void onError(int r1, @Nullable String r2) {
                if (r1 != ECode.PartyBookingRepeated.getValue()) goto L5;
                Context r3 = this.a.getContext();
                int r4 = R.string.family_party_activity_book_repeat;
            L6:
                ToastUtils.l(r3, r4);
                return;
            L5:
                r3 = this.a.getContext();
                r4 = R.string.family_party_activity_book_failed;
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.familypartyactivity.c
            public void onSuccess() {
                ToastUtils.l(this.a.getContext(), R.string.family_party_activity_book_success);
            }
        }

        b(FamilyPartySectionView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void a() {
            i0 r0 = (i0) ServiceManagerProxy.getService(i0.class);
            com.yy.hiyo.bbs.base.bean.sectioninfo.d r1 = FamilyPartySectionView.s(this.a);
            if (r1 == null) goto L5;
            String r2 = r1.e();
        L6:
            r0.nO(r2);
            com.yy.hiyo.channel.base.service.familypartyactivity.b.a.g("3");
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void b() {
            com.yy.hiyo.bbs.base.bean.sectioninfo.d r0 = FamilyPartySectionView.s(this.a);
            if (r0 == null) goto L5;
            FamilyPartySectionView r1 = this.a;
            ((com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class)).IA(r0.a(), new a(r1));
        L5:
            com.yy.hiyo.channel.base.service.familypartyactivity.b.a.c("3");
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void c() {
            FamilyPartyActivityJoinLayout.a.C1777a.a(this);
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void d() {
            i0 r0 = (i0) ServiceManagerProxy.getService(i0.class);
            com.yy.hiyo.bbs.base.bean.sectioninfo.d r1 = FamilyPartySectionView.s(this.a);
            if (r1 == null) goto L5;
            String r2 = r1.g();
        L6:
            r0.nO(r2);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.widget.FamilyPartyActivityJoinLayout.a
        public void e() {
        }
    }

    static {
        f = new a(null);
    }

    public FamilyPartySectionView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -2);
        this.c = r0;
        FamilyPartyActivityJoinLayout r1 = new FamilyPartyActivityJoinLayout(r4);
        this.b = r1;
        addView(r1, r0);
        initView();
    }

    public FamilyPartySectionView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attrs");
        super(r3, r4);
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(-1, -2);
        this.c = r5;
        FamilyPartyActivityJoinLayout r0 = new FamilyPartyActivityJoinLayout(r3);
        this.b = r0;
        addView(r0, r5);
        initView();
    }

    public FamilyPartySectionView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(-1, -2);
        this.c = r5;
        FamilyPartyActivityJoinLayout r6 = new FamilyPartyActivityJoinLayout(r2);
        this.b = r6;
        addView(r6, r5);
        initView();
    }

    private final void initView() {
        setLayoutParams(this.c);
        FamilyPartyActivityJoinLayout r0 = this.b;
        if (r0 == null) goto L6;
        r0.setFromBBS(true);
    L6:
        FamilyPartyActivityJoinLayout r1 = this.b;
        if (r1 == null) goto L11;
        r1.setMListener(new b(this));
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.bean.sectioninfo.d s(FamilyPartySectionView r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if ((r2 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.d) == false) goto L8;
        com.yy.hiyo.bbs.base.bean.sectioninfo.d r3 = (com.yy.hiyo.bbs.base.bean.sectioninfo.d) r2;
        this.d = r3;
        FamilyPartyActivityJoinLayout r0 = this.b;
        if (r0 == null) goto L9;
        r0.setData(r3);
        return;
    L9:
        return;
    }
}
