package com.yy.hiyo.component.publicscreen.holder.channelcategoryguide;

import android.graphics.Rect;
import android.text.Html;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.component.categorysettingguide.CategorySettingGuidePresenter;
import com.yy.hiyo.channel.component.categorysettingguide.CategoryStatusKvoData;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelCategorySettingGuideMsg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ChannelCategorySettingGuideHolder extends com.yy.hiyo.component.publicscreen.holder.e<ChannelCategorySettingGuideMsg> {

    @NotNull
    public static final a A = null;

    @NotNull
    private final List<Object> s;

    @NotNull
    private final me.drakeet.multitype.f t;

    @NotNull
    private final YYRecyclerView u;

    @NotNull
    private YYTextView v;

    @Nullable
    private ActInfo w;

    @NotNull
    private String x;

    @NotNull
    private final List<CategorySettingGuidePresenter.a> y;

    @NotNull
    private final Runnable z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            Double r6 = Double.valueOf(4.0d);
            r2.top = CommonExtensionsKt.d(r6).intValue();
            r2.bottom = CommonExtensionsKt.d(r6).intValue();
            Double r7 = Double.valueOf(2.5d);
            r2.left = CommonExtensionsKt.d(r7).intValue();
            r2.right = CommonExtensionsKt.d(r7).intValue();
        }
    }

    static {
        A = new a(null);
    }

    public ChannelCategorySettingGuideHolder(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3, true);
        ArrayList r4 = new ArrayList();
        this.s = r4;
        this.t = new me.drakeet.multitype.f(r4);
        View r5 = this.itemView.findViewById(R.id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById<YY…rView>(R.id.recyclerView)");
        this.u = (YYRecyclerView) r5;
        View r6 = this.itemView.findViewById(R.id.tvBottomText);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tvBottomText)");
        this.v = (YYTextView) r6;
        this.x = "";
        this.y = new ArrayList();
        this.v.setText(Html.fromHtml("- " + x0.k(R.string.channel_change_category_bottom_tip)));
        o0();
        this.z = new com.yy.hiyo.component.publicscreen.holder.channelcategoryguide.a(this);
    }

    public static /* synthetic */ void i0(ChannelCategorySettingGuideHolder r0) {
        s0(r0);
    }

    public static final /* synthetic */ boolean j0(ChannelCategorySettingGuideHolder r0) {
        return r0.n0();
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.callback.e k0(ChannelCategorySettingGuideHolder r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a l0(ChannelCategorySettingGuideHolder r0) {
        return r0.q;
    }

    public static final /* synthetic */ List m0(ChannelCategorySettingGuideHolder r0) {
        return r0.y;
    }

    private final boolean n0() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L15;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L15;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(this.x);
        if (r2 == null) goto L15;
        y r3 = r2.x();
        if (r3 == null) goto L15;
        ChannelDetailInfo r4 = r3.a1();
        if (r4 == null) goto L15;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L15;
        int r6 = r5.firstType;
        int r7 = r5.secondType;
    L16:
        if (r6 != 0) goto L18;
        if (r7 != 0) goto L18;
        return false;
    L18:
        return true;
    L15:
        r7 = 0;
        r6 = 0;
        goto L16
    }

    private final void o0() {
        this.u.setAdapter(this.t);
        YYRecyclerView r0 = this.u;
        FlexboxLayoutManager r1 = new FlexboxLayoutManager(this.itemView.getContext());
        r1.setFlexDirection(0);
        r1.setFlexWrap(1);
        r0.setLayoutManager(r1);
        this.u.addItemDecoration(new b());
        this.t.w(CategoryStatusKvoData.class, c.i.a(new ChannelCategorySettingGuideHolder$initRecyclerView$3(this), new ChannelCategorySettingGuideHolder$initRecyclerView$4(this)));
    }

    private static final void s0(ChannelCategorySettingGuideHolder r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ActInfo r4 = r3.w;
        if (r4 == null) goto L6;
        com.yy.hiyo.cactivity.base.report.a.a.g("appoint_note_show", r4.cid, r4.act_id);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        u.X(this.z, 500);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        u.Z(this.z);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        r0((ChannelCategorySettingGuideMsg) r1);
    }

    @KvoMethodAnnotation(name = "categoryState", sourceClass = CategoryStatusKvoData.class, thread = 1)
    public final void onCategoryChangeResult(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "event.source()");
        CategoryStatusKvoData r8 = (CategoryStatusKvoData) r7;
        if (r8.isSelect() == false) goto L28;
        GroupChatClassificationData r9 = r8.getCategoryData();
        if (r9 == null) goto L19;
        Iterator<T> r0 = this.s.iterator();
    L8:
        if (r0.hasNext() == false) goto L19;
        Object r1 = r0.next();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.component.categorysettingguide.CategoryStatusKvoData");
        CategoryStatusKvoData r2 = (CategoryStatusKvoData) r1;
        GroupChatClassificationData r3 = r2.getCategoryData();
        boolean r4 = false;
        if (r3 != null) goto L12;
    L14:
        if (r4 == false) goto L8;
        GroupChatClassificationData r5 = r2.getCategoryData();
        if (r5 == null) goto L8;
        r5.setId(r9.getId());
        goto L8
    L12:
        if (r3.getId() != r9.getId()) goto L14;
        r4 = true;
    L19:
        this.t.notifyDataSetChanged();
        return;
    }

    public void r0(@Nullable ChannelCategorySettingGuideMsg r10) {
        super.P(r10);
        if (r10 == null) goto L47;
        this.x = r10.getGid();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L17;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L17;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(this.x);
        if (r2 == null) goto L17;
        y r3 = r2.x();
        if (r3 == null) goto L17;
        ChannelDetailInfo r4 = r3.a1();
        if (r4 == null) goto L17;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L17;
        int r6 = r5.firstType;
        int r7 = r5.secondType;
    L18:
        this.y.clear();
        this.s.clear();
        List<GroupChatClassificationData> r11 = r10.getCategoryList();
        if (r11 == null) goto L42;
        Iterator<T> r12 = r11.iterator();
        int r8 = 0;
    L22:
        if (r12.hasNext() == false) goto L42;
        Object r9 = r12.next();
        int r13 = r8 + 1;
        if (r8 >= 0) goto L26;
        r.v();
    L26:
        GroupChatClassificationData r14 = (GroupChatClassificationData) r9;
        boolean r15 = true;
        if (r14.getId() != r14.getFirstId()) goto L29;
        boolean r16 = true;
    L30:
        if (r16 == false) goto L32;
        int r17 = r14.getId();
    L33:
        if (r16 == false) goto L35;
        int r18 = 0;
    L36:
        CategoryStatusKvoData r19 = new CategoryStatusKvoData();
        r19.setCategoryData(r14);
        if (r6 != r17) goto L40;
        if (r7 != r18) goto L40;
    L41:
        r19.setSelect(r15);
        this.s.add(r19);
        this.y.add(new CategorySettingGuidePresenter.a(r13, r17, r18));
        r8 = r13;
    L40:
        r15 = false;
        goto L41
    L35:
        r18 = r14.getId();
        goto L36
    L32:
        r17 = r14.getFirstId();
        goto L33
    L29:
        r16 = false;
    L42:
        this.t.notifyDataSetChanged();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "message_cla_show").p("tag_list", com.yy.base.utils.json.a.o(this.y)));
        return;
    L17:
        r7 = 0;
        r6 = 0;
        goto L18
    }
}
