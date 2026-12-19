package com.yy.hiyo.channel.plugins.party3d.newloading;

import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.IDFMService;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class New3dLoadingPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @NotNull
    public static final a i = null;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public New3dLoadingPresenter() {
        this.h = k.b(new New3dLoadingPresenter$mView$2(this));
    }

    private final boolean jf() {
        String r2 = z();
        GameInfo r3 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r2);
        if (r3 != null) goto L6;
        return false;
    L6:
        if (((IDFMService) ServiceManagerProxy.getService(IDFMService.class)).kN(DFM.LIBIL2CPP) == true) goto L9;
        return true;
    L9:
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).lb(r3, true) == true) goto L11;
        return true;
    L11:
        List<String> r4 = r3.getComDependGids();
        if (r4 == null) goto L22;
        Iterator<T> r5 = r4.iterator();
    L15:
        if (r5.hasNext() == false) goto L22;
        String r6 = (String) r5.next();
        GameInfo r7 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r6);
        if (r7 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r7, "ServiceManagerProxy.getS…ByGid(it) ?: return false");
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).lb(r7, true) == true) goto L15;
        return true;
    L18:
        return false;
    L22:
        return false;
    }

    private final com.yy.hiyo.channel.plugins.party3d.newloading.a kf() {
        return (com.yy.hiyo.channel.plugins.party3d.newloading.a) this.h.getValue();
    }

    private final String z() {
        String r0 = cf().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (h.U(r0, "cafe", false, 2, null) == false) goto L7;
        return "cafe_unity_3d";
    L7:
        if (h.U(r0, "camp", false, 2, null) == false) goto L11;
        return "camp_unity_3d";
    L11:
        if (h.U(r0, "ktv", false, 2, null) == false) goto L15;
        return "ktv_unity_3d";
    L15:
        if (h.U(r0, "puasa", false, 2, null) == false) goto L19;
        return "puasa_unity_3d";
    L19:
        return cf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == true) goto L6;
        return;
    L6:
        if (jf() == false) goto L9;
        ((YYPlaceHolderView) r2).c(kf());
        return;
    }
}
