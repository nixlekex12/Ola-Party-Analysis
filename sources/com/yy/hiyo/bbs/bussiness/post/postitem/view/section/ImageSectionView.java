package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.databinding.e3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ImageSectionView extends BaseSectionView {

    @NotNull
    public static final a g = null;

    @NotNull
    private final ArrayList<PostImage> b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a c;

    @NotNull
    private GridLayoutManager d;

    @NotNull
    private final e3 f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends GridLayoutManager.b {
        b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r1) {
            if (r1 != 0) goto L5;
            return 2;
        L5:
            return 1;
        }
    }

    public static final class c extends GridLayoutManager.b {
        final /* synthetic */ Ref$IntRef a;

        c(Ref$IntRef r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r1) {
            if (r1 == 0) goto L4;
            return 1;
        L4:
            if (this.a.element == 0) goto L9;
            return 3;
        L9:
            return 1;
        }
    }

    public static final class d extends GridLayoutManager.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            if (r2 != 0) goto L4;
            return 3;
        L4:
            if (r2 == 1) goto L9;
            return 2;
        L9:
            return 3;
        }
    }

    public static final class e extends GridLayoutManager.b {
        e() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r1) {
            if (r1 != 0) goto L5;
            return 2;
        L5:
            return 1;
        }
    }

    public static final class f implements com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a.c {
        final /* synthetic */ ImageSectionView a;

        f(ImageSectionView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a.c
        public void a(int r2, @NotNull PostImage r3) {
            Intrinsics.checkNotNullParameter(r3, "postImage");
            com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = ImageSectionView.s(this.a);
            if (r0 == null) goto L6;
            r0.q6(r2, r3);
            return;
        }
    }

    static {
        g = new a(null);
    }

    public ImageSectionView(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.b = new ArrayList();
        this.d = new GridLayoutManager(getContext(), 1);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        e3 r7 = e3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…tImageV2Binding::inflate)");
        this.f = r7;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = e3.b(r8, this);
        goto L7
    }

    public ImageSectionView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        this.b = new ArrayList();
        this.d = new GridLayoutManager(getContext(), 1);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        e3 r8 = e3.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…tImageV2Binding::inflate)");
        this.f = r8;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = e3.b(r9, this);
        goto L7
    }

    public ImageSectionView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        this.b = new ArrayList();
        this.d = new GridLayoutManager(getContext(), 1);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        e3 r9 = e3.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Vie…tImageV2Binding::inflate)");
        this.f = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = e3.b(r10, this);
        goto L7
    }

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setOrientation(0);
        this.f.b.addItemDecoration(new com.yy.hiyo.bbs.bussiness.post.postitem.view.widget.c(this.d.k()));
        this.f.b.setLayoutManager(this.d);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a r0 = new com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a(r1, this.b);
        this.c = r0;
        this.f.b.setAdapter(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.view.a s(ImageSectionView r0) {
        return r0.getMViewEventListener();
    }

    private final void u(com.yy.hiyo.bbs.base.bean.sectioninfo.m r14) {
        Integer r0 = null;
        if (r14 == null) goto L5;
        ArrayList<PostImage> r1 = r14.a();
    L7:
        if (com.yy.base.utils.r.f(r1) == false) goto L9;
        return;
    L9:
        if (r1 == null) goto L11;
        PostImage r2 = (PostImage) kotlin.collections.r.h0(r1);
    L12:
        if (r2 == null) goto L14;
        Integer r3 = r2.getMWidth();
    L15:
        if (r2 == null) goto L17;
        Integer r4 = r2.getMHeight();
    L18:
        StringBuilder r5 = new StringBuilder();
        r5.append("firstImage width: ");
        r5.append(r3);
        r5.append(", height: ");
        r5.append(r4);
        r5.append("  imageListSize: ");
        if (r1 == null) goto L21;
        Integer r6 = Integer.valueOf(r1.size());
    L22:
        r5.append(r6);
        com.yy.base.logger.m.l("ImageSectionView", r5.toString(), new Object[0]);
        Ref$IntRef r7 = new Ref$IntRef();
        int r8 = 2;
        if (r3 == null) goto L34;
        if (r4 == null) goto L34;
        if (Intrinsics.c(r3, r4) == false) goto L29;
        r7.element = 0;
        goto L34
    L29:
        if (r3.intValue() >= r4.intValue()) goto L32;
        r7.element = 1;
        goto L34
    L32:
        if (r3.intValue() <= r4.intValue()) goto L34;
        r7.element = 2;
    L34:
        if (r1 == null) goto L36;
        Integer r9 = Integer.valueOf(r1.size());
    L38:
        if (r9 != null) goto L41;
    L44:
        if (r9 != null) goto L47;
    L49:
        if (r9 == null) goto L59;
        if (r9.intValue() != 2) goto L59;
        this.d.s(1);
        GridLayoutManager r10 = this.d;
        if (r7.element != 2) goto L56;
        int r11 = 1;
    L57:
        r10.setOrientation(r11);
        GridLayoutManager r12 = this.d;
        GridLayoutManager.b r13 = new GridLayoutManager.a();
    L43:
        r12.t(r13);
    L88:
        if (r14 == null) goto L90;
        ArrayList<com.yy.weight.span.d> r15 = r14.c();
    L91:
        if (r14 == null) goto L93;
        com.yy.weight.span.d r16 = r14.b();
    L94:
        if (r15 == null) goto L96;
        if (r16 == null) goto L96;
    L97:
        if (r16 == null) goto L99;
        int r17 = r16.a;
    L100:
        if (r17 <= 0) goto L114;
        if (r16 == null) goto L103;
        int r18 = r16.b;
    L104:
        if (r18 <= 0) goto L114;
        ViewGroup.LayoutParams r19 = this.f.b.getLayoutParams();
        if (r16 == null) goto L108;
        int r20 = r16.a;
    L109:
        r19.width = r20;
        if (r16 == null) goto L112;
        int r110 = r16.b;
    L113:
        r19.height = r110;
        this.f.b.setLayoutParams(r19);
        goto L114
    L112:
        r110 = 0;
        goto L113
    L108:
        r20 = 0;
        goto L109
    L103:
        r18 = 0;
    L114:
        this.b.clear();
        ArrayList<PostImage> r111 = this.b;
        if (r1 == null) goto L117;
        List r21 = r1;
    L118:
        r111.addAll(r21);
        if (r1 == null) goto L121;
        int r112 = r1.size();
    L122:
        if (r112 <= 6) goto L146;
        int r113 = this.b.size() - 1;
    L124:
        if (5 >= r113) goto L126;
        this.b.remove(r113);
        r113 = r113 - 1;
        goto L124
    L126:
        ViewGroup.LayoutParams r114 = this.f.d.getLayoutParams();
        if (r15 == null) goto L129;
        int r22 = r15.size();
    L130:
        if (r22 <= 0) goto L133;
        if (r15 == null) goto L133;
        com.yy.weight.span.d r23 = r15.get(r15.size() - 1);
    L134:
        if (r23 == null) goto L136;
        int r24 = r23.a;
    L137:
        r114.width = r24;
        if (r23 == null) goto L140;
        int r25 = r23.b;
    L141:
        r114.height = r25;
        this.f.d.setLayoutParams(r114);
        this.f.d.setVisibility(0);
        YYTextView r115 = this.f.d;
        StringBuilder r26 = new StringBuilder();
        r26.append('+');
        if (r1 == null) goto L144;
        Integer r27 = Integer.valueOf(r1.size() - 6);
    L145:
        r26.append(r27);
        r115.setText(r26.toString());
    L147:
        StringBuilder r116 = new StringBuilder();
        r116.append("IMAGESIZEE ");
        r116.append(this.b.size());
        r116.append(' ');
        if (r15 == null) goto L150;
        r0 = Integer.valueOf(r15.size());
    L150:
        r116.append(r0);
        com.yy.base.logger.m.l("ImageSectionView", r116.toString(), new Object[0]);
        com.yy.base.logger.m.l("ImageSectionView", "IMAGESIZEE  " + r15, new Object[0]);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a r117 = this.c;
        if (r117 == null) goto L153;
        r117.v(r15);
    L153:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a r118 = this.c;
        if (r118 == null) goto L156;
        r118.notifyDataSetChanged();
    L156:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a r119 = this.c;
        if (r119 == null) goto L161;
        r119.w(new f(this));
        return;
    L161:
        return;
    L144:
        r27 = null;
        goto L145
    L140:
        r25 = 0;
        goto L141
    L136:
        r24 = 0;
    L133:
        r23 = null;
        goto L134
    L129:
        r22 = 0;
        goto L130
    L146:
        this.f.d.setVisibility(8);
        goto L147
    L121:
        r112 = 0;
        goto L122
    L117:
        r21 = kotlin.collections.r.m();
        goto L118
    L99:
        r17 = 0;
    L96:
        com.yy.hiyo.bbs.bussiness.post.postitem.b r120 = com.yy.hiyo.bbs.bussiness.post.postitem.b.a;
        r15 = r120.e(r1);
        r16 = r120.d();
        com.yy.base.logger.m.l("ImageSectionView", "need retry calc size info ===", new Object[0]);
        goto L97
    L93:
        r16 = null;
        goto L94
    L90:
        r15 = null;
        goto L91
    L56:
        r11 = 0;
    L59:
        if (r9 == null) goto L69;
        if (r9.intValue() != 3) goto L69;
        this.d.s(2);
        GridLayoutManager r28 = this.d;
        if (r7.element != 2) goto L66;
        int r29 = 1;
    L67:
        r28.setOrientation(r29);
        r12 = this.d;
        r13 = new b();
        goto L43
    L66:
        r29 = 0;
    L69:
        if (r9 != null) goto L72;
    L82:
        if (r9 != null) goto L85;
    L87:
        this.d.s(3);
        this.d.setOrientation(1);
        r12 = this.d;
        r13 = new e();
        goto L43
    L85:
        if (r9.intValue() != 5) goto L87;
        this.d.s(6);
        this.d.setOrientation(1);
        r12 = this.d;
        r13 = new d();
        goto L43
    L72:
        if (r9.intValue() != 4) goto L82;
        GridLayoutManager r30 = this.d;
        if (r7.element == 0) goto L77;
        r8 = 3;
    L77:
        r30.s(r8);
        GridLayoutManager r31 = this.d;
        if (r7.element != 1) goto L80;
        int r32 = 0;
    L81:
        r31.setOrientation(r32);
        this.d.t(new c(r7));
        goto L88
    L80:
        r32 = 1;
        goto L81
    L47:
        if (r9.intValue() != 1) goto L49;
        this.d.s(1);
        this.d.setOrientation(1);
        r12 = this.d;
        r13 = new GridLayoutManager.a();
        goto L43
    L41:
        if (r9.intValue() != 0) goto L44;
        this.d.s(1);
        this.d.setOrientation(1);
        r12 = this.d;
        r13 = new GridLayoutManager.a();
        goto L43
    L36:
        r9 = null;
        goto L38
    L21:
        r6 = null;
        goto L22
    L17:
        r4 = null;
        goto L18
    L14:
        r3 = null;
        goto L15
    L11:
        r2 = null;
        goto L12
    L5:
        r1 = null;
        goto L7
    }

    public final void A() {
        float r0 = w0.d(5.0f);
        this.f.c.b(r0, r0, 0.0f, 0.0f);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if ((r2 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.m) == true) goto L5;
        return;
    L5:
        u((com.yy.hiyo.bbs.base.bean.sectioninfo.m) r2);
    }

    public final void setViewBorderColor(int r2) {
        this.f.c.setBorderColor(r2);
    }

    public final void setViewBorderWidth(int r2) {
        this.f.c.setBorderWidth(r2);
    }

    public final void z() {
        float r0 = w0.d(5.0f);
        this.f.c.b(r0, r0, r0, r0);
    }
}
