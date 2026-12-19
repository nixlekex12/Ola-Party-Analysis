package com.yy.hiyo.gamelist.home.route;

import android.os.Message;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.tag.TagItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.mix.FlowModuleData;
import com.yy.hiyo.gamelist.home.tag.GameTagModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends a {

    @NotNull
    private final TagItemData b;

    public c() {
        TagItemData r0 = new TagItemData();
        GameTagModel r1 = GameTagModel.a;
        r0.tagId = r1.s().a();
        r0.text = r1.s().b();
        this.b = r0;
    }

    private final void f(TagItemData r12) {
        AModuleData r0 = r12.moduleData;
        if ((r0 instanceof FlowModuleData) == false) goto L5;
        FlowModuleData r1 = (FlowModuleData) r0;
    L6:
        if (r1 == null) goto L21;
        List<AItemData> r2 = r1.itemList;
        if (r2 != null) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == true) goto L22;
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.m.a;
        String r5 = r12.tagId;
        Intrinsics.checkNotNullExpressionValue(r5, "from.tagId");
        AModuleData r13 = r12.moduleData;
        if (r13 == null) goto L18;
        long r7 = r13.tabId;
    L19:
        r4.obj = new com.yy.hiyo.gamelist.base.bean.f(r5, null, null, null, r7, 14, null);
        v.r().v(r4);
        return;
    L18:
        r7 = 0;
        goto L19
    L22:
        return;
    L10:
        if (r2.isEmpty() == true) goto L13;
        r3 = false;
        goto L14
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(@Nullable com.yy.hiyo.gamelist.base.bean.d r3) {
        if ((r3 instanceof TagItemData) == false) goto L5;
    L10:
        return true;
    L5:
        if ((r3 instanceof AModuleData) == true) goto L7;
    L9:
        return false;
    L7:
        if (((int) ((AModuleData) r3).tabUiType) != TabUIType.TabUITypeTags.getValue()) goto L9;
        goto L9
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(@Nullable com.yy.hiyo.gamelist.base.bean.d r2) {
        if ((r2 instanceof TagItemData) == false) goto L6;
        AItemData r3 = (AItemData) r2;
    L10:
        if ((r3 instanceof TagItemData) == false) goto L13;
        f((TagItemData) r3);
        return;
    L13:
        return;
    L6:
        if ((r2 instanceof AModuleData) == false) goto L8;
        TagItemData r0 = this.b;
        r0.moduleData = (AModuleData) r2;
        r3 = r0;
        goto L10
    L8:
        r3 = null;
        goto L10
    }
}
