package com.yy.hiyo.bbs.bussiness.tag.square.v3;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.databinding.o1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.PostGuideInfoClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostToolGuideView extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    public static final a g = null;

    @NotNull
    private final o1 d;

    @Nullable
    private PostGuideInfoClient f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public PostToolGuideView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        o1 r7 = o1.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…uideViewBinding::inflate)");
        this.d = r7;
        s3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = o1.c(r8, this, true);
        goto L7
    }

    public PostToolGuideView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        o1 r9 = o1.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…uideViewBinding::inflate)");
        this.d = r9;
        s3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = o1.c(r10, this, true);
        goto L7
    }

    private final void hide() {
        setVisibility(8);
    }

    private final boolean r3(PostGuideInfoClient r4) {
        if (r.e(r4.id) == false) goto L6;
        return false;
    L6:
        if (Intrinsics.c(d1.p("key_bbs_post_tool_guide_id", ""), r4.id) == false) goto L8;
        return false;
    L8:
        return true;
    }

    private final void s3() {
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        this.d.b.setOnClickListener(this);
        this.d.f.setOnClickListener(this);
    }

    private final void show() {
        if (getVisibility() == 0) goto L6;
        setVisibility(0);
        b1.a.L0();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r4) {
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        String r1 = null;
        if (r5 == false) goto L19;
        StringBuilder r6 = new StringBuilder();
        r6.append("onClick ");
        PostGuideInfoClient r2 = this.f;
        if (r2 == null) goto L13;
        String r3 = r2.link;
    L14:
        r6.append(r3);
        m.b("PostToolGuideView", r6.toString(), new Object[0]);
        i0 r7 = (i0) ServiceManagerProxy.c().U(i0.class);
        PostGuideInfoClient r0 = this.f;
        if (r0 == null) goto L17;
        String r8 = r0.link;
    L18:
        r7.FI(Uri.parse(r8));
        goto L19
    L17:
        r8 = null;
        goto L18
    L13:
        r3 = null;
    L19:
        hide();
        PostGuideInfoClient r9 = this.f;
        if (r9 == null) goto L22;
        r1 = r9.id;
    L22:
        d1.y("key_bbs_post_tool_guide_id", r1);
        b1.a.K0();
        return;
    L5:
        if (r4.getId() != R.id.guidePost) goto L7;
        r5 = true;
        goto L8
    }

    public final void setData(@NotNull PostGuideInfoClient r4) {
        Intrinsics.checkNotNullParameter(r4, "guideInfo");
        if (r3(r4) == true) goto L6;
        hide();
        return;
    L6:
        show();
        this.f = r4;
        this.d.g.setText(r4.title);
        this.d.c.setText(r4.content);
        this.d.f.setText(r4.button_text);
        com.yy.base.imageloader.g.Q(this.d.d, r4.picture + x1.t(75, true));
    }
}
