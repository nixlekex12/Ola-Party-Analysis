package com.hago.android.discover.modules.match.matchtool.nearby;

import android.os.Message;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class NearbyMatchPresenter extends com.hago.android.discover.modules.match.matchtool.a<com.hago.android.discover.modules.match.matchtool.b> {

    @NotNull
    public static final a g = null;
    public h f;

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

    public static final /* synthetic */ void m(NearbyMatchPresenter r0) {
        super.onClick();
    }

    @Override // com.hago.android.discover.modules.match.matchtool.a
    @NotNull
    public MatchModuleCard b() {
        return c().getData().getNearbyMatchCard();
    }

    @Override // com.hago.android.discover.modules.match.matchtool.a
    public void e() {
        super.e();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.o.b;
        v.r().v(r0);
    }

    @NotNull
    public final h n() {
        h r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("dialogManager");
        return null;
    }

    @Override // com.hago.android.discover.modules.match.matchtool.a, com.hago.android.discover.modules.match.callback.a
    public void onClick() {
        if (e.v(((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().getActivity()) == false) goto L5;
        super.onClick();
    L6:
        i();
        return;
    L5:
        h r0 = n();
        d r1 = new d();
        r1.j(NearbyMatchPresenter$onClick$1$1.INSTANCE);
        r1.k(new NearbyMatchPresenter$onClick$1$2(this));
        r1.i(NearbyMatchPresenter$onClick$1$3.INSTANCE);
        r0.x(r1);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("galaxy_lbs_popup_show").p("trigger_timing", "1"));
        goto L6
    }
}
