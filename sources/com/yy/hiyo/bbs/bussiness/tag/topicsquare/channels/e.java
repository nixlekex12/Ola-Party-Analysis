package com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels;

import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final a d = null;

    @NotNull
    private final String a;
    private TagLinkPage b;
    private com.yy.hiyo.mvp.base.h c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.a = r2;
    }

    @NotNull
    public final TagLinkPage a(@NotNull FragmentActivity r8) {
        Intrinsics.checkNotNullParameter(r8, "activity");
        this.b = new TagLinkPage(r8, null, 0, 6, null);
        PageMvpContext r9 = PageMvpContext.k.b(r8, "TagLinkModule");
        this.c = r9;
        if (r9 != null) goto L5;
        Intrinsics.x("mvpContext");
        r9 = null;
    L5:
        r9.yr().put("TAG_ID", this.a);
        TagLinkPage r10 = this.b;
        if (r10 != null) goto L8;
        Intrinsics.x("page");
        r10 = null;
    L8:
        com.yy.hiyo.mvp.base.h r3 = this.c;
        if (r3 != null) goto L11;
        Intrinsics.x("mvpContext");
        r3 = null;
    L11:
        r10.setPresenter((b) r3.getPresenter(TagLinkPresenter.class));
        TagLinkPage r11 = this.b;
        if (r11 != null) goto L15;
        Intrinsics.x("page");
        return null;
    L15:
        return r11;
    }

    public final void b() {
        com.yy.hiyo.mvp.base.h r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("mvpContext");
        r0 = null;
    L5:
        r0.onDestroy();
    }

    public final void c() {
        TagLinkPage r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("page");
        r0 = null;
    L5:
        r0.wc();
    }

    public final void d() {
        TagLinkPage r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("page");
        r0 = null;
    L5:
        r0.xc();
    }
}
