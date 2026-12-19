package com.yy.im.module.room;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.im.databinding.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SubscribeView extends YYFrameLayout {

    @NotNull
    public static final a d = null;
    private long a;

    @Nullable
    private com.yy.im.module.room.refactor.callback.d b;

    @NotNull
    private final h0 c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.relation.base.follow.view.c {
        final /* synthetic */ SubscribeView a;

        b(SubscribeView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.c
        public void a(@NotNull RelationInfo r1, @Nullable Relation r2) {
            Intrinsics.checkNotNullParameter(r1, "followStatus");
            com.yy.im.module.room.refactor.callback.d r3 = SubscribeView.jc(this.a);
            if (r3 == null) goto L6;
            r3.x3(r1);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ SubscribeView a;

        c(SubscribeView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "followStatus");
            com.yy.im.module.room.refactor.callback.d r4 = SubscribeView.jc(this.a);
            if (r4 == null) goto L7;
            r4.Q4(Intrinsics.c(SubscribeView.hc(this.a).c.getText(), x0.k(R.string.tips_who_has_seen_follow_guide)));
            return false;
        L7:
            return false;
        }
    }

    static {
        d = new a(null);
    }

    public SubscribeView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        h0 r7 = h0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ribeViewBinding::inflate)");
        this.c = r7;
        mc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = h0.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(SubscribeView r0, View r1) {
        pc(r0, r1);
    }

    public static final /* synthetic */ h0 hc(SubscribeView r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.im.module.room.refactor.callback.d jc(SubscribeView r0) {
        return r0.b;
    }

    private final void mc() {
        this.c.d.setOnClickListener(new y(this));
        this.c.b.setFollowStatusListener(new b(this));
        this.c.b.setClickInterceptor(new c(this));
    }

    private static final void pc(SubscribeView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.lc();
        com.yy.im.module.room.refactor.callback.d r2 = r0.b;
        if (r2 == null) goto L6;
        r2.L3();
    L6:
        if (Intrinsics.c(r0.c.c.getText(), x0.k(R.string.tips_who_has_seen_follow_guide)) == false) goto L9;
        com.yy.hiyo.im.session.base.report.a.a.b();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc() {
    }

    public final void onDestroy() {
        this.c.b.uc();
    }

    public final void qc() {
        this.c.b.jc(this.a);
    }

    public final void setCallback(@NotNull com.yy.im.module.room.refactor.callback.d r2) {
        Intrinsics.checkNotNullParameter(r2, "imSubscribeVM");
        this.b = r2;
    }

    public final void setSubscribeDescText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "guideTips");
        this.c.c.setText(r2);
    }

    public final void setTargetUid(long r1) {
        this.a = r1;
    }

    public final void uc() {
    }
}
