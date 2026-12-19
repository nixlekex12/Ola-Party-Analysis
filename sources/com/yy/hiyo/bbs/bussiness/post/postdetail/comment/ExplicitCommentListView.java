package com.yy.hiyo.bbs.bussiness.post.postdetail.comment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentErrorPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentExpandPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentTextPostInfo;
import com.yy.hiyo.bbs.bussiness.common.y;
import com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.q;
import com.yy.hiyo.bbs.databinding.t0;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ExplicitCommentListView extends YYConstraintLayout implements com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a {

    @NotNull
    public static final a k = null;

    @NotNull
    private final t0 d;

    @NotNull
    private final ArrayList<BasePostInfo> f;

    @NotNull
    private final f g;

    @Nullable
    private BasePostInfo h;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b i;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postdetail.c j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<CommentTextPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b> {
        final /* synthetic */ ExplicitCommentListView b;

        public static final class a implements com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b.g {
            final /* synthetic */ ExplicitCommentListView a;

            a(ExplicitCommentListView r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b.g
            public void a(long r2) {
                com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = ExplicitCommentListView.u3(this.a);
                if (r0 == null) goto L6;
                r0.clickHeader(r2);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b.g
            public void d(long r2) {
                com.yy.hiyo.bbs.bussiness.post.postdetail.c r0 = ExplicitCommentListView.u3(this.a);
                if (r0 == null) goto L6;
                r0.clickHeader(r2);
                return;
            }

            @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b.g
            public void e(@NotNull BasePostInfo r2) {
                Intrinsics.checkNotNullParameter(r2, "item");
                com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r3 = ExplicitCommentListView.t3(this.a);
                if (r3 == null) goto L6;
                r3.c0();
                return;
            }
        }

        b(ExplicitCommentListView r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b r5 = new com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_explicit_reply_content, r4, false), ExplicitCommentListView.s3(this.b));
            r5.A(new a(this.b));
            return r5;
        }
    }

    public static final class c extends BaseItemBinder<CommentExpandPostInfo, q> {
        final /* synthetic */ ExplicitCommentListView b;

        c(ExplicitCommentListView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(ExplicitCommentListView r0, CommentExpandPostInfo r1) {
            s(r0, r1);
        }

        private static final void s(ExplicitCommentListView r0, CommentExpandPostInfo r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r2 = ExplicitCommentListView.t3(r0);
            if (r2 == null) goto L6;
            r2.c0();
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @NotNull
        protected q r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            q r5 = new q(LayoutInflater.from(this.b.getContext()).inflate(R.layout.item_reply_down, r4, false));
            final ExplicitCommentListView r6 = this.b;
            r5.u(new com.yy.hiyo.bbs.bussiness.post.postdetail.comment.b(r6));
            return r5;
        }
    }

    public static final class d extends BaseItemBinder<CommentErrorPostInfo, com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.b> {
        final /* synthetic */ ExplicitCommentListView b;

        d(ExplicitCommentListView r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = LayoutInflater.from(this.b.getContext()).inflate(R.layout.layout_explicit_comment_error, r4, false);
            ((ImageView) r5.findViewById(R.id.rv_detail_error)).setAlpha(0.5f);
            return new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.b(r5);
        }
    }

    static {
        k = new a(null);
    }

    public ExplicitCommentListView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t0 r7 = t0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mentListBinding::inflate)");
        this.d = r7;
        ArrayList<BasePostInfo> r8 = new ArrayList();
        this.f = r8;
        this.g = new f(r8);
        w3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = t0.c(r9, this, true);
        goto L7
    }

    public ExplicitCommentListView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        t0 r9 = t0.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…mentListBinding::inflate)");
        this.d = r9;
        ArrayList<BasePostInfo> r10 = new ArrayList();
        this.f = r10;
        this.g = new f(r10);
        w3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = t0.c(r11, this, true);
        goto L7
    }

    private final void B3(UserInfoKS r5, BasePostInfo r6) {
        if (r5 == null) goto L19;
        if (r6 == null) goto L21;
        Integer r0 = r6.getPostType();
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.intValue() == 2) goto L11;
        return;
    L11:
        if (this.f.size() > 0) goto L13;
    L17:
        r6.setCreatorAvatar(r5.avatar);
        r6.setCreatorNick(r5.nick);
        r6.setCreatorUid(Long.valueOf(r5.uid));
        r6.setCreatorBirthday(r5.birthday);
        r6.setCreatorSex(Integer.valueOf(r5.sex));
        this.f.add(0, r6);
        C3(0);
        J3();
        D3();
        K3();
        return;
    L13:
        if ((this.f.get(0) instanceof CommentErrorPostInfo) == false) goto L17;
        this.f.remove(0);
        f r1 = this.g;
        if (r1 == null) goto L17;
        r1.notifyItemRemoved(0);
        goto L17
    L21:
        return;
    }

    private final void C3(int r2) {
        if (this.d.i == null) goto L9;
        f r0 = this.g;
        if (r0 == null) goto L7;
        r0.notifyDataSetChanged();
    L7:
        RecyclerView.m r1 = this.d.i.getLayoutManager();
        Intrinsics.e(r1);
        r1.scrollToPosition(r2);
        return;
    }

    private final void D3() {
        CircleImageView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.commentHeaderFirst");
        H3(r0, 0);
        CircleImageView r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.commentHeaderSecond");
        H3(r1, 1);
        CircleImageView r2 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.commentHeaderThird");
        H3(r2, 2);
    }

    private final void H3(RecycleImageView r2, int r3) {
        ArrayList<BasePostInfo> r0 = this.f;
        if (r0 != null) goto L5;
    L13:
        r2.setVisibility(8);
        return;
    L5:
        if (r0.size() <= r3) goto L13;
        if (this.f.get(r3) == null) goto L13;
        if ((this.f.get(r3) instanceof CommentErrorPostInfo) == true) goto L13;
        r2.setVisibility(0);
        g.R(r2, this.f.get(r3).getCreatorAvatar(), R.drawable.icon_avatar_default_female);
    }

    private final void J3() {
        BasePostInfo r0 = this.h;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        if (r0.getReplyCnt() == null) goto L9;
        BasePostInfo r1 = this.h;
        Intrinsics.e(r1);
        Long r2 = r1.getReplyCnt();
        Intrinsics.e(r2);
        if (r2.longValue() <= 0) goto L9;
        YYTextView r3 = this.d.j;
        Context r4 = getContext();
        BasePostInfo r5 = this.h;
        Intrinsics.e(r5);
        Long r6 = r5.getReplyCnt();
        Intrinsics.e(r6);
        r3.setText(r4.getString(R.string.bbs_explicit_comment_hint, new Object[]{r6}));
        this.d.b.setVisibility(0);
        ViewGroup.LayoutParams r7 = this.d.j.getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
        r8.leftMargin = w0.d(4.0f);
        float r9 = 20.0f;
    L10:
        r8.rightMargin = w0.d(r9);
        this.d.j.setLayoutParams(r8);
        return;
    L9:
        char[] r10 = Character.toChars(Integer.parseInt("1F4AC", 16));
        Intrinsics.checkNotNullExpressionValue(r10, "toChars(Integer.parseInt(\"1F4AC\", 16))");
        String r11 = new String(r10);
        this.d.j.setText(r11 + getContext().getString(R.string.bbs_explicit_comment_empty_hint));
        this.d.b.setVisibility(8);
        ViewGroup.LayoutParams r12 = this.d.j.getLayoutParams();
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        r8 = (ViewGroup.MarginLayoutParams) r12;
        r9 = 8.0f;
        r8.leftMargin = w0.d(8.0f);
        goto L10
    }

    private final void K3() {
        if (this.f.isEmpty() == false) goto L5;
        this.d.i.setBackground(null);
        v3(0);
        return;
    L5:
        this.d.i.setBackground(x0.e(R.drawable.bg_explicit_comment_panel));
    }

    public static /* synthetic */ void r3(ExplicitCommentListView r0, View r1) {
        y3(r0, r1);
    }

    public static final /* synthetic */ BasePostInfo s3(ExplicitCommentListView r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b t3(ExplicitCommentListView r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postdetail.c u3(ExplicitCommentListView r0) {
        return r0.j;
    }

    private final void v3(int r2) {
        if (this.f.isEmpty() == false) goto L8;
        CommentErrorPostInfo r0 = new CommentErrorPostInfo();
        r0.setStatus(r2);
        this.f.add(r0);
        f r3 = this.g;
        if (r3 == null) goto L9;
        r3.notifyDataSetChanged();
        return;
    L9:
        return;
    }

    private final void w3() {
        this.d.i.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        z3();
        this.d.i.setAdapter(this.g);
        this.d.h.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.comment.a(this));
    }

    private static final void y3(ExplicitCommentListView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r2 = r0.i;
        if (r2 == null) goto L6;
        r2.c0();
        return;
    }

    private final void z3() {
        f r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.w(CommentTextPostInfo.class, new b(this));
        this.g.w(CommentExpandPostInfo.class, new c(this));
        this.g.w(CommentErrorPostInfo.class, new d(this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a
    public void K0(@Nullable UserInfoKS r1, @Nullable p0 r2, @Nullable BasePostInfo r3) {
        B3(r1, r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a
    public void U0(@Nullable y r4) {
        BasePostInfo r0 = this.h;
        if (r0 == null) goto L9;
        if (r4 == null) goto L7;
        Long r5 = Long.valueOf(r4.a());
    L8:
        r0.setReplyCnt(r5);
        goto L9
    L7:
        r5 = null;
    L9:
        J3();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a
    public void d(@Nullable String r2) {
        int r3 = com.yy.hiyo.bbs.bussiness.post.postdetail.data.a.d(r2, this.f);
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= this.f.size()) goto L13;
        this.f.remove(r3);
        f r0 = this.g;
        if (r0 == null) goto L10;
        r0.notifyItemRemoved(r3);
    L10:
        D3();
        K3();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.a
    public void onBack() {
        m.w("ExplicitCommentListView", "onBack not implemented", new Object[0]);
    }

    public final void setLocalData(@Nullable BasePostInfo r7) {
        this.h = r7;
        boolean r0 = false;
        if (r7 == null) goto L18;
        ArrayList<BasePostInfo> r8 = r7.getReplys();
        if (r8 == null) goto L18;
        ArrayList r2 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L19;
        Object r3 = r9.next();
        Integer r4 = ((BasePostInfo) r3).getPostType();
        if (r4 != null) goto L13;
    L15:
        boolean r5 = false;
    L16:
        if (r5 == false) goto L8;
        r2.add(r3);
        goto L8
    L13:
        if (r4.intValue() != 2) goto L15;
        r5 = true;
    L19:
        this.f.clear();
        if (r2 != null) goto L22;
    L24:
        if (r0 == false) goto L26;
        this.f.addAll(r2);
    L26:
        this.g.notifyDataSetChanged();
        J3();
        D3();
        K3();
        return;
    L22:
        if ((!r2.isEmpty()) != true) goto L24;
        r0 = true;
    L18:
        r2 = null;
        goto L19
    }

    public final void setPostDetailView(@Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.b r1) {
        this.i = r1;
        if (r1 == null) goto L5;
        com.yy.hiyo.bbs.bussiness.post.postdetail.c r2 = r1.getUiCallback();
    L6:
        this.j = r2;
        return;
    L5:
        r2 = null;
        goto L6
    }
}
