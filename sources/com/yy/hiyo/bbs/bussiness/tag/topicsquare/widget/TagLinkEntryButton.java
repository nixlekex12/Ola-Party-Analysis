package com.yy.hiyo.bbs.bussiness.tag.topicsquare.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.databinding.n2;
import com.yy.hiyo.mvp.base.x;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagLinkEntryButton extends YYLinearLayout {

    @NotNull
    private final n2 a;

    static final class a implements Runnable {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b1.a.i();
        }
    }

    @JvmOverloads
    public TagLinkEntryButton(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TagLinkEntryButton(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        n2 r8 = n2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, TagLinkEntryBinding::inflate)");
        this.a = r8;
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = n2.b(r9, this);
        goto L7
    }

    public /* synthetic */ TagLinkEntryButton(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ n2 r(TagLinkEntryButton r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull TagBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        setPresenter(new com.yy.hiyo.bbs.bussiness.tag.topicsquare.widget.a(r2));
    }

    public final void setPresenter(@NotNull final com.yy.hiyo.bbs.bussiness.tag.topicsquare.widget.a r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        r4.c().j(x.c.a(this), new com.yy.hiyo.mvp.base.a.k(new TagLinkEntryButton$setPresenter$$inlined$observe$1(this, r4)));
    }
}
