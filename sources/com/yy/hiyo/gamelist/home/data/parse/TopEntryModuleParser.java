package com.yy.hiyo.gamelist.home.data.parse;

import android.annotation.SuppressLint;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ClientEntType;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
public final class TopEntryModuleParser extends a implements com.yy.framework.core.t {
    private boolean b;

    @Nullable
    private TopEntryModuleItemData c;

    public TopEntryModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    public static /* synthetic */ void e(TopEntryModuleParser r0) {
        g(r0);
    }

    private final TopEntryItemData f(int r7) {
        TopEntryModuleItemData r0 = this.c;
        if (r0 == null) goto L18;
        List<AItemData> r1 = r0.itemList;
        if (r1 == null) goto L18;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L16;
        Object r3 = r2.next();
        AItemData r4 = (AItemData) r3;
        boolean r5 = false;
        if ((r4 instanceof TopEntryItemData) == false) goto L14;
        if (((TopEntryItemData) r4).entType != r7) goto L14;
        r5 = true;
    L14:
        if (r5 == false) goto L8;
    L17:
        AItemData r6 = (AItemData) r3;
    L20:
        if ((r6 instanceof TopEntryItemData) == true) goto L22;
        return null;
    L22:
        return (TopEntryItemData) r6;
    L16:
        r3 = null;
    L18:
        r6 = null;
        goto L20
    }

    private static final void g(TopEntryModuleParser r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        com.yy.hiyo.gamelist.base.constants.a r1 = com.yy.hiyo.gamelist.base.constants.a.a;
        r0.p(r1.a(), r3);
        com.yy.framework.core.z.i().p(r1.b(), r3);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r11, @NotNull TabStatic r12, @NotNull Tab r13) {
        Intrinsics.checkNotNullParameter(r11, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r12, "tabStatic");
        Intrinsics.checkNotNullParameter(r13, "tab");
        TopEntryModuleItemData r0 = new TopEntryModuleItemData();
        this.c = r0;
        AModuleData.a r1 = r0.contentMargin;
        if (r1 == null) goto L6;
        r1.b = 0;
    L6:
        AModuleData.a r2 = r0.contentMargin;
        if (r2 == null) goto L11;
        r2.d = 0;
    L11:
        if (this.b == true) goto L14;
        this.b = true;
        com.yy.base.taskexecutor.u.W(new v0(this));
    L14:
        if (r13.Items.size() <= 4) goto L16;
        int r7 = 5;
    L17:
        j0 r3 = d();
        TopEntryModuleItemData r4 = this.c;
        Intrinsics.e(r4);
        r3.d(r4, r11, r12, r13, r7, 1, TopEntryModuleParser$parse$2.INSTANCE);
        return this.c;
    L16:
        r7 = 4;
        goto L17
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabClassify) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        if (r5 == null) goto L4;
        Integer r6 = Integer.valueOf(r5.a);
    L5:
        com.yy.hiyo.gamelist.base.constants.a r0 = com.yy.hiyo.gamelist.base.constants.a.a;
        int r1 = r0.a();
        if (r6 != null) goto L9;
    L16:
        int r2 = r0.b();
        if (r6 != null) goto L20;
        return;
    L20:
        if (r6.intValue() != r2) goto L29;
        TopEntryItemData r7 = f(ClientEntType.ClientClassifyEntTypeGameRank.getValue());
        if (r7 == null) goto L25;
        r7.gameRankPoint = false;
    L25:
        if (r7 == null) goto L30;
    L15:
        r7.notifyItemDataChange();
        return;
    L30:
        return;
    L29:
        return;
    L9:
        if (r6.intValue() != r1) goto L16;
        r7 = f(ClientEntType.ClientClassifyEntTypeCategories.getValue());
        if (r7 == null) goto L14;
        r7.gameClassifyPoint = false;
    L14:
        if (r7 != null) goto L15;
        return;
    L4:
        r6 = null;
        goto L5
    }
}
