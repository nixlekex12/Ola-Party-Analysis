package com.yy.im.module.room.game.partygame;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.im.chatim.ui.MsgWindow;
import com.yy.im.module.room.game.ImGameModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends YYFrameLayout implements com.yy.im.module.room.game.panel.a {

    @NotNull
    private final String a;

    @NotNull
    private final List<a> b;

    @NotNull
    private final f c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private MsgWindow f;

    @Nullable
    private View g;

    @Nullable
    private com.yy.im.module.room.game.a h;
    private int i;

    @NotNull
    private final View j;

    public static final /* synthetic */ void gc(b r0) {
        r0.hc();
    }

    private final void hc() {
        MsgWindow r0 = this.f;
        if (r0 == null) goto L7;
        RelativeLayout r1 = r0.getBarLayer();
        if (r1 == null) goto L7;
        r1.removeView(this.g);
    L7:
        this.g = null;
        this.f = null;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    @MainThread
    private final void setDataList(List<a> r2) {
        this.b.clear();
        this.b.addAll(r2);
        this.c.notifyDataSetChanged();
    }

    @Nullable
    public final com.yy.im.module.room.game.a getGameOperationListener() {
        return this.h;
    }

    @Override // com.yy.im.module.room.game.panel.a
    @NotNull
    public View getPage() {
        return this.j;
    }

    public final int getSource() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.a();
        hc();
    }

    @Override // com.yy.im.module.room.game.panel.a
    public void onHide() {
        m.l(this.a, "onHide", new Object[0]);
        hc();
    }

    @KvoMethodAnnotation(name = "party_game_list", sourceClass = ImGameModuleData.class)
    public final void onPartyGameListChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        Object r6 = r5.n(r.m());
        Intrinsics.checkNotNullExpressionValue(r6, "event.caseNewValue(empty…t<ImPartyGameItemData>())");
        ArrayList r0 = new ArrayList();
        Iterator r7 = ((List) r6).iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        Object r1 = r7.next();
        if (Intrinsics.c(((a) r1).b(), "couple") == false) goto L8;
        boolean r2 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().isOverAge();
    L9:
        if (r2 == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        r2 = true;
        goto L9
    L11:
        setDataList(r0);
    }

    public final void setGameOperationListener(@Nullable com.yy.im.module.room.game.a r1) {
        this.h = r1;
    }

    public final void setSource(int r1) {
        this.i = r1;
    }
}
