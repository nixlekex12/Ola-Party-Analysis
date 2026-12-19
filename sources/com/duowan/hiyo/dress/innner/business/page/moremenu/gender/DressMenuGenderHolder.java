package com.duowan.hiyo.dress.innner.business.page.moremenu.gender;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.q;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.page.moremenu.DressMenuItemData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.dressup.EGender;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class DressMenuGenderHolder extends BaseItemBinder.ViewHolder<DressMenuItemData> {

    @NotNull
    private final q b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    public DressMenuGenderHolder(@NotNull ViewGroup r2, @NotNull q r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        r3.c.setOnClicked(AnonymousClass1.INSTANCE);
        r3.b.setOnClicked(AnonymousClass2.INSTANCE);
    }

    public /* synthetic */ DressMenuGenderHolder(ViewGroup r1, q r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = q.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2);
    }

    @KvoMethodAnnotation(name = "kvo_gender", sourceClass = DressPageData.class, thread = 1)
    private final void onGenderChanged(b r4) {
        if (((DressPageData) r4.t()).getGender() != EGender.GENDER_MAN.getValue()) goto L5;
        this.b.c.gc(true, true);
        this.b.b.gc(false, false);
        return;
    L5:
        this.b.c.gc(false, true);
        this.b.b.gc(true, false);
    }

    public void s(@NotNull DressMenuItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        SoftReference<Object> r4 = r3.getExt();
        DressPageData r0 = null;
        if (r4 == null) goto L5;
        Object r5 = r4.get();
    L7:
        if ((r5 instanceof DressPageData) == false) goto L9;
        r0 = (DressPageData) r5;
    L9:
        if (r0 == null) goto L12;
        this.c.d(r0);
        return;
    L12:
        return;
    L5:
        r5 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(DressMenuItemData r1) {
        s(r1);
    }
}
