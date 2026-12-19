package com.yy.hiyo.bbs.bussiness.tag.topcontribution;

import androidx.appcompat.app.AppCompatActivity;
import com.yy.architecture.LifecycleWindow;
import com.yy.hiyo.mvp.base.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TopContributionWindow extends LifecycleWindow {

    @NotNull
    public static final a f = null;

    @NotNull
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.a c;

    @NotNull
    private final j d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public TopContributionWindow(@NotNull final AppCompatActivity r2, @NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.a r3, @NotNull h r4, @NotNull final String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mCallback");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        super(r4, r3, r6);
        this.c = r3;
        this.d = k.a(LazyThreadSafetyMode.NONE, new TopContributionWindow$mPage$2(r2, r5, this));
        getBaseLayer().addView(getMPage());
    }

    public /* synthetic */ TopContributionWindow(AppCompatActivity r7, com.yy.hiyo.bbs.bussiness.tag.topcontribution.a r8, h r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L5;
        r11 = "TopContribution";
    L5:
        this(r7, r8, r9, r10, r11);
    }

    private final e getMPage() {
        return (e) this.d.getValue();
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.topcontribution.a getMCallback() {
        return this.c;
    }

    @NotNull
    public final e getPage() {
        return getMPage();
    }

    public final void setMCallback(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
