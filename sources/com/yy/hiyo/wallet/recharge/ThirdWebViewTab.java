package com.yy.hiyo.wallet.recharge;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.appbase.service.web.c;
import com.yy.appbase.service.web.d;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.pay.s;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class ThirdWebViewTab extends WebViewPage {

    @NotNull
    private String g;

    public static final class a implements d {
        final /* synthetic */ ThirdWebViewTab a;

        a(ThirdWebViewTab r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void a() {
            c.a(this);
        }

        @Override // com.yy.appbase.service.web.d
        public void onRefreshComplete(@Nullable String r8, @Nullable String r9) {
            if (Intrinsics.c(r8, r9) == false) goto L6;
            s.a.i(ThirdWebViewTab.qc(this.a), ThirdWebViewTab.uc(this.a), r8, true, 0);
            return;
        }

        @Override // com.yy.appbase.service.web.d
        public void showNetError(@Nullable String r8, int r9, @Nullable String r10, @Nullable String r11) {
            if (Intrinsics.c(r8, r11) == false) goto L6;
            s.a.i(ThirdWebViewTab.qc(this.a), ThirdWebViewTab.uc(this.a), r8, false, r9);
            return;
        }
    }

    @JvmOverloads
    public ThirdWebViewTab(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public ThirdWebViewTab(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ThirdWebViewTab(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.g = "";
        setRequestCallback(new com.yy.hiyo.wallet.recharge.a(this));
        setWebPageCallback(new a(this));
    }

    public /* synthetic */ ThirdWebViewTab(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final long getStartTime() {
        return this.a.a().getWebViewBeginTime();
    }

    public static /* synthetic */ void mc(ThirdWebViewTab r0, int r1) {
        pc(r0, r1);
    }

    private static final void pc(ThirdWebViewTab r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (g.N(com.yy.base.g.b) == true) goto L5;
        h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L5:
        r1.hideAllStatus();
        r1.lc("", r1.getOriginUrl());
    }

    public static final /* synthetic */ String qc(ThirdWebViewTab r0) {
        return r0.g;
    }

    public static final /* synthetic */ long uc(ThirdWebViewTab r2) {
        return r2.getStartTime();
    }

    @Override // com.yy.appbase.ui.webview.WebViewPage, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setPageId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pageId");
        this.g = r2;
    }
}
